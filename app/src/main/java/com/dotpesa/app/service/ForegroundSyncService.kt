package com.dotpesa.app.service
import android.app.Service
import android.content.Intent
import android.content.SharedPreferences
import android.media.MediaPlayer
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import com.dotpesa.app.data.AppDatabase
import com.dotpesa.app.model.CallUpload
import com.dotpesa.app.model.SmsUpload
import com.dotpesa.app.network.RetrofitClient
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import okhttp3.OkHttpClient
import org.json.JSONObject

class ForegroundSyncService : Service() {
    companion object { const val ACTION_PUSH_ALL_NOW = "com.dotpesa.app.PUSH_ALL_NOW" }
    private val handler = Handler(Looper.getMainLooper())
    private lateinit var prefs: SharedPreferences
    private val client = OkHttpClient()
    private var syncInterval = 20
    private lateinit var db: AppDatabase
    private var baseUrl: String = ""

    private val syncRunnable = object: Runnable { override fun run() { CoroutineScope(Dispatchers.IO).launch { pushAllPending() }; handler.postDelayed(this, (syncInterval*1000).toLong()) } }

    override fun onCreate() {
        super.onCreate()
        prefs = getSharedPreferences("app_settings", MODE_PRIVATE)
        syncInterval = prefs.getInt("sync_interval", 20)
        baseUrl = prefs.getString("server_url","") ?: ""
        db = AppDatabase.getInstance(this)
        handler.post(syncRunnable)
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (intent?.action == ACTION_PUSH_ALL_NOW) {
            CoroutineScope(Dispatchers.IO).launch { pushAllPending() }
        }
        return START_STICKY
    }

    private suspend fun pushAllPending() {
        val branchId = prefs.getString("branch_id","") ?: ""
        val modemId = prefs.getString("modem_id","") ?: ""

        try {
            val calls = db.callDao().getByStatusesSync(listOf("PENDING","FAILED"))
            for (c in calls) {
                try {
                    val api = RetrofitClient.create(if (baseUrl.isNotBlank()) baseUrl else "https://example.com/")
                    val callUpload = CallUpload(branchId, modemId, c.id, c.callerId, c.callType, c.startTime, c.endTime)
                    val resp = api.uploadCall(callUpload).execute() // not ideal; stubbed for this skeleton
                    if (resp.isSuccessful) db.callDao().update(c.copy(status = "UPLOADED")) else db.callDao().update(c.copy(status = "FAILED"))
                } catch (e: Exception) { db.callDao().update(c.copy(status = "FAILED")) }
            }
        } catch (e: Exception) { e.printStackTrace() }

        try {
            val smsList = db.smsDao().getByStatusesSync(listOf("PENDING","FAILED"))
            for (s in smsList) {
                try {
                    val api = RetrofitClient.create(if (baseUrl.isNotBlank()) baseUrl else "https://example.com/")
                    val smsUpload = SmsUpload(branchId, modemId, s.id, s.sender, s.message, s.receivedDate)
                    val resp = api.uploadSms(smsUpload).execute()
                    if (resp.isSuccessful) {
                        db.smsDao().update(s.copy(status = "UPLOADED", uploadedDate = System.currentTimeMillis()))
                        val prefsLocal = getSharedPreferences("app_settings", MODE_PRIVATE)
                        if (prefsLocal.getBoolean("sms_sound_upload", true)) {
                            try { val mp = MediaPlayer.create(this, com.dotpesa.app.R.raw.tung); mp.setOnCompletionListener{it.release()}; mp.start() } catch(e:Exception){}
                        }
                    } else db.smsDao().update(s.copy(status = "FAILED"))
                } catch (e: Exception) { db.smsDao().update(s.copy(status = "FAILED")) }
            }
        } catch (e: Exception) { e.printStackTrace() }
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
