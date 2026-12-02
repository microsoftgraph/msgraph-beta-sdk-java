package com.microsoft.graph.beta.models.networkaccess;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum HttpRequestMethod implements ValuedEnum {
    Get("get"),
    Post("post"),
    Patch("patch"),
    Put("put"),
    Delete("delete"),
    UnknownFutureValue("unknownFutureValue");
    public final String value;
    HttpRequestMethod(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static HttpRequestMethod forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "get": return Get;
            case "post": return Post;
            case "patch": return Patch;
            case "put": return Put;
            case "delete": return Delete;
            case "unknownFutureValue": return UnknownFutureValue;
            default: return null;
        }
    }
}
