package com.dotpesa.app.data;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bJ\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0086@\u00a2\u0006\u0002\u0010\fJ\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\tH\u0086@\u00a2\u0006\u0002\u0010\fJ\u0012\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\t0\bJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0002\u0010\u001aJ\u000e\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001dR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e"}, d2 = {"Lcom/dotpesa/app/data/Repository;", "", "db", "Lcom/dotpesa/app/data/AppDatabase;", "(Lcom/dotpesa/app/data/AppDatabase;)V", "api", "Lcom/dotpesa/app/network/DotPesaApi;", "getCallsFlow", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/dotpesa/app/data/entity/CallEntity;", "getPendingOrFailedCalls", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPendingOrFailedSms", "Lcom/dotpesa/app/data/entity/SmsEntity;", "getSmsFlow", "insertCall", "", "c", "(Lcom/dotpesa/app/data/entity/CallEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertSms", "s", "(Lcom/dotpesa/app/data/entity/SmsEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "markCallUploaded", "", "id", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setBaseUrl", "url", "", "app_debug"})
public final class Repository {
    @org.jetbrains.annotations.NotNull()
    private final com.dotpesa.app.data.AppDatabase db = null;
    @org.jetbrains.annotations.Nullable()
    private com.dotpesa.app.network.DotPesaApi api;
    
    public Repository(@org.jetbrains.annotations.NotNull()
    com.dotpesa.app.data.AppDatabase db) {
        super();
    }
    
    public final void setBaseUrl(@org.jetbrains.annotations.NotNull()
    java.lang.String url) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.dotpesa.app.data.entity.CallEntity>> getCallsFlow() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.dotpesa.app.data.entity.SmsEntity>> getSmsFlow() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object insertCall(@org.jetbrains.annotations.NotNull()
    com.dotpesa.app.data.entity.CallEntity c, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object insertSms(@org.jetbrains.annotations.NotNull()
    com.dotpesa.app.data.entity.SmsEntity s, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getPendingOrFailedCalls(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.dotpesa.app.data.entity.CallEntity>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getPendingOrFailedSms(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.dotpesa.app.data.entity.SmsEntity>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object markCallUploaded(long id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}