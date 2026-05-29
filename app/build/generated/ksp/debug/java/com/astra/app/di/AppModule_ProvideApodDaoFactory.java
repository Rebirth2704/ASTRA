package com.astra.app.di;

import com.astra.app.data.local.AstraDatabase;
import com.astra.app.data.local.dao.ApodDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class AppModule_ProvideApodDaoFactory implements Factory<ApodDao> {
  private final Provider<AstraDatabase> dbProvider;

  public AppModule_ProvideApodDaoFactory(Provider<AstraDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public ApodDao get() {
    return provideApodDao(dbProvider.get());
  }

  public static AppModule_ProvideApodDaoFactory create(
      javax.inject.Provider<AstraDatabase> dbProvider) {
    return new AppModule_ProvideApodDaoFactory(Providers.asDaggerProvider(dbProvider));
  }

  public static AppModule_ProvideApodDaoFactory create(Provider<AstraDatabase> dbProvider) {
    return new AppModule_ProvideApodDaoFactory(dbProvider);
  }

  public static ApodDao provideApodDao(AstraDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideApodDao(db));
  }
}
