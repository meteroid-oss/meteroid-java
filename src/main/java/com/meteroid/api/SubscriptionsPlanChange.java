// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.ChangePlan;
import com.meteroid.models.ChangePreview;
import com.meteroid.models.ChangeResult;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.Objects;

/**
 * The {@code subscriptions.plan_change} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class SubscriptionsPlanChange {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public SubscriptionsPlanChange(MeteroidHttpClient client) {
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
     * Change the plan
     *
     * <p>Moves the subscription to another plan, option or version. Seat counts and levels on the
     * new plan default to those held. An <code>Idempotency-Key</code> is required. Which <code>when
     * </code> each direction takes:
     *
     * <p>- <code>upgrade</code> or <code>lateral</code>: <code>immediate</code> (prorated) or
     * <code>period_end</code>. - <code>downgrade</code> (any fixed fee, credit pack or billing
     * period lower or dropped, or a plan billing nothing): <code>period_end</code> only; <code>
     * immediate</code> answers 422 <code>when_refused</code>. From a plan billing nothing to one
     * that bills is always an <code>upgrade</code>. - Under a minimum commitment, any direction:
     * <code>period_end</code> only. - On a given date: a phase from that date (<code>
     * POST …/timeline</code>, Enterprise), not a <code>when</code>.
     *
     * <p>The preview answers the <code>direction</code> before the change is sent.
     *
     * <p>With <code>checkout</code>, an immediate upgrade the customer can pay online is sold at a
     * checkout: the answer is <code>checkout_required</code> with the checkout's <code>url</code>,
     * and the change is made once paid.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @param changePlan the request body
     * @return the response body
     */
    public ChangeResult create(
            final String idOrExternalId, final String idempotencyKey, final ChangePlan changePlan) {
        return create(idOrExternalId, idempotencyKey, changePlan, RequestOptions.none());
    }

    /**
     * Change the plan
     *
     * <p>Moves the subscription to another plan, option or version. Seat counts and levels on the
     * new plan default to those held. An <code>Idempotency-Key</code> is required. Which <code>when
     * </code> each direction takes:
     *
     * <p>- <code>upgrade</code> or <code>lateral</code>: <code>immediate</code> (prorated) or
     * <code>period_end</code>. - <code>downgrade</code> (any fixed fee, credit pack or billing
     * period lower or dropped, or a plan billing nothing): <code>period_end</code> only; <code>
     * immediate</code> answers 422 <code>when_refused</code>. From a plan billing nothing to one
     * that bills is always an <code>upgrade</code>. - Under a minimum commitment, any direction:
     * <code>period_end</code> only. - On a given date: a phase from that date (<code>
     * POST …/timeline</code>, Enterprise), not a <code>when</code>.
     *
     * <p>The preview answers the <code>direction</code> before the change is sent.
     *
     * <p>With <code>checkout</code>, an immediate upgrade the customer can pay online is sold at a
     * checkout: the answer is <code>checkout_required</code> with the checkout's <code>url</code>,
     * and the change is made once paid.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @param changePlan the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ChangeResult create(
            final String idOrExternalId,
            final String idempotencyKey,
            final ChangePlan changePlan,
            final RequestOptions requestOptions) {
        return exchangeCreate(idOrExternalId, idempotencyKey, changePlan, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<ChangeResult> exchangeCreate(
            final String idOrExternalId,
            final String idempotencyKey,
            final ChangePlan changePlan,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(idempotencyKey, "Idempotency-Key");
        Objects.requireNonNull(changePlan, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("plan-change")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        headers.set("Idempotency-Key", Utils.serializeQueryParam(idempotencyKey));
        return client.call("POST", url)
                .headers(headers.build())
                .json(changePlan)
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
     * Preview a plan change
     *
     * <p>What moving to another plan (or option, or version) would bill and leave, nothing written.
     * <code>direction</code> and <code>when</code> read as on <code>change_plan</code>: a downgrade
     * is <code>period_end</code> only.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param changePlan the request body
     * @return the response body
     */
    public ChangePreview preview(final String idOrExternalId, final ChangePlan changePlan) {
        return preview(idOrExternalId, changePlan, RequestOptions.none());
    }

    /**
     * Preview a plan change
     *
     * <p>What moving to another plan (or option, or version) would bill and leave, nothing written.
     * <code>direction</code> and <code>when</code> read as on <code>change_plan</code>: a downgrade
     * is <code>period_end</code> only.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param changePlan the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ChangePreview preview(
            final String idOrExternalId,
            final ChangePlan changePlan,
            final RequestOptions requestOptions) {
        return exchangePreview(idOrExternalId, changePlan, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<ChangePreview> exchangePreview(
            final String idOrExternalId,
            final ChangePlan changePlan,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(changePlan, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("plan-change/preview")
                        .build();
        return client.call("POST", url)
                .json(changePlan)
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
         * Change the plan
         *
         * <p>Moves the subscription to another plan, option or version. Seat counts and levels on
         * the new plan default to those held. An <code>Idempotency-Key</code> is required. Which
         * <code>when</code> each direction takes:
         *
         * <p>- <code>upgrade</code> or <code>lateral</code>: <code>immediate</code> (prorated) or
         * <code>period_end</code>. - <code>downgrade</code> (any fixed fee, credit pack or billing
         * period lower or dropped, or a plan billing nothing): <code>period_end</code> only; <code>
         * immediate</code> answers 422 <code>when_refused</code>. From a plan billing nothing to
         * one that bills is always an <code>upgrade</code>. - Under a minimum commitment, any
         * direction: <code>period_end</code> only. - On a given date: a phase from that date (
         * <code>POST …/timeline</code>, Enterprise), not a <code>when</code>.
         *
         * <p>The preview answers the <code>direction</code> before the change is sent.
         *
         * <p>With <code>checkout</code>, an immediate upgrade the customer can pay online is sold
         * at a checkout: the answer is <code>checkout_required</code> with the checkout's <code>url
         * </code>, and the change is made once paid.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @param changePlan the request body
         * @return the status, headers and body
         */
        public ApiResponse<ChangeResult> create(
                final String idOrExternalId,
                final String idempotencyKey,
                final ChangePlan changePlan) {
            return create(idOrExternalId, idempotencyKey, changePlan, RequestOptions.none());
        }

        /**
         * Change the plan
         *
         * <p>Moves the subscription to another plan, option or version. Seat counts and levels on
         * the new plan default to those held. An <code>Idempotency-Key</code> is required. Which
         * <code>when</code> each direction takes:
         *
         * <p>- <code>upgrade</code> or <code>lateral</code>: <code>immediate</code> (prorated) or
         * <code>period_end</code>. - <code>downgrade</code> (any fixed fee, credit pack or billing
         * period lower or dropped, or a plan billing nothing): <code>period_end</code> only; <code>
         * immediate</code> answers 422 <code>when_refused</code>. From a plan billing nothing to
         * one that bills is always an <code>upgrade</code>. - Under a minimum commitment, any
         * direction: <code>period_end</code> only. - On a given date: a phase from that date (
         * <code>POST …/timeline</code>, Enterprise), not a <code>when</code>.
         *
         * <p>The preview answers the <code>direction</code> before the change is sent.
         *
         * <p>With <code>checkout</code>, an immediate upgrade the customer can pay online is sold
         * at a checkout: the answer is <code>checkout_required</code> with the checkout's <code>url
         * </code>, and the change is made once paid.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @param changePlan the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ChangeResult> create(
                final String idOrExternalId,
                final String idempotencyKey,
                final ChangePlan changePlan,
                final RequestOptions requestOptions) {
            return SubscriptionsPlanChange.this
                    .exchangeCreate(idOrExternalId, idempotencyKey, changePlan, requestOptions)
                    .sendRaw();
        }

        /**
         * Preview a plan change
         *
         * <p>What moving to another plan (or option, or version) would bill and leave, nothing
         * written. <code>direction</code> and <code>when</code> read as on <code>change_plan</code>
         * : a downgrade is <code>period_end</code> only.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param changePlan the request body
         * @return the status, headers and body
         */
        public ApiResponse<ChangePreview> preview(
                final String idOrExternalId, final ChangePlan changePlan) {
            return preview(idOrExternalId, changePlan, RequestOptions.none());
        }

        /**
         * Preview a plan change
         *
         * <p>What moving to another plan (or option, or version) would bill and leave, nothing
         * written. <code>direction</code> and <code>when</code> read as on <code>change_plan</code>
         * : a downgrade is <code>period_end</code> only.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param changePlan the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ChangePreview> preview(
                final String idOrExternalId,
                final ChangePlan changePlan,
                final RequestOptions requestOptions) {
            return SubscriptionsPlanChange.this
                    .exchangePreview(idOrExternalId, changePlan, requestOptions)
                    .sendRaw();
        }
    }
}
