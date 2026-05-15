package com.gramakhata.app.ui.viewmodel;

import androidx.lifecycle.SavedStateHandle;
import com.gramakhata.app.data.repository.CustomerRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class AddCustomerViewModel_Factory implements Factory<AddCustomerViewModel> {
  private final Provider<CustomerRepository> repositoryProvider;

  private final Provider<SavedStateHandle> savedStateHandleProvider;

  public AddCustomerViewModel_Factory(Provider<CustomerRepository> repositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    this.repositoryProvider = repositoryProvider;
    this.savedStateHandleProvider = savedStateHandleProvider;
  }

  @Override
  public AddCustomerViewModel get() {
    return newInstance(repositoryProvider.get(), savedStateHandleProvider.get());
  }

  public static AddCustomerViewModel_Factory create(Provider<CustomerRepository> repositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    return new AddCustomerViewModel_Factory(repositoryProvider, savedStateHandleProvider);
  }

  public static AddCustomerViewModel newInstance(CustomerRepository repository,
      SavedStateHandle savedStateHandle) {
    return new AddCustomerViewModel(repository, savedStateHandle);
  }
}
