package com.astra.app.di;

import com.astra.app.data.remote.api.NasaApiService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import retrofit2.Retrofit;

@ScopeMetadata("javax.inject.Singleton")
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
public final class AppModule_ProvideNasaApiServiceFactory implements Factory<NasaApiService> {
  private final Provider<Retrofit> retrofitProvider;

  public AppModule_ProvideNasaApiServiceFactory(Provider<Retrofit> retrofitProvider) {
    this.retrofitProvider = retrofitProvider;
  }

  @Override
  public NasaApiService get() {
    return provideNasaApiService(retrofitProvider.get());
  }

  public static AppModule_ProvideNasaApiServiceFactory create(
      javax.inject.Provider<Retrofit> retrofitProvider) {
    return new AppModule_ProvideNasaApiServiceFactory(Providers.asDaggerProvider(retrofitProvider));
  }

  public static AppModule_ProvideNasaApiServiceFactory create(Provider<Retrofit> retrofitProvider) {
    return new AppModule_ProvideNasaApiServiceFactory(retrofitProvider);
  }

  public static NasaApiService provideNasaApiService(Retrofit retrofit) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideNasaApiService(retrofit));
  }
}
