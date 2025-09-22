package com.dotpesa.app.model
data class SmsUpload(
    val branchId: String,
    val modemId: String,
    val smsId: Long,
    val sender: String,
    val message: String,
    val receivedDate: Long
)
