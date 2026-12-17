// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.ChangePlan;
import com.meteroid.models.ChangePreview;
import com.meteroid.models.ChangeResult;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code subscriptions.plan_change} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class SubscriptionsPlanChangeAsync {
    private final SubscriptionsPlanChange sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public SubscriptionsPlanChangeAsync(SubscriptionsPlanChange sync) {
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
     * @return the response body, once received
     */
    public CompletableFuture<ChangeResult> create(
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
     * @return the response body, once received
     */
    public CompletableFuture<ChangeResult> create(
            final String idOrExternalId,
            final String idempotencyKey,
            final ChangePlan changePlan,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(idOrExternalId, idempotencyKey, changePlan, requestOptions)
                .sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<ChangePreview> preview(
            final String idOrExternalId, final ChangePlan changePlan) {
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
     * @return the response body, once received
     */
    public CompletableFuture<ChangePreview> preview(
            final String idOrExternalId,
            final ChangePlan changePlan,
            final RequestOptions requestOptions) {
        return sync.exchangePreview(idOrExternalId, changePlan, requestOptions).sendAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangeResult>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangeResult>> create(
                final String idOrExternalId,
                final String idempotencyKey,
                final ChangePlan changePlan,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(idOrExternalId, idempotencyKey, changePlan, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangePreview>> preview(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangePreview>> preview(
                final String idOrExternalId,
                final ChangePlan changePlan,
                final RequestOptions requestOptions) {
            return sync.exchangePreview(idOrExternalId, changePlan, requestOptions).sendRawAsync();
        }
    }
}
