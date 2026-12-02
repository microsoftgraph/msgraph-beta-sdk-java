package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ChatMessageMigrationReason implements ValuedEnum {
    ChatToChannelConversion("chatToChannelConversion"),
    Import("import"),
    MoveToChannel("moveToChannel"),
    UnknownFutureValue("unknownFutureValue");
    public final String value;
    ChatMessageMigrationReason(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ChatMessageMigrationReason forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "chatToChannelConversion": return ChatToChannelConversion;
            case "import": return Import;
            case "moveToChannel": return MoveToChannel;
            case "unknownFutureValue": return UnknownFutureValue;
            default: return null;
        }
    }
}
