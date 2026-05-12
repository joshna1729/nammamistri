package com.nammamistri.app.ui;

import com.nammamistri.app.ai.GeminiClient;
import com.nammamistri.app.data.NammaMistriRepository;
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
public final class NammaMistriViewModel_Factory implements Factory<NammaMistriViewModel> {
  private final Provider<NammaMistriRepository> repositoryProvider;

  private final Provider<GeminiClient> geminiClientProvider;

  private NammaMistriViewModel_Factory(Provider<NammaMistriRepository> repositoryProvider,
      Provider<GeminiClient> geminiClientProvider) {
    this.repositoryProvider = repositoryProvider;
    this.geminiClientProvider = geminiClientProvider;
  }

  @Override
  public NammaMistriViewModel get() {
    return newInstance(repositoryProvider.get(), geminiClientProvider.get());
  }

  public static NammaMistriViewModel_Factory create(
      Provider<NammaMistriRepository> repositoryProvider,
      Provider<GeminiClient> geminiClientProvider) {
    return new NammaMistriViewModel_Factory(repositoryProvider, geminiClientProvider);
  }

  public static NammaMistriViewModel newInstance(NammaMistriRepository repository,
      GeminiClient geminiClient) {
    return new NammaMistriViewModel(repository, geminiClient);
  }
}
