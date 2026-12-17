// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.Timeline;
import com.meteroid.models.TimelineEdit;
import com.meteroid.models.TimelinePreview;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code subscriptions.timeline} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class SubscriptionsTimelineAsync {
    private final SubscriptionsTimeline sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public SubscriptionsTimelineAsync(SubscriptionsTimeline sync) {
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
     * Get a subscription's timeline
     *
     * <p>Plan feature.
     *
     * <p>Its phases, dated add-ons and discounts, its contract term, and the invoices its facts
     * bill over the next months. A subscription created with phases (its own, its quote's or its
     * plan's template) lists each of them in order, the one at offset 0 included: from the billing
     * start (the trial's end when there is one), with its label and every charge price and seat
     * floor it stated.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Timeline> retrieve(final String idOrExternalId) {
        return retrieve(
                idOrExternalId, SubscriptionsTimelineRetrieveOptions.none(), RequestOptions.none());
    }

    /**
     * Get a subscription's timeline
     *
     * <p>Plan feature.
     *
     * <p>Its phases, dated add-ons and discounts, its contract term, and the invoices its facts
     * bill over the next months. A subscription created with phases (its own, its quote's or its
     * plan's template) lists each of them in order, the one at offset 0 included: from the billing
     * start (the trial's end when there is one), with its label and every charge price and seat
     * floor it stated.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Timeline> retrieve(
            final String idOrExternalId, final SubscriptionsTimelineRetrieveOptions options) {
        return retrieve(idOrExternalId, options, RequestOptions.none());
    }

    /**
     * Get a subscription's timeline
     *
     * <p>Plan feature.
     *
     * <p>Its phases, dated add-ons and discounts, its contract term, and the invoices its facts
     * bill over the next months. A subscription created with phases (its own, its quote's or its
     * plan's template) lists each of them in order, the one at offset 0 included: from the billing
     * start (the trial's end when there is one), with its label and every charge price and seat
     * floor it stated.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Timeline> retrieve(
            final String idOrExternalId, final RequestOptions requestOptions) {
        return retrieve(
                idOrExternalId, SubscriptionsTimelineRetrieveOptions.none(), requestOptions);
    }

    /**
     * Get a subscription's timeline
     *
     * <p>Plan feature.
     *
     * <p>Its phases, dated add-ons and discounts, its contract term, and the invoices its facts
     * bill over the next months. A subscription created with phases (its own, its quote's or its
     * plan's template) lists each of them in order, the one at offset 0 included: from the billing
     * start (the trial's end when there is one), with its label and every charge price and seat
     * floor it stated.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Timeline> retrieve(
            final String idOrExternalId,
            final SubscriptionsTimelineRetrieveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(idOrExternalId, options, requestOptions).sendAsync();
    }

    /**
     * Edit a subscription's timeline
     *
     * <p>Plan feature.
     *
     * <p>Applies the edits in order in one transaction: all of them or none. Phases start on
     * renewals (any day when prorated); a phase already started is never rewritten. An <code>
     * Idempotency-Key</code> is required: an edit adding an add-on would add it twice on a retry.
     * Once applied, an edit whose timeline cannot be read back answers <code>202</code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param timelineEdit the request body
     * @return the response body, once received
     */
    public CompletableFuture<Timeline> edit(
            final String idOrExternalId, final TimelineEdit timelineEdit) {
        return edit(
                idOrExternalId,
                timelineEdit,
                SubscriptionsTimelineEditOptions.none(),
                RequestOptions.none());
    }

    /**
     * Edit a subscription's timeline
     *
     * <p>Plan feature.
     *
     * <p>Applies the edits in order in one transaction: all of them or none. Phases start on
     * renewals (any day when prorated); a phase already started is never rewritten. An <code>
     * Idempotency-Key</code> is required: an edit adding an add-on would add it twice on a retry.
     * Once applied, an edit whose timeline cannot be read back answers <code>202</code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param timelineEdit the request body
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Timeline> edit(
            final String idOrExternalId,
            final TimelineEdit timelineEdit,
            final SubscriptionsTimelineEditOptions options) {
        return edit(idOrExternalId, timelineEdit, options, RequestOptions.none());
    }

    /**
     * Edit a subscription's timeline
     *
     * <p>Plan feature.
     *
     * <p>Applies the edits in order in one transaction: all of them or none. Phases start on
     * renewals (any day when prorated); a phase already started is never rewritten. An <code>
     * Idempotency-Key</code> is required: an edit adding an add-on would add it twice on a retry.
     * Once applied, an edit whose timeline cannot be read back answers <code>202</code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param timelineEdit the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Timeline> edit(
            final String idOrExternalId,
            final TimelineEdit timelineEdit,
            final RequestOptions requestOptions) {
        return edit(
                idOrExternalId,
                timelineEdit,
                SubscriptionsTimelineEditOptions.none(),
                requestOptions);
    }

    /**
     * Edit a subscription's timeline
     *
     * <p>Plan feature.
     *
     * <p>Applies the edits in order in one transaction: all of them or none. Phases start on
     * renewals (any day when prorated); a phase already started is never rewritten. An <code>
     * Idempotency-Key</code> is required: an edit adding an add-on would add it twice on a retry.
     * Once applied, an edit whose timeline cannot be read back answers <code>202</code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param timelineEdit the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Timeline> edit(
            final String idOrExternalId,
            final TimelineEdit timelineEdit,
            final SubscriptionsTimelineEditOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeEdit(idOrExternalId, timelineEdit, options, requestOptions).sendAsync();
    }

    /**
     * Preview a timeline edit
     *
     * <p>Plan feature.
     *
     * <p>What the subscription would bill with the edit applied; nothing is written. Refused as the
     * edit would be.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param timelineEdit the request body
     * @return the response body, once received
     */
    public CompletableFuture<TimelinePreview> preview(
            final String idOrExternalId, final TimelineEdit timelineEdit) {
        return preview(idOrExternalId, timelineEdit, RequestOptions.none());
    }

    /**
     * Preview a timeline edit
     *
     * <p>Plan feature.
     *
     * <p>What the subscription would bill with the edit applied; nothing is written. Refused as the
     * edit would be.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param timelineEdit the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<TimelinePreview> preview(
            final String idOrExternalId,
            final TimelineEdit timelineEdit,
            final RequestOptions requestOptions) {
        return sync.exchangePreview(idOrExternalId, timelineEdit, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Get a subscription's timeline
         *
         * <p>Plan feature.
         *
         * <p>Its phases, dated add-ons and discounts, its contract term, and the invoices its facts
         * bill over the next months. A subscription created with phases (its own, its quote's or
         * its plan's template) lists each of them in order, the one at offset 0 included: from the
         * billing start (the trial's end when there is one), with its label and every charge price
         * and seat floor it stated.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Timeline>> retrieve(final String idOrExternalId) {
            return retrieve(
                    idOrExternalId,
                    SubscriptionsTimelineRetrieveOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get a subscription's timeline
         *
         * <p>Plan feature.
         *
         * <p>Its phases, dated add-ons and discounts, its contract term, and the invoices its facts
         * bill over the next months. A subscription created with phases (its own, its quote's or
         * its plan's template) lists each of them in order, the one at offset 0 included: from the
         * billing start (the trial's end when there is one), with its label and every charge price
         * and seat floor it stated.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Timeline>> retrieve(
                final String idOrExternalId, final SubscriptionsTimelineRetrieveOptions options) {
            return retrieve(idOrExternalId, options, RequestOptions.none());
        }

        /**
         * Get a subscription's timeline
         *
         * <p>Plan feature.
         *
         * <p>Its phases, dated add-ons and discounts, its contract term, and the invoices its facts
         * bill over the next months. A subscription created with phases (its own, its quote's or
         * its plan's template) lists each of them in order, the one at offset 0 included: from the
         * billing start (the trial's end when there is one), with its label and every charge price
         * and seat floor it stated.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Timeline>> retrieve(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return retrieve(
                    idOrExternalId, SubscriptionsTimelineRetrieveOptions.none(), requestOptions);
        }

        /**
         * Get a subscription's timeline
         *
         * <p>Plan feature.
         *
         * <p>Its phases, dated add-ons and discounts, its contract term, and the invoices its facts
         * bill over the next months. A subscription created with phases (its own, its quote's or
         * its plan's template) lists each of them in order, the one at offset 0 included: from the
         * billing start (the trial's end when there is one), with its label and every charge price
         * and seat floor it stated.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Timeline>> retrieve(
                final String idOrExternalId,
                final SubscriptionsTimelineRetrieveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(idOrExternalId, options, requestOptions).sendRawAsync();
        }

        /**
         * Edit a subscription's timeline
         *
         * <p>Plan feature.
         *
         * <p>Applies the edits in order in one transaction: all of them or none. Phases start on
         * renewals (any day when prorated); a phase already started is never rewritten. An <code>
         * Idempotency-Key</code> is required: an edit adding an add-on would add it twice on a
         * retry. Once applied, an edit whose timeline cannot be read back answers <code>202</code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param timelineEdit the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Timeline>> edit(
                final String idOrExternalId, final TimelineEdit timelineEdit) {
            return edit(
                    idOrExternalId,
                    timelineEdit,
                    SubscriptionsTimelineEditOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Edit a subscription's timeline
         *
         * <p>Plan feature.
         *
         * <p>Applies the edits in order in one transaction: all of them or none. Phases start on
         * renewals (any day when prorated); a phase already started is never rewritten. An <code>
         * Idempotency-Key</code> is required: an edit adding an add-on would add it twice on a
         * retry. Once applied, an edit whose timeline cannot be read back answers <code>202</code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param timelineEdit the request body
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Timeline>> edit(
                final String idOrExternalId,
                final TimelineEdit timelineEdit,
                final SubscriptionsTimelineEditOptions options) {
            return edit(idOrExternalId, timelineEdit, options, RequestOptions.none());
        }

        /**
         * Edit a subscription's timeline
         *
         * <p>Plan feature.
         *
         * <p>Applies the edits in order in one transaction: all of them or none. Phases start on
         * renewals (any day when prorated); a phase already started is never rewritten. An <code>
         * Idempotency-Key</code> is required: an edit adding an add-on would add it twice on a
         * retry. Once applied, an edit whose timeline cannot be read back answers <code>202</code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param timelineEdit the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Timeline>> edit(
                final String idOrExternalId,
                final TimelineEdit timelineEdit,
                final RequestOptions requestOptions) {
            return edit(
                    idOrExternalId,
                    timelineEdit,
                    SubscriptionsTimelineEditOptions.none(),
                    requestOptions);
        }

        /**
         * Edit a subscription's timeline
         *
         * <p>Plan feature.
         *
         * <p>Applies the edits in order in one transaction: all of them or none. Phases start on
         * renewals (any day when prorated); a phase already started is never rewritten. An <code>
         * Idempotency-Key</code> is required: an edit adding an add-on would add it twice on a
         * retry. Once applied, an edit whose timeline cannot be read back answers <code>202</code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param timelineEdit the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Timeline>> edit(
                final String idOrExternalId,
                final TimelineEdit timelineEdit,
                final SubscriptionsTimelineEditOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeEdit(idOrExternalId, timelineEdit, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Preview a timeline edit
         *
         * <p>Plan feature.
         *
         * <p>What the subscription would bill with the edit applied; nothing is written. Refused as
         * the edit would be.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param timelineEdit the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TimelinePreview>> preview(
                final String idOrExternalId, final TimelineEdit timelineEdit) {
            return preview(idOrExternalId, timelineEdit, RequestOptions.none());
        }

        /**
         * Preview a timeline edit
         *
         * <p>Plan feature.
         *
         * <p>What the subscription would bill with the edit applied; nothing is written. Refused as
         * the edit would be.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param timelineEdit the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TimelinePreview>> preview(
                final String idOrExternalId,
                final TimelineEdit timelineEdit,
                final RequestOptions requestOptions) {
            return sync.exchangePreview(idOrExternalId, timelineEdit, requestOptions)
                    .sendRawAsync();
        }
    }
}
