package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CloudPcManagedLicenseOperationFailureCode implements ValuedEnum {
    InternalServiceError("internalServiceError"),
    NoActiveProvisioningPolicyAssignment("noActiveProvisioningPolicyAssignment"),
    UserLicenseAssignmentNotEnabled("userLicenseAssignmentNotEnabled"),
    MaximumAccessDurationExceeded("maximumAccessDurationExceeded"),
    SufficientAccessTimeRemaining("sufficientAccessTimeRemaining"),
    NoEligibleLicenseAvailable("noEligibleLicenseAvailable"),
    UnknownFutureValue("unknownFutureValue");
    public final String value;
    CloudPcManagedLicenseOperationFailureCode(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CloudPcManagedLicenseOperationFailureCode forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "internalServiceError": return InternalServiceError;
            case "noActiveProvisioningPolicyAssignment": return NoActiveProvisioningPolicyAssignment;
            case "userLicenseAssignmentNotEnabled": return UserLicenseAssignmentNotEnabled;
            case "maximumAccessDurationExceeded": return MaximumAccessDurationExceeded;
            case "sufficientAccessTimeRemaining": return SufficientAccessTimeRemaining;
            case "noEligibleLicenseAvailable": return NoEligibleLicenseAvailable;
            case "unknownFutureValue": return UnknownFutureValue;
            default: return null;
        }
    }
}
