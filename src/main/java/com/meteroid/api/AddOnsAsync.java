// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.AddOn;
import com.meteroid.models.AddOnList;
import com.meteroid.models.CreateAddOn;
import com.meteroid.models.UpdateAddOn;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code add_ons} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class AddOnsAsync {
    private final AddOns sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AddOnsAsync(AddOns sync) {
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
     * List add-ons
     *
     * <p>The tenant's add-ons newest first unless <code>order=asc</code>, paged by cursor, each
     * with its charge and what it grants. Archived ones are left out unless <code>include_archived
     * </code>.
     *
     * @return the page, once received
     */
    public CompletableFuture<AddOnsListAsyncPage> list() {
        return list(AddOnsListOptions.none(), RequestOptions.none());
    }

    /**
     * List add-ons
     *
     * <p>The tenant's add-ons newest first unless <code>order=asc</code>, paged by cursor, each
     * with its charge and what it grants. Archived ones are left out unless <code>include_archived
     * </code>.
     *
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<AddOnsListAsyncPage> list(final AddOnsListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List add-ons
     *
     * <p>The tenant's add-ons newest first unless <code>order=asc</code>, paged by cursor, each
     * with its charge and what it grants. Archived ones are left out unless <code>include_archived
     * </code>.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<AddOnsListAsyncPage> list(final RequestOptions requestOptions) {
        return list(AddOnsListOptions.none(), requestOptions);
    }

    /**
     * List add-ons
     *
     * <p>The tenant's add-ons newest first unless <code>order=asc</code>, paged by cursor, each
     * with its charge and what it grants. Archived ones are left out unless <code>include_archived
     * </code>.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<AddOnsListAsyncPage> list(
            final AddOnsListOptions options, final RequestOptions requestOptions) {
        return sync.exchangeList(options, requestOptions)
                .sendAsync()
                .thenApply(response -> pageOfList(response, options, requestOptions));
    }

    private AddOnsListAsyncPage pageOfList(
            AddOnList response,
            final AddOnsListOptions options,
            final RequestOptions requestOptions) {
        List<AddOn> items = AddOns.itemsOfList(response);
        String next = AddOns.nextOfList(response, items, options.after().orElse(null));
        return new AddOnsListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    /**
     * Create an add-on
     *
     * <p>A priced charge of an existing product, sold beside plans whose versions offer it. Its
     * prices are per currency and cadence, each <code>*</code> (an add-on has no options); a charge
     * without a quantity, a preset or a price is refused.
     *
     * @param createAddOn the request body
     * @return the response body, once received
     */
    public CompletableFuture<AddOn> create(final CreateAddOn createAddOn) {
        return create(createAddOn, AddOnsCreateOptions.none(), RequestOptions.none());
    }

    /**
     * Create an add-on
     *
     * <p>A priced charge of an existing product, sold beside plans whose versions offer it. Its
     * prices are per currency and cadence, each <code>*</code> (an add-on has no options); a charge
     * without a quantity, a preset or a price is refused.
     *
     * @param createAddOn the request body
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<AddOn> create(
            final CreateAddOn createAddOn, final AddOnsCreateOptions options) {
        return create(createAddOn, options, RequestOptions.none());
    }

    /**
     * Create an add-on
     *
     * <p>A priced charge of an existing product, sold beside plans whose versions offer it. Its
     * prices are per currency and cadence, each <code>*</code> (an add-on has no options); a charge
     * without a quantity, a preset or a price is refused.
     *
     * @param createAddOn the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AddOn> create(
            final CreateAddOn createAddOn, final RequestOptions requestOptions) {
        return create(createAddOn, AddOnsCreateOptions.none(), requestOptions);
    }

    /**
     * Create an add-on
     *
     * <p>A priced charge of an existing product, sold beside plans whose versions offer it. Its
     * prices are per currency and cadence, each <code>*</code> (an add-on has no options); a charge
     * without a quantity, a preset or a price is refused.
     *
     * @param createAddOn the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AddOn> create(
            final CreateAddOn createAddOn,
            final AddOnsCreateOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(createAddOn, options, requestOptions).sendAsync();
    }

    /**
     * Get an add-on
     *
     * <p>By id or code, archived or not, with its charge and what it grants.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AddOn> retrieve(final String idOrCode) {
        return retrieve(idOrCode, RequestOptions.none());
    }

    /**
     * Get an add-on
     *
     * <p>By id or code, archived or not, with its charge and what it grants.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AddOn> retrieve(
            final String idOrCode, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(idOrCode, requestOptions).sendAsync();
    }

    /**
     * Update an add-on
     *
     * <p>A JSON merge patch of its live fields; <code>prices</code> replaces every price of its
     * charge. How the charge bills its product is fixed once created.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updateAddOn the request body
     * @return the response body, once received
     */
    public CompletableFuture<AddOn> update(final String idOrCode, final UpdateAddOn updateAddOn) {
        return update(idOrCode, updateAddOn, RequestOptions.none());
    }

    /**
     * Update an add-on
     *
     * <p>A JSON merge patch of its live fields; <code>prices</code> replaces every price of its
     * charge. How the charge bills its product is fixed once created.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updateAddOn the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AddOn> update(
            final String idOrCode,
            final UpdateAddOn updateAddOn,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(idOrCode, updateAddOn, requestOptions).sendAsync();
    }

    /**
     * Archive an add-on
     *
     * <p>No longer sold; the subscriptions holding it keep it.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AddOn> archive(final String idOrCode) {
        return archive(idOrCode, AddOnsArchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Archive an add-on
     *
     * <p>No longer sold; the subscriptions holding it keep it.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<AddOn> archive(
            final String idOrCode, final AddOnsArchiveOptions options) {
        return archive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Archive an add-on
     *
     * <p>No longer sold; the subscriptions holding it keep it.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AddOn> archive(
            final String idOrCode, final RequestOptions requestOptions) {
        return archive(idOrCode, AddOnsArchiveOptions.none(), requestOptions);
    }

    /**
     * Archive an add-on
     *
     * <p>No longer sold; the subscriptions holding it keep it.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AddOn> archive(
            final String idOrCode,
            final AddOnsArchiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeArchive(idOrCode, options, requestOptions).sendAsync();
    }

    /**
     * Unarchive an add-on
     *
     * <p>Sold again. Unarchiving a live add-on changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AddOn> unarchive(final String idOrCode) {
        return unarchive(idOrCode, AddOnsUnarchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Unarchive an add-on
     *
     * <p>Sold again. Unarchiving a live add-on changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<AddOn> unarchive(
            final String idOrCode, final AddOnsUnarchiveOptions options) {
        return unarchive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Unarchive an add-on
     *
     * <p>Sold again. Unarchiving a live add-on changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AddOn> unarchive(
            final String idOrCode, final RequestOptions requestOptions) {
        return unarchive(idOrCode, AddOnsUnarchiveOptions.none(), requestOptions);
    }

    /**
     * Unarchive an add-on
     *
     * <p>Sold again. Unarchiving a live add-on changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AddOn> unarchive(
            final String idOrCode,
            final AddOnsUnarchiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeUnarchive(idOrCode, options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List add-ons
         *
         * <p>The tenant's add-ons newest first unless <code>order=asc</code>, paged by cursor, each
         * with its charge and what it grants. Archived ones are left out unless <code>
         * include_archived</code>.
         *
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<AddOnsListAsyncPage>> list() {
            return list(AddOnsListOptions.none(), RequestOptions.none());
        }

        /**
         * List add-ons
         *
         * <p>The tenant's add-ons newest first unless <code>order=asc</code>, paged by cursor, each
         * with its charge and what it grants. Archived ones are left out unless <code>
         * include_archived</code>.
         *
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<AddOnsListAsyncPage>> list(
                final AddOnsListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List add-ons
         *
         * <p>The tenant's add-ons newest first unless <code>order=asc</code>, paged by cursor, each
         * with its charge and what it grants. Archived ones are left out unless <code>
         * include_archived</code>.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<AddOnsListAsyncPage>> list(
                final RequestOptions requestOptions) {
            return list(AddOnsListOptions.none(), requestOptions);
        }

        /**
         * List add-ons
         *
         * <p>The tenant's add-ons newest first unless <code>order=asc</code>, paged by cursor, each
         * with its charge and what it grants. Archived ones are left out unless <code>
         * include_archived</code>.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<AddOnsListAsyncPage>> list(
                final AddOnsListOptions options, final RequestOptions requestOptions) {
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
         * Create an add-on
         *
         * <p>A priced charge of an existing product, sold beside plans whose versions offer it. Its
         * prices are per currency and cadence, each <code>*</code> (an add-on has no options); a
         * charge without a quantity, a preset or a price is refused.
         *
         * @param createAddOn the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AddOn>> create(final CreateAddOn createAddOn) {
            return create(createAddOn, AddOnsCreateOptions.none(), RequestOptions.none());
        }

        /**
         * Create an add-on
         *
         * <p>A priced charge of an existing product, sold beside plans whose versions offer it. Its
         * prices are per currency and cadence, each <code>*</code> (an add-on has no options); a
         * charge without a quantity, a preset or a price is refused.
         *
         * @param createAddOn the request body
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AddOn>> create(
                final CreateAddOn createAddOn, final AddOnsCreateOptions options) {
            return create(createAddOn, options, RequestOptions.none());
        }

        /**
         * Create an add-on
         *
         * <p>A priced charge of an existing product, sold beside plans whose versions offer it. Its
         * prices are per currency and cadence, each <code>*</code> (an add-on has no options); a
         * charge without a quantity, a preset or a price is refused.
         *
         * @param createAddOn the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AddOn>> create(
                final CreateAddOn createAddOn, final RequestOptions requestOptions) {
            return create(createAddOn, AddOnsCreateOptions.none(), requestOptions);
        }

        /**
         * Create an add-on
         *
         * <p>A priced charge of an existing product, sold beside plans whose versions offer it. Its
         * prices are per currency and cadence, each <code>*</code> (an add-on has no options); a
         * charge without a quantity, a preset or a price is refused.
         *
         * @param createAddOn the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AddOn>> create(
                final CreateAddOn createAddOn,
                final AddOnsCreateOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(createAddOn, options, requestOptions).sendRawAsync();
        }

        /**
         * Get an add-on
         *
         * <p>By id or code, archived or not, with its charge and what it grants.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AddOn>> retrieve(final String idOrCode) {
            return retrieve(idOrCode, RequestOptions.none());
        }

        /**
         * Get an add-on
         *
         * <p>By id or code, archived or not, with its charge and what it grants.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AddOn>> retrieve(
                final String idOrCode, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(idOrCode, requestOptions).sendRawAsync();
        }

        /**
         * Update an add-on
         *
         * <p>A JSON merge patch of its live fields; <code>prices</code> replaces every price of its
         * charge. How the charge bills its product is fixed once created.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updateAddOn the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AddOn>> update(
                final String idOrCode, final UpdateAddOn updateAddOn) {
            return update(idOrCode, updateAddOn, RequestOptions.none());
        }

        /**
         * Update an add-on
         *
         * <p>A JSON merge patch of its live fields; <code>prices</code> replaces every price of its
         * charge. How the charge bills its product is fixed once created.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updateAddOn the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AddOn>> update(
                final String idOrCode,
                final UpdateAddOn updateAddOn,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(idOrCode, updateAddOn, requestOptions).sendRawAsync();
        }

        /**
         * Archive an add-on
         *
         * <p>No longer sold; the subscriptions holding it keep it.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AddOn>> archive(final String idOrCode) {
            return archive(idOrCode, AddOnsArchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Archive an add-on
         *
         * <p>No longer sold; the subscriptions holding it keep it.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AddOn>> archive(
                final String idOrCode, final AddOnsArchiveOptions options) {
            return archive(idOrCode, options, RequestOptions.none());
        }

        /**
         * Archive an add-on
         *
         * <p>No longer sold; the subscriptions holding it keep it.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AddOn>> archive(
                final String idOrCode, final RequestOptions requestOptions) {
            return archive(idOrCode, AddOnsArchiveOptions.none(), requestOptions);
        }

        /**
         * Archive an add-on
         *
         * <p>No longer sold; the subscriptions holding it keep it.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AddOn>> archive(
                final String idOrCode,
                final AddOnsArchiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeArchive(idOrCode, options, requestOptions).sendRawAsync();
        }

        /**
         * Unarchive an add-on
         *
         * <p>Sold again. Unarchiving a live add-on changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AddOn>> unarchive(final String idOrCode) {
            return unarchive(idOrCode, AddOnsUnarchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Unarchive an add-on
         *
         * <p>Sold again. Unarchiving a live add-on changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AddOn>> unarchive(
                final String idOrCode, final AddOnsUnarchiveOptions options) {
            return unarchive(idOrCode, options, RequestOptions.none());
        }

        /**
         * Unarchive an add-on
         *
         * <p>Sold again. Unarchiving a live add-on changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AddOn>> unarchive(
                final String idOrCode, final RequestOptions requestOptions) {
            return unarchive(idOrCode, AddOnsUnarchiveOptions.none(), requestOptions);
        }

        /**
         * Unarchive an add-on
         *
         * <p>Sold again. Unarchiving a live add-on changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AddOn>> unarchive(
                final String idOrCode,
                final AddOnsUnarchiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeUnarchive(idOrCode, options, requestOptions).sendRawAsync();
        }
    }
}
