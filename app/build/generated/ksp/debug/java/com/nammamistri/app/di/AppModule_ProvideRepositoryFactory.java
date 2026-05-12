package com.nammamistri.app.di;

import com.nammamistri.app.data.AppDatabase;
import com.nammamistri.app.data.NammaMistriRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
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
public final class AppModule_ProvideRepositoryFactory implements Factory<NammaMistriRepository> {
  private final Provider<AppDatabase> databaseProvider;

  private AppModule_ProvideRepositoryFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public NammaMistriRepository get() {
    return provideRepository(databaseProvider.get());
  }

  public static AppModule_ProvideRepositoryFactory create(Provider<AppDatabase> databaseProvider) {
    return new AppModule_ProvideRepositoryFactory(databaseProvider);
  }

  public static NammaMistriRepository provideRepository(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideRepository(database));
  }
}
