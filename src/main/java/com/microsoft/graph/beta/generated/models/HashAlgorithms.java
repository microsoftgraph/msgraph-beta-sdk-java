package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Hash Algorithm Options.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum HashAlgorithms implements ValuedEnum {
    /** SHA-1 Hash Algorithm. */
    Sha1("sha1"),
    /** SHA-2 Hash Algorithm. */
    Sha2("sha2"),
    /** SHA-384 Hash Algorithm. */
    Sha384("sha384"),
    /** SHA-512 Hash Algorithm. */
    Sha512("sha512");
    public final String value;
    HashAlgorithms(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static HashAlgorithms forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "sha1": return Sha1;
            case "sha2": return Sha2;
            case "sha384": return Sha384;
            case "sha512": return Sha512;
            default: return null;
        }
    }
}
