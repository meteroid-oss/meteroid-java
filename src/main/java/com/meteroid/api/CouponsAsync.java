// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.CheckCoupon;
import com.meteroid.models.Coupon;
import com.meteroid.models.CouponCheck;
import com.meteroid.models.CouponList;
import com.meteroid.models.CreateCoupon;
import com.meteroid.models.UpdateCoupon;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code coupons} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class CouponsAsync {
    private final Coupons sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public CouponsAsync(Coupons sync) {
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
     * List coupons
     *
     * <p>The tenant's coupons newest first unless <code>order=asc</code>, paged by cursor: every
     * coupon not archived, or those of <code>status</code>.
     *
     * @return the page, once received
     */
    public CompletableFuture<CouponsListAsyncPage> list() {
        return list(CouponsListOptions.none(), RequestOptions.none());
    }

    /**
     * List coupons
     *
     * <p>The tenant's coupons newest first unless <code>order=asc</code>, paged by cursor: every
     * coupon not archived, or those of <code>status</code>.
     *
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<CouponsListAsyncPage> list(final CouponsListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List coupons
     *
     * <p>The tenant's coupons newest first unless <code>order=asc</code>, paged by cursor: every
     * coupon not archived, or those of <code>status</code>.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<CouponsListAsyncPage> list(final RequestOptions requestOptions) {
        return list(CouponsListOptions.none(), requestOptions);
    }

    /**
     * List coupons
     *
     * <p>The tenant's coupons newest first unless <code>order=asc</code>, paged by cursor: every
     * coupon not archived, or those of <code>status</code>.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<CouponsListAsyncPage> list(
            final CouponsListOptions options, final RequestOptions requestOptions) {
        return sync.exchangeList(options, requestOptions)
                .sendAsync()
                .thenApply(response -> pageOfList(response, options, requestOptions));
    }

    private CouponsListAsyncPage pageOfList(
            CouponList response,
            final CouponsListOptions options,
            final RequestOptions requestOptions) {
        List<Coupon> items = Coupons.itemsOfList(response);
        String next = Coupons.nextOfList(response, items, options.after().orElse(null));
        return new CouponsListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    /**
     * Create a coupon
     *
     * <p>Creates an enabled coupon giving either a <code>discount</code> (or promotional credit) or
     * a catalog <code>offer</code>, never both. A code a live coupon holds, ignoring case, is
     * refused (<code>409 code_taken</code>). Promotional credit takes no duration and is never
     * <code>reusable</code>; an offer takes no duration or add-ons, and is not <code>reusable
     * </code> when it gives credit.
     *
     * @param createCoupon the request body
     * @return the response body, once received
     */
    public CompletableFuture<Coupon> create(final CreateCoupon createCoupon) {
        return create(createCoupon, CouponsCreateOptions.none(), RequestOptions.none());
    }

    /**
     * Create a coupon
     *
     * <p>Creates an enabled coupon giving either a <code>discount</code> (or promotional credit) or
     * a catalog <code>offer</code>, never both. A code a live coupon holds, ignoring case, is
     * refused (<code>409 code_taken</code>). Promotional credit takes no duration and is never
     * <code>reusable</code>; an offer takes no duration or add-ons, and is not <code>reusable
     * </code> when it gives credit.
     *
     * @param createCoupon the request body
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Coupon> create(
            final CreateCoupon createCoupon, final CouponsCreateOptions options) {
        return create(createCoupon, options, RequestOptions.none());
    }

    /**
     * Create a coupon
     *
     * <p>Creates an enabled coupon giving either a <code>discount</code> (or promotional credit) or
     * a catalog <code>offer</code>, never both. A code a live coupon holds, ignoring case, is
     * refused (<code>409 code_taken</code>). Promotional credit takes no duration and is never
     * <code>reusable</code>; an offer takes no duration or add-ons, and is not <code>reusable
     * </code> when it gives credit.
     *
     * @param createCoupon the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Coupon> create(
            final CreateCoupon createCoupon, final RequestOptions requestOptions) {
        return create(createCoupon, CouponsCreateOptions.none(), requestOptions);
    }

    /**
     * Create a coupon
     *
     * <p>Creates an enabled coupon giving either a <code>discount</code> (or promotional credit) or
     * a catalog <code>offer</code>, never both. A code a live coupon holds, ignoring case, is
     * refused (<code>409 code_taken</code>). Promotional credit takes no duration and is never
     * <code>reusable</code>; an offer takes no duration or add-ons, and is not <code>reusable
     * </code> when it gives credit.
     *
     * @param createCoupon the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Coupon> create(
            final CreateCoupon createCoupon,
            final CouponsCreateOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(createCoupon, options, requestOptions).sendAsync();
    }

    /**
     * Get a coupon
     *
     * <p>By id, or by code: the live coupon of that code, else the newest archived one.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Coupon> retrieve(final String idOrCode) {
        return retrieve(idOrCode, RequestOptions.none());
    }

    /**
     * Get a coupon
     *
     * <p>By id, or by code: the live coupon of that code, else the newest archived one.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Coupon> retrieve(
            final String idOrCode, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(idOrCode, requestOptions).sendAsync();
    }

    /**
     * Update a coupon
     *
     * <p>A JSON merge patch. The code, the redemption limit and <code>reusable</code> never change,
     * nor does what a coupon gives: a discount of its own (changed, it reaches later redemptions
     * only, and is refused while an open quote offers the coupon) or a catalog offer (another
     * reaches later redemptions only).
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updateCoupon the request body
     * @return the response body, once received
     */
    public CompletableFuture<Coupon> update(
            final String idOrCode, final UpdateCoupon updateCoupon) {
        return update(idOrCode, updateCoupon, RequestOptions.none());
    }

    /**
     * Update a coupon
     *
     * <p>A JSON merge patch. The code, the redemption limit and <code>reusable</code> never change,
     * nor does what a coupon gives: a discount of its own (changed, it reaches later redemptions
     * only, and is refused while an open quote offers the coupon) or a catalog offer (another
     * reaches later redemptions only).
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updateCoupon the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Coupon> update(
            final String idOrCode,
            final UpdateCoupon updateCoupon,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(idOrCode, updateCoupon, requestOptions).sendAsync();
    }

    /**
     * Archive a coupon
     *
     * <p>It can no longer be redeemed, and its code is free for a new coupon; its redemptions keep
     * what they were given.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Coupon> archive(final String idOrCode) {
        return archive(idOrCode, CouponsArchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Archive a coupon
     *
     * <p>It can no longer be redeemed, and its code is free for a new coupon; its redemptions keep
     * what they were given.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Coupon> archive(
            final String idOrCode, final CouponsArchiveOptions options) {
        return archive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Archive a coupon
     *
     * <p>It can no longer be redeemed, and its code is free for a new coupon; its redemptions keep
     * what they were given.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Coupon> archive(
            final String idOrCode, final RequestOptions requestOptions) {
        return archive(idOrCode, CouponsArchiveOptions.none(), requestOptions);
    }

    /**
     * Archive a coupon
     *
     * <p>It can no longer be redeemed, and its code is free for a new coupon; its redemptions keep
     * what they were given.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Coupon> archive(
            final String idOrCode,
            final CouponsArchiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeArchive(idOrCode, options, requestOptions).sendAsync();
    }

    /**
     * Check a code
     *
     * <p>Whether the code would be redeemed now, and what it would give; nothing is written or
     * held. Checked on a running <code>subscription</code>, a new subscription of a <code>plan
     * </code>, or the code alone, with the <code>customer</code>'s eligibility if sent. Always
     * <code>200</code> for a well-formed request, even for an unknown code (<code>valid: false
     * </code>, <code>not_found</code>).
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param checkCoupon the request body
     * @return the response body, once received
     */
    public CompletableFuture<CouponCheck> check(
            final String idOrCode, final CheckCoupon checkCoupon) {
        return check(idOrCode, checkCoupon, RequestOptions.none());
    }

    /**
     * Check a code
     *
     * <p>Whether the code would be redeemed now, and what it would give; nothing is written or
     * held. Checked on a running <code>subscription</code>, a new subscription of a <code>plan
     * </code>, or the code alone, with the <code>customer</code>'s eligibility if sent. Always
     * <code>200</code> for a well-formed request, even for an unknown code (<code>valid: false
     * </code>, <code>not_found</code>).
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param checkCoupon the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CouponCheck> check(
            final String idOrCode,
            final CheckCoupon checkCoupon,
            final RequestOptions requestOptions) {
        return sync.exchangeCheck(idOrCode, checkCoupon, requestOptions).sendAsync();
    }

    /**
     * Disable a coupon
     *
     * <p>Not redeemable until enabled again; its redemptions keep what they were given.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Coupon> disable(final String idOrCode) {
        return disable(idOrCode, CouponsDisableOptions.none(), RequestOptions.none());
    }

    /**
     * Disable a coupon
     *
     * <p>Not redeemable until enabled again; its redemptions keep what they were given.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Coupon> disable(
            final String idOrCode, final CouponsDisableOptions options) {
        return disable(idOrCode, options, RequestOptions.none());
    }

    /**
     * Disable a coupon
     *
     * <p>Not redeemable until enabled again; its redemptions keep what they were given.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Coupon> disable(
            final String idOrCode, final RequestOptions requestOptions) {
        return disable(idOrCode, CouponsDisableOptions.none(), requestOptions);
    }

    /**
     * Disable a coupon
     *
     * <p>Not redeemable until enabled again; its redemptions keep what they were given.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Coupon> disable(
            final String idOrCode,
            final CouponsDisableOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeDisable(idOrCode, options, requestOptions).sendAsync();
    }

    /**
     * Enable a coupon
     *
     * <p>Redeemable again, unless it is expired, used up or archived. Enabling an enabled coupon
     * changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Coupon> enable(final String idOrCode) {
        return enable(idOrCode, CouponsEnableOptions.none(), RequestOptions.none());
    }

    /**
     * Enable a coupon
     *
     * <p>Redeemable again, unless it is expired, used up or archived. Enabling an enabled coupon
     * changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Coupon> enable(
            final String idOrCode, final CouponsEnableOptions options) {
        return enable(idOrCode, options, RequestOptions.none());
    }

    /**
     * Enable a coupon
     *
     * <p>Redeemable again, unless it is expired, used up or archived. Enabling an enabled coupon
     * changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Coupon> enable(
            final String idOrCode, final RequestOptions requestOptions) {
        return enable(idOrCode, CouponsEnableOptions.none(), requestOptions);
    }

    /**
     * Enable a coupon
     *
     * <p>Redeemable again, unless it is expired, used up or archived. Enabling an enabled coupon
     * changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Coupon> enable(
            final String idOrCode,
            final CouponsEnableOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeEnable(idOrCode, options, requestOptions).sendAsync();
    }

    /**
     * Unarchive a coupon
     *
     * <p>Refused while a live coupon holds its code.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Coupon> unarchive(final String idOrCode) {
        return unarchive(idOrCode, CouponsUnarchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Unarchive a coupon
     *
     * <p>Refused while a live coupon holds its code.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Coupon> unarchive(
            final String idOrCode, final CouponsUnarchiveOptions options) {
        return unarchive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Unarchive a coupon
     *
     * <p>Refused while a live coupon holds its code.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Coupon> unarchive(
            final String idOrCode, final RequestOptions requestOptions) {
        return unarchive(idOrCode, CouponsUnarchiveOptions.none(), requestOptions);
    }

    /**
     * Unarchive a coupon
     *
     * <p>Refused while a live coupon holds its code.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Coupon> unarchive(
            final String idOrCode,
            final CouponsUnarchiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeUnarchive(idOrCode, options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List coupons
         *
         * <p>The tenant's coupons newest first unless <code>order=asc</code>, paged by cursor:
         * every coupon not archived, or those of <code>status</code>.
         *
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CouponsListAsyncPage>> list() {
            return list(CouponsListOptions.none(), RequestOptions.none());
        }

        /**
         * List coupons
         *
         * <p>The tenant's coupons newest first unless <code>order=asc</code>, paged by cursor:
         * every coupon not archived, or those of <code>status</code>.
         *
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CouponsListAsyncPage>> list(
                final CouponsListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List coupons
         *
         * <p>The tenant's coupons newest first unless <code>order=asc</code>, paged by cursor:
         * every coupon not archived, or those of <code>status</code>.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CouponsListAsyncPage>> list(
                final RequestOptions requestOptions) {
            return list(CouponsListOptions.none(), requestOptions);
        }

        /**
         * List coupons
         *
         * <p>The tenant's coupons newest first unless <code>order=asc</code>, paged by cursor:
         * every coupon not archived, or those of <code>status</code>.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CouponsListAsyncPage>> list(
                final CouponsListOptions options, final RequestOptions requestOptions) {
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
         * Create a coupon
         *
         * <p>Creates an enabled coupon giving either a <code>discount</code> (or promotional
         * credit) or a catalog <code>offer</code>, never both. A code a live coupon holds, ignoring
         * case, is refused (<code>409 code_taken</code>). Promotional credit takes no duration and
         * is never <code>reusable</code>; an offer takes no duration or add-ons, and is not <code>
         * reusable</code> when it gives credit.
         *
         * @param createCoupon the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Coupon>> create(final CreateCoupon createCoupon) {
            return create(createCoupon, CouponsCreateOptions.none(), RequestOptions.none());
        }

        /**
         * Create a coupon
         *
         * <p>Creates an enabled coupon giving either a <code>discount</code> (or promotional
         * credit) or a catalog <code>offer</code>, never both. A code a live coupon holds, ignoring
         * case, is refused (<code>409 code_taken</code>). Promotional credit takes no duration and
         * is never <code>reusable</code>; an offer takes no duration or add-ons, and is not <code>
         * reusable</code> when it gives credit.
         *
         * @param createCoupon the request body
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Coupon>> create(
                final CreateCoupon createCoupon, final CouponsCreateOptions options) {
            return create(createCoupon, options, RequestOptions.none());
        }

        /**
         * Create a coupon
         *
         * <p>Creates an enabled coupon giving either a <code>discount</code> (or promotional
         * credit) or a catalog <code>offer</code>, never both. A code a live coupon holds, ignoring
         * case, is refused (<code>409 code_taken</code>). Promotional credit takes no duration and
         * is never <code>reusable</code>; an offer takes no duration or add-ons, and is not <code>
         * reusable</code> when it gives credit.
         *
         * @param createCoupon the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Coupon>> create(
                final CreateCoupon createCoupon, final RequestOptions requestOptions) {
            return create(createCoupon, CouponsCreateOptions.none(), requestOptions);
        }

        /**
         * Create a coupon
         *
         * <p>Creates an enabled coupon giving either a <code>discount</code> (or promotional
         * credit) or a catalog <code>offer</code>, never both. A code a live coupon holds, ignoring
         * case, is refused (<code>409 code_taken</code>). Promotional credit takes no duration and
         * is never <code>reusable</code>; an offer takes no duration or add-ons, and is not <code>
         * reusable</code> when it gives credit.
         *
         * @param createCoupon the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Coupon>> create(
                final CreateCoupon createCoupon,
                final CouponsCreateOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(createCoupon, options, requestOptions).sendRawAsync();
        }

        /**
         * Get a coupon
         *
         * <p>By id, or by code: the live coupon of that code, else the newest archived one.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Coupon>> retrieve(final String idOrCode) {
            return retrieve(idOrCode, RequestOptions.none());
        }

        /**
         * Get a coupon
         *
         * <p>By id, or by code: the live coupon of that code, else the newest archived one.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Coupon>> retrieve(
                final String idOrCode, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(idOrCode, requestOptions).sendRawAsync();
        }

        /**
         * Update a coupon
         *
         * <p>A JSON merge patch. The code, the redemption limit and <code>reusable</code> never
         * change, nor does what a coupon gives: a discount of its own (changed, it reaches later
         * redemptions only, and is refused while an open quote offers the coupon) or a catalog
         * offer (another reaches later redemptions only).
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updateCoupon the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Coupon>> update(
                final String idOrCode, final UpdateCoupon updateCoupon) {
            return update(idOrCode, updateCoupon, RequestOptions.none());
        }

        /**
         * Update a coupon
         *
         * <p>A JSON merge patch. The code, the redemption limit and <code>reusable</code> never
         * change, nor does what a coupon gives: a discount of its own (changed, it reaches later
         * redemptions only, and is refused while an open quote offers the coupon) or a catalog
         * offer (another reaches later redemptions only).
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updateCoupon the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Coupon>> update(
                final String idOrCode,
                final UpdateCoupon updateCoupon,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(idOrCode, updateCoupon, requestOptions).sendRawAsync();
        }

        /**
         * Archive a coupon
         *
         * <p>It can no longer be redeemed, and its code is free for a new coupon; its redemptions
         * keep what they were given.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Coupon>> archive(final String idOrCode) {
            return archive(idOrCode, CouponsArchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Archive a coupon
         *
         * <p>It can no longer be redeemed, and its code is free for a new coupon; its redemptions
         * keep what they were given.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Coupon>> archive(
                final String idOrCode, final CouponsArchiveOptions options) {
            return archive(idOrCode, options, RequestOptions.none());
        }

        /**
         * Archive a coupon
         *
         * <p>It can no longer be redeemed, and its code is free for a new coupon; its redemptions
         * keep what they were given.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Coupon>> archive(
                final String idOrCode, final RequestOptions requestOptions) {
            return archive(idOrCode, CouponsArchiveOptions.none(), requestOptions);
        }

        /**
         * Archive a coupon
         *
         * <p>It can no longer be redeemed, and its code is free for a new coupon; its redemptions
         * keep what they were given.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Coupon>> archive(
                final String idOrCode,
                final CouponsArchiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeArchive(idOrCode, options, requestOptions).sendRawAsync();
        }

        /**
         * Check a code
         *
         * <p>Whether the code would be redeemed now, and what it would give; nothing is written or
         * held. Checked on a running <code>subscription</code>, a new subscription of a <code>plan
         * </code>, or the code alone, with the <code>customer</code>'s eligibility if sent. Always
         * <code>200</code> for a well-formed request, even for an unknown code (<code>valid: false
         * </code>, <code>not_found</code>).
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param checkCoupon the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CouponCheck>> check(
                final String idOrCode, final CheckCoupon checkCoupon) {
            return check(idOrCode, checkCoupon, RequestOptions.none());
        }

        /**
         * Check a code
         *
         * <p>Whether the code would be redeemed now, and what it would give; nothing is written or
         * held. Checked on a running <code>subscription</code>, a new subscription of a <code>plan
         * </code>, or the code alone, with the <code>customer</code>'s eligibility if sent. Always
         * <code>200</code> for a well-formed request, even for an unknown code (<code>valid: false
         * </code>, <code>not_found</code>).
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param checkCoupon the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CouponCheck>> check(
                final String idOrCode,
                final CheckCoupon checkCoupon,
                final RequestOptions requestOptions) {
            return sync.exchangeCheck(idOrCode, checkCoupon, requestOptions).sendRawAsync();
        }

        /**
         * Disable a coupon
         *
         * <p>Not redeemable until enabled again; its redemptions keep what they were given.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Coupon>> disable(final String idOrCode) {
            return disable(idOrCode, CouponsDisableOptions.none(), RequestOptions.none());
        }

        /**
         * Disable a coupon
         *
         * <p>Not redeemable until enabled again; its redemptions keep what they were given.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Coupon>> disable(
                final String idOrCode, final CouponsDisableOptions options) {
            return disable(idOrCode, options, RequestOptions.none());
        }

        /**
         * Disable a coupon
         *
         * <p>Not redeemable until enabled again; its redemptions keep what they were given.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Coupon>> disable(
                final String idOrCode, final RequestOptions requestOptions) {
            return disable(idOrCode, CouponsDisableOptions.none(), requestOptions);
        }

        /**
         * Disable a coupon
         *
         * <p>Not redeemable until enabled again; its redemptions keep what they were given.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Coupon>> disable(
                final String idOrCode,
                final CouponsDisableOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeDisable(idOrCode, options, requestOptions).sendRawAsync();
        }

        /**
         * Enable a coupon
         *
         * <p>Redeemable again, unless it is expired, used up or archived. Enabling an enabled
         * coupon changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Coupon>> enable(final String idOrCode) {
            return enable(idOrCode, CouponsEnableOptions.none(), RequestOptions.none());
        }

        /**
         * Enable a coupon
         *
         * <p>Redeemable again, unless it is expired, used up or archived. Enabling an enabled
         * coupon changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Coupon>> enable(
                final String idOrCode, final CouponsEnableOptions options) {
            return enable(idOrCode, options, RequestOptions.none());
        }

        /**
         * Enable a coupon
         *
         * <p>Redeemable again, unless it is expired, used up or archived. Enabling an enabled
         * coupon changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Coupon>> enable(
                final String idOrCode, final RequestOptions requestOptions) {
            return enable(idOrCode, CouponsEnableOptions.none(), requestOptions);
        }

        /**
         * Enable a coupon
         *
         * <p>Redeemable again, unless it is expired, used up or archived. Enabling an enabled
         * coupon changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Coupon>> enable(
                final String idOrCode,
                final CouponsEnableOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeEnable(idOrCode, options, requestOptions).sendRawAsync();
        }

        /**
         * Unarchive a coupon
         *
         * <p>Refused while a live coupon holds its code.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Coupon>> unarchive(final String idOrCode) {
            return unarchive(idOrCode, CouponsUnarchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Unarchive a coupon
         *
         * <p>Refused while a live coupon holds its code.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Coupon>> unarchive(
                final String idOrCode, final CouponsUnarchiveOptions options) {
            return unarchive(idOrCode, options, RequestOptions.none());
        }

        /**
         * Unarchive a coupon
         *
         * <p>Refused while a live coupon holds its code.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Coupon>> unarchive(
                final String idOrCode, final RequestOptions requestOptions) {
            return unarchive(idOrCode, CouponsUnarchiveOptions.none(), requestOptions);
        }

        /**
         * Unarchive a coupon
         *
         * <p>Refused while a live coupon holds its code.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Coupon>> unarchive(
                final String idOrCode,
                final CouponsUnarchiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeUnarchive(idOrCode, options, requestOptions).sendRawAsync();
        }
    }
}
