package com.dotpesa.app;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016\u00a8\u0006\u0006"}, d2 = {"Lcom/dotpesa/app/DotPesaApp;", "Landroid/app/Application;", "()V", "onCreate", "", "Companion", "app_debug"})
public final class DotPesaApp extends android.app.Application {
    private static com.dotpesa.app.DotPesaApp instance;
    private static com.dotpesa.app.data.AppDatabase database;
    @org.jetbrains.annotations.NotNull()
    public static final com.dotpesa.app.DotPesaApp.Companion Companion = null;
    
    public DotPesaApp() {
        super();
    }
    
    @java.lang.Override()
    public void onCreate() {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u001e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@BX\u0086.\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\b@BX\u0086.\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\f"}, d2 = {"Lcom/dotpesa/app/DotPesaApp$Companion;", "", "()V", "<set-?>", "Lcom/dotpesa/app/data/AppDatabase;", "database", "getDatabase", "()Lcom/dotpesa/app/data/AppDatabase;", "Lcom/dotpesa/app/DotPesaApp;", "instance", "getInstance", "()Lcom/dotpesa/app/DotPesaApp;", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.dotpesa.app.DotPesaApp getInstance() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.dotpesa.app.data.AppDatabase getDatabase() {
            return null;
        }
    }
}