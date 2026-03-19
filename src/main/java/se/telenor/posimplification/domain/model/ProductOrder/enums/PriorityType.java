package se.telenor.posimplification.domain.model.ProductOrder.enums;

public enum PriorityType {

  ZERO(0),
  ONE(1),
  TWO(2),
  THREE(3),
  FOUR(4),
  ;

  private int priority;

  PriorityType(int priority) {
    this.priority = priority;
  }
}
