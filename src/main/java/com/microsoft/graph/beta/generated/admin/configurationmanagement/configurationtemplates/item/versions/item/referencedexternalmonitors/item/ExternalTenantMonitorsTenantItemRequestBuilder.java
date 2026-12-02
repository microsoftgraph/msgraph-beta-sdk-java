package com.microsoft.graph.beta.admin.configurationmanagement.configurationtemplates.item.versions.item.referencedexternalmonitors.item;

import com.microsoft.graph.beta.admin.configurationmanagement.configurationtemplates.item.versions.item.referencedexternalmonitors.item.monitors.MonitorsRequestBuilder;
import com.microsoft.graph.beta.models.ExternalTenantMonitors;
import com.microsoft.graph.beta.models.odataerrors.ODataError;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
import com.microsoft.kiota.QueryParameters;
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
 * Provides operations to manage the referencedExternalMonitors property of the microsoft.graph.configurationTemplateVersion entity.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ExternalTenantMonitorsTenantItemRequestBuilder extends BaseRequestBuilder {
    /**
     * Provides operations to manage the monitors property of the microsoft.graph.externalTenantMonitors entity.
     * @return a {@link MonitorsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MonitorsRequestBuilder monitors() {
        return new MonitorsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link ExternalTenantMonitorsTenantItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ExternalTenantMonitorsTenantItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/admin/configurationManagement/configurationTemplates/{configurationTemplate%2Did}/versions/{configurationTemplateVersion%2Dversion}/referencedExternalMonitors/{externalTenantMonitors%2DtenantId}{?%24expand,%24select}", pathParameters);
    }
    /**
     * Instantiates a new {@link ExternalTenantMonitorsTenantItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ExternalTenantMonitorsTenantItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/admin/configurationManagement/configurationTemplates/{configurationTemplate%2Did}/versions/{configurationTemplateVersion%2Dversion}/referencedExternalMonitors/{externalTenantMonitors%2DtenantId}{?%24expand,%24select}", rawUrl);
    }
    /**
     * Read-only references to monitors in other tenants, grouped by tenant. Supports $expand. To include monitor identifiers, use $expand=referencedExternalMonitors($expand=monitors($select=id)). Only the monitor id is available in this nested expansion.
     * @return a {@link ExternalTenantMonitors}
     * @throws ODataError When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public ExternalTenantMonitors get() {
        return get(null);
    }
    /**
     * Read-only references to monitors in other tenants, grouped by tenant. Supports $expand. To include monitor identifiers, use $expand=referencedExternalMonitors($expand=monitors($select=id)). Only the monitor id is available in this nested expansion.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link ExternalTenantMonitors}
     * @throws ODataError When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public ExternalTenantMonitors get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toGetRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("XXX", ODataError::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, ExternalTenantMonitors::createFromDiscriminatorValue);
    }
    /**
     * Read-only references to monitors in other tenants, grouped by tenant. Supports $expand. To include monitor identifiers, use $expand=referencedExternalMonitors($expand=monitors($select=id)). Only the monitor id is available in this nested expansion.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Read-only references to monitors in other tenants, grouped by tenant. Supports $expand. To include monitor identifiers, use $expand=referencedExternalMonitors($expand=monitors($select=id)). Only the monitor id is available in this nested expansion.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.GET, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, GetRequestConfiguration::new, x -> x.queryParameters);
        requestInfo.headers.tryAdd("Accept", "application/json");
        return requestInfo;
    }
    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param rawUrl The raw URL to use for the request builder.
     * @return a {@link ExternalTenantMonitorsTenantItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ExternalTenantMonitorsTenantItemRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new ExternalTenantMonitorsTenantItemRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Read-only references to monitors in other tenants, grouped by tenant. Supports $expand. To include monitor identifiers, use $expand=referencedExternalMonitors($expand=monitors($select=id)). Only the monitor id is available in this nested expansion.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        /**
         * Expand related entities
         */
        @jakarta.annotation.Nullable
        public String[] expand;
        /**
         * Select properties to be returned
         */
        @jakarta.annotation.Nullable
        public String[] select;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("%24expand", expand);
            allQueryParams.put("%24select", select);
            return allQueryParams;
        }
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetRequestConfiguration extends BaseRequestConfiguration {
        /**
         * Request query parameters
         */
        @jakarta.annotation.Nullable
        public GetQueryParameters queryParameters = new GetQueryParameters();
    }
}
