// this file is @generated
package com.meteroid.api;

import com.meteroid.internal.MeteroidHttpClient;

/**
 * The {@code webhooks} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Webhooks {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final WebhooksDeliveries deliveries;

    private final WebhooksEndpoints endpoints;

    private final WebhooksEvents events;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Webhooks(MeteroidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.deliveries = new WebhooksDeliveries(client);

        this.endpoints = new WebhooksEndpoints(client);

        this.events = new WebhooksEvents(client);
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
    public WebhooksDeliveries deliveries() {
        return deliveries;
    }

    /**
     * The {@code endpoints} operations.
     *
     * @return the operations
     */
    public WebhooksEndpoints endpoints() {
        return endpoints;
    }

    /**
     * The {@code events} operations.
     *
     * @return the operations
     */
    public WebhooksEvents events() {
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
        public WebhooksDeliveries.WithRawResponse deliveries() {
            return Webhooks.this.deliveries.withRawResponse();
        }

        /**
         * The {@code endpoints} operations.
         *
         * @return the operations
         */
        public WebhooksEndpoints.WithRawResponse endpoints() {
            return Webhooks.this.endpoints.withRawResponse();
        }

        /**
         * The {@code events} operations.
         *
         * @return the operations
         */
        public WebhooksEvents.WithRawResponse events() {
            return Webhooks.this.events.withRawResponse();
        }
    }
}
