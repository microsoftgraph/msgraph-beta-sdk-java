package com.microsoft.graph.beta.devicemanagement.virtualendpoint.managedlicenses.retrievemanagedlicenseoperationwithoperationrequestid;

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
 * Provides operations to call the retrieveManagedLicenseOperation method.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class RetrieveManagedLicenseOperationWithOperationRequestIdRequestBuilder extends BaseRequestBuilder {
    /**
     * Instantiates a new {@link RetrieveManagedLicenseOperationWithOperationRequestIdRequestBuilder} and sets the default values.
     * @param operationRequestId Usage: operationRequestId=&apos;{operationRequestId}&apos;
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public RetrieveManagedLicenseOperationWithOperationRequestIdRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter, @jakarta.annotation.Nullable final String operationRequestId) {
        super(requestAdapter, "{+baseurl}/deviceManagement/virtualEndpoint/managedLicenses/retrieveManagedLicenseOperation(operationRequestId='{operationRequestId}')", pathParameters);
        this.pathParameters.put("operationRequestId", operationRequestId);
    }
    /**
     * Instantiates a new {@link RetrieveManagedLicenseOperationWithOperationRequestIdRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public RetrieveManagedLicenseOperationWithOperationRequestIdRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/deviceManagement/virtualEndpoint/managedLicenses/retrieveManagedLicenseOperation(operationRequestId='{operationRequestId}')", rawUrl);
    }
    /**
     * Retrieve the status and per-user results of a previously submitted operation on the cloudPcManagedLicense collection. Use the service-generated operationRequestId returned by the submitManagedLicenseOperation request. This function is bound to the managed-license collection and doesn&apos;t require an individual managed-license ID. It has no side effects. Submitted operations don&apos;t currently expire and aren&apos;t scheduled for deletion.
     * @return a {@link CloudPcManagedLicenseOperation}
     * @throws ODataError When receiving a 4XX or 5XX status code
     * @see <a href="https://learn.microsoft.com/graph/api/cloudpcmanagedlicense-retrievemanagedlicenseoperation?view=graph-rest-beta">Find more info here</a>
     */
    @jakarta.annotation.Nullable
    public CloudPcManagedLicenseOperation get() {
        return get(null);
    }
    /**
     * Retrieve the status and per-user results of a previously submitted operation on the cloudPcManagedLicense collection. Use the service-generated operationRequestId returned by the submitManagedLicenseOperation request. This function is bound to the managed-license collection and doesn&apos;t require an individual managed-license ID. It has no side effects. Submitted operations don&apos;t currently expire and aren&apos;t scheduled for deletion.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link CloudPcManagedLicenseOperation}
     * @throws ODataError When receiving a 4XX or 5XX status code
     * @see <a href="https://learn.microsoft.com/graph/api/cloudpcmanagedlicense-retrievemanagedlicenseoperation?view=graph-rest-beta">Find more info here</a>
     */
    @jakarta.annotation.Nullable
    public CloudPcManagedLicenseOperation get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toGetRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("XXX", ODataError::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, CloudPcManagedLicenseOperation::createFromDiscriminatorValue);
    }
    /**
     * Retrieve the status and per-user results of a previously submitted operation on the cloudPcManagedLicense collection. Use the service-generated operationRequestId returned by the submitManagedLicenseOperation request. This function is bound to the managed-license collection and doesn&apos;t require an individual managed-license ID. It has no side effects. Submitted operations don&apos;t currently expire and aren&apos;t scheduled for deletion.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Retrieve the status and per-user results of a previously submitted operation on the cloudPcManagedLicense collection. Use the service-generated operationRequestId returned by the submitManagedLicenseOperation request. This function is bound to the managed-license collection and doesn&apos;t require an individual managed-license ID. It has no side effects. Submitted operations don&apos;t currently expire and aren&apos;t scheduled for deletion.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.GET, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, GetRequestConfiguration::new);
        requestInfo.headers.tryAdd("Accept", "application/json");
        return requestInfo;
    }
    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param rawUrl The raw URL to use for the request builder.
     * @return a {@link RetrieveManagedLicenseOperationWithOperationRequestIdRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public RetrieveManagedLicenseOperationWithOperationRequestIdRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new RetrieveManagedLicenseOperationWithOperationRequestIdRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetRequestConfiguration extends BaseRequestConfiguration {
    }
}
