// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.CancellationConfirmed;
import com.meteroid.models.CancellationReasonInput;
import com.meteroid.models.CancellationReasonRecorded;
import com.meteroid.models.CancellationSession;
import com.meteroid.models.RetentionOfferAccepted;
import com.meteroid.models.RetentionSettings;
import com.meteroid.models.UpdateRetentionSettings;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.Objects;

/**
 * The {@code cancellation_flow} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class CancellationFlow {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final CancellationFlowRetentionOffers retentionOffers;

    private final CancellationFlowRetentionReasons retentionReasons;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public CancellationFlow(MeteroidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.retentionOffers = new CancellationFlowRetentionOffers(client);

        this.retentionReasons = new CancellationFlowRetentionReasons(client);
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
     * The {@code retention_offers} operations.
     *
     * @return the operations
     */
    public CancellationFlowRetentionOffers retentionOffers() {
        return retentionOffers;
    }

    /**
     * The {@code retention_reasons} operations.
     *
     * @return the operations
     */
    public CancellationFlowRetentionReasons retentionReasons() {
        return retentionReasons;
    }

    /**
     * Accept the retention offer
     *
     * <p>Plan feature.
     *
     * <p>Applies the offer presented for the session's reason and closes the session; the
     * subscription stays.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public RetentionOfferAccepted acceptOffer(final String id) {
        return acceptOffer(id, CancellationFlowAcceptOfferOptions.none(), RequestOptions.none());
    }

    /**
     * Accept the retention offer
     *
     * <p>Plan feature.
     *
     * <p>Applies the offer presented for the session's reason and closes the session; the
     * subscription stays.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public RetentionOfferAccepted acceptOffer(
            final String id, final CancellationFlowAcceptOfferOptions options) {
        return acceptOffer(id, options, RequestOptions.none());
    }

    /**
     * Accept the retention offer
     *
     * <p>Plan feature.
     *
     * <p>Applies the offer presented for the session's reason and closes the session; the
     * subscription stays.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RetentionOfferAccepted acceptOffer(
            final String id, final RequestOptions requestOptions) {
        return acceptOffer(id, CancellationFlowAcceptOfferOptions.none(), requestOptions);
    }

    /**
     * Accept the retention offer
     *
     * <p>Plan feature.
     *
     * <p>Applies the offer presented for the session's reason and closes the session; the
     * subscription stays.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RetentionOfferAccepted acceptOffer(
            final String id,
            final CancellationFlowAcceptOfferOptions options,
            final RequestOptions requestOptions) {
        return exchangeAcceptOffer(id, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<RetentionOfferAccepted> exchangeAcceptOffer(
            final String id,
            final CancellationFlowAcceptOfferOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/cancellation-sessions")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("accept")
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
                .returning(RetentionOfferAccepted.class);
    }

    /**
     * Confirm the cancellation
     *
     * <p>Plan feature.
     *
     * <p>Cancels the subscription at the end of its period and closes the session with the reason
     * given.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public CancellationConfirmed confirm(final String id) {
        return confirm(id, CancellationFlowConfirmOptions.none(), RequestOptions.none());
    }

    /**
     * Confirm the cancellation
     *
     * <p>Plan feature.
     *
     * <p>Cancels the subscription at the end of its period and closes the session with the reason
     * given.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public CancellationConfirmed confirm(
            final String id, final CancellationFlowConfirmOptions options) {
        return confirm(id, options, RequestOptions.none());
    }

    /**
     * Confirm the cancellation
     *
     * <p>Plan feature.
     *
     * <p>Cancels the subscription at the end of its period and closes the session with the reason
     * given.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CancellationConfirmed confirm(final String id, final RequestOptions requestOptions) {
        return confirm(id, CancellationFlowConfirmOptions.none(), requestOptions);
    }

    /**
     * Confirm the cancellation
     *
     * <p>Plan feature.
     *
     * <p>Cancels the subscription at the end of its period and closes the session with the reason
     * given.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CancellationConfirmed confirm(
            final String id,
            final CancellationFlowConfirmOptions options,
            final RequestOptions requestOptions) {
        return exchangeConfirm(id, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<CancellationConfirmed> exchangeConfirm(
            final String id,
            final CancellationFlowConfirmOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/cancellation-sessions")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("confirm")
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
                .returning(CancellationConfirmed.class);
    }

    /**
     * Submit a cancellation reason
     *
     * <p>Plan feature.
     *
     * <p>Records why the customer is leaving and returns the offer configured for that reason, when
     * the customer may be given it.
     *
     * @param id the {@code id} path parameter
     * @param cancellationReasonInput the request body
     * @return the response body
     */
    public CancellationReasonRecorded submitReason(
            final String id, final CancellationReasonInput cancellationReasonInput) {
        return submitReason(
                id,
                cancellationReasonInput,
                CancellationFlowSubmitReasonOptions.none(),
                RequestOptions.none());
    }

    /**
     * Submit a cancellation reason
     *
     * <p>Plan feature.
     *
     * <p>Records why the customer is leaving and returns the offer configured for that reason, when
     * the customer may be given it.
     *
     * @param id the {@code id} path parameter
     * @param cancellationReasonInput the request body
     * @param options the optional parameters
     * @return the response body
     */
    public CancellationReasonRecorded submitReason(
            final String id,
            final CancellationReasonInput cancellationReasonInput,
            final CancellationFlowSubmitReasonOptions options) {
        return submitReason(id, cancellationReasonInput, options, RequestOptions.none());
    }

    /**
     * Submit a cancellation reason
     *
     * <p>Plan feature.
     *
     * <p>Records why the customer is leaving and returns the offer configured for that reason, when
     * the customer may be given it.
     *
     * @param id the {@code id} path parameter
     * @param cancellationReasonInput the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CancellationReasonRecorded submitReason(
            final String id,
            final CancellationReasonInput cancellationReasonInput,
            final RequestOptions requestOptions) {
        return submitReason(
                id,
                cancellationReasonInput,
                CancellationFlowSubmitReasonOptions.none(),
                requestOptions);
    }

    /**
     * Submit a cancellation reason
     *
     * <p>Plan feature.
     *
     * <p>Records why the customer is leaving and returns the offer configured for that reason, when
     * the customer may be given it.
     *
     * @param id the {@code id} path parameter
     * @param cancellationReasonInput the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CancellationReasonRecorded submitReason(
            final String id,
            final CancellationReasonInput cancellationReasonInput,
            final CancellationFlowSubmitReasonOptions options,
            final RequestOptions requestOptions) {
        return exchangeSubmitReason(id, cancellationReasonInput, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<CancellationReasonRecorded> exchangeSubmitReason(
            final String id,
            final CancellationReasonInput cancellationReasonInput,
            final CancellationFlowSubmitReasonOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(cancellationReasonInput, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/cancellation-sessions")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("reason")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(cancellationReasonInput)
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
                .returning(CancellationReasonRecorded.class);
    }

    /**
     * Get the cancel flow's settings
     *
     * <p>Plan feature.
     *
     * <p>Whether the flow runs, and how long a customer offered to stay waits for another offer.
     *
     * @return the response body
     */
    public RetentionSettings retrieveSettings() {
        return retrieveSettings(RequestOptions.none());
    }

    /**
     * Get the cancel flow's settings
     *
     * <p>Plan feature.
     *
     * <p>Whether the flow runs, and how long a customer offered to stay waits for another offer.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RetentionSettings retrieveSettings(final RequestOptions requestOptions) {
        return exchangeRetrieveSettings(requestOptions).send();
    }

    MeteroidHttpClient.Exchange<RetentionSettings> exchangeRetrieveSettings(
            final RequestOptions requestOptions) {
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v2/retention-settings").build();
        return client.call("GET", url)
                .errors(com.meteroid.models.Problem.class, "400", "401", "403", "429", "500", "503")
                .options(requestOptions)
                .returning(RetentionSettings.class);
    }

    /**
     * Update the cancel flow's settings
     *
     * <p>Plan feature.
     *
     * <p>A merge patch. Turning the flow on, or changing the cooldown while it may run, needs the
     * flow in your plan; turning it off never does.
     *
     * @param updateRetentionSettings the request body
     * @return the response body
     */
    public RetentionSettings updateSettings(final UpdateRetentionSettings updateRetentionSettings) {
        return updateSettings(updateRetentionSettings, RequestOptions.none());
    }

    /**
     * Update the cancel flow's settings
     *
     * <p>Plan feature.
     *
     * <p>A merge patch. Turning the flow on, or changing the cooldown while it may run, needs the
     * flow in your plan; turning it off never does.
     *
     * @param updateRetentionSettings the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RetentionSettings updateSettings(
            final UpdateRetentionSettings updateRetentionSettings,
            final RequestOptions requestOptions) {
        return exchangeUpdateSettings(updateRetentionSettings, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<RetentionSettings> exchangeUpdateSettings(
            final UpdateRetentionSettings updateRetentionSettings,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(updateRetentionSettings, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v2/retention-settings").build();
        return client.call("PATCH", url)
                .json(updateRetentionSettings)
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(RetentionSettings.class);
    }

    /**
     * Start a cancellation flow
     *
     * <p>Plan feature.
     *
     * <p>Opens a cancellation session for the subscription and returns the reasons to ask for. When
     * <code>enabled</code> is false, there is no flow to run: cancel the subscription directly.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the response body
     */
    public CancellationSession start(final String idOrExternalId) {
        return start(idOrExternalId, CancellationFlowStartOptions.none(), RequestOptions.none());
    }

    /**
     * Start a cancellation flow
     *
     * <p>Plan feature.
     *
     * <p>Opens a cancellation session for the subscription and returns the reasons to ask for. When
     * <code>enabled</code> is false, there is no flow to run: cancel the subscription directly.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public CancellationSession start(
            final String idOrExternalId, final CancellationFlowStartOptions options) {
        return start(idOrExternalId, options, RequestOptions.none());
    }

    /**
     * Start a cancellation flow
     *
     * <p>Plan feature.
     *
     * <p>Opens a cancellation session for the subscription and returns the reasons to ask for. When
     * <code>enabled</code> is false, there is no flow to run: cancel the subscription directly.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CancellationSession start(
            final String idOrExternalId, final RequestOptions requestOptions) {
        return start(idOrExternalId, CancellationFlowStartOptions.none(), requestOptions);
    }

    /**
     * Start a cancellation flow
     *
     * <p>Plan feature.
     *
     * <p>Opens a cancellation session for the subscription and returns the reasons to ask for. When
     * <code>enabled</code> is false, there is no flow to run: cancel the subscription directly.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CancellationSession start(
            final String idOrExternalId,
            final CancellationFlowStartOptions options,
            final RequestOptions requestOptions) {
        return exchangeStart(idOrExternalId, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<CancellationSession> exchangeStart(
            final String idOrExternalId,
            final CancellationFlowStartOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("cancellation-flow")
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
                .returning(CancellationSession.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code retention_offers} operations.
         *
         * @return the operations
         */
        public CancellationFlowRetentionOffers.WithRawResponse retentionOffers() {
            return CancellationFlow.this.retentionOffers.withRawResponse();
        }

        /**
         * The {@code retention_reasons} operations.
         *
         * @return the operations
         */
        public CancellationFlowRetentionReasons.WithRawResponse retentionReasons() {
            return CancellationFlow.this.retentionReasons.withRawResponse();
        }

        /**
         * Accept the retention offer
         *
         * <p>Plan feature.
         *
         * <p>Applies the offer presented for the session's reason and closes the session; the
         * subscription stays.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<RetentionOfferAccepted> acceptOffer(final String id) {
            return acceptOffer(
                    id, CancellationFlowAcceptOfferOptions.none(), RequestOptions.none());
        }

        /**
         * Accept the retention offer
         *
         * <p>Plan feature.
         *
         * <p>Applies the offer presented for the session's reason and closes the session; the
         * subscription stays.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<RetentionOfferAccepted> acceptOffer(
                final String id, final CancellationFlowAcceptOfferOptions options) {
            return acceptOffer(id, options, RequestOptions.none());
        }

        /**
         * Accept the retention offer
         *
         * <p>Plan feature.
         *
         * <p>Applies the offer presented for the session's reason and closes the session; the
         * subscription stays.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RetentionOfferAccepted> acceptOffer(
                final String id, final RequestOptions requestOptions) {
            return acceptOffer(id, CancellationFlowAcceptOfferOptions.none(), requestOptions);
        }

        /**
         * Accept the retention offer
         *
         * <p>Plan feature.
         *
         * <p>Applies the offer presented for the session's reason and closes the session; the
         * subscription stays.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RetentionOfferAccepted> acceptOffer(
                final String id,
                final CancellationFlowAcceptOfferOptions options,
                final RequestOptions requestOptions) {
            return CancellationFlow.this.exchangeAcceptOffer(id, options, requestOptions).sendRaw();
        }

        /**
         * Confirm the cancellation
         *
         * <p>Plan feature.
         *
         * <p>Cancels the subscription at the end of its period and closes the session with the
         * reason given.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CancellationConfirmed> confirm(final String id) {
            return confirm(id, CancellationFlowConfirmOptions.none(), RequestOptions.none());
        }

        /**
         * Confirm the cancellation
         *
         * <p>Plan feature.
         *
         * <p>Cancels the subscription at the end of its period and closes the session with the
         * reason given.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<CancellationConfirmed> confirm(
                final String id, final CancellationFlowConfirmOptions options) {
            return confirm(id, options, RequestOptions.none());
        }

        /**
         * Confirm the cancellation
         *
         * <p>Plan feature.
         *
         * <p>Cancels the subscription at the end of its period and closes the session with the
         * reason given.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CancellationConfirmed> confirm(
                final String id, final RequestOptions requestOptions) {
            return confirm(id, CancellationFlowConfirmOptions.none(), requestOptions);
        }

        /**
         * Confirm the cancellation
         *
         * <p>Plan feature.
         *
         * <p>Cancels the subscription at the end of its period and closes the session with the
         * reason given.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CancellationConfirmed> confirm(
                final String id,
                final CancellationFlowConfirmOptions options,
                final RequestOptions requestOptions) {
            return CancellationFlow.this.exchangeConfirm(id, options, requestOptions).sendRaw();
        }

        /**
         * Submit a cancellation reason
         *
         * <p>Plan feature.
         *
         * <p>Records why the customer is leaving and returns the offer configured for that reason,
         * when the customer may be given it.
         *
         * @param id the {@code id} path parameter
         * @param cancellationReasonInput the request body
         * @return the status, headers and body
         */
        public ApiResponse<CancellationReasonRecorded> submitReason(
                final String id, final CancellationReasonInput cancellationReasonInput) {
            return submitReason(
                    id,
                    cancellationReasonInput,
                    CancellationFlowSubmitReasonOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Submit a cancellation reason
         *
         * <p>Plan feature.
         *
         * <p>Records why the customer is leaving and returns the offer configured for that reason,
         * when the customer may be given it.
         *
         * @param id the {@code id} path parameter
         * @param cancellationReasonInput the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<CancellationReasonRecorded> submitReason(
                final String id,
                final CancellationReasonInput cancellationReasonInput,
                final CancellationFlowSubmitReasonOptions options) {
            return submitReason(id, cancellationReasonInput, options, RequestOptions.none());
        }

        /**
         * Submit a cancellation reason
         *
         * <p>Plan feature.
         *
         * <p>Records why the customer is leaving and returns the offer configured for that reason,
         * when the customer may be given it.
         *
         * @param id the {@code id} path parameter
         * @param cancellationReasonInput the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CancellationReasonRecorded> submitReason(
                final String id,
                final CancellationReasonInput cancellationReasonInput,
                final RequestOptions requestOptions) {
            return submitReason(
                    id,
                    cancellationReasonInput,
                    CancellationFlowSubmitReasonOptions.none(),
                    requestOptions);
        }

        /**
         * Submit a cancellation reason
         *
         * <p>Plan feature.
         *
         * <p>Records why the customer is leaving and returns the offer configured for that reason,
         * when the customer may be given it.
         *
         * @param id the {@code id} path parameter
         * @param cancellationReasonInput the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CancellationReasonRecorded> submitReason(
                final String id,
                final CancellationReasonInput cancellationReasonInput,
                final CancellationFlowSubmitReasonOptions options,
                final RequestOptions requestOptions) {
            return CancellationFlow.this
                    .exchangeSubmitReason(id, cancellationReasonInput, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get the cancel flow's settings
         *
         * <p>Plan feature.
         *
         * <p>Whether the flow runs, and how long a customer offered to stay waits for another
         * offer.
         *
         * @return the status, headers and body
         */
        public ApiResponse<RetentionSettings> retrieveSettings() {
            return retrieveSettings(RequestOptions.none());
        }

        /**
         * Get the cancel flow's settings
         *
         * <p>Plan feature.
         *
         * <p>Whether the flow runs, and how long a customer offered to stay waits for another
         * offer.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RetentionSettings> retrieveSettings(
                final RequestOptions requestOptions) {
            return CancellationFlow.this.exchangeRetrieveSettings(requestOptions).sendRaw();
        }

        /**
         * Update the cancel flow's settings
         *
         * <p>Plan feature.
         *
         * <p>A merge patch. Turning the flow on, or changing the cooldown while it may run, needs
         * the flow in your plan; turning it off never does.
         *
         * @param updateRetentionSettings the request body
         * @return the status, headers and body
         */
        public ApiResponse<RetentionSettings> updateSettings(
                final UpdateRetentionSettings updateRetentionSettings) {
            return updateSettings(updateRetentionSettings, RequestOptions.none());
        }

        /**
         * Update the cancel flow's settings
         *
         * <p>Plan feature.
         *
         * <p>A merge patch. Turning the flow on, or changing the cooldown while it may run, needs
         * the flow in your plan; turning it off never does.
         *
         * @param updateRetentionSettings the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RetentionSettings> updateSettings(
                final UpdateRetentionSettings updateRetentionSettings,
                final RequestOptions requestOptions) {
            return CancellationFlow.this
                    .exchangeUpdateSettings(updateRetentionSettings, requestOptions)
                    .sendRaw();
        }

        /**
         * Start a cancellation flow
         *
         * <p>Plan feature.
         *
         * <p>Opens a cancellation session for the subscription and returns the reasons to ask for.
         * When <code>enabled</code> is false, there is no flow to run: cancel the subscription
         * directly.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CancellationSession> start(final String idOrExternalId) {
            return start(
                    idOrExternalId, CancellationFlowStartOptions.none(), RequestOptions.none());
        }

        /**
         * Start a cancellation flow
         *
         * <p>Plan feature.
         *
         * <p>Opens a cancellation session for the subscription and returns the reasons to ask for.
         * When <code>enabled</code> is false, there is no flow to run: cancel the subscription
         * directly.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<CancellationSession> start(
                final String idOrExternalId, final CancellationFlowStartOptions options) {
            return start(idOrExternalId, options, RequestOptions.none());
        }

        /**
         * Start a cancellation flow
         *
         * <p>Plan feature.
         *
         * <p>Opens a cancellation session for the subscription and returns the reasons to ask for.
         * When <code>enabled</code> is false, there is no flow to run: cancel the subscription
         * directly.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CancellationSession> start(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return start(idOrExternalId, CancellationFlowStartOptions.none(), requestOptions);
        }

        /**
         * Start a cancellation flow
         *
         * <p>Plan feature.
         *
         * <p>Opens a cancellation session for the subscription and returns the reasons to ask for.
         * When <code>enabled</code> is false, there is no flow to run: cancel the subscription
         * directly.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CancellationSession> start(
                final String idOrExternalId,
                final CancellationFlowStartOptions options,
                final RequestOptions requestOptions) {
            return CancellationFlow.this
                    .exchangeStart(idOrExternalId, options, requestOptions)
                    .sendRaw();
        }
    }
}
