package com.gramakhata.app.data.local;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\'\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&\u00a8\u0006\u0007"}, d2 = {"Lcom/gramakhata/app/data/local/GramaKhataDatabase;", "Landroidx/room/RoomDatabase;", "()V", "customerDao", "Lcom/gramakhata/app/data/local/dao/CustomerDao;", "transactionDao", "Lcom/gramakhata/app/data/local/dao/TransactionDao;", "app_debug"})
@androidx.room.Database(entities = {com.gramakhata.app.data.local.entity.Customer.class, com.gramakhata.app.data.local.entity.Transaction.class}, version = 1, exportSchema = false)
public abstract class GramaKhataDatabase extends androidx.room.RoomDatabase {
    
    public GramaKhataDatabase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.gramakhata.app.data.local.dao.CustomerDao customerDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.gramakhata.app.data.local.dao.TransactionDao transactionDao();
}