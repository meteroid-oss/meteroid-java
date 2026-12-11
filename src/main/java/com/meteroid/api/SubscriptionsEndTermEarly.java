// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.ChangePreview;
import com.meteroid.models.ChangeResult;
import com.meteroid.models.EndTermEarlyInput;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.Objects;

/**
 * The {@code subscriptions.end_term_early} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class SubscriptionsEndTermEarly {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public SubscriptionsEndTermEarly(MeteroidHttpClient client) {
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
     * End a term early
     *
     * <p>Plan feature.
     *
     * <p>Cancels the subscription on a date its contract term does not let it end yet, giving the
     * reason. A term with an early-termination fee bills it on the final invoice, unless <code>
     * waive_charges</code>. Refused when the term lets the subscription end then (<code>422</code>
     * ): cancel it with <code>POST …/cancel</code>. An <code>Idempotency-Key</code> is required.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param endTermEarlyInput the request body
     * @return the response body
     */
    public ChangeResult create(
            final String idOrExternalId, final EndTermEarlyInput endTermEarlyInput) {
        return create(
                idOrExternalId,
                endTermEarlyInput,
                SubscriptionsEndTermEarlyCreateOptions.none(),
                RequestOptions.none());
    }

    /**
     * End a term early
     *
     * <p>Plan feature.
     *
     * <p>Cancels the subscription on a date its contract term does not let it end yet, giving the
     * reason. A term with an early-termination fee bills it on the final invoice, unless <code>
     * waive_charges</code>. Refused when the term lets the subscription end then (<code>422</code>
     * ): cancel it with <code>POST …/cancel</code>. An <code>Idempotency-Key</code> is required.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param endTermEarlyInput the request body
     * @param options the optional parameters
     * @return the response body
     */
    public ChangeResult create(
            final String idOrExternalId,
            final EndTermEarlyInput endTermEarlyInput,
            final SubscriptionsEndTermEarlyCreateOptions options) {
        return create(idOrExternalId, endTermEarlyInput, options, RequestOptions.none());
    }

    /**
     * End a term early
     *
     * <p>Plan feature.
     *
     * <p>Cancels the subscription on a date its contract term does not let it end yet, giving the
     * reason. A term with an early-termination fee bills it on the final invoice, unless <code>
     * waive_charges</code>. Refused when the term lets the subscription end then (<code>422</code>
     * ): cancel it with <code>POST …/cancel</code>. An <code>Idempotency-Key</code> is required.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param endTermEarlyInput the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ChangeResult create(
            final String idOrExternalId,
            final EndTermEarlyInput endTermEarlyInput,
            final RequestOptions requestOptions) {
        return create(
                idOrExternalId,
                endTermEarlyInput,
                SubscriptionsEndTermEarlyCreateOptions.none(),
                requestOptions);
    }

    /**
     * End a term early
     *
     * <p>Plan feature.
     *
     * <p>Cancels the subscription on a date its contract term does not let it end yet, giving the
     * reason. A term with an early-termination fee bills it on the final invoice, unless <code>
     * waive_charges</code>. Refused when the term lets the subscription end then (<code>422</code>
     * ): cancel it with <code>POST …/cancel</code>. An <code>Idempotency-Key</code> is required.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param endTermEarlyInput the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ChangeResult create(
            final String idOrExternalId,
            final EndTermEarlyInput endTermEarlyInput,
            final SubscriptionsEndTermEarlyCreateOptions options,
            final RequestOptions requestOptions) {
        return exchangeCreate(idOrExternalId, endTermEarlyInput, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<ChangeResult> exchangeCreate(
            final String idOrExternalId,
            final EndTermEarlyInput endTermEarlyInput,
            final SubscriptionsEndTermEarlyCreateOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(endTermEarlyInput, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("end-term-early")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(endTermEarlyInput)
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
     * Preview ending a term early
     *
     * <p>Plan feature.
     *
     * <p>What <code>POST …/end-term-early</code> would issue, as <code>POST …/cancel/preview</code>
     * reads a cancellation: the final invoice and credit note, and what ending the term early bills
     * (<code>early_termination</code>).
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param endTermEarlyInput the request body
     * @return the response body
     */
    public ChangePreview preview(
            final String idOrExternalId, final EndTermEarlyInput endTermEarlyInput) {
        return preview(idOrExternalId, endTermEarlyInput, RequestOptions.none());
    }

    /**
     * Preview ending a term early
     *
     * <p>Plan feature.
     *
     * <p>What <code>POST …/end-term-early</code> would issue, as <code>POST …/cancel/preview</code>
     * reads a cancellation: the final invoice and credit note, and what ending the term early bills
     * (<code>early_termination</code>).
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param endTermEarlyInput the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ChangePreview preview(
            final String idOrExternalId,
            final EndTermEarlyInput endTermEarlyInput,
            final RequestOptions requestOptions) {
        return exchangePreview(idOrExternalId, endTermEarlyInput, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<ChangePreview> exchangePreview(
            final String idOrExternalId,
            final EndTermEarlyInput endTermEarlyInput,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(endTermEarlyInput, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("end-term-early/preview")
                        .build();
        return client.call("POST", url)
                .json(endTermEarlyInput)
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
         * End a term early
         *
         * <p>Plan feature.
         *
         * <p>Cancels the subscription on a date its contract term does not let it end yet, giving
         * the reason. A term with an early-termination fee bills it on the final invoice, unless
         * <code>waive_charges</code>. Refused when the term lets the subscription end then (<code>
         * 422</code>): cancel it with <code>POST …/cancel</code>. An <code>Idempotency-Key</code>
         * is required.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param endTermEarlyInput the request body
         * @return the status, headers and body
         */
        public ApiResponse<ChangeResult> create(
                final String idOrExternalId, final EndTermEarlyInput endTermEarlyInput) {
            return create(
                    idOrExternalId,
                    endTermEarlyInput,
                    SubscriptionsEndTermEarlyCreateOptions.none(),
                    RequestOptions.none());
        }

        /**
         * End a term early
         *
         * <p>Plan feature.
         *
         * <p>Cancels the subscription on a date its contract term does not let it end yet, giving
         * the reason. A term with an early-termination fee bills it on the final invoice, unless
         * <code>waive_charges</code>. Refused when the term lets the subscription end then (<code>
         * 422</code>): cancel it with <code>POST …/cancel</code>. An <code>Idempotency-Key</code>
         * is required.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param endTermEarlyInput the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ChangeResult> create(
                final String idOrExternalId,
                final EndTermEarlyInput endTermEarlyInput,
                final SubscriptionsEndTermEarlyCreateOptions options) {
            return create(idOrExternalId, endTermEarlyInput, options, RequestOptions.none());
        }

        /**
         * End a term early
         *
         * <p>Plan feature.
         *
         * <p>Cancels the subscription on a date its contract term does not let it end yet, giving
         * the reason. A term with an early-termination fee bills it on the final invoice, unless
         * <code>waive_charges</code>. Refused when the term lets the subscription end then (<code>
         * 422</code>): cancel it with <code>POST …/cancel</code>. An <code>Idempotency-Key</code>
         * is required.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param endTermEarlyInput the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ChangeResult> create(
                final String idOrExternalId,
                final EndTermEarlyInput endTermEarlyInput,
                final RequestOptions requestOptions) {
            return create(
                    idOrExternalId,
                    endTermEarlyInput,
                    SubscriptionsEndTermEarlyCreateOptions.none(),
                    requestOptions);
        }

        /**
         * End a term early
         *
         * <p>Plan feature.
         *
         * <p>Cancels the subscription on a date its contract term does not let it end yet, giving
         * the reason. A term with an early-termination fee bills it on the final invoice, unless
         * <code>waive_charges</code>. Refused when the term lets the subscription end then (<code>
         * 422</code>): cancel it with <code>POST …/cancel</code>. An <code>Idempotency-Key</code>
         * is required.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param endTermEarlyInput the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ChangeResult> create(
                final String idOrExternalId,
                final EndTermEarlyInput endTermEarlyInput,
                final SubscriptionsEndTermEarlyCreateOptions options,
                final RequestOptions requestOptions) {
            return SubscriptionsEndTermEarly.this
                    .exchangeCreate(idOrExternalId, endTermEarlyInput, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Preview ending a term early
         *
         * <p>Plan feature.
         *
         * <p>What <code>POST …/end-term-early</code> would issue, as <code>POST …/cancel/preview
         * </code> reads a cancellation: the final invoice and credit note, and what ending the term
         * early bills (<code>early_termination</code>).
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param endTermEarlyInput the request body
         * @return the status, headers and body
         */
        public ApiResponse<ChangePreview> preview(
                final String idOrExternalId, final EndTermEarlyInput endTermEarlyInput) {
            return preview(idOrExternalId, endTermEarlyInput, RequestOptions.none());
        }

        /**
         * Preview ending a term early
         *
         * <p>Plan feature.
         *
         * <p>What <code>POST …/end-term-early</code> would issue, as <code>POST …/cancel/preview
         * </code> reads a cancellation: the final invoice and credit note, and what ending the term
         * early bills (<code>early_termination</code>).
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param endTermEarlyInput the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ChangePreview> preview(
                final String idOrExternalId,
                final EndTermEarlyInput endTermEarlyInput,
                final RequestOptions requestOptions) {
            return SubscriptionsEndTermEarly.this
                    .exchangePreview(idOrExternalId, endTermEarlyInput, requestOptions)
                    .sendRaw();
        }
    }
}
