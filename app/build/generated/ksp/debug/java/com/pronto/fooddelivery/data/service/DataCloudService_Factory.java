package com.pronto.fooddelivery.data.service;

import android.content.Context;
import com.pronto.fooddelivery.domain.service.EngagementService;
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
public final class DataCloudService_Factory implements Factory<DataCloudService> {
  private final Provider<Context> contextProvider;

  private final Provider<EngagementService> engagementServiceProvider;

  public DataCloudService_Factory(Provider<Context> contextProvider,
      Provider<EngagementService> engagementServiceProvider) {
    this.contextProvider = contextProvider;
    this.engagementServiceProvider = engagementServiceProvider;
  }

  @Override
  public DataCloudService get() {
    return newInstance(contextProvider.get(), engagementServiceProvider.get());
  }

  public static DataCloudService_Factory create(Provider<Context> contextProvider,
      Provider<EngagementService> engagementServiceProvider) {
    return new DataCloudService_Factory(contextProvider, engagementServiceProvider);
  }

  public static DataCloudService newInstance(Context context, EngagementService engagementService) {
    return new DataCloudService(context, engagementService);
  }
}
