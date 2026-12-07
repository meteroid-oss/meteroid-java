// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.CreateManagedQuantity;
import com.meteroid.models.ManagedQuantity;
import com.meteroid.models.ManagedQuantityList;
import com.meteroid.models.UpdateManagedQuantity;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code managed_quantities} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ManagedQuantitiesAsync {
    private final ManagedQuantities sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ManagedQuantitiesAsync(ManagedQuantities sync) {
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
     * List managed quantities
     *
     * <p>The tenant's managed quantities newest first unless <code>order=asc</code>, paged by
     * cursor. Archived ones are left out unless <code>include_archived</code>.
     *
     * @return the page, once received
     */
    public CompletableFuture<ManagedQuantitiesListAsyncPage> list() {
        return list(ManagedQuantitiesListOptions.none(), RequestOptions.none());
    }

    /**
     * List managed quantities
     *
     * <p>The tenant's managed quantities newest first unless <code>order=asc</code>, paged by
     * cursor. Archived ones are left out unless <code>include_archived</code>.
     *
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<ManagedQuantitiesListAsyncPage> list(
            final ManagedQuantitiesListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List managed quantities
     *
     * <p>The tenant's managed quantities newest first unless <code>order=asc</code>, paged by
     * cursor. Archived ones are left out unless <code>include_archived</code>.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<ManagedQuantitiesListAsyncPage> list(
            final RequestOptions requestOptions) {
        return list(ManagedQuantitiesListOptions.none(), requestOptions);
    }

    /**
     * List managed quantities
     *
     * <p>The tenant's managed quantities newest first unless <code>order=asc</code>, paged by
     * cursor. Archived ones are left out unless <code>include_archived</code>.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<ManagedQuantitiesListAsyncPage> list(
            final ManagedQuantitiesListOptions options, final RequestOptions requestOptions) {
        return sync.exchangeList(options, requestOptions)
                .sendAsync()
                .thenApply(response -> pageOfList(response, options, requestOptions));
    }

    private ManagedQuantitiesListAsyncPage pageOfList(
            ManagedQuantityList response,
            final ManagedQuantitiesListOptions options,
            final RequestOptions requestOptions) {
        List<ManagedQuantity> items = ManagedQuantities.itemsOfList(response);
        String next = ManagedQuantities.nextOfList(response, items, options.after().orElse(null));
        return new ManagedQuantitiesListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    /**
     * Create a managed quantity
     *
     * <p>A count charges can bill per unit of (seats), its code chosen: charges and subscriptions
     * name it by it. Each subscription sets its own starting count.
     *
     * @param createManagedQuantity the request body
     * @return the response body, once received
     */
    public CompletableFuture<ManagedQuantity> create(
            final CreateManagedQuantity createManagedQuantity) {
        return create(
                createManagedQuantity,
                ManagedQuantitiesCreateOptions.none(),
                RequestOptions.none());
    }

    /**
     * Create a managed quantity
     *
     * <p>A count charges can bill per unit of (seats), its code chosen: charges and subscriptions
     * name it by it. Each subscription sets its own starting count.
     *
     * @param createManagedQuantity the request body
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ManagedQuantity> create(
            final CreateManagedQuantity createManagedQuantity,
            final ManagedQuantitiesCreateOptions options) {
        return create(createManagedQuantity, options, RequestOptions.none());
    }

    /**
     * Create a managed quantity
     *
     * <p>A count charges can bill per unit of (seats), its code chosen: charges and subscriptions
     * name it by it. Each subscription sets its own starting count.
     *
     * @param createManagedQuantity the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ManagedQuantity> create(
            final CreateManagedQuantity createManagedQuantity,
            final RequestOptions requestOptions) {
        return create(createManagedQuantity, ManagedQuantitiesCreateOptions.none(), requestOptions);
    }

    /**
     * Create a managed quantity
     *
     * <p>A count charges can bill per unit of (seats), its code chosen: charges and subscriptions
     * name it by it. Each subscription sets its own starting count.
     *
     * @param createManagedQuantity the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ManagedQuantity> create(
            final CreateManagedQuantity createManagedQuantity,
            final ManagedQuantitiesCreateOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(createManagedQuantity, options, requestOptions).sendAsync();
    }

    /**
     * Get a managed quantity
     *
     * <p>By id or code, archived or not.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ManagedQuantity> retrieve(final String idOrCode) {
        return retrieve(idOrCode, RequestOptions.none());
    }

    /**
     * Get a managed quantity
     *
     * <p>By id or code, archived or not.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ManagedQuantity> retrieve(
            final String idOrCode, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(idOrCode, requestOptions).sendAsync();
    }

    /**
     * Update a managed quantity
     *
     * <p>A JSON merge patch of its name and when changes take effect; the code never changes. A new
     * <code>on_increase</code> or <code>on_decrease</code> applies to every subscription counting
     * it, from its next change.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updateManagedQuantity the request body
     * @return the response body, once received
     */
    public CompletableFuture<ManagedQuantity> update(
            final String idOrCode, final UpdateManagedQuantity updateManagedQuantity) {
        return update(idOrCode, updateManagedQuantity, RequestOptions.none());
    }

    /**
     * Update a managed quantity
     *
     * <p>A JSON merge patch of its name and when changes take effect; the code never changes. A new
     * <code>on_increase</code> or <code>on_decrease</code> applies to every subscription counting
     * it, from its next change.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updateManagedQuantity the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ManagedQuantity> update(
            final String idOrCode,
            final UpdateManagedQuantity updateManagedQuantity,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(idOrCode, updateManagedQuantity, requestOptions).sendAsync();
    }

    /**
     * Archive a managed quantity
     *
     * <p>Off the catalog for new charges (a plan draft, an add-on or a subscription's own charge
     * naming it is refused); the plans and subscriptions counting it keep billing, and a
     * subscription's count of it can still change.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ManagedQuantity> archive(final String idOrCode) {
        return archive(idOrCode, ManagedQuantitiesArchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Archive a managed quantity
     *
     * <p>Off the catalog for new charges (a plan draft, an add-on or a subscription's own charge
     * naming it is refused); the plans and subscriptions counting it keep billing, and a
     * subscription's count of it can still change.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ManagedQuantity> archive(
            final String idOrCode, final ManagedQuantitiesArchiveOptions options) {
        return archive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Archive a managed quantity
     *
     * <p>Off the catalog for new charges (a plan draft, an add-on or a subscription's own charge
     * naming it is refused); the plans and subscriptions counting it keep billing, and a
     * subscription's count of it can still change.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ManagedQuantity> archive(
            final String idOrCode, final RequestOptions requestOptions) {
        return archive(idOrCode, ManagedQuantitiesArchiveOptions.none(), requestOptions);
    }

    /**
     * Archive a managed quantity
     *
     * <p>Off the catalog for new charges (a plan draft, an add-on or a subscription's own charge
     * naming it is refused); the plans and subscriptions counting it keep billing, and a
     * subscription's count of it can still change.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ManagedQuantity> archive(
            final String idOrCode,
            final ManagedQuantitiesArchiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeArchive(idOrCode, options, requestOptions).sendAsync();
    }

    /**
     * Unarchive a managed quantity
     *
     * <p>New charges may count it again. Unarchiving a live quantity changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ManagedQuantity> unarchive(final String idOrCode) {
        return unarchive(idOrCode, ManagedQuantitiesUnarchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Unarchive a managed quantity
     *
     * <p>New charges may count it again. Unarchiving a live quantity changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ManagedQuantity> unarchive(
            final String idOrCode, final ManagedQuantitiesUnarchiveOptions options) {
        return unarchive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Unarchive a managed quantity
     *
     * <p>New charges may count it again. Unarchiving a live quantity changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ManagedQuantity> unarchive(
            final String idOrCode, final RequestOptions requestOptions) {
        return unarchive(idOrCode, ManagedQuantitiesUnarchiveOptions.none(), requestOptions);
    }

    /**
     * Unarchive a managed quantity
     *
     * <p>New charges may count it again. Unarchiving a live quantity changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ManagedQuantity> unarchive(
            final String idOrCode,
            final ManagedQuantitiesUnarchiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeUnarchive(idOrCode, options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List managed quantities
         *
         * <p>The tenant's managed quantities newest first unless <code>order=asc</code>, paged by
         * cursor. Archived ones are left out unless <code>include_archived</code>.
         *
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<ManagedQuantitiesListAsyncPage>> list() {
            return list(ManagedQuantitiesListOptions.none(), RequestOptions.none());
        }

        /**
         * List managed quantities
         *
         * <p>The tenant's managed quantities newest first unless <code>order=asc</code>, paged by
         * cursor. Archived ones are left out unless <code>include_archived</code>.
         *
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<ManagedQuantitiesListAsyncPage>> list(
                final ManagedQuantitiesListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List managed quantities
         *
         * <p>The tenant's managed quantities newest first unless <code>order=asc</code>, paged by
         * cursor. Archived ones are left out unless <code>include_archived</code>.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<ManagedQuantitiesListAsyncPage>> list(
                final RequestOptions requestOptions) {
            return list(ManagedQuantitiesListOptions.none(), requestOptions);
        }

        /**
         * List managed quantities
         *
         * <p>The tenant's managed quantities newest first unless <code>order=asc</code>, paged by
         * cursor. Archived ones are left out unless <code>include_archived</code>.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<ManagedQuantitiesListAsyncPage>> list(
                final ManagedQuantitiesListOptions options, final RequestOptions requestOptions) {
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
         * Create a managed quantity
         *
         * <p>A count charges can bill per unit of (seats), its code chosen: charges and
         * subscriptions name it by it. Each subscription sets its own starting count.
         *
         * @param createManagedQuantity the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedQuantity>> create(
                final CreateManagedQuantity createManagedQuantity) {
            return create(
                    createManagedQuantity,
                    ManagedQuantitiesCreateOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Create a managed quantity
         *
         * <p>A count charges can bill per unit of (seats), its code chosen: charges and
         * subscriptions name it by it. Each subscription sets its own starting count.
         *
         * @param createManagedQuantity the request body
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedQuantity>> create(
                final CreateManagedQuantity createManagedQuantity,
                final ManagedQuantitiesCreateOptions options) {
            return create(createManagedQuantity, options, RequestOptions.none());
        }

        /**
         * Create a managed quantity
         *
         * <p>A count charges can bill per unit of (seats), its code chosen: charges and
         * subscriptions name it by it. Each subscription sets its own starting count.
         *
         * @param createManagedQuantity the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedQuantity>> create(
                final CreateManagedQuantity createManagedQuantity,
                final RequestOptions requestOptions) {
            return create(
                    createManagedQuantity, ManagedQuantitiesCreateOptions.none(), requestOptions);
        }

        /**
         * Create a managed quantity
         *
         * <p>A count charges can bill per unit of (seats), its code chosen: charges and
         * subscriptions name it by it. Each subscription sets its own starting count.
         *
         * @param createManagedQuantity the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedQuantity>> create(
                final CreateManagedQuantity createManagedQuantity,
                final ManagedQuantitiesCreateOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(createManagedQuantity, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get a managed quantity
         *
         * <p>By id or code, archived or not.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedQuantity>> retrieve(final String idOrCode) {
            return retrieve(idOrCode, RequestOptions.none());
        }

        /**
         * Get a managed quantity
         *
         * <p>By id or code, archived or not.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedQuantity>> retrieve(
                final String idOrCode, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(idOrCode, requestOptions).sendRawAsync();
        }

        /**
         * Update a managed quantity
         *
         * <p>A JSON merge patch of its name and when changes take effect; the code never changes. A
         * new <code>on_increase</code> or <code>on_decrease</code> applies to every subscription
         * counting it, from its next change.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updateManagedQuantity the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedQuantity>> update(
                final String idOrCode, final UpdateManagedQuantity updateManagedQuantity) {
            return update(idOrCode, updateManagedQuantity, RequestOptions.none());
        }

        /**
         * Update a managed quantity
         *
         * <p>A JSON merge patch of its name and when changes take effect; the code never changes. A
         * new <code>on_increase</code> or <code>on_decrease</code> applies to every subscription
         * counting it, from its next change.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updateManagedQuantity the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedQuantity>> update(
                final String idOrCode,
                final UpdateManagedQuantity updateManagedQuantity,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(idOrCode, updateManagedQuantity, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Archive a managed quantity
         *
         * <p>Off the catalog for new charges (a plan draft, an add-on or a subscription's own
         * charge naming it is refused); the plans and subscriptions counting it keep billing, and a
         * subscription's count of it can still change.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedQuantity>> archive(final String idOrCode) {
            return archive(idOrCode, ManagedQuantitiesArchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Archive a managed quantity
         *
         * <p>Off the catalog for new charges (a plan draft, an add-on or a subscription's own
         * charge naming it is refused); the plans and subscriptions counting it keep billing, and a
         * subscription's count of it can still change.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedQuantity>> archive(
                final String idOrCode, final ManagedQuantitiesArchiveOptions options) {
            return archive(idOrCode, options, RequestOptions.none());
        }

        /**
         * Archive a managed quantity
         *
         * <p>Off the catalog for new charges (a plan draft, an add-on or a subscription's own
         * charge naming it is refused); the plans and subscriptions counting it keep billing, and a
         * subscription's count of it can still change.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedQuantity>> archive(
                final String idOrCode, final RequestOptions requestOptions) {
            return archive(idOrCode, ManagedQuantitiesArchiveOptions.none(), requestOptions);
        }

        /**
         * Archive a managed quantity
         *
         * <p>Off the catalog for new charges (a plan draft, an add-on or a subscription's own
         * charge naming it is refused); the plans and subscriptions counting it keep billing, and a
         * subscription's count of it can still change.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedQuantity>> archive(
                final String idOrCode,
                final ManagedQuantitiesArchiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeArchive(idOrCode, options, requestOptions).sendRawAsync();
        }

        /**
         * Unarchive a managed quantity
         *
         * <p>New charges may count it again. Unarchiving a live quantity changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedQuantity>> unarchive(final String idOrCode) {
            return unarchive(
                    idOrCode, ManagedQuantitiesUnarchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Unarchive a managed quantity
         *
         * <p>New charges may count it again. Unarchiving a live quantity changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedQuantity>> unarchive(
                final String idOrCode, final ManagedQuantitiesUnarchiveOptions options) {
            return unarchive(idOrCode, options, RequestOptions.none());
        }

        /**
         * Unarchive a managed quantity
         *
         * <p>New charges may count it again. Unarchiving a live quantity changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedQuantity>> unarchive(
                final String idOrCode, final RequestOptions requestOptions) {
            return unarchive(idOrCode, ManagedQuantitiesUnarchiveOptions.none(), requestOptions);
        }

        /**
         * Unarchive a managed quantity
         *
         * <p>New charges may count it again. Unarchiving a live quantity changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedQuantity>> unarchive(
                final String idOrCode,
                final ManagedQuantitiesUnarchiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeUnarchive(idOrCode, options, requestOptions).sendRawAsync();
        }
    }
}
