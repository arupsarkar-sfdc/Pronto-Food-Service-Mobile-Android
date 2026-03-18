package com.pronto.fooddelivery;

import com.pronto.fooddelivery.data.service.DataCloudService;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
    "KotlinInternalInJava"
})
public final class ProntoApplication_MembersInjector implements MembersInjector<ProntoApplication> {
  private final Provider<DataCloudService> dataCloudServiceProvider;

  public ProntoApplication_MembersInjector(Provider<DataCloudService> dataCloudServiceProvider) {
    this.dataCloudServiceProvider = dataCloudServiceProvider;
  }

  public static MembersInjector<ProntoApplication> create(
      Provider<DataCloudService> dataCloudServiceProvider) {
    return new ProntoApplication_MembersInjector(dataCloudServiceProvider);
  }

  @Override
  public void injectMembers(ProntoApplication instance) {
    injectDataCloudService(instance, dataCloudServiceProvider.get());
  }

  @InjectedFieldSignature("com.pronto.fooddelivery.ProntoApplication.dataCloudService")
  public static void injectDataCloudService(ProntoApplication instance,
      DataCloudService dataCloudService) {
    instance.dataCloudService = dataCloudService;
  }
}
