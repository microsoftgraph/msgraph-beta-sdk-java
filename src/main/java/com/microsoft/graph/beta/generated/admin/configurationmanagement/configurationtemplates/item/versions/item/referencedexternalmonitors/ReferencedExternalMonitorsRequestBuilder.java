package com.microsoft.graph.beta.admin.configurationmanagement.configurationtemplates.item.versions.item.referencedexternalmonitors;

import com.microsoft.graph.beta.admin.configurationmanagement.configurationtemplates.item.versions.item.referencedexternalmonitors.count.CountRequestBuilder;
import com.microsoft.graph.beta.admin.configurationmanagement.configurationtemplates.item.versions.item.referencedexternalmonitors.item.ExternalTenantMonitorsTenantItemRequestBuilder;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /admin/configurationManagement/configurationTemplates/{configurationTemplate-id}/versions/{configurationTemplateVersion-version}/referencedExternalMonitors
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ReferencedExternalMonitorsRequestBuilder extends BaseRequestBuilder {
    /**
     * Provides operations to count the resources in the collection.
     * @return a {@link CountRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CountRequestBuilder count() {
        return new CountRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the referencedExternalMonitors property of the microsoft.graph.configurationTemplateVersion entity.
     * @param externalTenantMonitorsTenantId The unique identifier of externalTenantMonitors
     * @return a {@link ExternalTenantMonitorsTenantItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ExternalTenantMonitorsTenantItemRequestBuilder byExternalTenantMonitorsTenantId(@jakarta.annotation.Nonnull final String externalTenantMonitorsTenantId) {
        Objects.requireNonNull(externalTenantMonitorsTenantId);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("externalTenantMonitors%2DtenantId", externalTenantMonitorsTenantId);
        return new ExternalTenantMonitorsTenantItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link ReferencedExternalMonitorsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ReferencedExternalMonitorsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/admin/configurationManagement/configurationTemplates/{configurationTemplate%2Did}/versions/{configurationTemplateVersion%2Dversion}/referencedExternalMonitors", pathParameters);
    }
    /**
     * Instantiates a new {@link ReferencedExternalMonitorsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ReferencedExternalMonitorsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/admin/configurationManagement/configurationTemplates/{configurationTemplate%2Did}/versions/{configurationTemplateVersion%2Dversion}/referencedExternalMonitors", rawUrl);
    }
}
