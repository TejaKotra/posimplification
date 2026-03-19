package se.telenor.posimplification.domain.model.ProductOrder.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum RelationshipType {
  ADDON_OFFER(new String[]{"addon_offer", "addonoffer", "addon-offer", "addon offer"}),
  RoleRequiredExclusive(new String[]{"RoleRequiredExclusive"}),
  DEPENDENCY(new String[]{"Dependency"}),
  DELIVERY_METHOD(new String[]{"deliveryMethod", "delivery_method", "delivery-method", "delivery method"}),
  UPGRADES(new String[]{"upgrades"}),
  DOWNGRADES(new String[]{"downgrades"}),
  REPLACE(new String[]{"replace"}),
  TELENOR_CHANGE(new String[]{"telenorChange", "telenor_change"}),
  OFFER_CHANGE(new String[]{"offerChange", "offer_change"}),
  PORTFOLIO_CHANGE(new String[]{"portfolioChange", "portfolio_change"}),
  CONTRACT_CHANGE(new String[]{"contractChange", "contract_change"}),
  FAMILY_MASTER(new String[]{"familyMaster", "family_master"}),
  SWAP(new String[]{"swap"}),
  REQUIRES(new String[]{"REQUIRES","requires"}),
  DISCOUNTS(new String[]{"discounts"}),
  BUNDLED_OFFERING(new String[]{"bundled_offering", "bundledOffering"}),
  REQUIRED_AT_PURCHASE(new String[]{"required_at_purchase", "requiredAtPurchase"}),
  EXTEND_BINDING(new String[]{"extend_binding", "extendBinding"}),
  CONTRACT(new String[]{"CONTRACT", "Contract", "contract"});

  private String[] names;

  RelationshipType(String[] names) {
    this.names = names;
  }

  public String[] getNames() {
    return names;
  }

  @JsonCreator
  public static RelationshipType fromString(String key) {
    for (RelationshipType relationshipType : RelationshipType.values()) {
      for (String name : relationshipType.names) {
        if (name.equalsIgnoreCase(key)) {
          return relationshipType;
        }
      }
    }
    throw new IllegalArgumentException("Unknown RelationshipType: " + key);
  }

  public boolean isUpOrDowngradeOrPortfolioChange() {
    return this == UPGRADES || this == DOWNGRADES || this == PORTFOLIO_CHANGE;
  }

  public boolean isUpgradeOrPortfolioChange() {
    return this == UPGRADES || this == PORTFOLIO_CHANGE;
  }

  public boolean isUpOrDowngrade() {
    return this == UPGRADES || this == DOWNGRADES;
  }

  public boolean isDowngrade() {
    return this == DOWNGRADES;
  }

  public boolean isTelenorChange() {
    return this == TELENOR_CHANGE;
  }

  public boolean isOfferChange() {
    return this == OFFER_CHANGE;
  }

  public boolean isPortfolioChange() {
    return this == PORTFOLIO_CHANGE;
  }

  public boolean isBundledOffering() {
    return this == BUNDLED_OFFERING;
  }

  public boolean isReplace() {
    return this == REPLACE;
  }

  public boolean isExtendBinding(){
    return this == EXTEND_BINDING;
  }

  public  boolean isContract(){
    return this == CONTRACT;
  }
}
