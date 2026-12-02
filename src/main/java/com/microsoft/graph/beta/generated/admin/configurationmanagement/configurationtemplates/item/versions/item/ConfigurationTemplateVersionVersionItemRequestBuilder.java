package com.microsoft.graph.beta.admin.configurationmanagement.configurationtemplates.item.versions.item;

import com.microsoft.graph.beta.admin.configurationmanagement.configurationtemplates.item.versions.item.baseline.BaselineRequestBuilder;
import com.microsoft.graph.beta.admin.configurationmanagement.configurationtemplates.item.versions.item.referencedexternalmonitors.ReferencedExternalMonitorsRequestBuilder;
import com.microsoft.graph.beta.admin.configurationmanagement.configurationtemplates.item.versions.item.referencedinternalmonitors.ReferencedInternalMonitorsRequestBuilder;
import com.microsoft.graph.beta.models.ConfigurationTemplateVersion;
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
 * Provides operations to manage the versions property of the microsoft.graph.configurationTemplate entity.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ConfigurationTemplateVersionVersionItemRequestBuilder extends BaseRequestBuilder {
    /**
     * Provides operations to manage the baseline property of the microsoft.graph.configurationTemplateVersion entity.
     * @return a {@link BaselineRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public BaselineRequestBuilder baseline() {
        return new BaselineRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The referencedExternalMonitors property
     * @return a {@link ReferencedExternalMonitorsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ReferencedExternalMonitorsRequestBuilder referencedExternalMonitors() {
        return new ReferencedExternalMonitorsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the referencedInternalMonitors property of the microsoft.graph.configurationTemplateVersion entity.
     * @return a {@link ReferencedInternalMonitorsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ReferencedInternalMonitorsRequestBuilder referencedInternalMonitors() {
        return new ReferencedInternalMonitorsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link ConfigurationTemplateVersionVersionItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ConfigurationTemplateVersionVersionItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/admin/configurationManagement/configurationTemplates/{configurationTemplate%2Did}/versions/{configurationTemplateVersion%2Dversion}{?%24expand,%24select}", pathParameters);
    }
    /**
     * Instantiates a new {@link ConfigurationTemplateVersionVersionItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ConfigurationTemplateVersionVersionItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/admin/configurationManagement/configurationTemplates/{configurationTemplate%2Did}/versions/{configurationTemplateVersion%2Dversion}{?%24expand,%24select}", rawUrl);
    }
    /**
     * Delete navigation property versions for admin
     * @throws ODataError When receiving a 4XX or 5XX status code
     */
    public void delete() {
        delete(null);
    }
    /**
     * Delete navigation property versions for admin
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @throws ODataError When receiving a 4XX or 5XX status code
     */
    public void delete(@jakarta.annotation.Nullable final java.util.function.Consumer<DeleteRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toDeleteRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("XXX", ODataError::createFromDiscriminatorValue);
        this.requestAdapter.sendPrimitive(requestInfo, errorMapping, Void.class);
    }
    /**
     * The versions of the template. Each version contains a baseline. Supports $expand, including nested expansion of baseline.
     * @return a {@link ConfigurationTemplateVersion}
     * @throws ODataError When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public ConfigurationTemplateVersion get() {
        return get(null);
    }
    /**
     * The versions of the template. Each version contains a baseline. Supports $expand, including nested expansion of baseline.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link ConfigurationTemplateVersion}
     * @throws ODataError When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public ConfigurationTemplateVersion get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toGetRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("XXX", ODataError::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, ConfigurationTemplateVersion::createFromDiscriminatorValue);
    }
    /**
     * Delete navigation property versions for admin
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toDeleteRequestInformation() {
        return toDeleteRequestInformation(null);
    }
    /**
     * Delete navigation property versions for admin
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toDeleteRequestInformation(@jakarta.annotation.Nullable final java.util.function.Consumer<DeleteRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.DELETE, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, DeleteRequestConfiguration::new);
        requestInfo.headers.tryAdd("Accept", "application/json");
        return requestInfo;
    }
    /**
     * The versions of the template. Each version contains a baseline. Supports $expand, including nested expansion of baseline.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * The versions of the template. Each version contains a baseline. Supports $expand, including nested expansion of baseline.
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
     * @return a {@link ConfigurationTemplateVersionVersionItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ConfigurationTemplateVersionVersionItemRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new ConfigurationTemplateVersionVersionItemRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class DeleteRequestConfiguration extends BaseRequestConfiguration {
    }
    /**
     * The versions of the template. Each version contains a baseline. Supports $expand, including nested expansion of baseline.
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
