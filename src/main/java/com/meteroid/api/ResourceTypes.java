// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.CreateResourceType;
import com.meteroid.models.ResourceType;
import com.meteroid.models.ResourceTypeList;
import com.meteroid.models.UpdateResourceType;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.Objects;

/**
 * The {@code resource_types} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class ResourceTypes {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ResourceTypes(MeteroidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();
    }

    /**
     * The same operations, returning the status and headers along with the body.
     *
     * @return the operations
     */
    public WithRawResponse withRawResponse() {
        return withRawResponse;
    }

    /**
     * List resource types
     *
     * <p>The tenant's resource types, by code; archived ones only with <code>include_archived
     * </code>. A tenant has few, so the list is not paged.
     *
     * @return the response body
     */
    public ResourceTypeList list() {
        return list(ResourceTypesListOptions.none(), RequestOptions.none());
    }

    /**
     * List resource types
     *
     * <p>The tenant's resource types, by code; archived ones only with <code>include_archived
     * </code>. A tenant has few, so the list is not paged.
     *
     * @param options the optional parameters
     * @return the response body
     */
    public ResourceTypeList list(final ResourceTypesListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List resource types
     *
     * <p>The tenant's resource types, by code; archived ones only with <code>include_archived
     * </code>. A tenant has few, so the list is not paged.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceTypeList list(final RequestOptions requestOptions) {
        return list(ResourceTypesListOptions.none(), requestOptions);
    }

    /**
     * List resource types
     *
     * <p>The tenant's resource types, by code; archived ones only with <code>include_archived
     * </code>. A tenant has few, so the list is not paged.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceTypeList list(
            final ResourceTypesListOptions options, final RequestOptions requestOptions) {
        return exchangeList(options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<ResourceTypeList> exchangeList(
            final ResourceTypesListOptions options, final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v2/resource-types");
        Boolean value1 = options.includeArchived().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("include_archived", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(ResourceTypeList.class);
    }

    /**
     * Create a resource type
     *
     * <p>A type of what customers have several of, with the keys identifying one (unique across the
     * tenant's types: one another type holds is <code>409 key_taken</code>) and its attributes'
     * closed lists of values. Its code is immutable.
     *
     * @param createResourceType the request body
     * @return the response body
     */
    public ResourceType create(final CreateResourceType createResourceType) {
        return create(createResourceType, ResourceTypesCreateOptions.none(), RequestOptions.none());
    }

    /**
     * Create a resource type
     *
     * <p>A type of what customers have several of, with the keys identifying one (unique across the
     * tenant's types: one another type holds is <code>409 key_taken</code>) and its attributes'
     * closed lists of values. Its code is immutable.
     *
     * @param createResourceType the request body
     * @param options the optional parameters
     * @return the response body
     */
    public ResourceType create(
            final CreateResourceType createResourceType, final ResourceTypesCreateOptions options) {
        return create(createResourceType, options, RequestOptions.none());
    }

    /**
     * Create a resource type
     *
     * <p>A type of what customers have several of, with the keys identifying one (unique across the
     * tenant's types: one another type holds is <code>409 key_taken</code>) and its attributes'
     * closed lists of values. Its code is immutable.
     *
     * @param createResourceType the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceType create(
            final CreateResourceType createResourceType, final RequestOptions requestOptions) {
        return create(createResourceType, ResourceTypesCreateOptions.none(), requestOptions);
    }

    /**
     * Create a resource type
     *
     * <p>A type of what customers have several of, with the keys identifying one (unique across the
     * tenant's types: one another type holds is <code>409 key_taken</code>) and its attributes'
     * closed lists of values. Its code is immutable.
     *
     * @param createResourceType the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceType create(
            final CreateResourceType createResourceType,
            final ResourceTypesCreateOptions options,
            final RequestOptions requestOptions) {
        return exchangeCreate(createResourceType, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<ResourceType> exchangeCreate(
            final CreateResourceType createResourceType,
            final ResourceTypesCreateOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(createResourceType, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v2/resource-types").build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(createResourceType)
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "409",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(ResourceType.class);
    }

    /**
     * Get a resource type
     *
     * <p>A resource type, by id or code, archived or not.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public ResourceType retrieve(final String idOrCode) {
        return retrieve(idOrCode, RequestOptions.none());
    }

    /**
     * Get a resource type
     *
     * <p>A resource type, by id or code, archived or not.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceType retrieve(final String idOrCode, final RequestOptions requestOptions) {
        return exchangeRetrieve(idOrCode, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<ResourceType> exchangeRetrieve(
            final String idOrCode, final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/resource-types")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .build();
        return client.call("GET", url)
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "404",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(ResourceType.class);
    }

    /**
     * Update a resource type
     *
     * <p>A merge patch: its names, keys and attributes, each list replaced whole. Keys are checked
     * as on create; removing an attribute value a resource or a row's condition uses is refused,
     * the uses listed.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updateResourceType the request body
     * @return the response body
     */
    public ResourceType update(final String idOrCode, final UpdateResourceType updateResourceType) {
        return update(idOrCode, updateResourceType, RequestOptions.none());
    }

    /**
     * Update a resource type
     *
     * <p>A merge patch: its names, keys and attributes, each list replaced whole. Keys are checked
     * as on create; removing an attribute value a resource or a row's condition uses is refused,
     * the uses listed.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updateResourceType the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceType update(
            final String idOrCode,
            final UpdateResourceType updateResourceType,
            final RequestOptions requestOptions) {
        return exchangeUpdate(idOrCode, updateResourceType, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<ResourceType> exchangeUpdate(
            final String idOrCode,
            final UpdateResourceType updateResourceType,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(updateResourceType, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/resource-types")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .build();
        return client.call("PATCH", url)
                .json(updateResourceType)
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "404",
                        "409",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(ResourceType.class);
    }

    /**
     * Archive a resource type
     *
     * <p>It still resolves in checks, its resources and rows keep working; it takes no new resource
     * nor row.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public ResourceType archive(final String idOrCode) {
        return archive(idOrCode, ResourceTypesArchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Archive a resource type
     *
     * <p>It still resolves in checks, its resources and rows keep working; it takes no new resource
     * nor row.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ResourceType archive(final String idOrCode, final ResourceTypesArchiveOptions options) {
        return archive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Archive a resource type
     *
     * <p>It still resolves in checks, its resources and rows keep working; it takes no new resource
     * nor row.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceType archive(final String idOrCode, final RequestOptions requestOptions) {
        return archive(idOrCode, ResourceTypesArchiveOptions.none(), requestOptions);
    }

    /**
     * Archive a resource type
     *
     * <p>It still resolves in checks, its resources and rows keep working; it takes no new resource
     * nor row.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceType archive(
            final String idOrCode,
            final ResourceTypesArchiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeArchive(idOrCode, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<ResourceType> exchangeArchive(
            final String idOrCode,
            final ResourceTypesArchiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/resource-types")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .addPathSegments("archive")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "404",
                        "409",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(ResourceType.class);
    }

    /**
     * Unarchive a resource type
     *
     * <p>It takes new resources and rows again.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public ResourceType unarchive(final String idOrCode) {
        return unarchive(idOrCode, ResourceTypesUnarchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Unarchive a resource type
     *
     * <p>It takes new resources and rows again.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ResourceType unarchive(
            final String idOrCode, final ResourceTypesUnarchiveOptions options) {
        return unarchive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Unarchive a resource type
     *
     * <p>It takes new resources and rows again.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceType unarchive(final String idOrCode, final RequestOptions requestOptions) {
        return unarchive(idOrCode, ResourceTypesUnarchiveOptions.none(), requestOptions);
    }

    /**
     * Unarchive a resource type
     *
     * <p>It takes new resources and rows again.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceType unarchive(
            final String idOrCode,
            final ResourceTypesUnarchiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeUnarchive(idOrCode, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<ResourceType> exchangeUnarchive(
            final String idOrCode,
            final ResourceTypesUnarchiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/resource-types")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .addPathSegments("unarchive")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "404",
                        "409",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(ResourceType.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List resource types
         *
         * <p>The tenant's resource types, by code; archived ones only with <code>include_archived
         * </code>. A tenant has few, so the list is not paged.
         *
         * @return the status, headers and body
         */
        public ApiResponse<ResourceTypeList> list() {
            return list(ResourceTypesListOptions.none(), RequestOptions.none());
        }

        /**
         * List resource types
         *
         * <p>The tenant's resource types, by code; archived ones only with <code>include_archived
         * </code>. A tenant has few, so the list is not paged.
         *
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ResourceTypeList> list(final ResourceTypesListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List resource types
         *
         * <p>The tenant's resource types, by code; archived ones only with <code>include_archived
         * </code>. A tenant has few, so the list is not paged.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceTypeList> list(final RequestOptions requestOptions) {
            return list(ResourceTypesListOptions.none(), requestOptions);
        }

        /**
         * List resource types
         *
         * <p>The tenant's resource types, by code; archived ones only with <code>include_archived
         * </code>. A tenant has few, so the list is not paged.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceTypeList> list(
                final ResourceTypesListOptions options, final RequestOptions requestOptions) {
            return ResourceTypes.this.exchangeList(options, requestOptions).sendRaw();
        }

        /**
         * Create a resource type
         *
         * <p>A type of what customers have several of, with the keys identifying one (unique across
         * the tenant's types: one another type holds is <code>409 key_taken</code>) and its
         * attributes' closed lists of values. Its code is immutable.
         *
         * @param createResourceType the request body
         * @return the status, headers and body
         */
        public ApiResponse<ResourceType> create(final CreateResourceType createResourceType) {
            return create(
                    createResourceType, ResourceTypesCreateOptions.none(), RequestOptions.none());
        }

        /**
         * Create a resource type
         *
         * <p>A type of what customers have several of, with the keys identifying one (unique across
         * the tenant's types: one another type holds is <code>409 key_taken</code>) and its
         * attributes' closed lists of values. Its code is immutable.
         *
         * @param createResourceType the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ResourceType> create(
                final CreateResourceType createResourceType,
                final ResourceTypesCreateOptions options) {
            return create(createResourceType, options, RequestOptions.none());
        }

        /**
         * Create a resource type
         *
         * <p>A type of what customers have several of, with the keys identifying one (unique across
         * the tenant's types: one another type holds is <code>409 key_taken</code>) and its
         * attributes' closed lists of values. Its code is immutable.
         *
         * @param createResourceType the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceType> create(
                final CreateResourceType createResourceType, final RequestOptions requestOptions) {
            return create(createResourceType, ResourceTypesCreateOptions.none(), requestOptions);
        }

        /**
         * Create a resource type
         *
         * <p>A type of what customers have several of, with the keys identifying one (unique across
         * the tenant's types: one another type holds is <code>409 key_taken</code>) and its
         * attributes' closed lists of values. Its code is immutable.
         *
         * @param createResourceType the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceType> create(
                final CreateResourceType createResourceType,
                final ResourceTypesCreateOptions options,
                final RequestOptions requestOptions) {
            return ResourceTypes.this
                    .exchangeCreate(createResourceType, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get a resource type
         *
         * <p>A resource type, by id or code, archived or not.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ResourceType> retrieve(final String idOrCode) {
            return retrieve(idOrCode, RequestOptions.none());
        }

        /**
         * Get a resource type
         *
         * <p>A resource type, by id or code, archived or not.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceType> retrieve(
                final String idOrCode, final RequestOptions requestOptions) {
            return ResourceTypes.this.exchangeRetrieve(idOrCode, requestOptions).sendRaw();
        }

        /**
         * Update a resource type
         *
         * <p>A merge patch: its names, keys and attributes, each list replaced whole. Keys are
         * checked as on create; removing an attribute value a resource or a row's condition uses is
         * refused, the uses listed.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updateResourceType the request body
         * @return the status, headers and body
         */
        public ApiResponse<ResourceType> update(
                final String idOrCode, final UpdateResourceType updateResourceType) {
            return update(idOrCode, updateResourceType, RequestOptions.none());
        }

        /**
         * Update a resource type
         *
         * <p>A merge patch: its names, keys and attributes, each list replaced whole. Keys are
         * checked as on create; removing an attribute value a resource or a row's condition uses is
         * refused, the uses listed.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updateResourceType the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceType> update(
                final String idOrCode,
                final UpdateResourceType updateResourceType,
                final RequestOptions requestOptions) {
            return ResourceTypes.this
                    .exchangeUpdate(idOrCode, updateResourceType, requestOptions)
                    .sendRaw();
        }

        /**
         * Archive a resource type
         *
         * <p>It still resolves in checks, its resources and rows keep working; it takes no new
         * resource nor row.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ResourceType> archive(final String idOrCode) {
            return archive(idOrCode, ResourceTypesArchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Archive a resource type
         *
         * <p>It still resolves in checks, its resources and rows keep working; it takes no new
         * resource nor row.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ResourceType> archive(
                final String idOrCode, final ResourceTypesArchiveOptions options) {
            return archive(idOrCode, options, RequestOptions.none());
        }

        /**
         * Archive a resource type
         *
         * <p>It still resolves in checks, its resources and rows keep working; it takes no new
         * resource nor row.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceType> archive(
                final String idOrCode, final RequestOptions requestOptions) {
            return archive(idOrCode, ResourceTypesArchiveOptions.none(), requestOptions);
        }

        /**
         * Archive a resource type
         *
         * <p>It still resolves in checks, its resources and rows keep working; it takes no new
         * resource nor row.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceType> archive(
                final String idOrCode,
                final ResourceTypesArchiveOptions options,
                final RequestOptions requestOptions) {
            return ResourceTypes.this.exchangeArchive(idOrCode, options, requestOptions).sendRaw();
        }

        /**
         * Unarchive a resource type
         *
         * <p>It takes new resources and rows again.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ResourceType> unarchive(final String idOrCode) {
            return unarchive(idOrCode, ResourceTypesUnarchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Unarchive a resource type
         *
         * <p>It takes new resources and rows again.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ResourceType> unarchive(
                final String idOrCode, final ResourceTypesUnarchiveOptions options) {
            return unarchive(idOrCode, options, RequestOptions.none());
        }

        /**
         * Unarchive a resource type
         *
         * <p>It takes new resources and rows again.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceType> unarchive(
                final String idOrCode, final RequestOptions requestOptions) {
            return unarchive(idOrCode, ResourceTypesUnarchiveOptions.none(), requestOptions);
        }

        /**
         * Unarchive a resource type
         *
         * <p>It takes new resources and rows again.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceType> unarchive(
                final String idOrCode,
                final ResourceTypesUnarchiveOptions options,
                final RequestOptions requestOptions) {
            return ResourceTypes.this
                    .exchangeUnarchive(idOrCode, options, requestOptions)
                    .sendRaw();
        }
    }
}
