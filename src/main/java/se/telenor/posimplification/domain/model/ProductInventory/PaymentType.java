package se.telenor.posimplification.domain.model.ProductInventory;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum PaymentType {
    UPFRONT(new String[]{"upFront", "UP FRONT", "UP_FRONT"}),
    FINANCE(new String[]{"finance", "FINANCE"}),
    INSTALLMENT(new String[]{"Installment", "INSTALLMENT", "installment"});

    private final String[] names;

    private PaymentType(String[] names) {
        this.names = names;
    }

    @JsonCreator
    public static PaymentType fromString(String key) {
        PaymentType[] var1 = values();
        int var2 = var1.length;

        for(int var3 = 0; var3 < var2; ++var3) {
            PaymentType stateType = var1[var3];
            String[] var5 = stateType.names;
            int var6 = var5.length;

            for(int var7 = 0; var7 < var6; ++var7) {
                String name = var5[var7];
                if (name.equalsIgnoreCase(key)) {
                    return stateType;
                }
            }
        }

        throw new IllegalArgumentException("Unknown PaymentType: " + key);
    }
}