package com.dotpesa.app.network
import com.dotpesa.app.model.CallUpload
import com.dotpesa.app.model.SmsUpload
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.Response

interface DotPesaApi {
    @POST("upload/call")
    suspend fun uploadCall(@Body call: CallUpload): Response<Unit>

    @POST("upload/sms")
    suspend fun uploadSms(@Body sms: SmsUpload): Response<Unit>
}
