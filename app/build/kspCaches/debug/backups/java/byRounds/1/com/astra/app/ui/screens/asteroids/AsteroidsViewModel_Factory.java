package com.astra.app.ui.screens.asteroids;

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
public final class AsteroidsViewModel_Factory implements Factory<AsteroidsViewModel> {
  private final Provider<NasaRepository> repositoryProvider;

  public AsteroidsViewModel_Factory(Provider<NasaRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public AsteroidsViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static AsteroidsViewModel_Factory create(
      javax.inject.Provider<NasaRepository> repositoryProvider) {
    return new AsteroidsViewModel_Factory(Providers.asDaggerProvider(repositoryProvider));
  }

  public static AsteroidsViewModel_Factory create(Provider<NasaRepository> repositoryProvider) {
    return new AsteroidsViewModel_Factory(repositoryProvider);
  }

  public static AsteroidsViewModel newInstance(NasaRepository repository) {
    return new AsteroidsViewModel(repository);
  }
}
