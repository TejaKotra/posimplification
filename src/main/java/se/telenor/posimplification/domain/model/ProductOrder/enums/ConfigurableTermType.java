package se.telenor.posimplification.domain.model.ProductOrder.enums;

public enum ConfigurableTermType {
  OPTIONAL("optional"),
  REQUIRED("required"),
  FORBIDDEN("forbidden"),
  ;

  private String value;

  ConfigurableTermType(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }
}
