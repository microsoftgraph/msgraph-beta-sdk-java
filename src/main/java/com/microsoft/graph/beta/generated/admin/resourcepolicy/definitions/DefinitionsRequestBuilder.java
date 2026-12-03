package com.microsoft.graph.beta.admin.resourcepolicy.definitions;

import com.microsoft.graph.beta.admin.resourcepolicy.definitions.count.CountRequestBuilder;
import com.microsoft.graph.beta.admin.resourcepolicy.definitions.item.ResourcePolicyDefinitionUniqueNameItemRequestBuilder;
import com.microsoft.graph.beta.models.odataerrors.ODataError;
import com.microsoft.graph.beta.models.ResourcePolicyDefinition;
import com.microsoft.graph.beta.models.ResourcePolicyDefinitionCollectionResponse;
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
 * Provides operations to manage the definitions property of the microsoft.graph.resourcePolicyRoot entity.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DefinitionsRequestBuilder extends BaseRequestBuilder {
    /**
     * Provides operations to count the resources in the collection.
     * @return a {@link CountRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CountRequestBuilder count() {
        return new CountRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the definitions property of the microsoft.graph.resourcePolicyRoot entity.
     * @param resourcePolicyDefinitionUniqueName The unique identifier of resourcePolicyDefinition
     * @return a {@link ResourcePolicyDefinitionUniqueNameItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ResourcePolicyDefinitionUniqueNameItemRequestBuilder byResourcePolicyDefinitionUniqueName(@jakarta.annotation.Nonnull final String resourcePolicyDefinitionUniqueName) {
        Objects.requireNonNull(resourcePolicyDefinitionUniqueName);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("resourcePolicyDefinition%2DuniqueName", resourcePolicyDefinitionUniqueName);
        return new ResourcePolicyDefinitionUniqueNameItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link DefinitionsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public DefinitionsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/admin/resourcePolicy/definitions{?%24count,%24expand,%24filter,%24orderby,%24search,%24select,%24skip,%24top}", pathParameters);
    }
    /**
     * Instantiates a new {@link DefinitionsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public DefinitionsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/admin/resourcePolicy/definitions{?%24count,%24expand,%24filter,%24orderby,%24search,%24select,%24skip,%24top}", rawUrl);
    }
    /**
     * Get the customer-authored resourcePolicyDefinition objects in the tenant.
     * @return a {@link ResourcePolicyDefinitionCollectionResponse}
     * @throws ODataError When receiving a 4XX or 5XX status code
     * @see <a href="https://learn.microsoft.com/graph/api/resourcepolicyroot-list-definitions?view=graph-rest-beta">Find more info here</a>
     */
    @jakarta.annotation.Nullable
    public ResourcePolicyDefinitionCollectionResponse get() {
        return get(null);
    }
    /**
     * Get the customer-authored resourcePolicyDefinition objects in the tenant.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link ResourcePolicyDefinitionCollectionResponse}
     * @throws ODataError When receiving a 4XX or 5XX status code
     * @see <a href="https://learn.microsoft.com/graph/api/resourcepolicyroot-list-definitions?view=graph-rest-beta">Find more info here</a>
     */
    @jakarta.annotation.Nullable
    public ResourcePolicyDefinitionCollectionResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toGetRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("XXX", ODataError::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, ResourcePolicyDefinitionCollectionResponse::createFromDiscriminatorValue);
    }
    /**
     * Create a new resourcePolicyDefinition object. Supply a customer-authored Rego policy as JSON or plain text. For JSON requests, supply uniqueName and the JSON-escaped Rego text in rule.policy. For plain-text create requests, supply the Rego policy as the entire body; the service derives uniqueName from the package name. The service extracts the definition&apos;s unique name and semantic version from the Rego package name, and its descriptive metadata, parameter schema, and applicability information from metadata. Microsoft-authored built-in definitions are read-only. Creating a definition doesn&apos;t activate it. To apply the policy, create a resourcePolicyAssignment that references a specific definition version and specifies parameter values, enabled status, and enforcement mode. For policy structure, metadata, parameters, and examples, see Author policies with Rego.
     * @param body The request body
     * @return a {@link ResourcePolicyDefinition}
     * @throws ODataError When receiving a 4XX or 5XX status code
     * @see <a href="https://learn.microsoft.com/graph/api/resourcepolicydefinition-create?view=graph-rest-beta">Find more info here</a>
     */
    @jakarta.annotation.Nullable
    public ResourcePolicyDefinition post(@jakarta.annotation.Nonnull final ResourcePolicyDefinition body) {
        return post(body, null);
    }
    /**
     * Create a new resourcePolicyDefinition object. Supply a customer-authored Rego policy as JSON or plain text. For JSON requests, supply uniqueName and the JSON-escaped Rego text in rule.policy. For plain-text create requests, supply the Rego policy as the entire body; the service derives uniqueName from the package name. The service extracts the definition&apos;s unique name and semantic version from the Rego package name, and its descriptive metadata, parameter schema, and applicability information from metadata. Microsoft-authored built-in definitions are read-only. Creating a definition doesn&apos;t activate it. To apply the policy, create a resourcePolicyAssignment that references a specific definition version and specifies parameter values, enabled status, and enforcement mode. For policy structure, metadata, parameters, and examples, see Author policies with Rego.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link ResourcePolicyDefinition}
     * @throws ODataError When receiving a 4XX or 5XX status code
     * @see <a href="https://learn.microsoft.com/graph/api/resourcepolicydefinition-create?view=graph-rest-beta">Find more info here</a>
     */
    @jakarta.annotation.Nullable
    public ResourcePolicyDefinition post(@jakarta.annotation.Nonnull final ResourcePolicyDefinition body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = toPostRequestInformation(body, requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("XXX", ODataError::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, ResourcePolicyDefinition::createFromDiscriminatorValue);
    }
    /**
     * Get the customer-authored resourcePolicyDefinition objects in the tenant.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Get the customer-authored resourcePolicyDefinition objects in the tenant.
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
     * Create a new resourcePolicyDefinition object. Supply a customer-authored Rego policy as JSON or plain text. For JSON requests, supply uniqueName and the JSON-escaped Rego text in rule.policy. For plain-text create requests, supply the Rego policy as the entire body; the service derives uniqueName from the package name. The service extracts the definition&apos;s unique name and semantic version from the Rego package name, and its descriptive metadata, parameter schema, and applicability information from metadata. Microsoft-authored built-in definitions are read-only. Creating a definition doesn&apos;t activate it. To apply the policy, create a resourcePolicyAssignment that references a specific definition version and specifies parameter values, enabled status, and enforcement mode. For policy structure, metadata, parameters, and examples, see Author policies with Rego.
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final ResourcePolicyDefinition body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Create a new resourcePolicyDefinition object. Supply a customer-authored Rego policy as JSON or plain text. For JSON requests, supply uniqueName and the JSON-escaped Rego text in rule.policy. For plain-text create requests, supply the Rego policy as the entire body; the service derives uniqueName from the package name. The service extracts the definition&apos;s unique name and semantic version from the Rego package name, and its descriptive metadata, parameter schema, and applicability information from metadata. Microsoft-authored built-in definitions are read-only. Creating a definition doesn&apos;t activate it. To apply the policy, create a resourcePolicyAssignment that references a specific definition version and specifies parameter values, enabled status, and enforcement mode. For policy structure, metadata, parameters, and examples, see Author policies with Rego.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final ResourcePolicyDefinition body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
     * @return a {@link DefinitionsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DefinitionsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new DefinitionsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Get the customer-authored resourcePolicyDefinition objects in the tenant.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        /**
         * Include count of items
         */
        @jakarta.annotation.Nullable
        public Boolean count;
        /**
         * Expand related entities
         */
        @jakarta.annotation.Nullable
        public String[] expand;
        /**
         * Filter items by property values
         */
        @jakarta.annotation.Nullable
        public String filter;
        /**
         * Order items by property values
         */
        @jakarta.annotation.Nullable
        public String[] orderby;
        /**
         * Search items by search phrases
         */
        @jakarta.annotation.Nullable
        public String search;
        /**
         * Select properties to be returned
         */
        @jakarta.annotation.Nullable
        public String[] select;
        /**
         * Skip the first n items
         */
        @jakarta.annotation.Nullable
        public Integer skip;
        /**
         * Show only the first n items
         */
        @jakarta.annotation.Nullable
        public Integer top;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("%24count", count);
            allQueryParams.put("%24filter", filter);
            allQueryParams.put("%24search", search);
            allQueryParams.put("%24skip", skip);
            allQueryParams.put("%24top", top);
            allQueryParams.put("%24expand", expand);
            allQueryParams.put("%24orderby", orderby);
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
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PostRequestConfiguration extends BaseRequestConfiguration {
    }
}
