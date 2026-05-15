package com.gramakhata.app.ui.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\n\u001a\u00020\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2 = {"Lcom/gramakhata/app/ui/viewmodel/ReportViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/gramakhata/app/data/repository/CustomerRepository;", "(Lcom/gramakhata/app/data/repository/CustomerRepository;)V", "dailyReport", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/gramakhata/app/ui/viewmodel/DailyReport;", "getDailyReport", "()Lkotlinx/coroutines/flow/StateFlow;", "generateReportText", "", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ReportViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.gramakhata.app.data.repository.CustomerRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.gramakhata.app.ui.viewmodel.DailyReport> dailyReport = null;
    
    @javax.inject.Inject()
    public ReportViewModel(@org.jetbrains.annotations.NotNull()
    com.gramakhata.app.data.repository.CustomerRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.gramakhata.app.ui.viewmodel.DailyReport> getDailyReport() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String generateReportText() {
        return null;
    }
}