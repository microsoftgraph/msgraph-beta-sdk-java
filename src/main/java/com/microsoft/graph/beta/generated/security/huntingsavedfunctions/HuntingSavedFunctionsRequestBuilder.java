package com.microsoft.graph.beta.security.huntingsavedfunctions;

import com.microsoft.graph.beta.models.odataerrors.ODataError;
import com.microsoft.graph.beta.models.security.HuntingSavedFunction;
import com.microsoft.graph.beta.models.security.HuntingSavedFunctionCollectionResponse;
import com.microsoft.graph.beta.security.huntingsavedfunctions.count.CountRequestBuilder;
import com.microsoft.graph.beta.security.huntingsavedfunctions.item.HuntingSavedFunctionItemRequestBuilder;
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
 * Provides operations to manage the huntingSavedFunctions property of the microsoft.graph.security entity.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class HuntingSavedFunctionsRequestBuilder extends BaseRequestBuilder {
    /**
     * Provides operations to count the resources in the collection.
     * @return a {@link CountRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CountRequestBuilder count() {
        return new CountRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the huntingSavedFunctions property of the microsoft.graph.security entity.
     * @param huntingSavedFunctionId The unique identifier of huntingSavedFunction
     * @return a {@link HuntingSavedFunctionItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public HuntingSavedFunctionItemRequestBuilder byHuntingSavedFunctionId(@jakarta.annotation.Nonnull final String huntingSavedFunctionId) {
        Objects.requireNonNull(huntingSavedFunctionId);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("huntingSavedFunction%2Did", huntingSavedFunctionId);
        return new HuntingSavedFunctionItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link HuntingSavedFunctionsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public HuntingSavedFunctionsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/security/huntingSavedFunctions{?%24count,%24expand,%24filter,%24orderby,%24search,%24select,%24skip,%24top}", pathParameters);
    }
    /**
     * Instantiates a new {@link HuntingSavedFunctionsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public HuntingSavedFunctionsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/security/huntingSavedFunctions{?%24count,%24expand,%24filter,%24orderby,%24search,%24select,%24skip,%24top}", rawUrl);
    }
    /**
     * Get the huntingSavedFunction objects accessible to the caller. The collection contains saved-function metadata without body. To retrieve a function&apos;s Kusto Query Language (KQL) body before editing, get the function by ID. Delegated calls respect the signed-in user&apos;s existing Defender hunting access. Application-only callers can retrieve only shared organizational functions.
     * @return a {@link HuntingSavedFunctionCollectionResponse}
     * @throws ODataError When receiving a 4XX or 5XX status code
     * @see <a href="https://learn.microsoft.com/graph/api/security-list-huntingsavedfunctions?view=graph-rest-beta">Find more info here</a>
     */
    @jakarta.annotation.Nullable
    public HuntingSavedFunctionCollectionResponse get() {
        return get(null);
    }
    /**
     * Get the huntingSavedFunction objects accessible to the caller. The collection contains saved-function metadata without body. To retrieve a function&apos;s Kusto Query Language (KQL) body before editing, get the function by ID. Delegated calls respect the signed-in user&apos;s existing Defender hunting access. Application-only callers can retrieve only shared organizational functions.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link HuntingSavedFunctionCollectionResponse}
     * @throws ODataError When receiving a 4XX or 5XX status code
     * @see <a href="https://learn.microsoft.com/graph/api/security-list-huntingsavedfunctions?view=graph-rest-beta">Find more info here</a>
     */
    @jakarta.annotation.Nullable
    public HuntingSavedFunctionCollectionResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toGetRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("XXX", ODataError::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, HuntingSavedFunctionCollectionResponse::createFromDiscriminatorValue);
    }
    /**
     * Create a huntingSavedFunction with a caller-provided, immutable ID. Delegated calls respect the signed-in user&apos;s existing Defender hunting access. Application-only callers can create only shared organizational functions and must set isShared to true.
     * @param body The request body
     * @return a {@link HuntingSavedFunction}
     * @throws ODataError When receiving a 4XX or 5XX status code
     * @see <a href="https://learn.microsoft.com/graph/api/security-post-huntingsavedfunctions?view=graph-rest-beta">Find more info here</a>
     */
    @jakarta.annotation.Nullable
    public HuntingSavedFunction post(@jakarta.annotation.Nonnull final HuntingSavedFunction body) {
        return post(body, null);
    }
    /**
     * Create a huntingSavedFunction with a caller-provided, immutable ID. Delegated calls respect the signed-in user&apos;s existing Defender hunting access. Application-only callers can create only shared organizational functions and must set isShared to true.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link HuntingSavedFunction}
     * @throws ODataError When receiving a 4XX or 5XX status code
     * @see <a href="https://learn.microsoft.com/graph/api/security-post-huntingsavedfunctions?view=graph-rest-beta">Find more info here</a>
     */
    @jakarta.annotation.Nullable
    public HuntingSavedFunction post(@jakarta.annotation.Nonnull final HuntingSavedFunction body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = toPostRequestInformation(body, requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("XXX", ODataError::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, HuntingSavedFunction::createFromDiscriminatorValue);
    }
    /**
     * Get the huntingSavedFunction objects accessible to the caller. The collection contains saved-function metadata without body. To retrieve a function&apos;s Kusto Query Language (KQL) body before editing, get the function by ID. Delegated calls respect the signed-in user&apos;s existing Defender hunting access. Application-only callers can retrieve only shared organizational functions.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Get the huntingSavedFunction objects accessible to the caller. The collection contains saved-function metadata without body. To retrieve a function&apos;s Kusto Query Language (KQL) body before editing, get the function by ID. Delegated calls respect the signed-in user&apos;s existing Defender hunting access. Application-only callers can retrieve only shared organizational functions.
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
     * Create a huntingSavedFunction with a caller-provided, immutable ID. Delegated calls respect the signed-in user&apos;s existing Defender hunting access. Application-only callers can create only shared organizational functions and must set isShared to true.
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final HuntingSavedFunction body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Create a huntingSavedFunction with a caller-provided, immutable ID. Delegated calls respect the signed-in user&apos;s existing Defender hunting access. Application-only callers can create only shared organizational functions and must set isShared to true.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final HuntingSavedFunction body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
     * @return a {@link HuntingSavedFunctionsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public HuntingSavedFunctionsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new HuntingSavedFunctionsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Get the huntingSavedFunction objects accessible to the caller. The collection contains saved-function metadata without body. To retrieve a function&apos;s Kusto Query Language (KQL) body before editing, get the function by ID. Delegated calls respect the signed-in user&apos;s existing Defender hunting access. Application-only callers can retrieve only shared organizational functions.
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
