package com.astra.app.di;

import com.astra.app.data.local.AstraDatabase;
import com.astra.app.data.local.dao.MarsPhotoDao;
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
public final class AppModule_ProvideMarsPhotoDaoFactory implements Factory<MarsPhotoDao> {
  private final Provider<AstraDatabase> dbProvider;

  public AppModule_ProvideMarsPhotoDaoFactory(Provider<AstraDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public MarsPhotoDao get() {
    return provideMarsPhotoDao(dbProvider.get());
  }

  public static AppModule_ProvideMarsPhotoDaoFactory create(
      javax.inject.Provider<AstraDatabase> dbProvider) {
    return new AppModule_ProvideMarsPhotoDaoFactory(Providers.asDaggerProvider(dbProvider));
  }

  public static AppModule_ProvideMarsPhotoDaoFactory create(Provider<AstraDatabase> dbProvider) {
    return new AppModule_ProvideMarsPhotoDaoFactory(dbProvider);
  }

  public static MarsPhotoDao provideMarsPhotoDao(AstraDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideMarsPhotoDao(db));
  }
}
