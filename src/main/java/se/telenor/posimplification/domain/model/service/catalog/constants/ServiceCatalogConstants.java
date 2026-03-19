package se.telenor.posimplification.domain.model.service.catalog.constants;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ServiceCatalogConstants {

  public static final String SERVICE_SPECIFICATION_TYPE_DATA_USAGE_RESTRICTION = "DataUsageRestriction";
  public static final String SERVICE_SPECIFICATION_TYPE_DATA_VOLUME_RECURRING = "DataVolumeRecurring";
  public static final String SERVICE_SPECIFICATION_TYPE_DATA_SERVICE_SECONDARY = "MobileDataServiceSecondary";
  public static final String SERVICE_SPECIFICATION_TYPE_UNLIMITED_DATA_VOLUME_NO_ROAMING =
      "UnlimitedDataVolumeNoRoaming";
  public static final String SERVICE_SPECIFICATION_TYPE_BARRING = "Barring";
  public static final String SERVICE_CHARACTERISTICS_VALUE_BAR_ROAMING_OUTSIDE_SWEDEN =
      "BAR_ROAMING_OUTSIDE_SWEDEN";
  public static final String SERVICE_CHARACTERISTIC_NAME_EXPIRATION_DATE = "expirationDate";
  public static final String SERVICE_RELATIONSHIP_TYPE_ROLE_REQUIRED_EXCLUSIVE = "RoleRequiredExclusive";
  public static final String SERVICE_RELATIONSHIP_TYPE_OPTIONAL = "Optional";
}
