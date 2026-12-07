// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.RedeemCoupon;
import com.meteroid.models.Subscription;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.Objects;

/**
 * The {@code subscriptions.coupons} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class SubscriptionsCoupons {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public SubscriptionsCoupons(MeteroidHttpClient client) {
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
     * @return the response body
     */
    public Subscription redeem(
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
     * @return the response body
     */
    public Subscription redeem(
            final String idOrExternalId,
            final String idempotencyKey,
            final RedeemCoupon redeemCoupon,
            final RequestOptions requestOptions) {
        return exchangeRedeem(idOrExternalId, idempotencyKey, redeemCoupon, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Subscription> exchangeRedeem(
            final String idOrExternalId,
            final String idempotencyKey,
            final RedeemCoupon redeemCoupon,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(idempotencyKey, "Idempotency-Key");
        Objects.requireNonNull(redeemCoupon, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("coupons")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        headers.set("Idempotency-Key", Utils.serializeQueryParam(idempotencyKey));
        return client.call("POST", url)
                .headers(headers.build())
                .json(redeemCoupon)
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
                .returning(Subscription.class);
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
     * @return the response body
     */
    public Subscription end(final String idOrExternalId, final String coupon) {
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
     * @return the response body
     */
    public Subscription end(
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
     * @return the response body
     */
    public Subscription end(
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
     * @return the response body
     */
    public Subscription end(
            final String idOrExternalId,
            final String coupon,
            final SubscriptionsCouponsEndOptions options,
            final RequestOptions requestOptions) {
        return exchangeEnd(idOrExternalId, coupon, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Subscription> exchangeEnd(
            final String idOrExternalId,
            final String coupon,
            final SubscriptionsCouponsEndOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(coupon, "coupon");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("coupons")
                        .addPathSegment(Utils.pathSegment("coupon", coupon))
                        .addPathSegments("end")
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
                .returning(Subscription.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<Subscription> redeem(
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
         * @return the status, headers and body
         */
        public ApiResponse<Subscription> redeem(
                final String idOrExternalId,
                final String idempotencyKey,
                final RedeemCoupon redeemCoupon,
                final RequestOptions requestOptions) {
            return SubscriptionsCoupons.this
                    .exchangeRedeem(idOrExternalId, idempotencyKey, redeemCoupon, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<Subscription> end(final String idOrExternalId, final String coupon) {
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
         * @return the status, headers and body
         */
        public ApiResponse<Subscription> end(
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
         * @return the status, headers and body
         */
        public ApiResponse<Subscription> end(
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
         * @return the status, headers and body
         */
        public ApiResponse<Subscription> end(
                final String idOrExternalId,
                final String coupon,
                final SubscriptionsCouponsEndOptions options,
                final RequestOptions requestOptions) {
            return SubscriptionsCoupons.this
                    .exchangeEnd(idOrExternalId, coupon, options, requestOptions)
                    .sendRaw();
        }
    }
}
