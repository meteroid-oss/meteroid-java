// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.PutResource;
import com.meteroid.models.Resource;
import com.meteroid.models.ResourceList;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code resources} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ResourcesAsync {
    private final Resources sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ResourcesAsync(Resources sync) {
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
     * List a customer's resources
     *
     * <p>Its stored resources newest first unless <code>order=asc</code>, paged by cursor.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the page, once received
     */
    public CompletableFuture<ResourcesListAsyncPage> list(final String idOrExternalId) {
        return list(idOrExternalId, ResourcesListOptions.none(), RequestOptions.none());
    }

    /**
     * List a customer's resources
     *
     * <p>Its stored resources newest first unless <code>order=asc</code>, paged by cursor.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<ResourcesListAsyncPage> list(
            final String idOrExternalId, final ResourcesListOptions options) {
        return list(idOrExternalId, options, RequestOptions.none());
    }

    /**
     * List a customer's resources
     *
     * <p>Its stored resources newest first unless <code>order=asc</code>, paged by cursor.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<ResourcesListAsyncPage> list(
            final String idOrExternalId, final RequestOptions requestOptions) {
        return list(idOrExternalId, ResourcesListOptions.none(), requestOptions);
    }

    /**
     * List a customer's resources
     *
     * <p>Its stored resources newest first unless <code>order=asc</code>, paged by cursor.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<ResourcesListAsyncPage> list(
            final String idOrExternalId,
            final ResourcesListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(idOrExternalId, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response -> pageOfList(response, idOrExternalId, options, requestOptions));
    }

    private ResourcesListAsyncPage pageOfList(
            ResourceList response,
            final String idOrExternalId,
            final ResourcesListOptions options,
            final RequestOptions requestOptions) {
        List<Resource> items = Resources.itemsOfList(response);
        String next = Resources.nextOfList(response, items, options.after().orElse(null));
        return new ResourcesListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                list(
                                        idOrExternalId,
                                        options.toBuilder().after(next).build(),
                                        requestOptions));
    }

    /**
     * Get a customer's resource
     *
     * <p>One of the customer's stored resources, by its type's code and its key value, archived or
     * not.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param type the {@code type} path parameter
     * @param key the {@code key} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Resource> retrieve(
            final String idOrExternalId, final String type, final String key) {
        return retrieve(idOrExternalId, type, key, RequestOptions.none());
    }

    /**
     * Get a customer's resource
     *
     * <p>One of the customer's stored resources, by its type's code and its key value, archived or
     * not.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param type the {@code type} path parameter
     * @param key the {@code key} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Resource> retrieve(
            final String idOrExternalId,
            final String type,
            final String key,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(idOrExternalId, type, key, requestOptions).sendAsync();
    }

    /**
     * Store a customer's resource
     *
     * <p>Creates the resource (<code>201</code>) or replaces its name and attributes (<code>200
     * </code>); its archive is unchanged. Up to 10,000 per customer and type.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param type the {@code type} path parameter
     * @param key the {@code key} path parameter
     * @param putResource the request body
     * @return the response body, once received
     */
    public CompletableFuture<Resource> update(
            final String idOrExternalId,
            final String type,
            final String key,
            final PutResource putResource) {
        return update(idOrExternalId, type, key, putResource, RequestOptions.none());
    }

    /**
     * Store a customer's resource
     *
     * <p>Creates the resource (<code>201</code>) or replaces its name and attributes (<code>200
     * </code>); its archive is unchanged. Up to 10,000 per customer and type.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param type the {@code type} path parameter
     * @param key the {@code key} path parameter
     * @param putResource the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Resource> update(
            final String idOrExternalId,
            final String type,
            final String key,
            final PutResource putResource,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(idOrExternalId, type, key, putResource, requestOptions)
                .sendAsync();
    }

    /**
     * Delete a customer's resource
     *
     * <p>Refused while a subscription (not aborted), a quote, a checkout session or an override,
     * current or past, names it: archive it instead.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param type the {@code type} path parameter
     * @param key the {@code key} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final String idOrExternalId, final String type, final String key) {
        return delete(idOrExternalId, type, key, RequestOptions.none());
    }

    /**
     * Delete a customer's resource
     *
     * <p>Refused while a subscription (not aborted), a quote, a checkout session or an override,
     * current or past, names it: archive it instead.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param type the {@code type} path parameter
     * @param key the {@code key} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final String idOrExternalId,
            final String type,
            final String key,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(idOrExternalId, type, key, requestOptions).sendAsync();
    }

    /**
     * Archive a customer's resource
     *
     * <p>It still resolves in checks, and what names it keeps working.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param type the {@code type} path parameter
     * @param key the {@code key} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Resource> archive(
            final String idOrExternalId, final String type, final String key) {
        return archive(
                idOrExternalId, type, key, ResourcesArchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Archive a customer's resource
     *
     * <p>It still resolves in checks, and what names it keeps working.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param type the {@code type} path parameter
     * @param key the {@code key} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Resource> archive(
            final String idOrExternalId,
            final String type,
            final String key,
            final ResourcesArchiveOptions options) {
        return archive(idOrExternalId, type, key, options, RequestOptions.none());
    }

    /**
     * Archive a customer's resource
     *
     * <p>It still resolves in checks, and what names it keeps working.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param type the {@code type} path parameter
     * @param key the {@code key} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Resource> archive(
            final String idOrExternalId,
            final String type,
            final String key,
            final RequestOptions requestOptions) {
        return archive(idOrExternalId, type, key, ResourcesArchiveOptions.none(), requestOptions);
    }

    /**
     * Archive a customer's resource
     *
     * <p>It still resolves in checks, and what names it keeps working.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param type the {@code type} path parameter
     * @param key the {@code key} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Resource> archive(
            final String idOrExternalId,
            final String type,
            final String key,
            final ResourcesArchiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeArchive(idOrExternalId, type, key, options, requestOptions).sendAsync();
    }

    /**
     * Unarchive a customer's resource
     *
     * <p>It can be named by new subscriptions, quotes, checkout sessions and overrides again.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param type the {@code type} path parameter
     * @param key the {@code key} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Resource> unarchive(
            final String idOrExternalId, final String type, final String key) {
        return unarchive(
                idOrExternalId, type, key, ResourcesUnarchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Unarchive a customer's resource
     *
     * <p>It can be named by new subscriptions, quotes, checkout sessions and overrides again.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param type the {@code type} path parameter
     * @param key the {@code key} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Resource> unarchive(
            final String idOrExternalId,
            final String type,
            final String key,
            final ResourcesUnarchiveOptions options) {
        return unarchive(idOrExternalId, type, key, options, RequestOptions.none());
    }

    /**
     * Unarchive a customer's resource
     *
     * <p>It can be named by new subscriptions, quotes, checkout sessions and overrides again.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param type the {@code type} path parameter
     * @param key the {@code key} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Resource> unarchive(
            final String idOrExternalId,
            final String type,
            final String key,
            final RequestOptions requestOptions) {
        return unarchive(
                idOrExternalId, type, key, ResourcesUnarchiveOptions.none(), requestOptions);
    }

    /**
     * Unarchive a customer's resource
     *
     * <p>It can be named by new subscriptions, quotes, checkout sessions and overrides again.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param type the {@code type} path parameter
     * @param key the {@code key} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Resource> unarchive(
            final String idOrExternalId,
            final String type,
            final String key,
            final ResourcesUnarchiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeUnarchive(idOrExternalId, type, key, options, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List a customer's resources
         *
         * <p>Its stored resources newest first unless <code>order=asc</code>, paged by cursor.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<ResourcesListAsyncPage>> list(
                final String idOrExternalId) {
            return list(idOrExternalId, ResourcesListOptions.none(), RequestOptions.none());
        }

        /**
         * List a customer's resources
         *
         * <p>Its stored resources newest first unless <code>order=asc</code>, paged by cursor.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<ResourcesListAsyncPage>> list(
                final String idOrExternalId, final ResourcesListOptions options) {
            return list(idOrExternalId, options, RequestOptions.none());
        }

        /**
         * List a customer's resources
         *
         * <p>Its stored resources newest first unless <code>order=asc</code>, paged by cursor.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<ResourcesListAsyncPage>> list(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return list(idOrExternalId, ResourcesListOptions.none(), requestOptions);
        }

        /**
         * List a customer's resources
         *
         * <p>Its stored resources newest first unless <code>order=asc</code>, paged by cursor.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<ResourcesListAsyncPage>> list(
                final String idOrExternalId,
                final ResourcesListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(idOrExternalId, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfList(
                                                    response.body(),
                                                    idOrExternalId,
                                                    options,
                                                    requestOptions)));
        }

        /**
         * Get a customer's resource
         *
         * <p>One of the customer's stored resources, by its type's code and its key value, archived
         * or not.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param type the {@code type} path parameter
         * @param key the {@code key} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Resource>> retrieve(
                final String idOrExternalId, final String type, final String key) {
            return retrieve(idOrExternalId, type, key, RequestOptions.none());
        }

        /**
         * Get a customer's resource
         *
         * <p>One of the customer's stored resources, by its type's code and its key value, archived
         * or not.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param type the {@code type} path parameter
         * @param key the {@code key} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Resource>> retrieve(
                final String idOrExternalId,
                final String type,
                final String key,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(idOrExternalId, type, key, requestOptions).sendRawAsync();
        }

        /**
         * Store a customer's resource
         *
         * <p>Creates the resource (<code>201</code>) or replaces its name and attributes (<code>200
         * </code>); its archive is unchanged. Up to 10,000 per customer and type.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param type the {@code type} path parameter
         * @param key the {@code key} path parameter
         * @param putResource the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Resource>> update(
                final String idOrExternalId,
                final String type,
                final String key,
                final PutResource putResource) {
            return update(idOrExternalId, type, key, putResource, RequestOptions.none());
        }

        /**
         * Store a customer's resource
         *
         * <p>Creates the resource (<code>201</code>) or replaces its name and attributes (<code>200
         * </code>); its archive is unchanged. Up to 10,000 per customer and type.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param type the {@code type} path parameter
         * @param key the {@code key} path parameter
         * @param putResource the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Resource>> update(
                final String idOrExternalId,
                final String type,
                final String key,
                final PutResource putResource,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(idOrExternalId, type, key, putResource, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Delete a customer's resource
         *
         * <p>Refused while a subscription (not aborted), a quote, a checkout session or an
         * override, current or past, names it: archive it instead.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param type the {@code type} path parameter
         * @param key the {@code key} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final String idOrExternalId, final String type, final String key) {
            return delete(idOrExternalId, type, key, RequestOptions.none());
        }

        /**
         * Delete a customer's resource
         *
         * <p>Refused while a subscription (not aborted), a quote, a checkout session or an
         * override, current or past, names it: archive it instead.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param type the {@code type} path parameter
         * @param key the {@code key} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final String idOrExternalId,
                final String type,
                final String key,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(idOrExternalId, type, key, requestOptions).sendRawAsync();
        }

        /**
         * Archive a customer's resource
         *
         * <p>It still resolves in checks, and what names it keeps working.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param type the {@code type} path parameter
         * @param key the {@code key} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Resource>> archive(
                final String idOrExternalId, final String type, final String key) {
            return archive(
                    idOrExternalId,
                    type,
                    key,
                    ResourcesArchiveOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Archive a customer's resource
         *
         * <p>It still resolves in checks, and what names it keeps working.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param type the {@code type} path parameter
         * @param key the {@code key} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Resource>> archive(
                final String idOrExternalId,
                final String type,
                final String key,
                final ResourcesArchiveOptions options) {
            return archive(idOrExternalId, type, key, options, RequestOptions.none());
        }

        /**
         * Archive a customer's resource
         *
         * <p>It still resolves in checks, and what names it keeps working.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param type the {@code type} path parameter
         * @param key the {@code key} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Resource>> archive(
                final String idOrExternalId,
                final String type,
                final String key,
                final RequestOptions requestOptions) {
            return archive(
                    idOrExternalId, type, key, ResourcesArchiveOptions.none(), requestOptions);
        }

        /**
         * Archive a customer's resource
         *
         * <p>It still resolves in checks, and what names it keeps working.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param type the {@code type} path parameter
         * @param key the {@code key} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Resource>> archive(
                final String idOrExternalId,
                final String type,
                final String key,
                final ResourcesArchiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeArchive(idOrExternalId, type, key, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Unarchive a customer's resource
         *
         * <p>It can be named by new subscriptions, quotes, checkout sessions and overrides again.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param type the {@code type} path parameter
         * @param key the {@code key} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Resource>> unarchive(
                final String idOrExternalId, final String type, final String key) {
            return unarchive(
                    idOrExternalId,
                    type,
                    key,
                    ResourcesUnarchiveOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Unarchive a customer's resource
         *
         * <p>It can be named by new subscriptions, quotes, checkout sessions and overrides again.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param type the {@code type} path parameter
         * @param key the {@code key} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Resource>> unarchive(
                final String idOrExternalId,
                final String type,
                final String key,
                final ResourcesUnarchiveOptions options) {
            return unarchive(idOrExternalId, type, key, options, RequestOptions.none());
        }

        /**
         * Unarchive a customer's resource
         *
         * <p>It can be named by new subscriptions, quotes, checkout sessions and overrides again.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param type the {@code type} path parameter
         * @param key the {@code key} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Resource>> unarchive(
                final String idOrExternalId,
                final String type,
                final String key,
                final RequestOptions requestOptions) {
            return unarchive(
                    idOrExternalId, type, key, ResourcesUnarchiveOptions.none(), requestOptions);
        }

        /**
         * Unarchive a customer's resource
         *
         * <p>It can be named by new subscriptions, quotes, checkout sessions and overrides again.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param type the {@code type} path parameter
         * @param key the {@code key} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Resource>> unarchive(
                final String idOrExternalId,
                final String type,
                final String key,
                final ResourcesUnarchiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeUnarchive(idOrExternalId, type, key, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
