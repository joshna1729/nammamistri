package com.nammamistri.app.ai;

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
public final class GeminiClient_Factory implements Factory<GeminiClient> {
  private final Provider<GeminiApi> apiProvider;

  private GeminiClient_Factory(Provider<GeminiApi> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public GeminiClient get() {
    return newInstance(apiProvider.get());
  }

  public static GeminiClient_Factory create(Provider<GeminiApi> apiProvider) {
    return new GeminiClient_Factory(apiProvider);
  }

  public static GeminiClient newInstance(GeminiApi api) {
    return new GeminiClient(api);
  }
}
