// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.CreateCreditUnit;
import com.meteroid.models.CreditUnit;
import com.meteroid.models.CreditUnitList;
import com.meteroid.models.UpdateCreditUnit;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code credit_units} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class CreditUnitsAsync {
    private final CreditUnits sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public CreditUnitsAsync(CreditUnits sync) {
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
     * List credit units
     *
     * <p>Plan feature.
     *
     * <p>The tenant's credit units with their prices, newest first unless <code>order=asc</code>,
     * paged by cursor; archived ones only with <code>include_archived</code>.
     *
     * @return the page, once received
     */
    public CompletableFuture<CreditUnitsListAsyncPage> list() {
        return list(CreditUnitsListOptions.none(), RequestOptions.none());
    }

    /**
     * List credit units
     *
     * <p>Plan feature.
     *
     * <p>The tenant's credit units with their prices, newest first unless <code>order=asc</code>,
     * paged by cursor; archived ones only with <code>include_archived</code>.
     *
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<CreditUnitsListAsyncPage> list(final CreditUnitsListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List credit units
     *
     * <p>Plan feature.
     *
     * <p>The tenant's credit units with their prices, newest first unless <code>order=asc</code>,
     * paged by cursor; archived ones only with <code>include_archived</code>.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<CreditUnitsListAsyncPage> list(final RequestOptions requestOptions) {
        return list(CreditUnitsListOptions.none(), requestOptions);
    }

    /**
     * List credit units
     *
     * <p>Plan feature.
     *
     * <p>The tenant's credit units with their prices, newest first unless <code>order=asc</code>,
     * paged by cursor; archived ones only with <code>include_archived</code>.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<CreditUnitsListAsyncPage> list(
            final CreditUnitsListOptions options, final RequestOptions requestOptions) {
        return sync.exchangeList(options, requestOptions)
                .sendAsync()
                .thenApply(response -> pageOfList(response, options, requestOptions));
    }

    private CreditUnitsListAsyncPage pageOfList(
            CreditUnitList response,
            final CreditUnitsListOptions options,
            final RequestOptions requestOptions) {
        List<CreditUnit> items = CreditUnits.itemsOfList(response);
        String next = CreditUnits.nextOfList(response, items, options.after().orElse(null));
        return new CreditUnitsListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    /**
     * Create a credit unit
     *
     * <p>Plan feature.
     *
     * <p>Price usage in it with a charge's <code>credit_unit</code>, grant it with a credit pack,
     * and sell it once it has a <code>product</code> and a price. The unit is created with its
     * product and prices at once: a refused price creates nothing.
     *
     * @param createCreditUnit the request body
     * @return the response body, once received
     */
    public CompletableFuture<CreditUnit> create(final CreateCreditUnit createCreditUnit) {
        return create(createCreditUnit, CreditUnitsCreateOptions.none(), RequestOptions.none());
    }

    /**
     * Create a credit unit
     *
     * <p>Plan feature.
     *
     * <p>Price usage in it with a charge's <code>credit_unit</code>, grant it with a credit pack,
     * and sell it once it has a <code>product</code> and a price. The unit is created with its
     * product and prices at once: a refused price creates nothing.
     *
     * @param createCreditUnit the request body
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<CreditUnit> create(
            final CreateCreditUnit createCreditUnit, final CreditUnitsCreateOptions options) {
        return create(createCreditUnit, options, RequestOptions.none());
    }

    /**
     * Create a credit unit
     *
     * <p>Plan feature.
     *
     * <p>Price usage in it with a charge's <code>credit_unit</code>, grant it with a credit pack,
     * and sell it once it has a <code>product</code> and a price. The unit is created with its
     * product and prices at once: a refused price creates nothing.
     *
     * @param createCreditUnit the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CreditUnit> create(
            final CreateCreditUnit createCreditUnit, final RequestOptions requestOptions) {
        return create(createCreditUnit, CreditUnitsCreateOptions.none(), requestOptions);
    }

    /**
     * Create a credit unit
     *
     * <p>Plan feature.
     *
     * <p>Price usage in it with a charge's <code>credit_unit</code>, grant it with a credit pack,
     * and sell it once it has a <code>product</code> and a price. The unit is created with its
     * product and prices at once: a refused price creates nothing.
     *
     * @param createCreditUnit the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CreditUnit> create(
            final CreateCreditUnit createCreditUnit,
            final CreditUnitsCreateOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(createCreditUnit, options, requestOptions).sendAsync();
    }

    /**
     * Get a credit unit
     *
     * <p>Plan feature.
     *
     * <p>By id, or by code (matched upper-cased), with its price in each currency it is sold in.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CreditUnit> retrieve(final String idOrCode) {
        return retrieve(idOrCode, RequestOptions.none());
    }

    /**
     * Get a credit unit
     *
     * <p>Plan feature.
     *
     * <p>By id, or by code (matched upper-cased), with its price in each currency it is sold in.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CreditUnit> retrieve(
            final String idOrCode, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(idOrCode, requestOptions).sendAsync();
    }

    /**
     * Update a credit unit
     *
     * <p>Plan feature.
     *
     * <p>A JSON merge patch; the code and the precision never change.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updateCreditUnit the request body
     * @return the response body, once received
     */
    public CompletableFuture<CreditUnit> update(
            final String idOrCode, final UpdateCreditUnit updateCreditUnit) {
        return update(idOrCode, updateCreditUnit, RequestOptions.none());
    }

    /**
     * Update a credit unit
     *
     * <p>Plan feature.
     *
     * <p>A JSON merge patch; the code and the precision never change.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updateCreditUnit the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CreditUnit> update(
            final String idOrCode,
            final UpdateCreditUnit updateCreditUnit,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(idOrCode, updateCreditUnit, requestOptions).sendAsync();
    }

    /**
     * Archive a credit unit
     *
     * <p>Plan feature.
     *
     * <p>No new price, pack or grant may use it; prices, packs and wallets in it keep working.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CreditUnit> archive(final String idOrCode) {
        return archive(idOrCode, CreditUnitsArchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Archive a credit unit
     *
     * <p>Plan feature.
     *
     * <p>No new price, pack or grant may use it; prices, packs and wallets in it keep working.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<CreditUnit> archive(
            final String idOrCode, final CreditUnitsArchiveOptions options) {
        return archive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Archive a credit unit
     *
     * <p>Plan feature.
     *
     * <p>No new price, pack or grant may use it; prices, packs and wallets in it keep working.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CreditUnit> archive(
            final String idOrCode, final RequestOptions requestOptions) {
        return archive(idOrCode, CreditUnitsArchiveOptions.none(), requestOptions);
    }

    /**
     * Archive a credit unit
     *
     * <p>Plan feature.
     *
     * <p>No new price, pack or grant may use it; prices, packs and wallets in it keep working.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CreditUnit> archive(
            final String idOrCode,
            final CreditUnitsArchiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeArchive(idOrCode, options, requestOptions).sendAsync();
    }

    /**
     * Unarchive a credit unit
     *
     * <p>Plan feature.
     *
     * <p>New prices, packs and grants may use it again. Refused (<code>403</code>) when credit
     * pricing is not in the organization's plan.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CreditUnit> unarchive(final String idOrCode) {
        return unarchive(idOrCode, CreditUnitsUnarchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Unarchive a credit unit
     *
     * <p>Plan feature.
     *
     * <p>New prices, packs and grants may use it again. Refused (<code>403</code>) when credit
     * pricing is not in the organization's plan.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<CreditUnit> unarchive(
            final String idOrCode, final CreditUnitsUnarchiveOptions options) {
        return unarchive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Unarchive a credit unit
     *
     * <p>Plan feature.
     *
     * <p>New prices, packs and grants may use it again. Refused (<code>403</code>) when credit
     * pricing is not in the organization's plan.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CreditUnit> unarchive(
            final String idOrCode, final RequestOptions requestOptions) {
        return unarchive(idOrCode, CreditUnitsUnarchiveOptions.none(), requestOptions);
    }

    /**
     * Unarchive a credit unit
     *
     * <p>Plan feature.
     *
     * <p>New prices, packs and grants may use it again. Refused (<code>403</code>) when credit
     * pricing is not in the organization's plan.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CreditUnit> unarchive(
            final String idOrCode,
            final CreditUnitsUnarchiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeUnarchive(idOrCode, options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List credit units
         *
         * <p>Plan feature.
         *
         * <p>The tenant's credit units with their prices, newest first unless <code>order=asc
         * </code>, paged by cursor; archived ones only with <code>include_archived</code>.
         *
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CreditUnitsListAsyncPage>> list() {
            return list(CreditUnitsListOptions.none(), RequestOptions.none());
        }

        /**
         * List credit units
         *
         * <p>Plan feature.
         *
         * <p>The tenant's credit units with their prices, newest first unless <code>order=asc
         * </code>, paged by cursor; archived ones only with <code>include_archived</code>.
         *
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CreditUnitsListAsyncPage>> list(
                final CreditUnitsListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List credit units
         *
         * <p>Plan feature.
         *
         * <p>The tenant's credit units with their prices, newest first unless <code>order=asc
         * </code>, paged by cursor; archived ones only with <code>include_archived</code>.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CreditUnitsListAsyncPage>> list(
                final RequestOptions requestOptions) {
            return list(CreditUnitsListOptions.none(), requestOptions);
        }

        /**
         * List credit units
         *
         * <p>Plan feature.
         *
         * <p>The tenant's credit units with their prices, newest first unless <code>order=asc
         * </code>, paged by cursor; archived ones only with <code>include_archived</code>.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CreditUnitsListAsyncPage>> list(
                final CreditUnitsListOptions options, final RequestOptions requestOptions) {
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
         * Create a credit unit
         *
         * <p>Plan feature.
         *
         * <p>Price usage in it with a charge's <code>credit_unit</code>, grant it with a credit
         * pack, and sell it once it has a <code>product</code> and a price. The unit is created
         * with its product and prices at once: a refused price creates nothing.
         *
         * @param createCreditUnit the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditUnit>> create(
                final CreateCreditUnit createCreditUnit) {
            return create(createCreditUnit, CreditUnitsCreateOptions.none(), RequestOptions.none());
        }

        /**
         * Create a credit unit
         *
         * <p>Plan feature.
         *
         * <p>Price usage in it with a charge's <code>credit_unit</code>, grant it with a credit
         * pack, and sell it once it has a <code>product</code> and a price. The unit is created
         * with its product and prices at once: a refused price creates nothing.
         *
         * @param createCreditUnit the request body
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditUnit>> create(
                final CreateCreditUnit createCreditUnit, final CreditUnitsCreateOptions options) {
            return create(createCreditUnit, options, RequestOptions.none());
        }

        /**
         * Create a credit unit
         *
         * <p>Plan feature.
         *
         * <p>Price usage in it with a charge's <code>credit_unit</code>, grant it with a credit
         * pack, and sell it once it has a <code>product</code> and a price. The unit is created
         * with its product and prices at once: a refused price creates nothing.
         *
         * @param createCreditUnit the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditUnit>> create(
                final CreateCreditUnit createCreditUnit, final RequestOptions requestOptions) {
            return create(createCreditUnit, CreditUnitsCreateOptions.none(), requestOptions);
        }

        /**
         * Create a credit unit
         *
         * <p>Plan feature.
         *
         * <p>Price usage in it with a charge's <code>credit_unit</code>, grant it with a credit
         * pack, and sell it once it has a <code>product</code> and a price. The unit is created
         * with its product and prices at once: a refused price creates nothing.
         *
         * @param createCreditUnit the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditUnit>> create(
                final CreateCreditUnit createCreditUnit,
                final CreditUnitsCreateOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(createCreditUnit, options, requestOptions).sendRawAsync();
        }

        /**
         * Get a credit unit
         *
         * <p>Plan feature.
         *
         * <p>By id, or by code (matched upper-cased), with its price in each currency it is sold
         * in.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditUnit>> retrieve(final String idOrCode) {
            return retrieve(idOrCode, RequestOptions.none());
        }

        /**
         * Get a credit unit
         *
         * <p>Plan feature.
         *
         * <p>By id, or by code (matched upper-cased), with its price in each currency it is sold
         * in.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditUnit>> retrieve(
                final String idOrCode, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(idOrCode, requestOptions).sendRawAsync();
        }

        /**
         * Update a credit unit
         *
         * <p>Plan feature.
         *
         * <p>A JSON merge patch; the code and the precision never change.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updateCreditUnit the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditUnit>> update(
                final String idOrCode, final UpdateCreditUnit updateCreditUnit) {
            return update(idOrCode, updateCreditUnit, RequestOptions.none());
        }

        /**
         * Update a credit unit
         *
         * <p>Plan feature.
         *
         * <p>A JSON merge patch; the code and the precision never change.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updateCreditUnit the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditUnit>> update(
                final String idOrCode,
                final UpdateCreditUnit updateCreditUnit,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(idOrCode, updateCreditUnit, requestOptions).sendRawAsync();
        }

        /**
         * Archive a credit unit
         *
         * <p>Plan feature.
         *
         * <p>No new price, pack or grant may use it; prices, packs and wallets in it keep working.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditUnit>> archive(final String idOrCode) {
            return archive(idOrCode, CreditUnitsArchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Archive a credit unit
         *
         * <p>Plan feature.
         *
         * <p>No new price, pack or grant may use it; prices, packs and wallets in it keep working.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditUnit>> archive(
                final String idOrCode, final CreditUnitsArchiveOptions options) {
            return archive(idOrCode, options, RequestOptions.none());
        }

        /**
         * Archive a credit unit
         *
         * <p>Plan feature.
         *
         * <p>No new price, pack or grant may use it; prices, packs and wallets in it keep working.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditUnit>> archive(
                final String idOrCode, final RequestOptions requestOptions) {
            return archive(idOrCode, CreditUnitsArchiveOptions.none(), requestOptions);
        }

        /**
         * Archive a credit unit
         *
         * <p>Plan feature.
         *
         * <p>No new price, pack or grant may use it; prices, packs and wallets in it keep working.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditUnit>> archive(
                final String idOrCode,
                final CreditUnitsArchiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeArchive(idOrCode, options, requestOptions).sendRawAsync();
        }

        /**
         * Unarchive a credit unit
         *
         * <p>Plan feature.
         *
         * <p>New prices, packs and grants may use it again. Refused (<code>403</code>) when credit
         * pricing is not in the organization's plan.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditUnit>> unarchive(final String idOrCode) {
            return unarchive(idOrCode, CreditUnitsUnarchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Unarchive a credit unit
         *
         * <p>Plan feature.
         *
         * <p>New prices, packs and grants may use it again. Refused (<code>403</code>) when credit
         * pricing is not in the organization's plan.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditUnit>> unarchive(
                final String idOrCode, final CreditUnitsUnarchiveOptions options) {
            return unarchive(idOrCode, options, RequestOptions.none());
        }

        /**
         * Unarchive a credit unit
         *
         * <p>Plan feature.
         *
         * <p>New prices, packs and grants may use it again. Refused (<code>403</code>) when credit
         * pricing is not in the organization's plan.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditUnit>> unarchive(
                final String idOrCode, final RequestOptions requestOptions) {
            return unarchive(idOrCode, CreditUnitsUnarchiveOptions.none(), requestOptions);
        }

        /**
         * Unarchive a credit unit
         *
         * <p>Plan feature.
         *
         * <p>New prices, packs and grants may use it again. Refused (<code>403</code>) when credit
         * pricing is not in the organization's plan.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditUnit>> unarchive(
                final String idOrCode,
                final CreditUnitsUnarchiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeUnarchive(idOrCode, options, requestOptions).sendRawAsync();
        }
    }
}
