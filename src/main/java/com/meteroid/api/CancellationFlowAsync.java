// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.CancellationConfirmed;
import com.meteroid.models.CancellationReasonInput;
import com.meteroid.models.CancellationReasonRecorded;
import com.meteroid.models.CancellationSession;
import com.meteroid.models.RetentionOfferAccepted;
import com.meteroid.models.RetentionSettings;
import com.meteroid.models.UpdateRetentionSettings;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code cancellation_flow} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class CancellationFlowAsync {
    private final CancellationFlow sync;
    private final WithRawResponse withRawResponse;

    private final CancellationFlowRetentionOffersAsync retentionOffers;

    private final CancellationFlowRetentionReasonsAsync retentionReasons;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public CancellationFlowAsync(CancellationFlow sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.retentionOffers = new CancellationFlowRetentionOffersAsync(sync.retentionOffers());

        this.retentionReasons = new CancellationFlowRetentionReasonsAsync(sync.retentionReasons());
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
    public CancellationFlowRetentionOffersAsync retentionOffers() {
        return retentionOffers;
    }

    /**
     * The {@code retention_reasons} operations.
     *
     * @return the operations
     */
    public CancellationFlowRetentionReasonsAsync retentionReasons() {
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
     * @return the response body, once received
     */
    public CompletableFuture<RetentionOfferAccepted> acceptOffer(final String id) {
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
     * @return the response body, once received
     */
    public CompletableFuture<RetentionOfferAccepted> acceptOffer(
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
     * @return the response body, once received
     */
    public CompletableFuture<RetentionOfferAccepted> acceptOffer(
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
     * @return the response body, once received
     */
    public CompletableFuture<RetentionOfferAccepted> acceptOffer(
            final String id,
            final CancellationFlowAcceptOfferOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeAcceptOffer(id, options, requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<CancellationConfirmed> confirm(final String id) {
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
     * @return the response body, once received
     */
    public CompletableFuture<CancellationConfirmed> confirm(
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
     * @return the response body, once received
     */
    public CompletableFuture<CancellationConfirmed> confirm(
            final String id, final RequestOptions requestOptions) {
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
     * @return the response body, once received
     */
    public CompletableFuture<CancellationConfirmed> confirm(
            final String id,
            final CancellationFlowConfirmOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeConfirm(id, options, requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<CancellationReasonRecorded> submitReason(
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
     * @return the response body, once received
     */
    public CompletableFuture<CancellationReasonRecorded> submitReason(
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
     * @return the response body, once received
     */
    public CompletableFuture<CancellationReasonRecorded> submitReason(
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
     * @return the response body, once received
     */
    public CompletableFuture<CancellationReasonRecorded> submitReason(
            final String id,
            final CancellationReasonInput cancellationReasonInput,
            final CancellationFlowSubmitReasonOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeSubmitReason(id, cancellationReasonInput, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get the cancel flow's settings
     *
     * <p>Plan feature.
     *
     * <p>Whether the flow runs, and how long a customer offered to stay waits for another offer.
     *
     * @return the response body, once received
     */
    public CompletableFuture<RetentionSettings> retrieveSettings() {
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
     * @return the response body, once received
     */
    public CompletableFuture<RetentionSettings> retrieveSettings(
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveSettings(requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<RetentionSettings> updateSettings(
            final UpdateRetentionSettings updateRetentionSettings) {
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
     * @return the response body, once received
     */
    public CompletableFuture<RetentionSettings> updateSettings(
            final UpdateRetentionSettings updateRetentionSettings,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateSettings(updateRetentionSettings, requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<CancellationSession> start(final String idOrExternalId) {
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
     * @return the response body, once received
     */
    public CompletableFuture<CancellationSession> start(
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
     * @return the response body, once received
     */
    public CompletableFuture<CancellationSession> start(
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
     * @return the response body, once received
     */
    public CompletableFuture<CancellationSession> start(
            final String idOrExternalId,
            final CancellationFlowStartOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeStart(idOrExternalId, options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code retention_offers} operations.
         *
         * @return the operations
         */
        public CancellationFlowRetentionOffersAsync.WithRawResponse retentionOffers() {
            return CancellationFlowAsync.this.retentionOffers.withRawResponse();
        }

        /**
         * The {@code retention_reasons} operations.
         *
         * @return the operations
         */
        public CancellationFlowRetentionReasonsAsync.WithRawResponse retentionReasons() {
            return CancellationFlowAsync.this.retentionReasons.withRawResponse();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionOfferAccepted>> acceptOffer(final String id) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionOfferAccepted>> acceptOffer(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionOfferAccepted>> acceptOffer(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionOfferAccepted>> acceptOffer(
                final String id,
                final CancellationFlowAcceptOfferOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeAcceptOffer(id, options, requestOptions).sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CancellationConfirmed>> confirm(final String id) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CancellationConfirmed>> confirm(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CancellationConfirmed>> confirm(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CancellationConfirmed>> confirm(
                final String id,
                final CancellationFlowConfirmOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeConfirm(id, options, requestOptions).sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CancellationReasonRecorded>> submitReason(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CancellationReasonRecorded>> submitReason(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CancellationReasonRecorded>> submitReason(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CancellationReasonRecorded>> submitReason(
                final String id,
                final CancellationReasonInput cancellationReasonInput,
                final CancellationFlowSubmitReasonOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeSubmitReason(id, cancellationReasonInput, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get the cancel flow's settings
         *
         * <p>Plan feature.
         *
         * <p>Whether the flow runs, and how long a customer offered to stay waits for another
         * offer.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionSettings>> retrieveSettings() {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionSettings>> retrieveSettings(
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveSettings(requestOptions).sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionSettings>> updateSettings(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionSettings>> updateSettings(
                final UpdateRetentionSettings updateRetentionSettings,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateSettings(updateRetentionSettings, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CancellationSession>> start(
                final String idOrExternalId) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CancellationSession>> start(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CancellationSession>> start(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CancellationSession>> start(
                final String idOrExternalId,
                final CancellationFlowStartOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeStart(idOrExternalId, options, requestOptions).sendRawAsync();
        }
    }
}
