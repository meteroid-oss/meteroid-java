// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.Invoice;
import com.meteroid.models.RecordPayment;
import com.meteroid.models.ReversePayment;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code invoices.payments} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class InvoicesPaymentsAsync {
    private final InvoicesPayments sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public InvoicesPaymentsAsync(InvoicesPayments sync) {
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
     * Record a payment
     *
     * <p>Records a payment received outside Meteroid, in part or in whole: paying what is due makes
     * the invoice paid. A written-off invoice takes it too: it is <code>finalized</code> again,
     * collected as before it was written off. An <code>Idempotency-Key</code> is required: a retry
     * never records it twice.
     *
     * @param id the {@code id} path parameter
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @param recordPayment the request body
     * @return the response body, once received
     */
    public CompletableFuture<Invoice> create(
            final String id, final String idempotencyKey, final RecordPayment recordPayment) {
        return create(id, idempotencyKey, recordPayment, RequestOptions.none());
    }

    /**
     * Record a payment
     *
     * <p>Records a payment received outside Meteroid, in part or in whole: paying what is due makes
     * the invoice paid. A written-off invoice takes it too: it is <code>finalized</code> again,
     * collected as before it was written off. An <code>Idempotency-Key</code> is required: a retry
     * never records it twice.
     *
     * @param id the {@code id} path parameter
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @param recordPayment the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Invoice> create(
            final String id,
            final String idempotencyKey,
            final RecordPayment recordPayment,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(id, idempotencyKey, recordPayment, requestOptions).sendAsync();
    }

    /**
     * Reverse a payment
     *
     * <p>Records that a payment recorded by hand was clawed back in whole (returned, charged
     * back…). An <code>Idempotency-Key</code> is required.
     *
     * @param id the {@code id} path parameter
     * @param paymentId the {@code payment_id} path parameter
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @param reversePayment the request body
     * @return the response body, once received
     */
    public CompletableFuture<Invoice> reverse(
            final String id,
            final String paymentId,
            final String idempotencyKey,
            final ReversePayment reversePayment) {
        return reverse(id, paymentId, idempotencyKey, reversePayment, RequestOptions.none());
    }

    /**
     * Reverse a payment
     *
     * <p>Records that a payment recorded by hand was clawed back in whole (returned, charged
     * back…). An <code>Idempotency-Key</code> is required.
     *
     * @param id the {@code id} path parameter
     * @param paymentId the {@code payment_id} path parameter
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @param reversePayment the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Invoice> reverse(
            final String id,
            final String paymentId,
            final String idempotencyKey,
            final ReversePayment reversePayment,
            final RequestOptions requestOptions) {
        return sync.exchangeReverse(id, paymentId, idempotencyKey, reversePayment, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Record a payment
         *
         * <p>Records a payment received outside Meteroid, in part or in whole: paying what is due
         * makes the invoice paid. A written-off invoice takes it too: it is <code>finalized</code>
         * again, collected as before it was written off. An <code>Idempotency-Key</code> is
         * required: a retry never records it twice.
         *
         * @param id the {@code id} path parameter
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @param recordPayment the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Invoice>> create(
                final String id, final String idempotencyKey, final RecordPayment recordPayment) {
            return create(id, idempotencyKey, recordPayment, RequestOptions.none());
        }

        /**
         * Record a payment
         *
         * <p>Records a payment received outside Meteroid, in part or in whole: paying what is due
         * makes the invoice paid. A written-off invoice takes it too: it is <code>finalized</code>
         * again, collected as before it was written off. An <code>Idempotency-Key</code> is
         * required: a retry never records it twice.
         *
         * @param id the {@code id} path parameter
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @param recordPayment the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Invoice>> create(
                final String id,
                final String idempotencyKey,
                final RecordPayment recordPayment,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(id, idempotencyKey, recordPayment, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Reverse a payment
         *
         * <p>Records that a payment recorded by hand was clawed back in whole (returned, charged
         * back…). An <code>Idempotency-Key</code> is required.
         *
         * @param id the {@code id} path parameter
         * @param paymentId the {@code payment_id} path parameter
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @param reversePayment the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Invoice>> reverse(
                final String id,
                final String paymentId,
                final String idempotencyKey,
                final ReversePayment reversePayment) {
            return reverse(id, paymentId, idempotencyKey, reversePayment, RequestOptions.none());
        }

        /**
         * Reverse a payment
         *
         * <p>Records that a payment recorded by hand was clawed back in whole (returned, charged
         * back…). An <code>Idempotency-Key</code> is required.
         *
         * @param id the {@code id} path parameter
         * @param paymentId the {@code payment_id} path parameter
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @param reversePayment the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Invoice>> reverse(
                final String id,
                final String paymentId,
                final String idempotencyKey,
                final ReversePayment reversePayment,
                final RequestOptions requestOptions) {
            return sync.exchangeReverse(
                            id, paymentId, idempotencyKey, reversePayment, requestOptions)
                    .sendRawAsync();
        }
    }
}
