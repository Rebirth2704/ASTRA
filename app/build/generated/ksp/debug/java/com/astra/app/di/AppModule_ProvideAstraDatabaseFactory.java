package com.astra.app.di;

import android.content.Context;
import com.astra.app.data.local.AstraDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class AppModule_ProvideAstraDatabaseFactory implements Factory<AstraDatabase> {
  private final Provider<Context> contextProvider;

  public AppModule_ProvideAstraDatabaseFactory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public AstraDatabase get() {
    return provideAstraDatabase(contextProvider.get());
  }

  public static AppModule_ProvideAstraDatabaseFactory create(
      javax.inject.Provider<Context> contextProvider) {
    return new AppModule_ProvideAstraDatabaseFactory(Providers.asDaggerProvider(contextProvider));
  }

  public static AppModule_ProvideAstraDatabaseFactory create(Provider<Context> contextProvider) {
    return new AppModule_ProvideAstraDatabaseFactory(contextProvider);
  }

  public static AstraDatabase provideAstraDatabase(Context context) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideAstraDatabase(context));
  }
}
