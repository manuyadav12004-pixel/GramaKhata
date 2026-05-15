package com.gramakhata.app.data.local.dao;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\bH\'J\u0018\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\b2\u0006\u0010\u000b\u001a\u00020\fH\'J\u0016\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\b2\u0006\u0010\u000f\u001a\u00020\u0010H\'J\u0016\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0012"}, d2 = {"Lcom/gramakhata/app/data/local/dao/CustomerDao;", "", "deleteCustomer", "", "customer", "Lcom/gramakhata/app/data/local/entity/Customer;", "(Lcom/gramakhata/app/data/local/entity/Customer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllCustomers", "Lkotlinx/coroutines/flow/Flow;", "", "getCustomerById", "customerId", "", "insertCustomer", "searchCustomers", "query", "", "updateCustomer", "app_debug"})
@androidx.room.Dao()
public abstract interface CustomerDao {
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertCustomer(@org.jetbrains.annotations.NotNull()
    com.gramakhata.app.data.local.entity.Customer customer, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateCustomer(@org.jetbrains.annotations.NotNull()
    com.gramakhata.app.data.local.entity.Customer customer, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteCustomer(@org.jetbrains.annotations.NotNull()
    com.gramakhata.app.data.local.entity.Customer customer, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM customers WHERE customerId = :customerId")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<com.gramakhata.app.data.local.entity.Customer> getCustomerById(long customerId);
    
    @androidx.room.Query(value = "SELECT * FROM customers ORDER BY name ASC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.gramakhata.app.data.local.entity.Customer>> getAllCustomers();
    
    @androidx.room.Query(value = "SELECT * FROM customers WHERE name LIKE \'%\' || :query || \'%\' OR phoneNumber LIKE \'%\' || :query || \'%\'")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.gramakhata.app.data.local.entity.Customer>> searchCustomers(@org.jetbrains.annotations.NotNull()
    java.lang.String query);
}