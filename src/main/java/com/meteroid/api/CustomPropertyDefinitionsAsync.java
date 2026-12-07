// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.CreateCustomPropertyDefinition;
import com.meteroid.models.CustomPropertyDefinition;
import com.meteroid.models.CustomPropertyDefinitionList;
import com.meteroid.models.UpdateCustomPropertyDefinition;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code custom_property_definitions} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class CustomPropertyDefinitionsAsync {
    private final CustomPropertyDefinitions sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public CustomPropertyDefinitionsAsync(CustomPropertyDefinitions sync) {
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
     * List custom property definitions
     *
     * <p>The tenant's definitions newest first unless <code>order=asc</code>, paged by cursor;
     * archived ones left out unless asked.
     *
     * @return the page, once received
     */
    public CompletableFuture<CustomPropertyDefinitionsListAsyncPage> list() {
        return list(CustomPropertyDefinitionsListOptions.none(), RequestOptions.none());
    }

    /**
     * List custom property definitions
     *
     * <p>The tenant's definitions newest first unless <code>order=asc</code>, paged by cursor;
     * archived ones left out unless asked.
     *
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<CustomPropertyDefinitionsListAsyncPage> list(
            final CustomPropertyDefinitionsListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List custom property definitions
     *
     * <p>The tenant's definitions newest first unless <code>order=asc</code>, paged by cursor;
     * archived ones left out unless asked.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<CustomPropertyDefinitionsListAsyncPage> list(
            final RequestOptions requestOptions) {
        return list(CustomPropertyDefinitionsListOptions.none(), requestOptions);
    }

    /**
     * List custom property definitions
     *
     * <p>The tenant's definitions newest first unless <code>order=asc</code>, paged by cursor;
     * archived ones left out unless asked.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<CustomPropertyDefinitionsListAsyncPage> list(
            final CustomPropertyDefinitionsListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(options, requestOptions)
                .sendAsync()
                .thenApply(response -> pageOfList(response, options, requestOptions));
    }

    private CustomPropertyDefinitionsListAsyncPage pageOfList(
            CustomPropertyDefinitionList response,
            final CustomPropertyDefinitionsListOptions options,
            final RequestOptions requestOptions) {
        List<CustomPropertyDefinition> items = CustomPropertyDefinitions.itemsOfList(response);
        String next =
                CustomPropertyDefinitions.nextOfList(response, items, options.after().orElse(null));
        return new CustomPropertyDefinitionsListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    /**
     * Create a custom property definition
     *
     * <p>Plan feature.
     *
     * <p>Its key is unique among the live definitions of its entity type; the key, the entity type
     * and the type never change.
     *
     * @param createCustomPropertyDefinition the request body
     * @return the response body, once received
     */
    public CompletableFuture<CustomPropertyDefinition> create(
            final CreateCustomPropertyDefinition createCustomPropertyDefinition) {
        return create(
                createCustomPropertyDefinition,
                CustomPropertyDefinitionsCreateOptions.none(),
                RequestOptions.none());
    }

    /**
     * Create a custom property definition
     *
     * <p>Plan feature.
     *
     * <p>Its key is unique among the live definitions of its entity type; the key, the entity type
     * and the type never change.
     *
     * @param createCustomPropertyDefinition the request body
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<CustomPropertyDefinition> create(
            final CreateCustomPropertyDefinition createCustomPropertyDefinition,
            final CustomPropertyDefinitionsCreateOptions options) {
        return create(createCustomPropertyDefinition, options, RequestOptions.none());
    }

    /**
     * Create a custom property definition
     *
     * <p>Plan feature.
     *
     * <p>Its key is unique among the live definitions of its entity type; the key, the entity type
     * and the type never change.
     *
     * @param createCustomPropertyDefinition the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CustomPropertyDefinition> create(
            final CreateCustomPropertyDefinition createCustomPropertyDefinition,
            final RequestOptions requestOptions) {
        return create(
                createCustomPropertyDefinition,
                CustomPropertyDefinitionsCreateOptions.none(),
                requestOptions);
    }

    /**
     * Create a custom property definition
     *
     * <p>Plan feature.
     *
     * <p>Its key is unique among the live definitions of its entity type; the key, the entity type
     * and the type never change.
     *
     * @param createCustomPropertyDefinition the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CustomPropertyDefinition> create(
            final CreateCustomPropertyDefinition createCustomPropertyDefinition,
            final CustomPropertyDefinitionsCreateOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(createCustomPropertyDefinition, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get a custom property definition
     *
     * <p>By id; an archived one too.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CustomPropertyDefinition> retrieve(final String id) {
        return retrieve(id, RequestOptions.none());
    }

    /**
     * Get a custom property definition
     *
     * <p>By id; an archived one too.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CustomPropertyDefinition> retrieve(
            final String id, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(id, requestOptions).sendAsync();
    }

    /**
     * Update a custom property definition
     *
     * <p>Plan feature.
     *
     * <p>A merge patch of its name, description, config, <code>required</code>, default value and
     * display order.
     *
     * @param id the {@code id} path parameter
     * @param updateCustomPropertyDefinition the request body
     * @return the response body, once received
     */
    public CompletableFuture<CustomPropertyDefinition> update(
            final String id, final UpdateCustomPropertyDefinition updateCustomPropertyDefinition) {
        return update(id, updateCustomPropertyDefinition, RequestOptions.none());
    }

    /**
     * Update a custom property definition
     *
     * <p>Plan feature.
     *
     * <p>A merge patch of its name, description, config, <code>required</code>, default value and
     * display order.
     *
     * @param id the {@code id} path parameter
     * @param updateCustomPropertyDefinition the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CustomPropertyDefinition> update(
            final String id,
            final UpdateCustomPropertyDefinition updateCustomPropertyDefinition,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(id, updateCustomPropertyDefinition, requestOptions).sendAsync();
    }

    /**
     * Archive a custom property definition
     *
     * <p>Plan feature.
     *
     * <p>It is no longer checked on writes and its key is free for a new definition; the values
     * resources hold under it are kept. Archiving an archived definition changes nothing.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CustomPropertyDefinition> archive(final String id) {
        return archive(id, CustomPropertyDefinitionsArchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Archive a custom property definition
     *
     * <p>Plan feature.
     *
     * <p>It is no longer checked on writes and its key is free for a new definition; the values
     * resources hold under it are kept. Archiving an archived definition changes nothing.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<CustomPropertyDefinition> archive(
            final String id, final CustomPropertyDefinitionsArchiveOptions options) {
        return archive(id, options, RequestOptions.none());
    }

    /**
     * Archive a custom property definition
     *
     * <p>Plan feature.
     *
     * <p>It is no longer checked on writes and its key is free for a new definition; the values
     * resources hold under it are kept. Archiving an archived definition changes nothing.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CustomPropertyDefinition> archive(
            final String id, final RequestOptions requestOptions) {
        return archive(id, CustomPropertyDefinitionsArchiveOptions.none(), requestOptions);
    }

    /**
     * Archive a custom property definition
     *
     * <p>Plan feature.
     *
     * <p>It is no longer checked on writes and its key is free for a new definition; the values
     * resources hold under it are kept. Archiving an archived definition changes nothing.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CustomPropertyDefinition> archive(
            final String id,
            final CustomPropertyDefinitionsArchiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeArchive(id, options, requestOptions).sendAsync();
    }

    /**
     * Restore an archived custom property definition
     *
     * <p>Plan feature.
     *
     * <p>Checked on writes again. Refused while another live definition of its entity type holds
     * its key. Restoring a live definition changes nothing.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CustomPropertyDefinition> unarchive(final String id) {
        return unarchive(
                id, CustomPropertyDefinitionsUnarchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Restore an archived custom property definition
     *
     * <p>Plan feature.
     *
     * <p>Checked on writes again. Refused while another live definition of its entity type holds
     * its key. Restoring a live definition changes nothing.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<CustomPropertyDefinition> unarchive(
            final String id, final CustomPropertyDefinitionsUnarchiveOptions options) {
        return unarchive(id, options, RequestOptions.none());
    }

    /**
     * Restore an archived custom property definition
     *
     * <p>Plan feature.
     *
     * <p>Checked on writes again. Refused while another live definition of its entity type holds
     * its key. Restoring a live definition changes nothing.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CustomPropertyDefinition> unarchive(
            final String id, final RequestOptions requestOptions) {
        return unarchive(id, CustomPropertyDefinitionsUnarchiveOptions.none(), requestOptions);
    }

    /**
     * Restore an archived custom property definition
     *
     * <p>Plan feature.
     *
     * <p>Checked on writes again. Refused while another live definition of its entity type holds
     * its key. Restoring a live definition changes nothing.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CustomPropertyDefinition> unarchive(
            final String id,
            final CustomPropertyDefinitionsUnarchiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeUnarchive(id, options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List custom property definitions
         *
         * <p>The tenant's definitions newest first unless <code>order=asc</code>, paged by cursor;
         * archived ones left out unless asked.
         *
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CustomPropertyDefinitionsListAsyncPage>> list() {
            return list(CustomPropertyDefinitionsListOptions.none(), RequestOptions.none());
        }

        /**
         * List custom property definitions
         *
         * <p>The tenant's definitions newest first unless <code>order=asc</code>, paged by cursor;
         * archived ones left out unless asked.
         *
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CustomPropertyDefinitionsListAsyncPage>> list(
                final CustomPropertyDefinitionsListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List custom property definitions
         *
         * <p>The tenant's definitions newest first unless <code>order=asc</code>, paged by cursor;
         * archived ones left out unless asked.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CustomPropertyDefinitionsListAsyncPage>> list(
                final RequestOptions requestOptions) {
            return list(CustomPropertyDefinitionsListOptions.none(), requestOptions);
        }

        /**
         * List custom property definitions
         *
         * <p>The tenant's definitions newest first unless <code>order=asc</code>, paged by cursor;
         * archived ones left out unless asked.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CustomPropertyDefinitionsListAsyncPage>> list(
                final CustomPropertyDefinitionsListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfList(response.body(), options, requestOptions)));
        }

        /**
         * Create a custom property definition
         *
         * <p>Plan feature.
         *
         * <p>Its key is unique among the live definitions of its entity type; the key, the entity
         * type and the type never change.
         *
         * @param createCustomPropertyDefinition the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomPropertyDefinition>> create(
                final CreateCustomPropertyDefinition createCustomPropertyDefinition) {
            return create(
                    createCustomPropertyDefinition,
                    CustomPropertyDefinitionsCreateOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Create a custom property definition
         *
         * <p>Plan feature.
         *
         * <p>Its key is unique among the live definitions of its entity type; the key, the entity
         * type and the type never change.
         *
         * @param createCustomPropertyDefinition the request body
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomPropertyDefinition>> create(
                final CreateCustomPropertyDefinition createCustomPropertyDefinition,
                final CustomPropertyDefinitionsCreateOptions options) {
            return create(createCustomPropertyDefinition, options, RequestOptions.none());
        }

        /**
         * Create a custom property definition
         *
         * <p>Plan feature.
         *
         * <p>Its key is unique among the live definitions of its entity type; the key, the entity
         * type and the type never change.
         *
         * @param createCustomPropertyDefinition the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomPropertyDefinition>> create(
                final CreateCustomPropertyDefinition createCustomPropertyDefinition,
                final RequestOptions requestOptions) {
            return create(
                    createCustomPropertyDefinition,
                    CustomPropertyDefinitionsCreateOptions.none(),
                    requestOptions);
        }

        /**
         * Create a custom property definition
         *
         * <p>Plan feature.
         *
         * <p>Its key is unique among the live definitions of its entity type; the key, the entity
         * type and the type never change.
         *
         * @param createCustomPropertyDefinition the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomPropertyDefinition>> create(
                final CreateCustomPropertyDefinition createCustomPropertyDefinition,
                final CustomPropertyDefinitionsCreateOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(createCustomPropertyDefinition, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get a custom property definition
         *
         * <p>By id; an archived one too.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomPropertyDefinition>> retrieve(final String id) {
            return retrieve(id, RequestOptions.none());
        }

        /**
         * Get a custom property definition
         *
         * <p>By id; an archived one too.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomPropertyDefinition>> retrieve(
                final String id, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(id, requestOptions).sendRawAsync();
        }

        /**
         * Update a custom property definition
         *
         * <p>Plan feature.
         *
         * <p>A merge patch of its name, description, config, <code>required</code>, default value
         * and display order.
         *
         * @param id the {@code id} path parameter
         * @param updateCustomPropertyDefinition the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomPropertyDefinition>> update(
                final String id,
                final UpdateCustomPropertyDefinition updateCustomPropertyDefinition) {
            return update(id, updateCustomPropertyDefinition, RequestOptions.none());
        }

        /**
         * Update a custom property definition
         *
         * <p>Plan feature.
         *
         * <p>A merge patch of its name, description, config, <code>required</code>, default value
         * and display order.
         *
         * @param id the {@code id} path parameter
         * @param updateCustomPropertyDefinition the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomPropertyDefinition>> update(
                final String id,
                final UpdateCustomPropertyDefinition updateCustomPropertyDefinition,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(id, updateCustomPropertyDefinition, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Archive a custom property definition
         *
         * <p>Plan feature.
         *
         * <p>It is no longer checked on writes and its key is free for a new definition; the values
         * resources hold under it are kept. Archiving an archived definition changes nothing.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomPropertyDefinition>> archive(final String id) {
            return archive(
                    id, CustomPropertyDefinitionsArchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Archive a custom property definition
         *
         * <p>Plan feature.
         *
         * <p>It is no longer checked on writes and its key is free for a new definition; the values
         * resources hold under it are kept. Archiving an archived definition changes nothing.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomPropertyDefinition>> archive(
                final String id, final CustomPropertyDefinitionsArchiveOptions options) {
            return archive(id, options, RequestOptions.none());
        }

        /**
         * Archive a custom property definition
         *
         * <p>Plan feature.
         *
         * <p>It is no longer checked on writes and its key is free for a new definition; the values
         * resources hold under it are kept. Archiving an archived definition changes nothing.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomPropertyDefinition>> archive(
                final String id, final RequestOptions requestOptions) {
            return archive(id, CustomPropertyDefinitionsArchiveOptions.none(), requestOptions);
        }

        /**
         * Archive a custom property definition
         *
         * <p>Plan feature.
         *
         * <p>It is no longer checked on writes and its key is free for a new definition; the values
         * resources hold under it are kept. Archiving an archived definition changes nothing.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomPropertyDefinition>> archive(
                final String id,
                final CustomPropertyDefinitionsArchiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeArchive(id, options, requestOptions).sendRawAsync();
        }

        /**
         * Restore an archived custom property definition
         *
         * <p>Plan feature.
         *
         * <p>Checked on writes again. Refused while another live definition of its entity type
         * holds its key. Restoring a live definition changes nothing.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomPropertyDefinition>> unarchive(final String id) {
            return unarchive(
                    id, CustomPropertyDefinitionsUnarchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Restore an archived custom property definition
         *
         * <p>Plan feature.
         *
         * <p>Checked on writes again. Refused while another live definition of its entity type
         * holds its key. Restoring a live definition changes nothing.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomPropertyDefinition>> unarchive(
                final String id, final CustomPropertyDefinitionsUnarchiveOptions options) {
            return unarchive(id, options, RequestOptions.none());
        }

        /**
         * Restore an archived custom property definition
         *
         * <p>Plan feature.
         *
         * <p>Checked on writes again. Refused while another live definition of its entity type
         * holds its key. Restoring a live definition changes nothing.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomPropertyDefinition>> unarchive(
                final String id, final RequestOptions requestOptions) {
            return unarchive(id, CustomPropertyDefinitionsUnarchiveOptions.none(), requestOptions);
        }

        /**
         * Restore an archived custom property definition
         *
         * <p>Plan feature.
         *
         * <p>Checked on writes again. Refused while another live definition of its entity type
         * holds its key. Restoring a live definition changes nothing.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomPropertyDefinition>> unarchive(
                final String id,
                final CustomPropertyDefinitionsUnarchiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeUnarchive(id, options, requestOptions).sendRawAsync();
        }
    }
}
