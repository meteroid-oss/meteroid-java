// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.AmendSubscription;
import com.meteroid.models.ChangePreview;
import com.meteroid.models.ChangeResult;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.Objects;

/**
 * The {@code subscriptions.amendments} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class SubscriptionsAmendments {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public SubscriptionsAmendments(MeteroidHttpClient client) {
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
     * Amend a subscription
     *
     * <p>Changes its charges and add-ons without changing its plan: charges added (each with one
     * price in the subscription's currency), repriced (<code>edit</code>) or removed by product
     * code; add-ons added, held at another quantity or removed by code. <code>immediate</code>
     * (prorated) or at <code>period_end</code>. An immediate change's adjustment invoice carries no
     * coupon: coupons discount period invoices only. An <code>Idempotency-Key</code> is required.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @param amendSubscription the request body
     * @return the response body
     */
    public ChangeResult create(
            final String idOrExternalId,
            final String idempotencyKey,
            final AmendSubscription amendSubscription) {
        return create(idOrExternalId, idempotencyKey, amendSubscription, RequestOptions.none());
    }

    /**
     * Amend a subscription
     *
     * <p>Changes its charges and add-ons without changing its plan: charges added (each with one
     * price in the subscription's currency), repriced (<code>edit</code>) or removed by product
     * code; add-ons added, held at another quantity or removed by code. <code>immediate</code>
     * (prorated) or at <code>period_end</code>. An immediate change's adjustment invoice carries no
     * coupon: coupons discount period invoices only. An <code>Idempotency-Key</code> is required.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @param amendSubscription the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ChangeResult create(
            final String idOrExternalId,
            final String idempotencyKey,
            final AmendSubscription amendSubscription,
            final RequestOptions requestOptions) {
        return exchangeCreate(idOrExternalId, idempotencyKey, amendSubscription, requestOptions)
                .send();
    }

    MeteroidHttpClient.Exchange<ChangeResult> exchangeCreate(
            final String idOrExternalId,
            final String idempotencyKey,
            final AmendSubscription amendSubscription,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(idempotencyKey, "Idempotency-Key");
        Objects.requireNonNull(amendSubscription, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("amendments")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        headers.set("Idempotency-Key", Utils.serializeQueryParam(idempotencyKey));
        return client.call("POST", url)
                .headers(headers.build())
                .json(amendSubscription)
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
                .returning(ChangeResult.class);
    }

    /**
     * Preview an amendment
     *
     * <p>What changing the subscription's charges and add-ons would bill and leave, nothing
     * written: the documents it issues and the subscription after it. <code>when</code> is
     * required, <code>immediate</code> or <code>period_end</code>. A charge selling credit is
     * refused (<code>403 feature_not_available</code>) unless the organization's plan includes
     * credit pricing. No <code>Idempotency-Key</code> is taken.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param amendSubscription the request body
     * @return the response body
     */
    public ChangePreview preview(
            final String idOrExternalId, final AmendSubscription amendSubscription) {
        return preview(idOrExternalId, amendSubscription, RequestOptions.none());
    }

    /**
     * Preview an amendment
     *
     * <p>What changing the subscription's charges and add-ons would bill and leave, nothing
     * written: the documents it issues and the subscription after it. <code>when</code> is
     * required, <code>immediate</code> or <code>period_end</code>. A charge selling credit is
     * refused (<code>403 feature_not_available</code>) unless the organization's plan includes
     * credit pricing. No <code>Idempotency-Key</code> is taken.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param amendSubscription the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ChangePreview preview(
            final String idOrExternalId,
            final AmendSubscription amendSubscription,
            final RequestOptions requestOptions) {
        return exchangePreview(idOrExternalId, amendSubscription, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<ChangePreview> exchangePreview(
            final String idOrExternalId,
            final AmendSubscription amendSubscription,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(amendSubscription, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("amendments/preview")
                        .build();
        return client.call("POST", url)
                .json(amendSubscription)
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
                .returning(ChangePreview.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Amend a subscription
         *
         * <p>Changes its charges and add-ons without changing its plan: charges added (each with
         * one price in the subscription's currency), repriced (<code>edit</code>) or removed by
         * product code; add-ons added, held at another quantity or removed by code. <code>immediate
         * </code> (prorated) or at <code>period_end</code>. An immediate change's adjustment
         * invoice carries no coupon: coupons discount period invoices only. An <code>
         * Idempotency-Key</code> is required.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @param amendSubscription the request body
         * @return the status, headers and body
         */
        public ApiResponse<ChangeResult> create(
                final String idOrExternalId,
                final String idempotencyKey,
                final AmendSubscription amendSubscription) {
            return create(idOrExternalId, idempotencyKey, amendSubscription, RequestOptions.none());
        }

        /**
         * Amend a subscription
         *
         * <p>Changes its charges and add-ons without changing its plan: charges added (each with
         * one price in the subscription's currency), repriced (<code>edit</code>) or removed by
         * product code; add-ons added, held at another quantity or removed by code. <code>immediate
         * </code> (prorated) or at <code>period_end</code>. An immediate change's adjustment
         * invoice carries no coupon: coupons discount period invoices only. An <code>
         * Idempotency-Key</code> is required.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @param amendSubscription the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ChangeResult> create(
                final String idOrExternalId,
                final String idempotencyKey,
                final AmendSubscription amendSubscription,
                final RequestOptions requestOptions) {
            return SubscriptionsAmendments.this
                    .exchangeCreate(
                            idOrExternalId, idempotencyKey, amendSubscription, requestOptions)
                    .sendRaw();
        }

        /**
         * Preview an amendment
         *
         * <p>What changing the subscription's charges and add-ons would bill and leave, nothing
         * written: the documents it issues and the subscription after it. <code>when</code> is
         * required, <code>immediate</code> or <code>period_end</code>. A charge selling credit is
         * refused (<code>403 feature_not_available</code>) unless the organization's plan includes
         * credit pricing. No <code>Idempotency-Key</code> is taken.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param amendSubscription the request body
         * @return the status, headers and body
         */
        public ApiResponse<ChangePreview> preview(
                final String idOrExternalId, final AmendSubscription amendSubscription) {
            return preview(idOrExternalId, amendSubscription, RequestOptions.none());
        }

        /**
         * Preview an amendment
         *
         * <p>What changing the subscription's charges and add-ons would bill and leave, nothing
         * written: the documents it issues and the subscription after it. <code>when</code> is
         * required, <code>immediate</code> or <code>period_end</code>. A charge selling credit is
         * refused (<code>403 feature_not_available</code>) unless the organization's plan includes
         * credit pricing. No <code>Idempotency-Key</code> is taken.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param amendSubscription the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ChangePreview> preview(
                final String idOrExternalId,
                final AmendSubscription amendSubscription,
                final RequestOptions requestOptions) {
            return SubscriptionsAmendments.this
                    .exchangePreview(idOrExternalId, amendSubscription, requestOptions)
                    .sendRaw();
        }
    }
}
