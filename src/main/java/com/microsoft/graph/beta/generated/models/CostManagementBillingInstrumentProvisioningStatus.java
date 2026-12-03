package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Provisioning state of the Azure resource for a billing instrument, independent of policy status.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CostManagementBillingInstrumentProvisioningStatus implements ValuedEnum {
    /** Azure resource provisioning completed. Does not imply policy enablement, permanentauthorization, or ongoing resource health. */
    Succeeded("succeeded"),
    /** Azure resource provisioning is in progress. */
    InProgress("inProgress"),
    /** Azure resource provisioning failed. */
    Failed("failed"),
    /** A marker value for members added after the release of this API. */
    UnknownFutureValue("unknownFutureValue");
    public final String value;
    CostManagementBillingInstrumentProvisioningStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CostManagementBillingInstrumentProvisioningStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "succeeded": return Succeeded;
            case "inProgress": return InProgress;
            case "failed": return Failed;
            case "unknownFutureValue": return UnknownFutureValue;
            default: return null;
        }
    }
}
