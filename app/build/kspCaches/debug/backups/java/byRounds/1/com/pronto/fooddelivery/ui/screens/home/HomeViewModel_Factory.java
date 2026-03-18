package com.pronto.fooddelivery.ui.screens.home;

import com.pronto.fooddelivery.data.service.ProfileDataService;
import com.pronto.fooddelivery.domain.repository.RestaurantRepository;
import com.pronto.fooddelivery.domain.service.EngagementService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
    "KotlinInternalInJava"
})
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
  private final Provider<RestaurantRepository> restaurantRepositoryProvider;

  private final Provider<EngagementService> engagementServiceProvider;

  private final Provider<ProfileDataService> profileServiceProvider;

  public HomeViewModel_Factory(Provider<RestaurantRepository> restaurantRepositoryProvider,
      Provider<EngagementService> engagementServiceProvider,
      Provider<ProfileDataService> profileServiceProvider) {
    this.restaurantRepositoryProvider = restaurantRepositoryProvider;
    this.engagementServiceProvider = engagementServiceProvider;
    this.profileServiceProvider = profileServiceProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(restaurantRepositoryProvider.get(), engagementServiceProvider.get(), profileServiceProvider.get());
  }

  public static HomeViewModel_Factory create(
      Provider<RestaurantRepository> restaurantRepositoryProvider,
      Provider<EngagementService> engagementServiceProvider,
      Provider<ProfileDataService> profileServiceProvider) {
    return new HomeViewModel_Factory(restaurantRepositoryProvider, engagementServiceProvider, profileServiceProvider);
  }

  public static HomeViewModel newInstance(RestaurantRepository restaurantRepository,
      EngagementService engagementService, ProfileDataService profileService) {
    return new HomeViewModel(restaurantRepository, engagementService, profileService);
  }
}
