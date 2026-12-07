// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.EventType;
import com.meteroid.models.WebhookEvent;
import com.meteroid.models.WebhookEventList;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code webhooks.events} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class WebhooksEvents {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public WebhooksEvents(MeteroidHttpClient client) {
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
     * List events
     *
     * <p>Every payload sent to your v2 endpoints in the last 30 days (<code>WEBHOOK_RETENTION_DAYS
     * </code> when self-hosted), newest first, exactly as sent: to catch up after an outage. Events
     * no endpoint subscribed to, v1-only events and test events are not kept. Needs an unrestricted
     * key.
     *
     * @return the page: the response body, its items and the way to the next pages
     */
    public WebhooksEventsListPage list() {
        return list(WebhooksEventsListOptions.none(), RequestOptions.none());
    }

    /**
     * List events
     *
     * <p>Every payload sent to your v2 endpoints in the last 30 days (<code>WEBHOOK_RETENTION_DAYS
     * </code> when self-hosted), newest first, exactly as sent: to catch up after an outage. Events
     * no endpoint subscribed to, v1-only events and test events are not kept. Needs an unrestricted
     * key.
     *
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public WebhooksEventsListPage list(final WebhooksEventsListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List events
     *
     * <p>Every payload sent to your v2 endpoints in the last 30 days (<code>WEBHOOK_RETENTION_DAYS
     * </code> when self-hosted), newest first, exactly as sent: to catch up after an outage. Events
     * no endpoint subscribed to, v1-only events and test events are not kept. Needs an unrestricted
     * key.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public WebhooksEventsListPage list(final RequestOptions requestOptions) {
        return list(WebhooksEventsListOptions.none(), requestOptions);
    }

    /**
     * List events
     *
     * <p>Every payload sent to your v2 endpoints in the last 30 days (<code>WEBHOOK_RETENTION_DAYS
     * </code> when self-hosted), newest first, exactly as sent: to catch up after an outage. Events
     * no endpoint subscribed to, v1-only events and test events are not kept. Needs an unrestricted
     * key.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public WebhooksEventsListPage list(
            final WebhooksEventsListOptions options, final RequestOptions requestOptions) {
        return pageOfList(exchangeList(options, requestOptions).send(), options, requestOptions);
    }

    MeteroidHttpClient.Exchange<WebhookEventList> exchangeList(
            final WebhooksEventsListOptions options, final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v2/webhooks/events");
        Integer value1 = options.limit().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value1));
        }
        String value2 = options.after().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("after", value2);
        }
        List<EventType> value3 = options.type().orElse(null);
        if (value3 != null) {
            Utils.addExplodedQueryParameter(url, "type", value3);
        }
        return client.call("GET", url.build())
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
                .returning(WebhookEventList.class);
    }

    private WebhooksEventsListPage pageOfList(
            WebhookEventList response,
            final WebhooksEventsListOptions options,
            final RequestOptions requestOptions) {
        List<WebhookEvent> items = itemsOfList(response);
        String next = nextOfList(response, items, options.after().orElse(null));
        return new WebhooksEventsListPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    static List<WebhookEvent> itemsOfList(WebhookEventList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfList(WebhookEventList response, List<WebhookEvent> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
    }

    /**
     * Get an event
     *
     * <p>Its payload exactly as its endpoints at a v2 version received it, while it is kept. Needs
     * an unrestricted key.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public WebhookEvent retrieve(final String id) {
        return retrieve(id, RequestOptions.none());
    }

    /**
     * Get an event
     *
     * <p>Its payload exactly as its endpoints at a v2 version received it, while it is kept. Needs
     * an unrestricted key.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public WebhookEvent retrieve(final String id, final RequestOptions requestOptions) {
        return exchangeRetrieve(id, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<WebhookEvent> exchangeRetrieve(
            final String id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/webhooks/events")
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
                .returning(WebhookEvent.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List events
         *
         * <p>Every payload sent to your v2 endpoints in the last 30 days (<code>
         * WEBHOOK_RETENTION_DAYS</code> when self-hosted), newest first, exactly as sent: to catch
         * up after an outage. Events no endpoint subscribed to, v1-only events and test events are
         * not kept. Needs an unrestricted key.
         *
         * @return the status, headers and page
         */
        public ApiResponse<WebhooksEventsListPage> list() {
            return list(WebhooksEventsListOptions.none(), RequestOptions.none());
        }

        /**
         * List events
         *
         * <p>Every payload sent to your v2 endpoints in the last 30 days (<code>
         * WEBHOOK_RETENTION_DAYS</code> when self-hosted), newest first, exactly as sent: to catch
         * up after an outage. Events no endpoint subscribed to, v1-only events and test events are
         * not kept. Needs an unrestricted key.
         *
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<WebhooksEventsListPage> list(final WebhooksEventsListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List events
         *
         * <p>Every payload sent to your v2 endpoints in the last 30 days (<code>
         * WEBHOOK_RETENTION_DAYS</code> when self-hosted), newest first, exactly as sent: to catch
         * up after an outage. Events no endpoint subscribed to, v1-only events and test events are
         * not kept. Needs an unrestricted key.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<WebhooksEventsListPage> list(final RequestOptions requestOptions) {
            return list(WebhooksEventsListOptions.none(), requestOptions);
        }

        /**
         * List events
         *
         * <p>Every payload sent to your v2 endpoints in the last 30 days (<code>
         * WEBHOOK_RETENTION_DAYS</code> when self-hosted), newest first, exactly as sent: to catch
         * up after an outage. Events no endpoint subscribed to, v1-only events and test events are
         * not kept. Needs an unrestricted key.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<WebhooksEventsListPage> list(
                final WebhooksEventsListOptions options, final RequestOptions requestOptions) {
            ApiResponse<WebhookEventList> response =
                    exchangeList(options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), options, requestOptions));
        }

        /**
         * Get an event
         *
         * <p>Its payload exactly as its endpoints at a v2 version received it, while it is kept.
         * Needs an unrestricted key.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<WebhookEvent> retrieve(final String id) {
            return retrieve(id, RequestOptions.none());
        }

        /**
         * Get an event
         *
         * <p>Its payload exactly as its endpoints at a v2 version received it, while it is kept.
         * Needs an unrestricted key.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<WebhookEvent> retrieve(
                final String id, final RequestOptions requestOptions) {
            return WebhooksEvents.this.exchangeRetrieve(id, requestOptions).sendRaw();
        }
    }
}
