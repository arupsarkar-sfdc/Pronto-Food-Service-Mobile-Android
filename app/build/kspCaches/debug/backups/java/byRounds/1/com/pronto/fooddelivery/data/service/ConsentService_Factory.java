package com.pronto.fooddelivery.data.service;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
    "KotlinInternalInJava"
})
public final class ConsentService_Factory implements Factory<ConsentService> {
  private final Provider<Context> contextProvider;

  public ConsentService_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public ConsentService get() {
    return newInstance(contextProvider.get());
  }

  public static ConsentService_Factory create(Provider<Context> contextProvider) {
    return new ConsentService_Factory(contextProvider);
  }

  public static ConsentService newInstance(Context context) {
    return new ConsentService(context);
  }
}
