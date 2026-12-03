package com.microsoft.graph.beta.devicemanagement.virtualendpoint.managedlicenses.submitmanagedlicenseoperation;

import com.microsoft.graph.beta.models.CloudPcManagedLicenseOperation;
import com.microsoft.graph.beta.models.odataerrors.ODataError;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
import com.microsoft.kiota.RequestAdapter;
import com.microsoft.kiota.RequestInformation;
import com.microsoft.kiota.RequestOption;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParsableFactory;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Provides operations to call the submitManagedLicenseOperation method.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SubmitManagedLicenseOperationRequestBuilder extends BaseRequestBuilder {
    /**
     * Instantiates a new {@link SubmitManagedLicenseOperationRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public SubmitManagedLicenseOperationRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/deviceManagement/virtualEndpoint/managedLicenses/submitManagedLicenseOperation", pathParameters);
    }
    /**
     * Instantiates a new {@link SubmitManagedLicenseOperationRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public SubmitManagedLicenseOperationRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/deviceManagement/virtualEndpoint/managedLicenses/submitManagedLicenseOperation", rawUrl);
    }
    /**
     * Submit an asynchronous operation on the cloudPcManagedLicense collection to extend Windows 365 Reserve access for specified users. Currently, this action supports only the cloudPcManagedLicenseExtendAccess derived type that extends Windows 365 Reserve access for specified users. This action is bound to the managed-license collection and doesn&apos;t require an individual managed-license ID. The servicePlanId in the operation payload selects the target license SKU. The action isn&apos;t idempotent. Each accepted request starts a separate operation with a service-generated operationRequestId. Resubmitting the same payload starts another operation and, for each user whose operation succeeds, adds another 10 days of access.
     * @param body The request body
     * @return a {@link CloudPcManagedLicenseOperation}
     * @throws ODataError When receiving a 4XX or 5XX status code
     * @see <a href="https://learn.microsoft.com/graph/api/cloudpcmanagedlicense-submitmanagedlicenseoperation?view=graph-rest-beta">Find more info here</a>
     */
    @jakarta.annotation.Nullable
    public CloudPcManagedLicenseOperation post(@jakarta.annotation.Nonnull final SubmitManagedLicenseOperationPostRequestBody body) {
        return post(body, null);
    }
    /**
     * Submit an asynchronous operation on the cloudPcManagedLicense collection to extend Windows 365 Reserve access for specified users. Currently, this action supports only the cloudPcManagedLicenseExtendAccess derived type that extends Windows 365 Reserve access for specified users. This action is bound to the managed-license collection and doesn&apos;t require an individual managed-license ID. The servicePlanId in the operation payload selects the target license SKU. The action isn&apos;t idempotent. Each accepted request starts a separate operation with a service-generated operationRequestId. Resubmitting the same payload starts another operation and, for each user whose operation succeeds, adds another 10 days of access.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link CloudPcManagedLicenseOperation}
     * @throws ODataError When receiving a 4XX or 5XX status code
     * @see <a href="https://learn.microsoft.com/graph/api/cloudpcmanagedlicense-submitmanagedlicenseoperation?view=graph-rest-beta">Find more info here</a>
     */
    @jakarta.annotation.Nullable
    public CloudPcManagedLicenseOperation post(@jakarta.annotation.Nonnull final SubmitManagedLicenseOperationPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = toPostRequestInformation(body, requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("XXX", ODataError::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, CloudPcManagedLicenseOperation::createFromDiscriminatorValue);
    }
    /**
     * Submit an asynchronous operation on the cloudPcManagedLicense collection to extend Windows 365 Reserve access for specified users. Currently, this action supports only the cloudPcManagedLicenseExtendAccess derived type that extends Windows 365 Reserve access for specified users. This action is bound to the managed-license collection and doesn&apos;t require an individual managed-license ID. The servicePlanId in the operation payload selects the target license SKU. The action isn&apos;t idempotent. Each accepted request starts a separate operation with a service-generated operationRequestId. Resubmitting the same payload starts another operation and, for each user whose operation succeeds, adds another 10 days of access.
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final SubmitManagedLicenseOperationPostRequestBody body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Submit an asynchronous operation on the cloudPcManagedLicense collection to extend Windows 365 Reserve access for specified users. Currently, this action supports only the cloudPcManagedLicenseExtendAccess derived type that extends Windows 365 Reserve access for specified users. This action is bound to the managed-license collection and doesn&apos;t require an individual managed-license ID. The servicePlanId in the operation payload selects the target license SKU. The action isn&apos;t idempotent. Each accepted request starts a separate operation with a service-generated operationRequestId. Resubmitting the same payload starts another operation and, for each user whose operation succeeds, adds another 10 days of access.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final SubmitManagedLicenseOperationPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.POST, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, PostRequestConfiguration::new);
        requestInfo.headers.tryAdd("Accept", "application/json");
        requestInfo.setContentFromParsable(requestAdapter, "application/json", body);
        return requestInfo;
    }
    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param rawUrl The raw URL to use for the request builder.
     * @return a {@link SubmitManagedLicenseOperationRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SubmitManagedLicenseOperationRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new SubmitManagedLicenseOperationRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PostRequestConfiguration extends BaseRequestConfiguration {
    }
}
