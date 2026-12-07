// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.ExtendTrial;
import com.meteroid.models.Subscription;
import com.meteroid.models.TrialEndPreview;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.Objects;

/**
 * The {@code subscriptions.trial} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class SubscriptionsTrial {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public SubscriptionsTrial(MeteroidHttpClient client) {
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
     * End a subscription's trial now
     *
     * <p>The trial ends today and its end action applies now: a converting trial starts billing
     * today, its opening invoice issued; one cancelling at its end ends the subscription today; one
     * switching plan switches today; one awaiting a decision converts. An <code>Idempotency-Key
     * </code> is required.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @return the response body
     */
    public Subscription end(final String idOrExternalId, final String idempotencyKey) {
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
     * @return the response body
     */
    public Subscription end(
            final String idOrExternalId,
            final String idempotencyKey,
            final RequestOptions requestOptions) {
        return exchangeEnd(idOrExternalId, idempotencyKey, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Subscription> exchangeEnd(
            final String idOrExternalId,
            final String idempotencyKey,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(idempotencyKey, "Idempotency-Key");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("trial/end")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        headers.set("Idempotency-Key", Utils.serializeQueryParam(idempotencyKey));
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
                .returning(Subscription.class);
    }

    /**
     * Preview ending a subscription's trial now
     *
     * <p>What <code>POST …/trial/end</code> would do today, nothing written: how the trial ends,
     * the invoice it issues (the opening invoice of a conversion, priced as the checkout prices
     * it), and the subscription it leaves.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the response body
     */
    public TrialEndPreview previewEnd(final String idOrExternalId) {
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
     * @return the response body
     */
    public TrialEndPreview previewEnd(
            final String idOrExternalId, final RequestOptions requestOptions) {
        return exchangePreviewEnd(idOrExternalId, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<TrialEndPreview> exchangePreviewEnd(
            final String idOrExternalId, final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("trial/end/preview")
                        .build();
        return client.call("POST", url)
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "404",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(TrialEndPreview.class);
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
     * @return the response body
     */
    public Subscription extend(final String idOrExternalId, final ExtendTrial extendTrial) {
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
     * @return the response body
     */
    public Subscription extend(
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
     * @return the response body
     */
    public Subscription extend(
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
     * @return the response body
     */
    public Subscription extend(
            final String idOrExternalId,
            final ExtendTrial extendTrial,
            final SubscriptionsTrialExtendOptions options,
            final RequestOptions requestOptions) {
        return exchangeExtend(idOrExternalId, extendTrial, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Subscription> exchangeExtend(
            final String idOrExternalId,
            final ExtendTrial extendTrial,
            final SubscriptionsTrialExtendOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(extendTrial, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("trial/extend")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(extendTrial)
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
                .returning(Subscription.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<Subscription> end(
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
         * @return the status, headers and body
         */
        public ApiResponse<Subscription> end(
                final String idOrExternalId,
                final String idempotencyKey,
                final RequestOptions requestOptions) {
            return SubscriptionsTrial.this
                    .exchangeEnd(idOrExternalId, idempotencyKey, requestOptions)
                    .sendRaw();
        }

        /**
         * Preview ending a subscription's trial now
         *
         * <p>What <code>POST …/trial/end</code> would do today, nothing written: how the trial
         * ends, the invoice it issues (the opening invoice of a conversion, priced as the checkout
         * prices it), and the subscription it leaves.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<TrialEndPreview> previewEnd(final String idOrExternalId) {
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
         * @return the status, headers and body
         */
        public ApiResponse<TrialEndPreview> previewEnd(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return SubscriptionsTrial.this
                    .exchangePreviewEnd(idOrExternalId, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<Subscription> extend(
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
         * @return the status, headers and body
         */
        public ApiResponse<Subscription> extend(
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
         * @return the status, headers and body
         */
        public ApiResponse<Subscription> extend(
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
         * @return the status, headers and body
         */
        public ApiResponse<Subscription> extend(
                final String idOrExternalId,
                final ExtendTrial extendTrial,
                final SubscriptionsTrialExtendOptions options,
                final RequestOptions requestOptions) {
            return SubscriptionsTrial.this
                    .exchangeExtend(idOrExternalId, extendTrial, options, requestOptions)
                    .sendRaw();
        }
    }
}
