package com.dotpesa.app.receiver
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import android.telephony.SmsMessage
import com.dotpesa.app.data.AppDatabase
import com.dotpesa.app.data.entity.SmsEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class SmsReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val bundle: Bundle? = intent.extras
        try {
            if (bundle != null) {
                val pdus = bundle["pdus"] as Array<*>
                for (pdu in pdus) {
                    val sms = SmsMessage.createFromPdu(pdu as ByteArray)
                    val number = sms.displayOriginatingAddress ?: ""
                    val body = sms.messageBody ?: ""
                    val date = sms.timestampMillis
                    val db = AppDatabase.getInstance(context)
                    CoroutineScope(Dispatchers.IO).launch {
                        db.smsDao().insert(SmsEntity(sender = number, message = body, receivedDate = date))
                    }
                    val prefs = context.getSharedPreferences("app_settings", Context.MODE_PRIVATE)
                    if (prefs.getBoolean("sms_sound_receive", true)) {
                        try { val mp = MediaPlayer.create(context, com.dotpesa.app.R.raw.ting); mp.setOnCompletionListener{it.release()}; mp.start() } catch(e:Exception){}
                    }
                }
            }
        } catch (e: Exception) { e.printStackTrace() }
    }
}
