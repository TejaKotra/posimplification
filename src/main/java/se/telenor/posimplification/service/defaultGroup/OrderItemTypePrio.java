package se.telenor.posimplification.service.defaultGroup;

public enum OrderItemTypePrio {
    MAIN(0),
    BUNDLED_ONLY(1),
    BUNDLED_WITH_ADDON(2),
    ADDON_ONLY(3),
    ADDON_WITH_REQUIRES(4),
    OTHER(4);

    private final int priority;

    OrderItemTypePrio(int priority) {
        this.priority = priority;
    }

    public int getPriority() {
        return priority;
    }

}
