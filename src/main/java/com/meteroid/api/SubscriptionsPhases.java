// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.Timeline;
import com.meteroid.models.TimelineEdit;
import com.meteroid.models.TimelinePreview;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.Objects;

/**
 * The {@code subscriptions.phases} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class SubscriptionsPhases {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public SubscriptionsPhases(MeteroidHttpClient client) {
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
     * @return the response body
     */
    public Timeline retrieve(final String idOrExternalId) {
        return retrieve(
                idOrExternalId, SubscriptionsPhasesRetrieveOptions.none(), RequestOptions.none());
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
     * @return the response body
     */
    public Timeline retrieve(
            final String idOrExternalId, final SubscriptionsPhasesRetrieveOptions options) {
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
     * @return the response body
     */
    public Timeline retrieve(final String idOrExternalId, final RequestOptions requestOptions) {
        return retrieve(idOrExternalId, SubscriptionsPhasesRetrieveOptions.none(), requestOptions);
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
     * @return the response body
     */
    public Timeline retrieve(
            final String idOrExternalId,
            final SubscriptionsPhasesRetrieveOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(idOrExternalId, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Timeline> exchangeRetrieve(
            final String idOrExternalId,
            final SubscriptionsPhasesRetrieveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("phases");
        Integer value1 = options.months().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("months", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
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
                .returning(Timeline.class);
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
     * @return the response body
     */
    public Timeline edit(final String idOrExternalId, final TimelineEdit timelineEdit) {
        return edit(
                idOrExternalId,
                timelineEdit,
                SubscriptionsPhasesEditOptions.none(),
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
     * @return the response body
     */
    public Timeline edit(
            final String idOrExternalId,
            final TimelineEdit timelineEdit,
            final SubscriptionsPhasesEditOptions options) {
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
     * @return the response body
     */
    public Timeline edit(
            final String idOrExternalId,
            final TimelineEdit timelineEdit,
            final RequestOptions requestOptions) {
        return edit(
                idOrExternalId,
                timelineEdit,
                SubscriptionsPhasesEditOptions.none(),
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
     * @return the response body
     */
    public Timeline edit(
            final String idOrExternalId,
            final TimelineEdit timelineEdit,
            final SubscriptionsPhasesEditOptions options,
            final RequestOptions requestOptions) {
        return exchangeEdit(idOrExternalId, timelineEdit, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Timeline> exchangeEdit(
            final String idOrExternalId,
            final TimelineEdit timelineEdit,
            final SubscriptionsPhasesEditOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(timelineEdit, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("phases")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(timelineEdit)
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
                .returning(Timeline.class);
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
     * @return the response body
     */
    public TimelinePreview preview(final String idOrExternalId, final TimelineEdit timelineEdit) {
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
     * @return the response body
     */
    public TimelinePreview preview(
            final String idOrExternalId,
            final TimelineEdit timelineEdit,
            final RequestOptions requestOptions) {
        return exchangePreview(idOrExternalId, timelineEdit, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<TimelinePreview> exchangePreview(
            final String idOrExternalId,
            final TimelineEdit timelineEdit,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(timelineEdit, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("phases/preview")
                        .build();
        return client.call("POST", url)
                .json(timelineEdit)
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
                .returning(TimelinePreview.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<Timeline> retrieve(final String idOrExternalId) {
            return retrieve(
                    idOrExternalId,
                    SubscriptionsPhasesRetrieveOptions.none(),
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
         * @return the status, headers and body
         */
        public ApiResponse<Timeline> retrieve(
                final String idOrExternalId, final SubscriptionsPhasesRetrieveOptions options) {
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
         * @return the status, headers and body
         */
        public ApiResponse<Timeline> retrieve(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return retrieve(
                    idOrExternalId, SubscriptionsPhasesRetrieveOptions.none(), requestOptions);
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
         * @return the status, headers and body
         */
        public ApiResponse<Timeline> retrieve(
                final String idOrExternalId,
                final SubscriptionsPhasesRetrieveOptions options,
                final RequestOptions requestOptions) {
            return SubscriptionsPhases.this
                    .exchangeRetrieve(idOrExternalId, options, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<Timeline> edit(
                final String idOrExternalId, final TimelineEdit timelineEdit) {
            return edit(
                    idOrExternalId,
                    timelineEdit,
                    SubscriptionsPhasesEditOptions.none(),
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
         * @return the status, headers and body
         */
        public ApiResponse<Timeline> edit(
                final String idOrExternalId,
                final TimelineEdit timelineEdit,
                final SubscriptionsPhasesEditOptions options) {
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
         * @return the status, headers and body
         */
        public ApiResponse<Timeline> edit(
                final String idOrExternalId,
                final TimelineEdit timelineEdit,
                final RequestOptions requestOptions) {
            return edit(
                    idOrExternalId,
                    timelineEdit,
                    SubscriptionsPhasesEditOptions.none(),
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
         * @return the status, headers and body
         */
        public ApiResponse<Timeline> edit(
                final String idOrExternalId,
                final TimelineEdit timelineEdit,
                final SubscriptionsPhasesEditOptions options,
                final RequestOptions requestOptions) {
            return SubscriptionsPhases.this
                    .exchangeEdit(idOrExternalId, timelineEdit, options, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<TimelinePreview> preview(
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
         * @return the status, headers and body
         */
        public ApiResponse<TimelinePreview> preview(
                final String idOrExternalId,
                final TimelineEdit timelineEdit,
                final RequestOptions requestOptions) {
            return SubscriptionsPhases.this
                    .exchangePreview(idOrExternalId, timelineEdit, requestOptions)
                    .sendRaw();
        }
    }
}
