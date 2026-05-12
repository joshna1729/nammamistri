package com.nammamistri.app.di;

import com.nammamistri.app.ai.GeminiApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class AppModule_ProvideGeminiApiFactory implements Factory<GeminiApi> {
  @Override
  public GeminiApi get() {
    return provideGeminiApi();
  }

  public static AppModule_ProvideGeminiApiFactory create() {
    return InstanceHolder.INSTANCE;
  }

  public static GeminiApi provideGeminiApi() {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideGeminiApi());
  }

  private static final class InstanceHolder {
    static final AppModule_ProvideGeminiApiFactory INSTANCE = new AppModule_ProvideGeminiApiFactory();
  }
}
