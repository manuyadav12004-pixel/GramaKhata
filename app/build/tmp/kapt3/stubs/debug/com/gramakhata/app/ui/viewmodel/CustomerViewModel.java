package com.gramakhata.app.ui.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ\u0018\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ\u000e\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0013J\u0006\u0010 \u001a\u00020\u0018R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010\u00a8\u0006!"}, d2 = {"Lcom/gramakhata/app/ui/viewmodel/CustomerViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/gramakhata/app/data/repository/CustomerRepository;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "(Lcom/gramakhata/app/data/repository/CustomerRepository;Landroidx/lifecycle/SavedStateHandle;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/gramakhata/app/ui/viewmodel/CustomerUiState;", "customerId", "", "customerWithBalance", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/gramakhata/app/data/model/CustomerWithBalance;", "getCustomerWithBalance", "()Lkotlinx/coroutines/flow/StateFlow;", "transactions", "", "Lcom/gramakhata/app/data/local/entity/Transaction;", "getTransactions", "uiState", "getUiState", "addCredit", "", "amount", "", "note", "", "addPayment", "deleteTransaction", "transaction", "resetUiState", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class CustomerViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.gramakhata.app.data.repository.CustomerRepository repository = null;
    private final long customerId = 0L;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.gramakhata.app.data.model.CustomerWithBalance> customerWithBalance = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.gramakhata.app.data.local.entity.Transaction>> transactions = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.gramakhata.app.ui.viewmodel.CustomerUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.gramakhata.app.ui.viewmodel.CustomerUiState> uiState = null;
    
    @javax.inject.Inject()
    public CustomerViewModel(@org.jetbrains.annotations.NotNull()
    com.gramakhata.app.data.repository.CustomerRepository repository, @org.jetbrains.annotations.NotNull()
    androidx.lifecycle.SavedStateHandle savedStateHandle) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.gramakhata.app.data.model.CustomerWithBalance> getCustomerWithBalance() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.gramakhata.app.data.local.entity.Transaction>> getTransactions() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.gramakhata.app.ui.viewmodel.CustomerUiState> getUiState() {
        return null;
    }
    
    public final void addCredit(double amount, @org.jetbrains.annotations.Nullable()
    java.lang.String note) {
    }
    
    public final void addPayment(double amount, @org.jetbrains.annotations.Nullable()
    java.lang.String note) {
    }
    
    public final void deleteTransaction(@org.jetbrains.annotations.NotNull()
    com.gramakhata.app.data.local.entity.Transaction transaction) {
    }
    
    public final void resetUiState() {
    }
}