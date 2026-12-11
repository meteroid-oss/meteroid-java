// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.AmendEvent;
import com.meteroid.models.EventChange;
import com.meteroid.models.IngestEvents;
import com.meteroid.models.IngestEventsResult;
import com.meteroid.models.IngestSegmentEventsCustomer;
import com.meteroid.models.SegmentTrackEvent;
import com.meteroid.models.VoidEvent;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code events} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Events {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Events(MeteroidHttpClient client) {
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
     * Ingest events
     *
     * <p>1 to 500 events a request, the body 1 MB at most. Properties are stored as text (<code>
     * 1048576</code>, <code>true</code>).
     *
     * <p>Events are deduplicated by <code>event_id</code> and <code>customer</code> for 35 days:
     * the first copy is kept, later ones are ignored even if they differ. An event dated in an
     * invoiced period is stored but never billed.
     *
     * <p>One rejected event refuses the whole batch (<code>422 validation_failed</code>, each at
     * its pointer in <code>errors</code>, like <code>/events/3/customer</code>); resending the
     * fixed batch is safe. With <code>allow_partial_failures</code>, the others are ingested and
     * <code>rejected</code> lists the refused ones.
     *
     * @param ingestEvents the request body
     * @return the response body
     */
    public IngestEventsResult ingest(final IngestEvents ingestEvents) {
        return ingest(ingestEvents, EventsIngestOptions.none(), RequestOptions.none());
    }

    /**
     * Ingest events
     *
     * <p>1 to 500 events a request, the body 1 MB at most. Properties are stored as text (<code>
     * 1048576</code>, <code>true</code>).
     *
     * <p>Events are deduplicated by <code>event_id</code> and <code>customer</code> for 35 days:
     * the first copy is kept, later ones are ignored even if they differ. An event dated in an
     * invoiced period is stored but never billed.
     *
     * <p>One rejected event refuses the whole batch (<code>422 validation_failed</code>, each at
     * its pointer in <code>errors</code>, like <code>/events/3/customer</code>); resending the
     * fixed batch is safe. With <code>allow_partial_failures</code>, the others are ingested and
     * <code>rejected</code> lists the refused ones.
     *
     * @param ingestEvents the request body
     * @param options the optional parameters
     * @return the response body
     */
    public IngestEventsResult ingest(
            final IngestEvents ingestEvents, final EventsIngestOptions options) {
        return ingest(ingestEvents, options, RequestOptions.none());
    }

    /**
     * Ingest events
     *
     * <p>1 to 500 events a request, the body 1 MB at most. Properties are stored as text (<code>
     * 1048576</code>, <code>true</code>).
     *
     * <p>Events are deduplicated by <code>event_id</code> and <code>customer</code> for 35 days:
     * the first copy is kept, later ones are ignored even if they differ. An event dated in an
     * invoiced period is stored but never billed.
     *
     * <p>One rejected event refuses the whole batch (<code>422 validation_failed</code>, each at
     * its pointer in <code>errors</code>, like <code>/events/3/customer</code>); resending the
     * fixed batch is safe. With <code>allow_partial_failures</code>, the others are ingested and
     * <code>rejected</code> lists the refused ones.
     *
     * @param ingestEvents the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public IngestEventsResult ingest(
            final IngestEvents ingestEvents, final RequestOptions requestOptions) {
        return ingest(ingestEvents, EventsIngestOptions.none(), requestOptions);
    }

    /**
     * Ingest events
     *
     * <p>1 to 500 events a request, the body 1 MB at most. Properties are stored as text (<code>
     * 1048576</code>, <code>true</code>).
     *
     * <p>Events are deduplicated by <code>event_id</code> and <code>customer</code> for 35 days:
     * the first copy is kept, later ones are ignored even if they differ. An event dated in an
     * invoiced period is stored but never billed.
     *
     * <p>One rejected event refuses the whole batch (<code>422 validation_failed</code>, each at
     * its pointer in <code>errors</code>, like <code>/events/3/customer</code>); resending the
     * fixed batch is safe. With <code>allow_partial_failures</code>, the others are ingested and
     * <code>rejected</code> lists the refused ones.
     *
     * @param ingestEvents the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public IngestEventsResult ingest(
            final IngestEvents ingestEvents,
            final EventsIngestOptions options,
            final RequestOptions requestOptions) {
        return exchangeIngest(ingestEvents, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<IngestEventsResult> exchangeIngest(
            final IngestEvents ingestEvents,
            final EventsIngestOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(ingestEvents, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v2/events/ingest").build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(ingestEvents)
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "409",
                        "413",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(IngestEventsResult.class);
    }

    /**
     * Ingest Segment events
     *
     * <p>Plan feature.
     *
     * <p>For Segment's Webhooks (Actions) destination: one <code>track</code> event or up to 4,000,
     * the body 1 MB at most. <code>messageId</code> is the <code>event_id</code>, <code>event
     * </code> the code, and the customer the alias in <code>context.groupId</code> (or <code>
     * groupId</code>), or in <code>userId</code> with <code>customer=user</code>. Timestamps follow
     * <code>/events/ingest</code>. <code>rejected</code> lists refused events at their pointer (
     * <code>/3/userId</code>). A <code>429</code> ingests nothing; after a <code>503</code>, <code>
     * detail</code> names the first event not ingested. Resending is safe: events are deduplicated
     * by <code>messageId</code> and customer for 35 days. Pick <code>customer</code> once per
     * source, or the same events are billed again to other customers.
     *
     * @param segmentTrackEvent the request body
     * @return the response body
     */
    public IngestEventsResult ingestSegment(final List<SegmentTrackEvent> segmentTrackEvent) {
        return ingestSegment(
                segmentTrackEvent, EventsIngestSegmentOptions.none(), RequestOptions.none());
    }

    /**
     * Ingest Segment events
     *
     * <p>Plan feature.
     *
     * <p>For Segment's Webhooks (Actions) destination: one <code>track</code> event or up to 4,000,
     * the body 1 MB at most. <code>messageId</code> is the <code>event_id</code>, <code>event
     * </code> the code, and the customer the alias in <code>context.groupId</code> (or <code>
     * groupId</code>), or in <code>userId</code> with <code>customer=user</code>. Timestamps follow
     * <code>/events/ingest</code>. <code>rejected</code> lists refused events at their pointer (
     * <code>/3/userId</code>). A <code>429</code> ingests nothing; after a <code>503</code>, <code>
     * detail</code> names the first event not ingested. Resending is safe: events are deduplicated
     * by <code>messageId</code> and customer for 35 days. Pick <code>customer</code> once per
     * source, or the same events are billed again to other customers.
     *
     * @param segmentTrackEvent the request body
     * @param options the optional parameters
     * @return the response body
     */
    public IngestEventsResult ingestSegment(
            final List<SegmentTrackEvent> segmentTrackEvent,
            final EventsIngestSegmentOptions options) {
        return ingestSegment(segmentTrackEvent, options, RequestOptions.none());
    }

    /**
     * Ingest Segment events
     *
     * <p>Plan feature.
     *
     * <p>For Segment's Webhooks (Actions) destination: one <code>track</code> event or up to 4,000,
     * the body 1 MB at most. <code>messageId</code> is the <code>event_id</code>, <code>event
     * </code> the code, and the customer the alias in <code>context.groupId</code> (or <code>
     * groupId</code>), or in <code>userId</code> with <code>customer=user</code>. Timestamps follow
     * <code>/events/ingest</code>. <code>rejected</code> lists refused events at their pointer (
     * <code>/3/userId</code>). A <code>429</code> ingests nothing; after a <code>503</code>, <code>
     * detail</code> names the first event not ingested. Resending is safe: events are deduplicated
     * by <code>messageId</code> and customer for 35 days. Pick <code>customer</code> once per
     * source, or the same events are billed again to other customers.
     *
     * @param segmentTrackEvent the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public IngestEventsResult ingestSegment(
            final List<SegmentTrackEvent> segmentTrackEvent, final RequestOptions requestOptions) {
        return ingestSegment(segmentTrackEvent, EventsIngestSegmentOptions.none(), requestOptions);
    }

    /**
     * Ingest Segment events
     *
     * <p>Plan feature.
     *
     * <p>For Segment's Webhooks (Actions) destination: one <code>track</code> event or up to 4,000,
     * the body 1 MB at most. <code>messageId</code> is the <code>event_id</code>, <code>event
     * </code> the code, and the customer the alias in <code>context.groupId</code> (or <code>
     * groupId</code>), or in <code>userId</code> with <code>customer=user</code>. Timestamps follow
     * <code>/events/ingest</code>. <code>rejected</code> lists refused events at their pointer (
     * <code>/3/userId</code>). A <code>429</code> ingests nothing; after a <code>503</code>, <code>
     * detail</code> names the first event not ingested. Resending is safe: events are deduplicated
     * by <code>messageId</code> and customer for 35 days. Pick <code>customer</code> once per
     * source, or the same events are billed again to other customers.
     *
     * @param segmentTrackEvent the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public IngestEventsResult ingestSegment(
            final List<SegmentTrackEvent> segmentTrackEvent,
            final EventsIngestSegmentOptions options,
            final RequestOptions requestOptions) {
        return exchangeIngestSegment(segmentTrackEvent, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<IngestEventsResult> exchangeIngestSegment(
            final List<SegmentTrackEvent> segmentTrackEvent,
            final EventsIngestSegmentOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(segmentTrackEvent, "body");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v2/events/segment");
        IngestSegmentEventsCustomer value1 = options.customer().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("customer", Utils.serializeQueryParam(value1));
        }
        Boolean value2 = options.allowBackfilling().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("allow_backfilling", Utils.serializeQueryParam(value2));
        }
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url.build())
                .headers(headers.build())
                .json(segmentTrackEvent)
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "409",
                        "413",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(IngestEventsResult.class);
    }

    /**
     * Amend an event
     *
     * <p>Plan feature.
     *
     * <p>Replaces an ingested event's timestamp and properties, asynchronously. To change its code
     * or customer, void it and send a new one. Only for events ingested in the last 35 days,
     * neither timestamp in an invoiced period; tenants keeping the last copy of events resend
     * instead. A just-ingested event can answer <code>404</code>: wait for one change to show
     * before the next (the latest <code>ingested_at</code> wins).
     *
     * @param id the {@code id} path parameter
     * @param amendEvent the request body
     * @return the response body
     */
    public EventChange amend(final String id, final AmendEvent amendEvent) {
        return amend(id, amendEvent, EventsAmendOptions.none(), RequestOptions.none());
    }

    /**
     * Amend an event
     *
     * <p>Plan feature.
     *
     * <p>Replaces an ingested event's timestamp and properties, asynchronously. To change its code
     * or customer, void it and send a new one. Only for events ingested in the last 35 days,
     * neither timestamp in an invoiced period; tenants keeping the last copy of events resend
     * instead. A just-ingested event can answer <code>404</code>: wait for one change to show
     * before the next (the latest <code>ingested_at</code> wins).
     *
     * @param id the {@code id} path parameter
     * @param amendEvent the request body
     * @param options the optional parameters
     * @return the response body
     */
    public EventChange amend(
            final String id, final AmendEvent amendEvent, final EventsAmendOptions options) {
        return amend(id, amendEvent, options, RequestOptions.none());
    }

    /**
     * Amend an event
     *
     * <p>Plan feature.
     *
     * <p>Replaces an ingested event's timestamp and properties, asynchronously. To change its code
     * or customer, void it and send a new one. Only for events ingested in the last 35 days,
     * neither timestamp in an invoiced period; tenants keeping the last copy of events resend
     * instead. A just-ingested event can answer <code>404</code>: wait for one change to show
     * before the next (the latest <code>ingested_at</code> wins).
     *
     * @param id the {@code id} path parameter
     * @param amendEvent the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EventChange amend(
            final String id, final AmendEvent amendEvent, final RequestOptions requestOptions) {
        return amend(id, amendEvent, EventsAmendOptions.none(), requestOptions);
    }

    /**
     * Amend an event
     *
     * <p>Plan feature.
     *
     * <p>Replaces an ingested event's timestamp and properties, asynchronously. To change its code
     * or customer, void it and send a new one. Only for events ingested in the last 35 days,
     * neither timestamp in an invoiced period; tenants keeping the last copy of events resend
     * instead. A just-ingested event can answer <code>404</code>: wait for one change to show
     * before the next (the latest <code>ingested_at</code> wins).
     *
     * @param id the {@code id} path parameter
     * @param amendEvent the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EventChange amend(
            final String id,
            final AmendEvent amendEvent,
            final EventsAmendOptions options,
            final RequestOptions requestOptions) {
        return exchangeAmend(id, amendEvent, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<EventChange> exchangeAmend(
            final String id,
            final AmendEvent amendEvent,
            final EventsAmendOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(amendEvent, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/events")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("amend")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(amendEvent)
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
                .returning(EventChange.class);
    }

    /**
     * Void an event
     *
     * <p>Plan feature.
     *
     * <p>Voids an ingested event, asynchronously. Only for events ingested in the last 35 days,
     * outside an invoiced period; tenants keeping the last copy of events resend instead. A
     * just-ingested event, or a retried void already applied, can answer <code>404</code>: wait for
     * one change to show before the next.
     *
     * @param id the {@code id} path parameter
     * @param voidEvent the request body
     * @return the response body
     */
    public EventChange voidEvent(final String id, final VoidEvent voidEvent) {
        return voidEvent(id, voidEvent, EventsVoidOptions.none(), RequestOptions.none());
    }

    /**
     * Void an event
     *
     * <p>Plan feature.
     *
     * <p>Voids an ingested event, asynchronously. Only for events ingested in the last 35 days,
     * outside an invoiced period; tenants keeping the last copy of events resend instead. A
     * just-ingested event, or a retried void already applied, can answer <code>404</code>: wait for
     * one change to show before the next.
     *
     * @param id the {@code id} path parameter
     * @param voidEvent the request body
     * @param options the optional parameters
     * @return the response body
     */
    public EventChange voidEvent(
            final String id, final VoidEvent voidEvent, final EventsVoidOptions options) {
        return voidEvent(id, voidEvent, options, RequestOptions.none());
    }

    /**
     * Void an event
     *
     * <p>Plan feature.
     *
     * <p>Voids an ingested event, asynchronously. Only for events ingested in the last 35 days,
     * outside an invoiced period; tenants keeping the last copy of events resend instead. A
     * just-ingested event, or a retried void already applied, can answer <code>404</code>: wait for
     * one change to show before the next.
     *
     * @param id the {@code id} path parameter
     * @param voidEvent the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EventChange voidEvent(
            final String id, final VoidEvent voidEvent, final RequestOptions requestOptions) {
        return voidEvent(id, voidEvent, EventsVoidOptions.none(), requestOptions);
    }

    /**
     * Void an event
     *
     * <p>Plan feature.
     *
     * <p>Voids an ingested event, asynchronously. Only for events ingested in the last 35 days,
     * outside an invoiced period; tenants keeping the last copy of events resend instead. A
     * just-ingested event, or a retried void already applied, can answer <code>404</code>: wait for
     * one change to show before the next.
     *
     * @param id the {@code id} path parameter
     * @param voidEvent the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EventChange voidEvent(
            final String id,
            final VoidEvent voidEvent,
            final EventsVoidOptions options,
            final RequestOptions requestOptions) {
        return exchangeVoid(id, voidEvent, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<EventChange> exchangeVoid(
            final String id,
            final VoidEvent voidEvent,
            final EventsVoidOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(voidEvent, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/events")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("void")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(voidEvent)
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
                .returning(EventChange.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Ingest events
         *
         * <p>1 to 500 events a request, the body 1 MB at most. Properties are stored as text (
         * <code>1048576</code>, <code>true</code>).
         *
         * <p>Events are deduplicated by <code>event_id</code> and <code>customer</code> for 35
         * days: the first copy is kept, later ones are ignored even if they differ. An event dated
         * in an invoiced period is stored but never billed.
         *
         * <p>One rejected event refuses the whole batch (<code>422 validation_failed</code>, each
         * at its pointer in <code>errors</code>, like <code>/events/3/customer</code>); resending
         * the fixed batch is safe. With <code>allow_partial_failures</code>, the others are
         * ingested and <code>rejected</code> lists the refused ones.
         *
         * @param ingestEvents the request body
         * @return the status, headers and body
         */
        public ApiResponse<IngestEventsResult> ingest(final IngestEvents ingestEvents) {
            return ingest(ingestEvents, EventsIngestOptions.none(), RequestOptions.none());
        }

        /**
         * Ingest events
         *
         * <p>1 to 500 events a request, the body 1 MB at most. Properties are stored as text (
         * <code>1048576</code>, <code>true</code>).
         *
         * <p>Events are deduplicated by <code>event_id</code> and <code>customer</code> for 35
         * days: the first copy is kept, later ones are ignored even if they differ. An event dated
         * in an invoiced period is stored but never billed.
         *
         * <p>One rejected event refuses the whole batch (<code>422 validation_failed</code>, each
         * at its pointer in <code>errors</code>, like <code>/events/3/customer</code>); resending
         * the fixed batch is safe. With <code>allow_partial_failures</code>, the others are
         * ingested and <code>rejected</code> lists the refused ones.
         *
         * @param ingestEvents the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<IngestEventsResult> ingest(
                final IngestEvents ingestEvents, final EventsIngestOptions options) {
            return ingest(ingestEvents, options, RequestOptions.none());
        }

        /**
         * Ingest events
         *
         * <p>1 to 500 events a request, the body 1 MB at most. Properties are stored as text (
         * <code>1048576</code>, <code>true</code>).
         *
         * <p>Events are deduplicated by <code>event_id</code> and <code>customer</code> for 35
         * days: the first copy is kept, later ones are ignored even if they differ. An event dated
         * in an invoiced period is stored but never billed.
         *
         * <p>One rejected event refuses the whole batch (<code>422 validation_failed</code>, each
         * at its pointer in <code>errors</code>, like <code>/events/3/customer</code>); resending
         * the fixed batch is safe. With <code>allow_partial_failures</code>, the others are
         * ingested and <code>rejected</code> lists the refused ones.
         *
         * @param ingestEvents the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<IngestEventsResult> ingest(
                final IngestEvents ingestEvents, final RequestOptions requestOptions) {
            return ingest(ingestEvents, EventsIngestOptions.none(), requestOptions);
        }

        /**
         * Ingest events
         *
         * <p>1 to 500 events a request, the body 1 MB at most. Properties are stored as text (
         * <code>1048576</code>, <code>true</code>).
         *
         * <p>Events are deduplicated by <code>event_id</code> and <code>customer</code> for 35
         * days: the first copy is kept, later ones are ignored even if they differ. An event dated
         * in an invoiced period is stored but never billed.
         *
         * <p>One rejected event refuses the whole batch (<code>422 validation_failed</code>, each
         * at its pointer in <code>errors</code>, like <code>/events/3/customer</code>); resending
         * the fixed batch is safe. With <code>allow_partial_failures</code>, the others are
         * ingested and <code>rejected</code> lists the refused ones.
         *
         * @param ingestEvents the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<IngestEventsResult> ingest(
                final IngestEvents ingestEvents,
                final EventsIngestOptions options,
                final RequestOptions requestOptions) {
            return Events.this.exchangeIngest(ingestEvents, options, requestOptions).sendRaw();
        }

        /**
         * Ingest Segment events
         *
         * <p>Plan feature.
         *
         * <p>For Segment's Webhooks (Actions) destination: one <code>track</code> event or up to
         * 4,000, the body 1 MB at most. <code>messageId</code> is the <code>event_id</code>, <code>
         * event</code> the code, and the customer the alias in <code>context.groupId</code> (or
         * <code>groupId</code>), or in <code>userId</code> with <code>customer=user</code>.
         * Timestamps follow <code>/events/ingest</code>. <code>rejected</code> lists refused events
         * at their pointer (<code>/3/userId</code>). A <code>429</code> ingests nothing; after a
         * <code>503</code>, <code>detail</code> names the first event not ingested. Resending is
         * safe: events are deduplicated by <code>messageId</code> and customer for 35 days. Pick
         * <code>customer</code> once per source, or the same events are billed again to other
         * customers.
         *
         * @param segmentTrackEvent the request body
         * @return the status, headers and body
         */
        public ApiResponse<IngestEventsResult> ingestSegment(
                final List<SegmentTrackEvent> segmentTrackEvent) {
            return ingestSegment(
                    segmentTrackEvent, EventsIngestSegmentOptions.none(), RequestOptions.none());
        }

        /**
         * Ingest Segment events
         *
         * <p>Plan feature.
         *
         * <p>For Segment's Webhooks (Actions) destination: one <code>track</code> event or up to
         * 4,000, the body 1 MB at most. <code>messageId</code> is the <code>event_id</code>, <code>
         * event</code> the code, and the customer the alias in <code>context.groupId</code> (or
         * <code>groupId</code>), or in <code>userId</code> with <code>customer=user</code>.
         * Timestamps follow <code>/events/ingest</code>. <code>rejected</code> lists refused events
         * at their pointer (<code>/3/userId</code>). A <code>429</code> ingests nothing; after a
         * <code>503</code>, <code>detail</code> names the first event not ingested. Resending is
         * safe: events are deduplicated by <code>messageId</code> and customer for 35 days. Pick
         * <code>customer</code> once per source, or the same events are billed again to other
         * customers.
         *
         * @param segmentTrackEvent the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<IngestEventsResult> ingestSegment(
                final List<SegmentTrackEvent> segmentTrackEvent,
                final EventsIngestSegmentOptions options) {
            return ingestSegment(segmentTrackEvent, options, RequestOptions.none());
        }

        /**
         * Ingest Segment events
         *
         * <p>Plan feature.
         *
         * <p>For Segment's Webhooks (Actions) destination: one <code>track</code> event or up to
         * 4,000, the body 1 MB at most. <code>messageId</code> is the <code>event_id</code>, <code>
         * event</code> the code, and the customer the alias in <code>context.groupId</code> (or
         * <code>groupId</code>), or in <code>userId</code> with <code>customer=user</code>.
         * Timestamps follow <code>/events/ingest</code>. <code>rejected</code> lists refused events
         * at their pointer (<code>/3/userId</code>). A <code>429</code> ingests nothing; after a
         * <code>503</code>, <code>detail</code> names the first event not ingested. Resending is
         * safe: events are deduplicated by <code>messageId</code> and customer for 35 days. Pick
         * <code>customer</code> once per source, or the same events are billed again to other
         * customers.
         *
         * @param segmentTrackEvent the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<IngestEventsResult> ingestSegment(
                final List<SegmentTrackEvent> segmentTrackEvent,
                final RequestOptions requestOptions) {
            return ingestSegment(
                    segmentTrackEvent, EventsIngestSegmentOptions.none(), requestOptions);
        }

        /**
         * Ingest Segment events
         *
         * <p>Plan feature.
         *
         * <p>For Segment's Webhooks (Actions) destination: one <code>track</code> event or up to
         * 4,000, the body 1 MB at most. <code>messageId</code> is the <code>event_id</code>, <code>
         * event</code> the code, and the customer the alias in <code>context.groupId</code> (or
         * <code>groupId</code>), or in <code>userId</code> with <code>customer=user</code>.
         * Timestamps follow <code>/events/ingest</code>. <code>rejected</code> lists refused events
         * at their pointer (<code>/3/userId</code>). A <code>429</code> ingests nothing; after a
         * <code>503</code>, <code>detail</code> names the first event not ingested. Resending is
         * safe: events are deduplicated by <code>messageId</code> and customer for 35 days. Pick
         * <code>customer</code> once per source, or the same events are billed again to other
         * customers.
         *
         * @param segmentTrackEvent the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<IngestEventsResult> ingestSegment(
                final List<SegmentTrackEvent> segmentTrackEvent,
                final EventsIngestSegmentOptions options,
                final RequestOptions requestOptions) {
            return Events.this
                    .exchangeIngestSegment(segmentTrackEvent, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Amend an event
         *
         * <p>Plan feature.
         *
         * <p>Replaces an ingested event's timestamp and properties, asynchronously. To change its
         * code or customer, void it and send a new one. Only for events ingested in the last 35
         * days, neither timestamp in an invoiced period; tenants keeping the last copy of events
         * resend instead. A just-ingested event can answer <code>404</code>: wait for one change to
         * show before the next (the latest <code>ingested_at</code> wins).
         *
         * @param id the {@code id} path parameter
         * @param amendEvent the request body
         * @return the status, headers and body
         */
        public ApiResponse<EventChange> amend(final String id, final AmendEvent amendEvent) {
            return amend(id, amendEvent, EventsAmendOptions.none(), RequestOptions.none());
        }

        /**
         * Amend an event
         *
         * <p>Plan feature.
         *
         * <p>Replaces an ingested event's timestamp and properties, asynchronously. To change its
         * code or customer, void it and send a new one. Only for events ingested in the last 35
         * days, neither timestamp in an invoiced period; tenants keeping the last copy of events
         * resend instead. A just-ingested event can answer <code>404</code>: wait for one change to
         * show before the next (the latest <code>ingested_at</code> wins).
         *
         * @param id the {@code id} path parameter
         * @param amendEvent the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<EventChange> amend(
                final String id, final AmendEvent amendEvent, final EventsAmendOptions options) {
            return amend(id, amendEvent, options, RequestOptions.none());
        }

        /**
         * Amend an event
         *
         * <p>Plan feature.
         *
         * <p>Replaces an ingested event's timestamp and properties, asynchronously. To change its
         * code or customer, void it and send a new one. Only for events ingested in the last 35
         * days, neither timestamp in an invoiced period; tenants keeping the last copy of events
         * resend instead. A just-ingested event can answer <code>404</code>: wait for one change to
         * show before the next (the latest <code>ingested_at</code> wins).
         *
         * @param id the {@code id} path parameter
         * @param amendEvent the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EventChange> amend(
                final String id, final AmendEvent amendEvent, final RequestOptions requestOptions) {
            return amend(id, amendEvent, EventsAmendOptions.none(), requestOptions);
        }

        /**
         * Amend an event
         *
         * <p>Plan feature.
         *
         * <p>Replaces an ingested event's timestamp and properties, asynchronously. To change its
         * code or customer, void it and send a new one. Only for events ingested in the last 35
         * days, neither timestamp in an invoiced period; tenants keeping the last copy of events
         * resend instead. A just-ingested event can answer <code>404</code>: wait for one change to
         * show before the next (the latest <code>ingested_at</code> wins).
         *
         * @param id the {@code id} path parameter
         * @param amendEvent the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EventChange> amend(
                final String id,
                final AmendEvent amendEvent,
                final EventsAmendOptions options,
                final RequestOptions requestOptions) {
            return Events.this.exchangeAmend(id, amendEvent, options, requestOptions).sendRaw();
        }

        /**
         * Void an event
         *
         * <p>Plan feature.
         *
         * <p>Voids an ingested event, asynchronously. Only for events ingested in the last 35 days,
         * outside an invoiced period; tenants keeping the last copy of events resend instead. A
         * just-ingested event, or a retried void already applied, can answer <code>404</code>: wait
         * for one change to show before the next.
         *
         * @param id the {@code id} path parameter
         * @param voidEvent the request body
         * @return the status, headers and body
         */
        public ApiResponse<EventChange> voidEvent(final String id, final VoidEvent voidEvent) {
            return voidEvent(id, voidEvent, EventsVoidOptions.none(), RequestOptions.none());
        }

        /**
         * Void an event
         *
         * <p>Plan feature.
         *
         * <p>Voids an ingested event, asynchronously. Only for events ingested in the last 35 days,
         * outside an invoiced period; tenants keeping the last copy of events resend instead. A
         * just-ingested event, or a retried void already applied, can answer <code>404</code>: wait
         * for one change to show before the next.
         *
         * @param id the {@code id} path parameter
         * @param voidEvent the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<EventChange> voidEvent(
                final String id, final VoidEvent voidEvent, final EventsVoidOptions options) {
            return voidEvent(id, voidEvent, options, RequestOptions.none());
        }

        /**
         * Void an event
         *
         * <p>Plan feature.
         *
         * <p>Voids an ingested event, asynchronously. Only for events ingested in the last 35 days,
         * outside an invoiced period; tenants keeping the last copy of events resend instead. A
         * just-ingested event, or a retried void already applied, can answer <code>404</code>: wait
         * for one change to show before the next.
         *
         * @param id the {@code id} path parameter
         * @param voidEvent the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EventChange> voidEvent(
                final String id, final VoidEvent voidEvent, final RequestOptions requestOptions) {
            return voidEvent(id, voidEvent, EventsVoidOptions.none(), requestOptions);
        }

        /**
         * Void an event
         *
         * <p>Plan feature.
         *
         * <p>Voids an ingested event, asynchronously. Only for events ingested in the last 35 days,
         * outside an invoiced period; tenants keeping the last copy of events resend instead. A
         * just-ingested event, or a retried void already applied, can answer <code>404</code>: wait
         * for one change to show before the next.
         *
         * @param id the {@code id} path parameter
         * @param voidEvent the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EventChange> voidEvent(
                final String id,
                final VoidEvent voidEvent,
                final EventsVoidOptions options,
                final RequestOptions requestOptions) {
            return Events.this.exchangeVoid(id, voidEvent, options, requestOptions).sendRaw();
        }
    }
}
