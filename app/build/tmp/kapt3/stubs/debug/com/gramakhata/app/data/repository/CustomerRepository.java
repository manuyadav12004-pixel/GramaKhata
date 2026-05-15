package com.gramakhata.app.data.repository;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u000fJ\u0012\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011J\u0016\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00112\u0006\u0010\u0015\u001a\u00020\u0016J\u0012\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00120\u0011J\u001a\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00120\u00112\u0006\u0010\u0015\u001a\u00020\u0016J\u0016\u0010\u0019\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\u001a\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u000fJ\u001a\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00120\u00112\u0006\u0010\u001c\u001a\u00020\u001dJ\u0016\u0010\u001e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2 = {"Lcom/gramakhata/app/data/repository/CustomerRepository;", "", "customerDao", "Lcom/gramakhata/app/data/local/dao/CustomerDao;", "transactionDao", "Lcom/gramakhata/app/data/local/dao/TransactionDao;", "(Lcom/gramakhata/app/data/local/dao/CustomerDao;Lcom/gramakhata/app/data/local/dao/TransactionDao;)V", "deleteCustomer", "", "customer", "Lcom/gramakhata/app/data/local/entity/Customer;", "(Lcom/gramakhata/app/data/local/entity/Customer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteTransaction", "transaction", "Lcom/gramakhata/app/data/local/entity/Transaction;", "(Lcom/gramakhata/app/data/local/entity/Transaction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllCustomersWithBalance", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/gramakhata/app/data/model/CustomerWithBalance;", "getCustomerWithBalance", "customerId", "", "getTodayTransactions", "getTransactionsByCustomer", "insertCustomer", "insertTransaction", "searchCustomers", "query", "", "updateCustomer", "app_debug"})
public final class CustomerRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.gramakhata.app.data.local.dao.CustomerDao customerDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.gramakhata.app.data.local.dao.TransactionDao transactionDao = null;
    
    @javax.inject.Inject()
    public CustomerRepository(@org.jetbrains.annotations.NotNull()
    com.gramakhata.app.data.local.dao.CustomerDao customerDao, @org.jetbrains.annotations.NotNull()
    com.gramakhata.app.data.local.dao.TransactionDao transactionDao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.gramakhata.app.data.model.CustomerWithBalance>> getAllCustomersWithBalance() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.gramakhata.app.data.model.CustomerWithBalance> getCustomerWithBalance(long customerId) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object insertCustomer(@org.jetbrains.annotations.NotNull()
    com.gramakhata.app.data.local.entity.Customer customer, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateCustomer(@org.jetbrains.annotations.NotNull()
    com.gramakhata.app.data.local.entity.Customer customer, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteCustomer(@org.jetbrains.annotations.NotNull()
    com.gramakhata.app.data.local.entity.Customer customer, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.gramakhata.app.data.local.entity.Customer>> searchCustomers(@org.jetbrains.annotations.NotNull()
    java.lang.String query) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.gramakhata.app.data.local.entity.Transaction>> getTransactionsByCustomer(long customerId) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object insertTransaction(@org.jetbrains.annotations.NotNull()
    com.gramakhata.app.data.local.entity.Transaction transaction, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteTransaction(@org.jetbrains.annotations.NotNull()
    com.gramakhata.app.data.local.entity.Transaction transaction, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.gramakhata.app.data.local.entity.Transaction>> getTodayTransactions() {
        return null;
    }
}