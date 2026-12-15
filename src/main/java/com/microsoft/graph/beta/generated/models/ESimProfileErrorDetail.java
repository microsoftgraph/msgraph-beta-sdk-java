package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Indicates the detailed error condition for an eSIM profile operation.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ESimProfileErrorDetail implements ValuedEnum {
    /** No error. */
    None("none"),
    /** The eSIM card encountered a general failure. */
    CardGeneralFailure("cardGeneralFailure"),
    /** The confirmation code provided was incorrect. */
    ConfirmationCodeIncorrect("confirmationCodeIncorrect"),
    /** The confirmation code was missing. */
    ConfirmationCodeMissing("confirmationCodeMissing"),
    /** The maximum number of retries for the confirmation code was exceeded. */
    ConfirmationCodeMaxRetriesExceeded("confirmationCodeMaxRetriesExceeded"),
    /** The operation is forbidden by policy. */
    ForbiddenByPolicy("forbiddenByPolicy"),
    /** The matching ID provided was invalid. */
    InvalidMatchingId("invalidMatchingId"),
    /** No eligible eSIM profile was found for this device. */
    NoEligibleProfileForThisDevice("noEligibleProfileForThisDevice"),
    /** There was not enough space on the eSIM card. */
    NotEnoughSpaceOnCard("notEnoughSpaceOnCard"),
    /** The operation was aborted. */
    OperationAborted("operationAborted"),
    /** The eSIM profile EID did not match the device. */
    ProfileEidMismatch("profileEidMismatch"),
    /** The eSIM profile is not available for a new binding. */
    ProfileNotAvailableForNewBinding("profileNotAvailableForNewBinding"),
    /** The eSIM profile has not been released by the operator. */
    ProfileNotReleasedByOperator("profileNotReleasedByOperator"),
    /** The remote server encountered a general failure. */
    RemoteServerGeneralFailure("remoteServerGeneralFailure"),
    /** The remote server was unreachable. */
    RemoteServerUnreachable("remoteServerUnreachable"),
    /** A timeout occurred while waiting for user consent. */
    TimeoutWaitingForUserConsent("timeoutWaitingForUserConsent"),
    /** The operation is prohibited by the eSIM profile class. */
    OperationProhibitedByProfileClass("operationProhibitedByProfileClass"),
    /** The provisioning profile is not present. */
    ProvisioningProfileNotPresent("provisioningProfileNotPresent"),
    /** There is no corresponding request for this operation. */
    NoCorrespondingRequest("noCorrespondingRequest"),
    /** A timeout occurred while waiting for a response. */
    TimeoutWaitingForResponse("timeoutWaitingForResponse"),
    /** The ICCID already exists on the device. */
    IccidAlreadyExists("iccidAlreadyExists"),
    /** An error occurred while processing the eSIM profile. */
    ProfileProcessingError("profileProcessingError"),
    /** The remote server is not trusted. */
    RemoteServerNotTrusted("remoteServerNotTrusted"),
    /** The maximum number of retries for profile download was exceeded. */
    ProfileDownloadMaxRetriesExceeded("profileDownloadMaxRetriesExceeded"),
    /** The WinHTTP name could not be resolved. */
    WinhttpNameNotResolved("winhttpNameNotResolved"),
    /** The WinHTTP operation was cancelled. */
    WinhttpOperationCancelled("winhttpOperationCancelled"),
    /** The status is unspecified. */
    StatusUnspecified("statusUnspecified"),
    /** The operation is in progress. */
    InProgress("inProgress"),
    /** The operation is pending user action. */
    PendingUserAction("pendingUserAction"),
    /** An error occurred while setup was in progress. */
    ErrorSetupInProgress("errorSetupInProgress"),
    /** The user denied the operation. */
    ErrorUserDenied("errorUserDenied"),
    /** An internal error occurred. */
    InternalError("internalError"),
    /** The ICCID was not found. */
    ErrorIccIdNotFound("errorIccIdNotFound"),
    /** Multiple active eSIMs are present but no slot is available. */
    ErrorMultipleActiveEsimsNoAvailableSlot("errorMultipleActiveEsimsNoAvailableSlot"),
    /** Evolvable enumeration sentinel value. Do not use. */
    UnknownFutureValue("unknownFutureValue");
    public final String value;
    ESimProfileErrorDetail(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ESimProfileErrorDetail forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "none": return None;
            case "cardGeneralFailure": return CardGeneralFailure;
            case "confirmationCodeIncorrect": return ConfirmationCodeIncorrect;
            case "confirmationCodeMissing": return ConfirmationCodeMissing;
            case "confirmationCodeMaxRetriesExceeded": return ConfirmationCodeMaxRetriesExceeded;
            case "forbiddenByPolicy": return ForbiddenByPolicy;
            case "invalidMatchingId": return InvalidMatchingId;
            case "noEligibleProfileForThisDevice": return NoEligibleProfileForThisDevice;
            case "notEnoughSpaceOnCard": return NotEnoughSpaceOnCard;
            case "operationAborted": return OperationAborted;
            case "profileEidMismatch": return ProfileEidMismatch;
            case "profileNotAvailableForNewBinding": return ProfileNotAvailableForNewBinding;
            case "profileNotReleasedByOperator": return ProfileNotReleasedByOperator;
            case "remoteServerGeneralFailure": return RemoteServerGeneralFailure;
            case "remoteServerUnreachable": return RemoteServerUnreachable;
            case "timeoutWaitingForUserConsent": return TimeoutWaitingForUserConsent;
            case "operationProhibitedByProfileClass": return OperationProhibitedByProfileClass;
            case "provisioningProfileNotPresent": return ProvisioningProfileNotPresent;
            case "noCorrespondingRequest": return NoCorrespondingRequest;
            case "timeoutWaitingForResponse": return TimeoutWaitingForResponse;
            case "iccidAlreadyExists": return IccidAlreadyExists;
            case "profileProcessingError": return ProfileProcessingError;
            case "remoteServerNotTrusted": return RemoteServerNotTrusted;
            case "profileDownloadMaxRetriesExceeded": return ProfileDownloadMaxRetriesExceeded;
            case "winhttpNameNotResolved": return WinhttpNameNotResolved;
            case "winhttpOperationCancelled": return WinhttpOperationCancelled;
            case "statusUnspecified": return StatusUnspecified;
            case "inProgress": return InProgress;
            case "pendingUserAction": return PendingUserAction;
            case "errorSetupInProgress": return ErrorSetupInProgress;
            case "errorUserDenied": return ErrorUserDenied;
            case "internalError": return InternalError;
            case "errorIccIdNotFound": return ErrorIccIdNotFound;
            case "errorMultipleActiveEsimsNoAvailableSlot": return ErrorMultipleActiveEsimsNoAvailableSlot;
            case "unknownFutureValue": return UnknownFutureValue;
            default: return null;
        }
    }
}
