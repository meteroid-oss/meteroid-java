// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.CreateResourceType;
import com.meteroid.models.ResourceType;
import com.meteroid.models.ResourceTypeList;
import com.meteroid.models.UpdateResourceType;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code resource_types} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ResourceTypesAsync {
    private final ResourceTypes sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ResourceTypesAsync(ResourceTypes sync) {
        this.sync = sync;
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceTypeList> list() {
        return list(ResourceTypesListOptions.none(), RequestOptions.none());
    }

    /**
     * List resource types
     *
     * <p>The tenant's resource types, by code; archived ones only with <code>include_archived
     * </code>. A tenant has few, so the list is not paged.
     *
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ResourceTypeList> list(final ResourceTypesListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List resource types
     *
     * <p>The tenant's resource types, by code; archived ones only with <code>include_archived
     * </code>. A tenant has few, so the list is not paged.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceTypeList> list(final RequestOptions requestOptions) {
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceTypeList> list(
            final ResourceTypesListOptions options, final RequestOptions requestOptions) {
        return sync.exchangeList(options, requestOptions).sendAsync();
    }

    /**
     * Create a resource type
     *
     * <p>A type of what customers have several of, with the keys identifying one (unique across the
     * tenant's types: one another type holds is <code>409 key_taken</code>) and its attributes'
     * closed lists of values. Its code is immutable.
     *
     * @param createResourceType the request body
     * @return the response body, once received
     */
    public CompletableFuture<ResourceType> create(final CreateResourceType createResourceType) {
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceType> create(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceType> create(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceType> create(
            final CreateResourceType createResourceType,
            final ResourceTypesCreateOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(createResourceType, options, requestOptions).sendAsync();
    }

    /**
     * Get a resource type
     *
     * <p>A resource type, by id or code, archived or not.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceType> retrieve(final String idOrCode) {
        return retrieve(idOrCode, RequestOptions.none());
    }

    /**
     * Get a resource type
     *
     * <p>A resource type, by id or code, archived or not.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceType> retrieve(
            final String idOrCode, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(idOrCode, requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceType> update(
            final String idOrCode, final UpdateResourceType updateResourceType) {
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceType> update(
            final String idOrCode,
            final UpdateResourceType updateResourceType,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(idOrCode, updateResourceType, requestOptions).sendAsync();
    }

    /**
     * Archive a resource type
     *
     * <p>It still resolves in checks, its resources and rows keep working; it takes no new resource
     * nor row.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceType> archive(final String idOrCode) {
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceType> archive(
            final String idOrCode, final ResourceTypesArchiveOptions options) {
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceType> archive(
            final String idOrCode, final RequestOptions requestOptions) {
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceType> archive(
            final String idOrCode,
            final ResourceTypesArchiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeArchive(idOrCode, options, requestOptions).sendAsync();
    }

    /**
     * Unarchive a resource type
     *
     * <p>It takes new resources and rows again.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceType> unarchive(final String idOrCode) {
        return unarchive(idOrCode, ResourceTypesUnarchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Unarchive a resource type
     *
     * <p>It takes new resources and rows again.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ResourceType> unarchive(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceType> unarchive(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceType> unarchive(
            final String idOrCode,
            final ResourceTypesUnarchiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeUnarchive(idOrCode, options, requestOptions).sendAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceTypeList>> list() {
            return list(ResourceTypesListOptions.none(), RequestOptions.none());
        }

        /**
         * List resource types
         *
         * <p>The tenant's resource types, by code; archived ones only with <code>include_archived
         * </code>. A tenant has few, so the list is not paged.
         *
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceTypeList>> list(
                final ResourceTypesListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List resource types
         *
         * <p>The tenant's resource types, by code; archived ones only with <code>include_archived
         * </code>. A tenant has few, so the list is not paged.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceTypeList>> list(
                final RequestOptions requestOptions) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceTypeList>> list(
                final ResourceTypesListOptions options, final RequestOptions requestOptions) {
            return sync.exchangeList(options, requestOptions).sendRawAsync();
        }

        /**
         * Create a resource type
         *
         * <p>A type of what customers have several of, with the keys identifying one (unique across
         * the tenant's types: one another type holds is <code>409 key_taken</code>) and its
         * attributes' closed lists of values. Its code is immutable.
         *
         * @param createResourceType the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceType>> create(
                final CreateResourceType createResourceType) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceType>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceType>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceType>> create(
                final CreateResourceType createResourceType,
                final ResourceTypesCreateOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(createResourceType, options, requestOptions).sendRawAsync();
        }

        /**
         * Get a resource type
         *
         * <p>A resource type, by id or code, archived or not.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceType>> retrieve(final String idOrCode) {
            return retrieve(idOrCode, RequestOptions.none());
        }

        /**
         * Get a resource type
         *
         * <p>A resource type, by id or code, archived or not.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceType>> retrieve(
                final String idOrCode, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(idOrCode, requestOptions).sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceType>> update(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceType>> update(
                final String idOrCode,
                final UpdateResourceType updateResourceType,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(idOrCode, updateResourceType, requestOptions).sendRawAsync();
        }

        /**
         * Archive a resource type
         *
         * <p>It still resolves in checks, its resources and rows keep working; it takes no new
         * resource nor row.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceType>> archive(final String idOrCode) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceType>> archive(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceType>> archive(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceType>> archive(
                final String idOrCode,
                final ResourceTypesArchiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeArchive(idOrCode, options, requestOptions).sendRawAsync();
        }

        /**
         * Unarchive a resource type
         *
         * <p>It takes new resources and rows again.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceType>> unarchive(final String idOrCode) {
            return unarchive(idOrCode, ResourceTypesUnarchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Unarchive a resource type
         *
         * <p>It takes new resources and rows again.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceType>> unarchive(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceType>> unarchive(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceType>> unarchive(
                final String idOrCode,
                final ResourceTypesUnarchiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeUnarchive(idOrCode, options, requestOptions).sendRawAsync();
        }
    }
}
