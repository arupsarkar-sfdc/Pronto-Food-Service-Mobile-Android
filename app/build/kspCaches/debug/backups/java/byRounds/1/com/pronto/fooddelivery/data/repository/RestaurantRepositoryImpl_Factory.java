package com.pronto.fooddelivery.data.repository;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
    "KotlinInternalInJava"
})
public final class RestaurantRepositoryImpl_Factory implements Factory<RestaurantRepositoryImpl> {
  @Override
  public RestaurantRepositoryImpl get() {
    return newInstance();
  }

  public static RestaurantRepositoryImpl_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static RestaurantRepositoryImpl newInstance() {
    return new RestaurantRepositoryImpl();
  }

  private static final class InstanceHolder {
    private static final RestaurantRepositoryImpl_Factory INSTANCE = new RestaurantRepositoryImpl_Factory();
  }
}
