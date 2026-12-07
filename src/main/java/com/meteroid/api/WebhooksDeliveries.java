// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.WebhookDelivery;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.Objects;

/**
 * The {@code webhooks.deliveries} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class WebhooksDeliveries {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public WebhooksDeliveries(MeteroidHttpClient client) {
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
     * Get a webhook delivery
     *
     * <p>One event queued for one endpoint, as its endpoint's deliveries list it: where it is in
     * its retry cycle and the last answer.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public WebhookDelivery retrieve(final String id) {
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
     * @return the response body
     */
    public WebhookDelivery retrieve(final String id, final RequestOptions requestOptions) {
        return exchangeRetrieve(id, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<WebhookDelivery> exchangeRetrieve(
            final String id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/webhooks/deliveries")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .build();
        return client.call("GET", url)
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "404",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(WebhookDelivery.class);
    }

    /**
     * Resend a webhook delivery
     *
     * <p>Sends the event to the same endpoint again, now, as the same delivery (then <code>manual
     * </code>). Attempt numbers continue from the last; an ended delivery gets a fresh retry
     * budget. Refused while the endpoint is disabled or the delivery is being sent.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public WebhookDelivery resend(final String id) {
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
     * @return the response body
     */
    public WebhookDelivery resend(final String id, final WebhooksDeliveriesResendOptions options) {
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
     * @return the response body
     */
    public WebhookDelivery resend(final String id, final RequestOptions requestOptions) {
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
     * @return the response body
     */
    public WebhookDelivery resend(
            final String id,
            final WebhooksDeliveriesResendOptions options,
            final RequestOptions requestOptions) {
        return exchangeResend(id, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<WebhookDelivery> exchangeResend(
            final String id,
            final WebhooksDeliveriesResendOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/webhooks/deliveries")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("resend")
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
                .returning(WebhookDelivery.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<WebhookDelivery> retrieve(final String id) {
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
         * @return the status, headers and body
         */
        public ApiResponse<WebhookDelivery> retrieve(
                final String id, final RequestOptions requestOptions) {
            return WebhooksDeliveries.this.exchangeRetrieve(id, requestOptions).sendRaw();
        }

        /**
         * Resend a webhook delivery
         *
         * <p>Sends the event to the same endpoint again, now, as the same delivery (then <code>
         * manual</code>). Attempt numbers continue from the last; an ended delivery gets a fresh
         * retry budget. Refused while the endpoint is disabled or the delivery is being sent.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<WebhookDelivery> resend(final String id) {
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
         * @return the status, headers and body
         */
        public ApiResponse<WebhookDelivery> resend(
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
         * @return the status, headers and body
         */
        public ApiResponse<WebhookDelivery> resend(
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
         * @return the status, headers and body
         */
        public ApiResponse<WebhookDelivery> resend(
                final String id,
                final WebhooksDeliveriesResendOptions options,
                final RequestOptions requestOptions) {
            return WebhooksDeliveries.this.exchangeResend(id, options, requestOptions).sendRaw();
        }
    }
}
