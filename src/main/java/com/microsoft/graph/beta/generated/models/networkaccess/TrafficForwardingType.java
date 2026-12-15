package com.microsoft.graph.beta.models.networkaccess;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum TrafficForwardingType implements ValuedEnum {
    M365("m365"),
    Internet("internet"),
    Private("private"),
    UnknownFutureValue("unknownFutureValue"),
    Entra("entra");
    public final String value;
    TrafficForwardingType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static TrafficForwardingType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "m365": return M365;
            case "internet": return Internet;
            case "private": return Private;
            case "unknownFutureValue": return UnknownFutureValue;
            case "entra": return Entra;
            default: return null;
        }
    }
}
