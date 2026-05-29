package com.astra.app.data.repository;

import com.astra.app.data.local.dao.ApodDao;
import com.astra.app.data.local.dao.MarsPhotoDao;
import com.astra.app.data.remote.api.NasaApiService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class NasaRepository_Factory implements Factory<NasaRepository> {
  private final Provider<NasaApiService> apiProvider;

  private final Provider<ApodDao> apodDaoProvider;

  private final Provider<MarsPhotoDao> marsPhotoDaoProvider;

  public NasaRepository_Factory(Provider<NasaApiService> apiProvider,
      Provider<ApodDao> apodDaoProvider, Provider<MarsPhotoDao> marsPhotoDaoProvider) {
    this.apiProvider = apiProvider;
    this.apodDaoProvider = apodDaoProvider;
    this.marsPhotoDaoProvider = marsPhotoDaoProvider;
  }

  @Override
  public NasaRepository get() {
    return newInstance(apiProvider.get(), apodDaoProvider.get(), marsPhotoDaoProvider.get());
  }

  public static NasaRepository_Factory create(javax.inject.Provider<NasaApiService> apiProvider,
      javax.inject.Provider<ApodDao> apodDaoProvider,
      javax.inject.Provider<MarsPhotoDao> marsPhotoDaoProvider) {
    return new NasaRepository_Factory(Providers.asDaggerProvider(apiProvider), Providers.asDaggerProvider(apodDaoProvider), Providers.asDaggerProvider(marsPhotoDaoProvider));
  }

  public static NasaRepository_Factory create(Provider<NasaApiService> apiProvider,
      Provider<ApodDao> apodDaoProvider, Provider<MarsPhotoDao> marsPhotoDaoProvider) {
    return new NasaRepository_Factory(apiProvider, apodDaoProvider, marsPhotoDaoProvider);
  }

  public static NasaRepository newInstance(NasaApiService api, ApodDao apodDao,
      MarsPhotoDao marsPhotoDao) {
    return new NasaRepository(api, apodDao, marsPhotoDao);
  }
}
