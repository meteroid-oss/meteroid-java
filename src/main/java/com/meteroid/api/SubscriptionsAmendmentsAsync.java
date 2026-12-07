// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.AmendSubscription;
import com.meteroid.models.ChangePreview;
import com.meteroid.models.ChangeResult;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code subscriptions.amendments} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class SubscriptionsAmendmentsAsync {
    private final SubscriptionsAmendments sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public SubscriptionsAmendmentsAsync(SubscriptionsAmendments sync) {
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
     * @return the response body, once received
     */
    public CompletableFuture<ChangeResult> create(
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
     * @return the response body, once received
     */
    public CompletableFuture<ChangeResult> create(
            final String idOrExternalId,
            final String idempotencyKey,
            final AmendSubscription amendSubscription,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(
                        idOrExternalId, idempotencyKey, amendSubscription, requestOptions)
                .sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<ChangePreview> preview(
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
     * @return the response body, once received
     */
    public CompletableFuture<ChangePreview> preview(
            final String idOrExternalId,
            final AmendSubscription amendSubscription,
            final RequestOptions requestOptions) {
        return sync.exchangePreview(idOrExternalId, amendSubscription, requestOptions).sendAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangeResult>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangeResult>> create(
                final String idOrExternalId,
                final String idempotencyKey,
                final AmendSubscription amendSubscription,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            idOrExternalId, idempotencyKey, amendSubscription, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangePreview>> preview(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangePreview>> preview(
                final String idOrExternalId,
                final AmendSubscription amendSubscription,
                final RequestOptions requestOptions) {
            return sync.exchangePreview(idOrExternalId, amendSubscription, requestOptions)
                    .sendRawAsync();
        }
    }
}
