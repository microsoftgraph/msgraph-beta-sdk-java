package com.microsoft.graph.beta.devicemanagement.virtualendpoint.provisioningpolicies.item.assignments.item.usersettingspersistencedetail.bulkexportuserprofilesnapshot;

import com.microsoft.graph.beta.models.CloudPcUserProfileBulkActionResult;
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
 * Provides operations to call the bulkExportUserProfileSnapshot method.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class BulkExportUserProfileSnapshotRequestBuilder extends BaseRequestBuilder {
    /**
     * Instantiates a new {@link BulkExportUserProfileSnapshotRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public BulkExportUserProfileSnapshotRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/deviceManagement/virtualEndpoint/provisioningPolicies/{cloudPcProvisioningPolicy%2Did}/assignments/{cloudPcProvisioningPolicyAssignment%2Did}/userSettingsPersistenceDetail/bulkExportUserProfileSnapshot", pathParameters);
    }
    /**
     * Instantiates a new {@link BulkExportUserProfileSnapshotRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public BulkExportUserProfileSnapshotRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/deviceManagement/virtualEndpoint/provisioningPolicies/{cloudPcProvisioningPolicy%2Did}/assignments/{cloudPcProvisioningPolicyAssignment%2Did}/userSettingsPersistenceDetail/bulkExportUserProfileSnapshot", rawUrl);
    }
    /**
     * Export selected snapshots to a customer-managed Azure storage account as a long-running operation. This action is bound to the cloudPCUserSettingsPersistenceDetail entity. Use Get subscriptions and Get storage accounts to discover available storage accounts before you export the snapshots.
     * @param body The request body
     * @return a {@link CloudPcUserProfileBulkActionResult}
     * @throws ODataError When receiving a 4XX or 5XX status code
     * @see <a href="https://learn.microsoft.com/graph/api/cloudpcusersettingspersistencedetail-bulkexportuserprofilesnapshot?view=graph-rest-beta">Find more info here</a>
     */
    @jakarta.annotation.Nullable
    public CloudPcUserProfileBulkActionResult post(@jakarta.annotation.Nonnull final BulkExportUserProfileSnapshotPostRequestBody body) {
        return post(body, null);
    }
    /**
     * Export selected snapshots to a customer-managed Azure storage account as a long-running operation. This action is bound to the cloudPCUserSettingsPersistenceDetail entity. Use Get subscriptions and Get storage accounts to discover available storage accounts before you export the snapshots.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link CloudPcUserProfileBulkActionResult}
     * @throws ODataError When receiving a 4XX or 5XX status code
     * @see <a href="https://learn.microsoft.com/graph/api/cloudpcusersettingspersistencedetail-bulkexportuserprofilesnapshot?view=graph-rest-beta">Find more info here</a>
     */
    @jakarta.annotation.Nullable
    public CloudPcUserProfileBulkActionResult post(@jakarta.annotation.Nonnull final BulkExportUserProfileSnapshotPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = toPostRequestInformation(body, requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("XXX", ODataError::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, CloudPcUserProfileBulkActionResult::createFromDiscriminatorValue);
    }
    /**
     * Export selected snapshots to a customer-managed Azure storage account as a long-running operation. This action is bound to the cloudPCUserSettingsPersistenceDetail entity. Use Get subscriptions and Get storage accounts to discover available storage accounts before you export the snapshots.
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final BulkExportUserProfileSnapshotPostRequestBody body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Export selected snapshots to a customer-managed Azure storage account as a long-running operation. This action is bound to the cloudPCUserSettingsPersistenceDetail entity. Use Get subscriptions and Get storage accounts to discover available storage accounts before you export the snapshots.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final BulkExportUserProfileSnapshotPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
     * @return a {@link BulkExportUserProfileSnapshotRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public BulkExportUserProfileSnapshotRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new BulkExportUserProfileSnapshotRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PostRequestConfiguration extends BaseRequestConfiguration {
    }
}
