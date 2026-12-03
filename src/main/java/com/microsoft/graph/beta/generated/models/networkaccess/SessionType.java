package com.microsoft.graph.beta.models.networkaccess;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum SessionType implements ValuedEnum {
    User("user"),
    Agent("agent"),
    UnknownFutureValue("unknownFutureValue");
    public final String value;
    SessionType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static SessionType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "user": return User;
            case "agent": return Agent;
            case "unknownFutureValue": return UnknownFutureValue;
            default: return null;
        }
    }
}
