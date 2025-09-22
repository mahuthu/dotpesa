package com.dotpesa.app.model
data class CallUpload(
    val branchId: String,
    val modemId: String,
    val callId: Long,
    val callerId: String,
    val callType: String,
    val startTime: Long,
    val endTime: Long?
)
