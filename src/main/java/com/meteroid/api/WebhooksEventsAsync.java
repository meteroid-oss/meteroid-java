// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.WebhookEvent;
import com.meteroid.models.WebhookEventList;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code webhooks.events} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class WebhooksEventsAsync {
    private final WebhooksEvents sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public WebhooksEventsAsync(WebhooksEvents sync) {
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
     * List events
     *
     * <p>Every payload sent to your v2 endpoints in the last 30 days (<code>WEBHOOK_RETENTION_DAYS
     * </code> when self-hosted), newest first, exactly as sent: to catch up after an outage. Events
     * no endpoint subscribed to, v1-only events and test events are not kept. Needs an unrestricted
     * key.
     *
     * @return the page, once received
     */
    public CompletableFuture<WebhooksEventsListAsyncPage> list() {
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
     * @return the page, once received
     */
    public CompletableFuture<WebhooksEventsListAsyncPage> list(
            final WebhooksEventsListOptions options) {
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
     * @return the page, once received
     */
    public CompletableFuture<WebhooksEventsListAsyncPage> list(
            final RequestOptions requestOptions) {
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
     * @return the page, once received
     */
    public CompletableFuture<WebhooksEventsListAsyncPage> list(
            final WebhooksEventsListOptions options, final RequestOptions requestOptions) {
        return sync.exchangeList(options, requestOptions)
                .sendAsync()
                .thenApply(response -> pageOfList(response, options, requestOptions));
    }

    private WebhooksEventsListAsyncPage pageOfList(
            WebhookEventList response,
            final WebhooksEventsListOptions options,
            final RequestOptions requestOptions) {
        List<WebhookEvent> items = WebhooksEvents.itemsOfList(response);
        String next = WebhooksEvents.nextOfList(response, items, options.after().orElse(null));
        return new WebhooksEventsListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    /**
     * Get an event
     *
     * <p>Its payload exactly as its endpoints at a v2 version received it, while it is kept. Needs
     * an unrestricted key.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<WebhookEvent> retrieve(final String id) {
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
     * @return the response body, once received
     */
    public CompletableFuture<WebhookEvent> retrieve(
            final String id, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(id, requestOptions).sendAsync();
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<WebhooksEventsListAsyncPage>> list() {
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<WebhooksEventsListAsyncPage>> list(
                final WebhooksEventsListOptions options) {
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<WebhooksEventsListAsyncPage>> list(
                final RequestOptions requestOptions) {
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<WebhooksEventsListAsyncPage>> list(
                final WebhooksEventsListOptions options, final RequestOptions requestOptions) {
            return sync.exchangeList(options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfList(response.body(), options, requestOptions)));
        }

        /**
         * Get an event
         *
         * <p>Its payload exactly as its endpoints at a v2 version received it, while it is kept.
         * Needs an unrestricted key.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WebhookEvent>> retrieve(final String id) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WebhookEvent>> retrieve(
                final String id, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(id, requestOptions).sendRawAsync();
        }
    }
}
