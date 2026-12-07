// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.WebhookDelivery;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code webhooks.deliveries} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class WebhooksDeliveriesAsync {
    private final WebhooksDeliveries sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public WebhooksDeliveriesAsync(WebhooksDeliveries sync) {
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
     * Get a webhook delivery
     *
     * <p>One event queued for one endpoint, as its endpoint's deliveries list it: where it is in
     * its retry cycle and the last answer.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<WebhookDelivery> retrieve(final String id) {
        return retrieve(id, RequestOptions.none());
    }

    /**
     * Get a webhook delivery
     *
     * <p>One event queued for one endpoint, as its endpoint's deliveries list it: where it is in
     * its retry cycle and the last answer.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<WebhookDelivery> retrieve(
            final String id, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(id, requestOptions).sendAsync();
    }

    /**
     * Resend a webhook delivery
     *
     * <p>Sends the event to the same endpoint again, now, as the same delivery (then <code>manual
     * </code>). Attempt numbers continue from the last; an ended delivery gets a fresh retry
     * budget. Refused while the endpoint is disabled or the delivery is being sent.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<WebhookDelivery> resend(final String id) {
        return resend(id, WebhooksDeliveriesResendOptions.none(), RequestOptions.none());
    }

    /**
     * Resend a webhook delivery
     *
     * <p>Sends the event to the same endpoint again, now, as the same delivery (then <code>manual
     * </code>). Attempt numbers continue from the last; an ended delivery gets a fresh retry
     * budget. Refused while the endpoint is disabled or the delivery is being sent.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<WebhookDelivery> resend(
            final String id, final WebhooksDeliveriesResendOptions options) {
        return resend(id, options, RequestOptions.none());
    }

    /**
     * Resend a webhook delivery
     *
     * <p>Sends the event to the same endpoint again, now, as the same delivery (then <code>manual
     * </code>). Attempt numbers continue from the last; an ended delivery gets a fresh retry
     * budget. Refused while the endpoint is disabled or the delivery is being sent.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<WebhookDelivery> resend(
            final String id, final RequestOptions requestOptions) {
        return resend(id, WebhooksDeliveriesResendOptions.none(), requestOptions);
    }

    /**
     * Resend a webhook delivery
     *
     * <p>Sends the event to the same endpoint again, now, as the same delivery (then <code>manual
     * </code>). Attempt numbers continue from the last; an ended delivery gets a fresh retry
     * budget. Refused while the endpoint is disabled or the delivery is being sent.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<WebhookDelivery> resend(
            final String id,
            final WebhooksDeliveriesResendOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeResend(id, options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Get a webhook delivery
         *
         * <p>One event queued for one endpoint, as its endpoint's deliveries list it: where it is
         * in its retry cycle and the last answer.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WebhookDelivery>> retrieve(final String id) {
            return retrieve(id, RequestOptions.none());
        }

        /**
         * Get a webhook delivery
         *
         * <p>One event queued for one endpoint, as its endpoint's deliveries list it: where it is
         * in its retry cycle and the last answer.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WebhookDelivery>> retrieve(
                final String id, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(id, requestOptions).sendRawAsync();
        }

        /**
         * Resend a webhook delivery
         *
         * <p>Sends the event to the same endpoint again, now, as the same delivery (then <code>
         * manual</code>). Attempt numbers continue from the last; an ended delivery gets a fresh
         * retry budget. Refused while the endpoint is disabled or the delivery is being sent.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WebhookDelivery>> resend(final String id) {
            return resend(id, WebhooksDeliveriesResendOptions.none(), RequestOptions.none());
        }

        /**
         * Resend a webhook delivery
         *
         * <p>Sends the event to the same endpoint again, now, as the same delivery (then <code>
         * manual</code>). Attempt numbers continue from the last; an ended delivery gets a fresh
         * retry budget. Refused while the endpoint is disabled or the delivery is being sent.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WebhookDelivery>> resend(
                final String id, final WebhooksDeliveriesResendOptions options) {
            return resend(id, options, RequestOptions.none());
        }

        /**
         * Resend a webhook delivery
         *
         * <p>Sends the event to the same endpoint again, now, as the same delivery (then <code>
         * manual</code>). Attempt numbers continue from the last; an ended delivery gets a fresh
         * retry budget. Refused while the endpoint is disabled or the delivery is being sent.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WebhookDelivery>> resend(
                final String id, final RequestOptions requestOptions) {
            return resend(id, WebhooksDeliveriesResendOptions.none(), requestOptions);
        }

        /**
         * Resend a webhook delivery
         *
         * <p>Sends the event to the same endpoint again, now, as the same delivery (then <code>
         * manual</code>). Attempt numbers continue from the last; an ended delivery gets a fresh
         * retry budget. Refused while the endpoint is disabled or the delivery is being sent.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WebhookDelivery>> resend(
                final String id,
                final WebhooksDeliveriesResendOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeResend(id, options, requestOptions).sendRawAsync();
        }
    }
}
