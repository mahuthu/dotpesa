package com.dotpesa.app.data
import com.dotpesa.app.data.entity.CallEntity
import com.dotpesa.app.data.entity.SmsEntity
import com.dotpesa.app.network.RetrofitClient
import com.dotpesa.app.network.DotPesaApi
import com.dotpesa.app.model.CallUpload
import com.dotpesa.app.model.SmsUpload

class Repository(private val db: AppDatabase) {
    private var api: DotPesaApi? = null
    fun setBaseUrl(url: String) { api = RetrofitClient.create(url) }

    fun getCallsFlow() = db.callDao().getAllCalls()
    fun getSmsFlow() = db.smsDao().getAllSms()

    suspend fun insertCall(c: CallEntity) = db.callDao().insert(c)
    suspend fun insertSms(s: SmsEntity) = db.smsDao().insert(s)

    suspend fun getPendingOrFailedCalls() = db.callDao().getByStatusesSync(listOf("PENDING","FAILED"))
    suspend fun getPendingOrFailedSms() = db.smsDao().getByStatusesSync(listOf("PENDING","FAILED"))

    suspend fun markCallUploaded(id: Long) { db.callDao().update(CallEntity(id=id, callerId="", callType="", startTime=0, status="UPLOADED")) }
    // update should be used with full entity in real app
}
