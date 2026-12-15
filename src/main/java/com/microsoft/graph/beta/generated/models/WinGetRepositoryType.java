package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * The source repository type for a WinGet app.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum WinGetRepositoryType implements ValuedEnum {
    /** The Microsoft Store WinGet repository. */
    MicrosoftStore("microsoftStore"),
    /** The public Windows Package Manager Community WinGet repository. */
    WindowsPackageManagerCommunity("windowsPackageManagerCommunity"),
    /** Evolvable enumeration sentinel value. Do not use. */
    UnknownFutureValue("unknownFutureValue");
    public final String value;
    WinGetRepositoryType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static WinGetRepositoryType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "microsoftStore": return MicrosoftStore;
            case "windowsPackageManagerCommunity": return WindowsPackageManagerCommunity;
            case "unknownFutureValue": return UnknownFutureValue;
            default: return null;
        }
    }
}
