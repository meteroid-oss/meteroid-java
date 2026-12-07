// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.RedeemCoupon;
import com.meteroid.models.Subscription;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code subscriptions.coupons} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class SubscriptionsCouponsAsync {
    private final SubscriptionsCoupons sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public SubscriptionsCouponsAsync(SubscriptionsCoupons sync) {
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
     * Redeem a coupon on a subscription
     *
     * <p>Plan feature.
     *
     * <p>Redeems a coupon's code on a running subscription (active or in its trial, no cancellation
     * or plan change pending) now, with every check a code takes: its own discount, or the offer it
     * gives, from today, discounts from the next period. Counted on the coupon.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @param redeemCoupon the request body
     * @return the response body, once received
     */
    public CompletableFuture<Subscription> redeem(
            final String idOrExternalId,
            final String idempotencyKey,
            final RedeemCoupon redeemCoupon) {
        return redeem(idOrExternalId, idempotencyKey, redeemCoupon, RequestOptions.none());
    }

    /**
     * Redeem a coupon on a subscription
     *
     * <p>Plan feature.
     *
     * <p>Redeems a coupon's code on a running subscription (active or in its trial, no cancellation
     * or plan change pending) now, with every check a code takes: its own discount, or the offer it
     * gives, from today, discounts from the next period. Counted on the coupon.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @param redeemCoupon the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Subscription> redeem(
            final String idOrExternalId,
            final String idempotencyKey,
            final RedeemCoupon redeemCoupon,
            final RequestOptions requestOptions) {
        return sync.exchangeRedeem(idOrExternalId, idempotencyKey, redeemCoupon, requestOptions)
                .sendAsync();
    }

    /**
     * End a coupon's redemption on a subscription
     *
     * <p>Ends what the code redeemed on the subscription gives, now: its own discount (and its
     * funded credit), or every grant of the offer it gave, as ending each grant does. <code>
     * {coupon}</code> is the coupon's id or its code, as the subscription's <code>coupons</code>
     * list it.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param coupon the {@code coupon} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Subscription> end(final String idOrExternalId, final String coupon) {
        return end(
                idOrExternalId,
                coupon,
                SubscriptionsCouponsEndOptions.none(),
                RequestOptions.none());
    }

    /**
     * End a coupon's redemption on a subscription
     *
     * <p>Ends what the code redeemed on the subscription gives, now: its own discount (and its
     * funded credit), or every grant of the offer it gave, as ending each grant does. <code>
     * {coupon}</code> is the coupon's id or its code, as the subscription's <code>coupons</code>
     * list it.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param coupon the {@code coupon} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Subscription> end(
            final String idOrExternalId,
            final String coupon,
            final SubscriptionsCouponsEndOptions options) {
        return end(idOrExternalId, coupon, options, RequestOptions.none());
    }

    /**
     * End a coupon's redemption on a subscription
     *
     * <p>Ends what the code redeemed on the subscription gives, now: its own discount (and its
     * funded credit), or every grant of the offer it gave, as ending each grant does. <code>
     * {coupon}</code> is the coupon's id or its code, as the subscription's <code>coupons</code>
     * list it.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param coupon the {@code coupon} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Subscription> end(
            final String idOrExternalId, final String coupon, final RequestOptions requestOptions) {
        return end(idOrExternalId, coupon, SubscriptionsCouponsEndOptions.none(), requestOptions);
    }

    /**
     * End a coupon's redemption on a subscription
     *
     * <p>Ends what the code redeemed on the subscription gives, now: its own discount (and its
     * funded credit), or every grant of the offer it gave, as ending each grant does. <code>
     * {coupon}</code> is the coupon's id or its code, as the subscription's <code>coupons</code>
     * list it.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param coupon the {@code coupon} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Subscription> end(
            final String idOrExternalId,
            final String coupon,
            final SubscriptionsCouponsEndOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeEnd(idOrExternalId, coupon, options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Redeem a coupon on a subscription
         *
         * <p>Plan feature.
         *
         * <p>Redeems a coupon's code on a running subscription (active or in its trial, no
         * cancellation or plan change pending) now, with every check a code takes: its own
         * discount, or the offer it gives, from today, discounts from the next period. Counted on
         * the coupon.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @param redeemCoupon the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Subscription>> redeem(
                final String idOrExternalId,
                final String idempotencyKey,
                final RedeemCoupon redeemCoupon) {
            return redeem(idOrExternalId, idempotencyKey, redeemCoupon, RequestOptions.none());
        }

        /**
         * Redeem a coupon on a subscription
         *
         * <p>Plan feature.
         *
         * <p>Redeems a coupon's code on a running subscription (active or in its trial, no
         * cancellation or plan change pending) now, with every check a code takes: its own
         * discount, or the offer it gives, from today, discounts from the next period. Counted on
         * the coupon.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @param redeemCoupon the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Subscription>> redeem(
                final String idOrExternalId,
                final String idempotencyKey,
                final RedeemCoupon redeemCoupon,
                final RequestOptions requestOptions) {
            return sync.exchangeRedeem(idOrExternalId, idempotencyKey, redeemCoupon, requestOptions)
                    .sendRawAsync();
        }

        /**
         * End a coupon's redemption on a subscription
         *
         * <p>Ends what the code redeemed on the subscription gives, now: its own discount (and its
         * funded credit), or every grant of the offer it gave, as ending each grant does. <code>
         * {coupon}</code> is the coupon's id or its code, as the subscription's <code>coupons
         * </code> list it.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param coupon the {@code coupon} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Subscription>> end(
                final String idOrExternalId, final String coupon) {
            return end(
                    idOrExternalId,
                    coupon,
                    SubscriptionsCouponsEndOptions.none(),
                    RequestOptions.none());
        }

        /**
         * End a coupon's redemption on a subscription
         *
         * <p>Ends what the code redeemed on the subscription gives, now: its own discount (and its
         * funded credit), or every grant of the offer it gave, as ending each grant does. <code>
         * {coupon}</code> is the coupon's id or its code, as the subscription's <code>coupons
         * </code> list it.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param coupon the {@code coupon} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Subscription>> end(
                final String idOrExternalId,
                final String coupon,
                final SubscriptionsCouponsEndOptions options) {
            return end(idOrExternalId, coupon, options, RequestOptions.none());
        }

        /**
         * End a coupon's redemption on a subscription
         *
         * <p>Ends what the code redeemed on the subscription gives, now: its own discount (and its
         * funded credit), or every grant of the offer it gave, as ending each grant does. <code>
         * {coupon}</code> is the coupon's id or its code, as the subscription's <code>coupons
         * </code> list it.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param coupon the {@code coupon} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Subscription>> end(
                final String idOrExternalId,
                final String coupon,
                final RequestOptions requestOptions) {
            return end(
                    idOrExternalId, coupon, SubscriptionsCouponsEndOptions.none(), requestOptions);
        }

        /**
         * End a coupon's redemption on a subscription
         *
         * <p>Ends what the code redeemed on the subscription gives, now: its own discount (and its
         * funded credit), or every grant of the offer it gave, as ending each grant does. <code>
         * {coupon}</code> is the coupon's id or its code, as the subscription's <code>coupons
         * </code> list it.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param coupon the {@code coupon} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Subscription>> end(
                final String idOrExternalId,
                final String coupon,
                final SubscriptionsCouponsEndOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeEnd(idOrExternalId, coupon, options, requestOptions).sendRawAsync();
        }
    }
}
