// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.CreateFeature;
import com.meteroid.models.Feature;
import com.meteroid.models.FeatureList;
import com.meteroid.models.UpdateFeature;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code features} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class FeaturesAsync {
    private final Features sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public FeaturesAsync(Features sync) {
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
     * List features
     *
     * <p>The tenant's features, newest first unless <code>order=asc</code>, paged by cursor: the
     * active and disabled ones, or those of <code>status</code> (<code>archived</code> to list the
     * archived ones).
     *
     * @return the page, once received
     */
    public CompletableFuture<FeaturesListAsyncPage> list() {
        return list(FeaturesListOptions.none(), RequestOptions.none());
    }

    /**
     * List features
     *
     * <p>The tenant's features, newest first unless <code>order=asc</code>, paged by cursor: the
     * active and disabled ones, or those of <code>status</code> (<code>archived</code> to list the
     * archived ones).
     *
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<FeaturesListAsyncPage> list(final FeaturesListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List features
     *
     * <p>The tenant's features, newest first unless <code>order=asc</code>, paged by cursor: the
     * active and disabled ones, or those of <code>status</code> (<code>archived</code> to list the
     * archived ones).
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<FeaturesListAsyncPage> list(final RequestOptions requestOptions) {
        return list(FeaturesListOptions.none(), requestOptions);
    }

    /**
     * List features
     *
     * <p>The tenant's features, newest first unless <code>order=asc</code>, paged by cursor: the
     * active and disabled ones, or those of <code>status</code> (<code>archived</code> to list the
     * archived ones).
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<FeaturesListAsyncPage> list(
            final FeaturesListOptions options, final RequestOptions requestOptions) {
        return sync.exchangeList(options, requestOptions)
                .sendAsync()
                .thenApply(response -> pageOfList(response, options, requestOptions));
    }

    private FeaturesListAsyncPage pageOfList(
            FeatureList response,
            final FeaturesListOptions options,
            final RequestOptions requestOptions) {
        List<Feature> items = Features.itemsOfList(response);
        String next = Features.nextOfList(response, items, options.after().orElse(null));
        return new FeaturesListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    /**
     * Create a feature
     *
     * <p>The feature, the managed quantity its limit counts per unit of and its default rows, in
     * one transaction.
     *
     * @param createFeature the request body
     * @return the response body, once received
     */
    public CompletableFuture<Feature> create(final CreateFeature createFeature) {
        return create(createFeature, FeaturesCreateOptions.none(), RequestOptions.none());
    }

    /**
     * Create a feature
     *
     * <p>The feature, the managed quantity its limit counts per unit of and its default rows, in
     * one transaction.
     *
     * @param createFeature the request body
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Feature> create(
            final CreateFeature createFeature, final FeaturesCreateOptions options) {
        return create(createFeature, options, RequestOptions.none());
    }

    /**
     * Create a feature
     *
     * <p>The feature, the managed quantity its limit counts per unit of and its default rows, in
     * one transaction.
     *
     * @param createFeature the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Feature> create(
            final CreateFeature createFeature, final RequestOptions requestOptions) {
        return create(createFeature, FeaturesCreateOptions.none(), requestOptions);
    }

    /**
     * Create a feature
     *
     * <p>The feature, the managed quantity its limit counts per unit of and its default rows, in
     * one transaction.
     *
     * @param createFeature the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Feature> create(
            final CreateFeature createFeature,
            final FeaturesCreateOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(createFeature, options, requestOptions).sendAsync();
    }

    /**
     * Get a feature
     *
     * <p>By id, or by code: the live feature holding it, else the archived one that had it.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Feature> retrieve(final String idOrCode) {
        return retrieve(idOrCode, RequestOptions.none());
    }

    /**
     * Get a feature
     *
     * <p>By id, or by code: the live feature holding it, else the archived one that had it.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Feature> retrieve(
            final String idOrCode, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(idOrCode, requestOptions).sendAsync();
    }

    /**
     * Update a feature
     *
     * <p>A JSON merge patch of the feature as written, its fields, its quantity and its defaults in
     * one transaction. Its type, value type, counting and metric are fixed (<code>422 invalid
     * </code> when sent otherwise); an option a row still holds cannot be removed; <code>
     * applies_per</code> changes only while the feature has no rows.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updateFeature the request body
     * @return the response body, once received
     */
    public CompletableFuture<Feature> update(
            final String idOrCode, final UpdateFeature updateFeature) {
        return update(idOrCode, updateFeature, RequestOptions.none());
    }

    /**
     * Update a feature
     *
     * <p>A JSON merge patch of the feature as written, its fields, its quantity and its defaults in
     * one transaction. Its type, value type, counting and metric are fixed (<code>422 invalid
     * </code> when sent otherwise); an option a row still holds cannot be removed; <code>
     * applies_per</code> changes only while the feature has no rows.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updateFeature the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Feature> update(
            final String idOrCode,
            final UpdateFeature updateFeature,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(idOrCode, updateFeature, requestOptions).sendAsync();
    }

    /**
     * Archive a feature
     *
     * <p>It entitles no one, its code is free for a new feature, and it and its rows are hidden
     * until it is unarchived. Archiving an archived feature changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Feature> archive(final String idOrCode) {
        return archive(idOrCode, FeaturesArchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Archive a feature
     *
     * <p>It entitles no one, its code is free for a new feature, and it and its rows are hidden
     * until it is unarchived. Archiving an archived feature changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Feature> archive(
            final String idOrCode, final FeaturesArchiveOptions options) {
        return archive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Archive a feature
     *
     * <p>It entitles no one, its code is free for a new feature, and it and its rows are hidden
     * until it is unarchived. Archiving an archived feature changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Feature> archive(
            final String idOrCode, final RequestOptions requestOptions) {
        return archive(idOrCode, FeaturesArchiveOptions.none(), requestOptions);
    }

    /**
     * Archive a feature
     *
     * <p>It entitles no one, its code is free for a new feature, and it and its rows are hidden
     * until it is unarchived. Archiving an archived feature changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Feature> archive(
            final String idOrCode,
            final FeaturesArchiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeArchive(idOrCode, options, requestOptions).sendAsync();
    }

    /**
     * Disable a feature
     *
     * <p>It entitles no one; its rows and code stay. Disabling a disabled feature changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Feature> disable(final String idOrCode) {
        return disable(idOrCode, FeaturesDisableOptions.none(), RequestOptions.none());
    }

    /**
     * Disable a feature
     *
     * <p>It entitles no one; its rows and code stay. Disabling a disabled feature changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Feature> disable(
            final String idOrCode, final FeaturesDisableOptions options) {
        return disable(idOrCode, options, RequestOptions.none());
    }

    /**
     * Disable a feature
     *
     * <p>It entitles no one; its rows and code stay. Disabling a disabled feature changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Feature> disable(
            final String idOrCode, final RequestOptions requestOptions) {
        return disable(idOrCode, FeaturesDisableOptions.none(), requestOptions);
    }

    /**
     * Disable a feature
     *
     * <p>It entitles no one; its rows and code stay. Disabling a disabled feature changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Feature> disable(
            final String idOrCode,
            final FeaturesDisableOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeDisable(idOrCode, options, requestOptions).sendAsync();
    }

    /**
     * Enable a feature
     *
     * <p>A disabled feature entitles again. Enabling an active feature changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Feature> enable(final String idOrCode) {
        return enable(idOrCode, FeaturesEnableOptions.none(), RequestOptions.none());
    }

    /**
     * Enable a feature
     *
     * <p>A disabled feature entitles again. Enabling an active feature changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Feature> enable(
            final String idOrCode, final FeaturesEnableOptions options) {
        return enable(idOrCode, options, RequestOptions.none());
    }

    /**
     * Enable a feature
     *
     * <p>A disabled feature entitles again. Enabling an active feature changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Feature> enable(
            final String idOrCode, final RequestOptions requestOptions) {
        return enable(idOrCode, FeaturesEnableOptions.none(), requestOptions);
    }

    /**
     * Enable a feature
     *
     * <p>A disabled feature entitles again. Enabling an active feature changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Feature> enable(
            final String idOrCode,
            final FeaturesEnableOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeEnable(idOrCode, options, requestOptions).sendAsync();
    }

    /**
     * Unarchive a feature
     *
     * <p>Active again with its rows. By id, or by the code it had; <code>409 code_taken</code>
     * while a live feature holds that code. Unarchiving a feature not archived changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Feature> unarchive(final String idOrCode) {
        return unarchive(idOrCode, FeaturesUnarchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Unarchive a feature
     *
     * <p>Active again with its rows. By id, or by the code it had; <code>409 code_taken</code>
     * while a live feature holds that code. Unarchiving a feature not archived changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Feature> unarchive(
            final String idOrCode, final FeaturesUnarchiveOptions options) {
        return unarchive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Unarchive a feature
     *
     * <p>Active again with its rows. By id, or by the code it had; <code>409 code_taken</code>
     * while a live feature holds that code. Unarchiving a feature not archived changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Feature> unarchive(
            final String idOrCode, final RequestOptions requestOptions) {
        return unarchive(idOrCode, FeaturesUnarchiveOptions.none(), requestOptions);
    }

    /**
     * Unarchive a feature
     *
     * <p>Active again with its rows. By id, or by the code it had; <code>409 code_taken</code>
     * while a live feature holds that code. Unarchiving a feature not archived changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Feature> unarchive(
            final String idOrCode,
            final FeaturesUnarchiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeUnarchive(idOrCode, options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List features
         *
         * <p>The tenant's features, newest first unless <code>order=asc</code>, paged by cursor:
         * the active and disabled ones, or those of <code>status</code> (<code>archived</code> to
         * list the archived ones).
         *
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<FeaturesListAsyncPage>> list() {
            return list(FeaturesListOptions.none(), RequestOptions.none());
        }

        /**
         * List features
         *
         * <p>The tenant's features, newest first unless <code>order=asc</code>, paged by cursor:
         * the active and disabled ones, or those of <code>status</code> (<code>archived</code> to
         * list the archived ones).
         *
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<FeaturesListAsyncPage>> list(
                final FeaturesListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List features
         *
         * <p>The tenant's features, newest first unless <code>order=asc</code>, paged by cursor:
         * the active and disabled ones, or those of <code>status</code> (<code>archived</code> to
         * list the archived ones).
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<FeaturesListAsyncPage>> list(
                final RequestOptions requestOptions) {
            return list(FeaturesListOptions.none(), requestOptions);
        }

        /**
         * List features
         *
         * <p>The tenant's features, newest first unless <code>order=asc</code>, paged by cursor:
         * the active and disabled ones, or those of <code>status</code> (<code>archived</code> to
         * list the archived ones).
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<FeaturesListAsyncPage>> list(
                final FeaturesListOptions options, final RequestOptions requestOptions) {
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
         * Create a feature
         *
         * <p>The feature, the managed quantity its limit counts per unit of and its default rows,
         * in one transaction.
         *
         * @param createFeature the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Feature>> create(final CreateFeature createFeature) {
            return create(createFeature, FeaturesCreateOptions.none(), RequestOptions.none());
        }

        /**
         * Create a feature
         *
         * <p>The feature, the managed quantity its limit counts per unit of and its default rows,
         * in one transaction.
         *
         * @param createFeature the request body
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Feature>> create(
                final CreateFeature createFeature, final FeaturesCreateOptions options) {
            return create(createFeature, options, RequestOptions.none());
        }

        /**
         * Create a feature
         *
         * <p>The feature, the managed quantity its limit counts per unit of and its default rows,
         * in one transaction.
         *
         * @param createFeature the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Feature>> create(
                final CreateFeature createFeature, final RequestOptions requestOptions) {
            return create(createFeature, FeaturesCreateOptions.none(), requestOptions);
        }

        /**
         * Create a feature
         *
         * <p>The feature, the managed quantity its limit counts per unit of and its default rows,
         * in one transaction.
         *
         * @param createFeature the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Feature>> create(
                final CreateFeature createFeature,
                final FeaturesCreateOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(createFeature, options, requestOptions).sendRawAsync();
        }

        /**
         * Get a feature
         *
         * <p>By id, or by code: the live feature holding it, else the archived one that had it.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Feature>> retrieve(final String idOrCode) {
            return retrieve(idOrCode, RequestOptions.none());
        }

        /**
         * Get a feature
         *
         * <p>By id, or by code: the live feature holding it, else the archived one that had it.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Feature>> retrieve(
                final String idOrCode, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(idOrCode, requestOptions).sendRawAsync();
        }

        /**
         * Update a feature
         *
         * <p>A JSON merge patch of the feature as written, its fields, its quantity and its
         * defaults in one transaction. Its type, value type, counting and metric are fixed (<code>
         * 422 invalid</code> when sent otherwise); an option a row still holds cannot be removed;
         * <code>applies_per</code> changes only while the feature has no rows.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updateFeature the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Feature>> update(
                final String idOrCode, final UpdateFeature updateFeature) {
            return update(idOrCode, updateFeature, RequestOptions.none());
        }

        /**
         * Update a feature
         *
         * <p>A JSON merge patch of the feature as written, its fields, its quantity and its
         * defaults in one transaction. Its type, value type, counting and metric are fixed (<code>
         * 422 invalid</code> when sent otherwise); an option a row still holds cannot be removed;
         * <code>applies_per</code> changes only while the feature has no rows.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updateFeature the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Feature>> update(
                final String idOrCode,
                final UpdateFeature updateFeature,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(idOrCode, updateFeature, requestOptions).sendRawAsync();
        }

        /**
         * Archive a feature
         *
         * <p>It entitles no one, its code is free for a new feature, and it and its rows are hidden
         * until it is unarchived. Archiving an archived feature changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Feature>> archive(final String idOrCode) {
            return archive(idOrCode, FeaturesArchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Archive a feature
         *
         * <p>It entitles no one, its code is free for a new feature, and it and its rows are hidden
         * until it is unarchived. Archiving an archived feature changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Feature>> archive(
                final String idOrCode, final FeaturesArchiveOptions options) {
            return archive(idOrCode, options, RequestOptions.none());
        }

        /**
         * Archive a feature
         *
         * <p>It entitles no one, its code is free for a new feature, and it and its rows are hidden
         * until it is unarchived. Archiving an archived feature changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Feature>> archive(
                final String idOrCode, final RequestOptions requestOptions) {
            return archive(idOrCode, FeaturesArchiveOptions.none(), requestOptions);
        }

        /**
         * Archive a feature
         *
         * <p>It entitles no one, its code is free for a new feature, and it and its rows are hidden
         * until it is unarchived. Archiving an archived feature changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Feature>> archive(
                final String idOrCode,
                final FeaturesArchiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeArchive(idOrCode, options, requestOptions).sendRawAsync();
        }

        /**
         * Disable a feature
         *
         * <p>It entitles no one; its rows and code stay. Disabling a disabled feature changes
         * nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Feature>> disable(final String idOrCode) {
            return disable(idOrCode, FeaturesDisableOptions.none(), RequestOptions.none());
        }

        /**
         * Disable a feature
         *
         * <p>It entitles no one; its rows and code stay. Disabling a disabled feature changes
         * nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Feature>> disable(
                final String idOrCode, final FeaturesDisableOptions options) {
            return disable(idOrCode, options, RequestOptions.none());
        }

        /**
         * Disable a feature
         *
         * <p>It entitles no one; its rows and code stay. Disabling a disabled feature changes
         * nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Feature>> disable(
                final String idOrCode, final RequestOptions requestOptions) {
            return disable(idOrCode, FeaturesDisableOptions.none(), requestOptions);
        }

        /**
         * Disable a feature
         *
         * <p>It entitles no one; its rows and code stay. Disabling a disabled feature changes
         * nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Feature>> disable(
                final String idOrCode,
                final FeaturesDisableOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeDisable(idOrCode, options, requestOptions).sendRawAsync();
        }

        /**
         * Enable a feature
         *
         * <p>A disabled feature entitles again. Enabling an active feature changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Feature>> enable(final String idOrCode) {
            return enable(idOrCode, FeaturesEnableOptions.none(), RequestOptions.none());
        }

        /**
         * Enable a feature
         *
         * <p>A disabled feature entitles again. Enabling an active feature changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Feature>> enable(
                final String idOrCode, final FeaturesEnableOptions options) {
            return enable(idOrCode, options, RequestOptions.none());
        }

        /**
         * Enable a feature
         *
         * <p>A disabled feature entitles again. Enabling an active feature changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Feature>> enable(
                final String idOrCode, final RequestOptions requestOptions) {
            return enable(idOrCode, FeaturesEnableOptions.none(), requestOptions);
        }

        /**
         * Enable a feature
         *
         * <p>A disabled feature entitles again. Enabling an active feature changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Feature>> enable(
                final String idOrCode,
                final FeaturesEnableOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeEnable(idOrCode, options, requestOptions).sendRawAsync();
        }

        /**
         * Unarchive a feature
         *
         * <p>Active again with its rows. By id, or by the code it had; <code>409 code_taken</code>
         * while a live feature holds that code. Unarchiving a feature not archived changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Feature>> unarchive(final String idOrCode) {
            return unarchive(idOrCode, FeaturesUnarchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Unarchive a feature
         *
         * <p>Active again with its rows. By id, or by the code it had; <code>409 code_taken</code>
         * while a live feature holds that code. Unarchiving a feature not archived changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Feature>> unarchive(
                final String idOrCode, final FeaturesUnarchiveOptions options) {
            return unarchive(idOrCode, options, RequestOptions.none());
        }

        /**
         * Unarchive a feature
         *
         * <p>Active again with its rows. By id, or by the code it had; <code>409 code_taken</code>
         * while a live feature holds that code. Unarchiving a feature not archived changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Feature>> unarchive(
                final String idOrCode, final RequestOptions requestOptions) {
            return unarchive(idOrCode, FeaturesUnarchiveOptions.none(), requestOptions);
        }

        /**
         * Unarchive a feature
         *
         * <p>Active again with its rows. By id, or by the code it had; <code>409 code_taken</code>
         * while a live feature holds that code. Unarchiving a feature not archived changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Feature>> unarchive(
                final String idOrCode,
                final FeaturesUnarchiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeUnarchive(idOrCode, options, requestOptions).sendRawAsync();
        }
    }
}
