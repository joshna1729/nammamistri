package com.nammamistri.app.data;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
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
public final class NammaMistriRepository_Factory implements Factory<NammaMistriRepository> {
  private final Provider<AppDatabase> databaseProvider;

  private NammaMistriRepository_Factory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public NammaMistriRepository get() {
    return newInstance(databaseProvider.get());
  }

  public static NammaMistriRepository_Factory create(Provider<AppDatabase> databaseProvider) {
    return new NammaMistriRepository_Factory(databaseProvider);
  }

  public static NammaMistriRepository newInstance(AppDatabase database) {
    return new NammaMistriRepository(database);
  }
}
