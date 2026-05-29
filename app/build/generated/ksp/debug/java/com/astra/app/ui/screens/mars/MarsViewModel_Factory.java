package com.astra.app.ui.screens.mars;

import com.astra.app.data.repository.NasaRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class MarsViewModel_Factory implements Factory<MarsViewModel> {
  private final Provider<NasaRepository> repositoryProvider;

  public MarsViewModel_Factory(Provider<NasaRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public MarsViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static MarsViewModel_Factory create(
      javax.inject.Provider<NasaRepository> repositoryProvider) {
    return new MarsViewModel_Factory(Providers.asDaggerProvider(repositoryProvider));
  }

  public static MarsViewModel_Factory create(Provider<NasaRepository> repositoryProvider) {
    return new MarsViewModel_Factory(repositoryProvider);
  }

  public static MarsViewModel newInstance(NasaRepository repository) {
    return new MarsViewModel(repository);
  }
}
