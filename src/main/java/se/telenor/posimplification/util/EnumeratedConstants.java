package se.telenor.posimplification.util;

import jakarta.validation.constraints.NotNull;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class EnumeratedConstants {
  public static final String PI_PRODUCT_RELATIONSHIP_TYPE_SEARCHKEY = "productRelationship.type";
  public static final String PI_STATUS_SEARCHKEY = "status";
  public static final String PI_TYPE_SEARCHKEY = "type";

  public enum CommonHeaders {
    X_CLIENT("X-Client", "OrderWorkflowOrchestrator"),
    X_INTERNAL_CLIENT("X-Internal-Client", "orderWorkflowOrchestrator"),
    CONTENT_TYPE_APPLICATION_JSON("Content-Type", "application/json");

    private final String key;
    private final String value;

    CommonHeaders(String key, String value) {
      this.key = key;
      this.value = value;
    }

    public String key() {
      return key;
    }

    public String value() {
      return value;
    }
  }

  public enum ProductInventoryParams {
    RELATED_PARTY_ID("relatedParty.id", ""),
    RELATED_PARTY_ROLE("relatedParty.role", ""),
    PRODUCT_RELATIONSHIP_PROD_ID("productRelationship.product.id", ""),
    PRODUCT_RELATIONSHIP_TYPE_CONTRACT(PI_PRODUCT_RELATIONSHIP_TYPE_SEARCHKEY, "contract"),
    PRODUCT_RELATIONSHIP_TYPE_FAMILY_MASTER(PI_PRODUCT_RELATIONSHIP_TYPE_SEARCHKEY, "familyMaster"),
    PRODUCT_STATUS_ACTIVE(PI_STATUS_SEARCHKEY, "active,pending terminate"),

    PRODUCT_STATUS(PI_STATUS_SEARCHKEY, "active,onetime"),
    PRODUCT_TYPE_CONTRACT(PI_TYPE_SEARCHKEY, "contract"),
    PRODUCT_TYPE_PRODUCT(PI_TYPE_SEARCHKEY, "product");

    public final String key;
    public final String value;

    ProductInventoryParams(@NotNull String key, @NotNull String value) {
      this.key = key;
      this.value = value;
    }

    public Entry<ProductInventoryParams, String> entry(String value) {
      if (this.value.isBlank()) {
        return Map.entry(this, value);
      }
      return Map.entry(this, this.value);
    }

    public static Map<String, String> toParameterMap(Set<Entry<ProductInventoryParams, String>> parameters) {
      var map = new HashMap<String, String>(parameters.size() + 2);
      parameters.forEach(param -> map.put(param.getKey().key, param.getValue()));
      return Collections.unmodifiableMap(map);
    }
  }
}
