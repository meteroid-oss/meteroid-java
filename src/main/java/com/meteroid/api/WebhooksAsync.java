// this file is @generated
package com.meteroid.api;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code webhooks} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class WebhooksAsync {
    private final Webhooks sync;
    private final WithRawResponse withRawResponse;

    private final WebhooksDeliveriesAsync deliveries;

    private final WebhooksEndpointsAsync endpoints;

    private final WebhooksEventsAsync events;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public WebhooksAsync(Webhooks sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.deliveries = new WebhooksDeliveriesAsync(sync.deliveries());

        this.endpoints = new WebhooksEndpointsAsync(sync.endpoints());

        this.events = new WebhooksEventsAsync(sync.events());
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
     * The {@code deliveries} operations.
     *
     * @return the operations
     */
    public WebhooksDeliveriesAsync deliveries() {
        return deliveries;
    }

    /**
     * The {@code endpoints} operations.
     *
     * @return the operations
     */
    public WebhooksEndpointsAsync endpoints() {
        return endpoints;
    }

    /**
     * The {@code events} operations.
     *
     * @return the operations
     */
    public WebhooksEventsAsync events() {
        return events;
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code deliveries} operations.
         *
         * @return the operations
         */
        public WebhooksDeliveriesAsync.WithRawResponse deliveries() {
            return WebhooksAsync.this.deliveries.withRawResponse();
        }

        /**
         * The {@code endpoints} operations.
         *
         * @return the operations
         */
        public WebhooksEndpointsAsync.WithRawResponse endpoints() {
            return WebhooksAsync.this.endpoints.withRawResponse();
        }

        /**
         * The {@code events} operations.
         *
         * @return the operations
         */
        public WebhooksEventsAsync.WithRawResponse events() {
            return WebhooksAsync.this.events.withRawResponse();
        }
    }
}
