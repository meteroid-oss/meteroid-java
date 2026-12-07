// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.ExtendTrial;
import com.meteroid.models.Subscription;
import com.meteroid.models.TrialEndPreview;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code subscriptions.trial} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class SubscriptionsTrialAsync {
    private final SubscriptionsTrial sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public SubscriptionsTrialAsync(SubscriptionsTrial sync) {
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
     * End a subscription's trial now
     *
     * <p>The trial ends today and its end action applies now: a converting trial starts billing
     * today, its opening invoice issued; one cancelling at its end ends the subscription today; one
     * switching plan switches today; one awaiting a decision converts. An <code>Idempotency-Key
     * </code> is required.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<Subscription> end(
            final String idOrExternalId, final String idempotencyKey) {
        return end(idOrExternalId, idempotencyKey, RequestOptions.none());
    }

    /**
     * End a subscription's trial now
     *
     * <p>The trial ends today and its end action applies now: a converting trial starts billing
     * today, its opening invoice issued; one cancelling at its end ends the subscription today; one
     * switching plan switches today; one awaiting a decision converts. An <code>Idempotency-Key
     * </code> is required.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Subscription> end(
            final String idOrExternalId,
            final String idempotencyKey,
            final RequestOptions requestOptions) {
        return sync.exchangeEnd(idOrExternalId, idempotencyKey, requestOptions).sendAsync();
    }

    /**
     * Preview ending a subscription's trial now
     *
     * <p>What <code>POST …/trial/end</code> would do today, nothing written: how the trial ends,
     * the invoice it issues (the opening invoice of a conversion, priced as the checkout prices
     * it), and the subscription it leaves.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<TrialEndPreview> previewEnd(final String idOrExternalId) {
        return previewEnd(idOrExternalId, RequestOptions.none());
    }

    /**
     * Preview ending a subscription's trial now
     *
     * <p>What <code>POST …/trial/end</code> would do today, nothing written: how the trial ends,
     * the invoice it issues (the opening invoice of a conversion, priced as the checkout prices
     * it), and the subscription it leaves.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<TrialEndPreview> previewEnd(
            final String idOrExternalId, final RequestOptions requestOptions) {
        return sync.exchangePreviewEnd(idOrExternalId, requestOptions).sendAsync();
    }

    /**
     * Extend a subscription's trial
     *
     * <p>Its end moves later, to <code>end_date</code> or by <code>days</code>, and what follows it
     * with it: a trial cancelling at its end cancels on the new one, a trial switching plan
     * switches then, billing starts on the new end. A trial awaiting a decision is extended from
     * today. Refused while other changes are scheduled from its current end.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param extendTrial the request body
     * @return the response body, once received
     */
    public CompletableFuture<Subscription> extend(
            final String idOrExternalId, final ExtendTrial extendTrial) {
        return extend(
                idOrExternalId,
                extendTrial,
                SubscriptionsTrialExtendOptions.none(),
                RequestOptions.none());
    }

    /**
     * Extend a subscription's trial
     *
     * <p>Its end moves later, to <code>end_date</code> or by <code>days</code>, and what follows it
     * with it: a trial cancelling at its end cancels on the new one, a trial switching plan
     * switches then, billing starts on the new end. A trial awaiting a decision is extended from
     * today. Refused while other changes are scheduled from its current end.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param extendTrial the request body
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Subscription> extend(
            final String idOrExternalId,
            final ExtendTrial extendTrial,
            final SubscriptionsTrialExtendOptions options) {
        return extend(idOrExternalId, extendTrial, options, RequestOptions.none());
    }

    /**
     * Extend a subscription's trial
     *
     * <p>Its end moves later, to <code>end_date</code> or by <code>days</code>, and what follows it
     * with it: a trial cancelling at its end cancels on the new one, a trial switching plan
     * switches then, billing starts on the new end. A trial awaiting a decision is extended from
     * today. Refused while other changes are scheduled from its current end.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param extendTrial the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Subscription> extend(
            final String idOrExternalId,
            final ExtendTrial extendTrial,
            final RequestOptions requestOptions) {
        return extend(
                idOrExternalId,
                extendTrial,
                SubscriptionsTrialExtendOptions.none(),
                requestOptions);
    }

    /**
     * Extend a subscription's trial
     *
     * <p>Its end moves later, to <code>end_date</code> or by <code>days</code>, and what follows it
     * with it: a trial cancelling at its end cancels on the new one, a trial switching plan
     * switches then, billing starts on the new end. A trial awaiting a decision is extended from
     * today. Refused while other changes are scheduled from its current end.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param extendTrial the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Subscription> extend(
            final String idOrExternalId,
            final ExtendTrial extendTrial,
            final SubscriptionsTrialExtendOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeExtend(idOrExternalId, extendTrial, options, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * End a subscription's trial now
         *
         * <p>The trial ends today and its end action applies now: a converting trial starts billing
         * today, its opening invoice issued; one cancelling at its end ends the subscription today;
         * one switching plan switches today; one awaiting a decision converts. An <code>
         * Idempotency-Key</code> is required.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Subscription>> end(
                final String idOrExternalId, final String idempotencyKey) {
            return end(idOrExternalId, idempotencyKey, RequestOptions.none());
        }

        /**
         * End a subscription's trial now
         *
         * <p>The trial ends today and its end action applies now: a converting trial starts billing
         * today, its opening invoice issued; one cancelling at its end ends the subscription today;
         * one switching plan switches today; one awaiting a decision converts. An <code>
         * Idempotency-Key</code> is required.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Subscription>> end(
                final String idOrExternalId,
                final String idempotencyKey,
                final RequestOptions requestOptions) {
            return sync.exchangeEnd(idOrExternalId, idempotencyKey, requestOptions).sendRawAsync();
        }

        /**
         * Preview ending a subscription's trial now
         *
         * <p>What <code>POST …/trial/end</code> would do today, nothing written: how the trial
         * ends, the invoice it issues (the opening invoice of a conversion, priced as the checkout
         * prices it), and the subscription it leaves.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TrialEndPreview>> previewEnd(
                final String idOrExternalId) {
            return previewEnd(idOrExternalId, RequestOptions.none());
        }

        /**
         * Preview ending a subscription's trial now
         *
         * <p>What <code>POST …/trial/end</code> would do today, nothing written: how the trial
         * ends, the invoice it issues (the opening invoice of a conversion, priced as the checkout
         * prices it), and the subscription it leaves.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TrialEndPreview>> previewEnd(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return sync.exchangePreviewEnd(idOrExternalId, requestOptions).sendRawAsync();
        }

        /**
         * Extend a subscription's trial
         *
         * <p>Its end moves later, to <code>end_date</code> or by <code>days</code>, and what
         * follows it with it: a trial cancelling at its end cancels on the new one, a trial
         * switching plan switches then, billing starts on the new end. A trial awaiting a decision
         * is extended from today. Refused while other changes are scheduled from its current end.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param extendTrial the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Subscription>> extend(
                final String idOrExternalId, final ExtendTrial extendTrial) {
            return extend(
                    idOrExternalId,
                    extendTrial,
                    SubscriptionsTrialExtendOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Extend a subscription's trial
         *
         * <p>Its end moves later, to <code>end_date</code> or by <code>days</code>, and what
         * follows it with it: a trial cancelling at its end cancels on the new one, a trial
         * switching plan switches then, billing starts on the new end. A trial awaiting a decision
         * is extended from today. Refused while other changes are scheduled from its current end.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param extendTrial the request body
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Subscription>> extend(
                final String idOrExternalId,
                final ExtendTrial extendTrial,
                final SubscriptionsTrialExtendOptions options) {
            return extend(idOrExternalId, extendTrial, options, RequestOptions.none());
        }

        /**
         * Extend a subscription's trial
         *
         * <p>Its end moves later, to <code>end_date</code> or by <code>days</code>, and what
         * follows it with it: a trial cancelling at its end cancels on the new one, a trial
         * switching plan switches then, billing starts on the new end. A trial awaiting a decision
         * is extended from today. Refused while other changes are scheduled from its current end.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param extendTrial the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Subscription>> extend(
                final String idOrExternalId,
                final ExtendTrial extendTrial,
                final RequestOptions requestOptions) {
            return extend(
                    idOrExternalId,
                    extendTrial,
                    SubscriptionsTrialExtendOptions.none(),
                    requestOptions);
        }

        /**
         * Extend a subscription's trial
         *
         * <p>Its end moves later, to <code>end_date</code> or by <code>days</code>, and what
         * follows it with it: a trial cancelling at its end cancels on the new one, a trial
         * switching plan switches then, billing starts on the new end. A trial awaiting a decision
         * is extended from today. Refused while other changes are scheduled from its current end.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param extendTrial the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Subscription>> extend(
                final String idOrExternalId,
                final ExtendTrial extendTrial,
                final SubscriptionsTrialExtendOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeExtend(idOrExternalId, extendTrial, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
