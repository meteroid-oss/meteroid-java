// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.Invoice;
import com.meteroid.models.RecordPayment;
import com.meteroid.models.ReversePayment;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.Objects;

/**
 * The {@code invoices.payments} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class InvoicesPayments {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public InvoicesPayments(MeteroidHttpClient client) {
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
     * @return the response body
     */
    public Invoice create(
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
     * @return the response body
     */
    public Invoice create(
            final String id,
            final String idempotencyKey,
            final RecordPayment recordPayment,
            final RequestOptions requestOptions) {
        return exchangeCreate(id, idempotencyKey, recordPayment, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Invoice> exchangeCreate(
            final String id,
            final String idempotencyKey,
            final RecordPayment recordPayment,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(idempotencyKey, "Idempotency-Key");
        Objects.requireNonNull(recordPayment, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/invoices")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("payments")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        headers.set("Idempotency-Key", Utils.serializeQueryParam(idempotencyKey));
        return client.call("POST", url)
                .headers(headers.build())
                .json(recordPayment)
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
                .returning(Invoice.class);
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
     * @return the response body
     */
    public Invoice reverse(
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
     * @return the response body
     */
    public Invoice reverse(
            final String id,
            final String paymentId,
            final String idempotencyKey,
            final ReversePayment reversePayment,
            final RequestOptions requestOptions) {
        return exchangeReverse(id, paymentId, idempotencyKey, reversePayment, requestOptions)
                .send();
    }

    MeteroidHttpClient.Exchange<Invoice> exchangeReverse(
            final String id,
            final String paymentId,
            final String idempotencyKey,
            final ReversePayment reversePayment,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(paymentId, "payment_id");
        Objects.requireNonNull(idempotencyKey, "Idempotency-Key");
        Objects.requireNonNull(reversePayment, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/invoices")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("payments")
                        .addPathSegment(Utils.pathSegment("payment_id", paymentId))
                        .addPathSegments("reverse")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        headers.set("Idempotency-Key", Utils.serializeQueryParam(idempotencyKey));
        return client.call("POST", url)
                .headers(headers.build())
                .json(reversePayment)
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
                .returning(Invoice.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<Invoice> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<Invoice> create(
                final String id,
                final String idempotencyKey,
                final RecordPayment recordPayment,
                final RequestOptions requestOptions) {
            return InvoicesPayments.this
                    .exchangeCreate(id, idempotencyKey, recordPayment, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<Invoice> reverse(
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
         * @return the status, headers and body
         */
        public ApiResponse<Invoice> reverse(
                final String id,
                final String paymentId,
                final String idempotencyKey,
                final ReversePayment reversePayment,
                final RequestOptions requestOptions) {
            return InvoicesPayments.this
                    .exchangeReverse(id, paymentId, idempotencyKey, reversePayment, requestOptions)
                    .sendRaw();
        }
    }
}
