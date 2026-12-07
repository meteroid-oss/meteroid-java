// this file is @generated
package com.meteroid.api;

import com.meteroid.models.IngestSegmentEventsCustomer;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code ingestSegment}, immutable: build them with {@link #builder()}. */
public final class EventsIngestSegmentOptions {
    private final IngestSegmentEventsCustomer customer;
    private final Boolean allowBackfilling;
    private final String idempotencyKey;

    private EventsIngestSegmentOptions(Builder builder) {
        this.customer = builder.customer;
        this.allowBackfilling = builder.allowBackfilling;
        this.idempotencyKey = builder.idempotencyKey;
    }

    /**
     * A builder of parameters.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * No parameters.
     *
     * @return empty parameters
     */
    public static EventsIngestSegmentOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.customer = customer;
        builder.allowBackfilling = allowBackfilling;
        builder.idempotencyKey = idempotencyKey;
        return builder;
    }

    /**
     * Which identity is the customer's alias: <code>group</code> (the default) or <code>user</code>
     * .
     *
     * @return the value, empty when unset
     */
    public Optional<IngestSegmentEventsCustomer> customer() {
        return Optional.ofNullable(customer);
    }

    /**
     * Accept timestamps up to 13 months ago instead of 24 hours.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> allowBackfilling() {
        return Optional.ofNullable(allowBackfilling);
    }

    /**
     * Makes a retry safe on operations whose <code>x-idempotency</code> is <code>required</code> (
     * <code>400 idempotency_key_required</code> without it) or <code>optional</code>. Kept 24
     * hours. - Same key and request: the first response is replayed (<code>
     * Idempotent-Replayed: true</code>), or <code>409 idempotency_response_not_kept</code> if it
     * was not kept (it held a secret, or was larger than 512 KB); read the resource by the
     * problem's <code>id</code>. - Same key, other request: <code>422 idempotency_key_reused</code>
     * . - First still running: <code>409 idempotency_request_in_progress</code>. - First applied,
     * response lost: <code>409 idempotency_response_lost</code>; read the resource.
     *
     * @return the value, empty when unset
     */
    public Optional<String> idempotencyKey() {
        return Optional.ofNullable(idempotencyKey);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        EventsIngestSegmentOptions that = (EventsIngestSegmentOptions) o;
        return Objects.equals(customer, that.customer)
                && Objects.equals(allowBackfilling, that.allowBackfilling)
                && Objects.equals(idempotencyKey, that.idempotencyKey);
    }

    @Override
    public int hashCode() {
        return Objects.hash(customer, allowBackfilling, idempotencyKey);
    }

    @Override
    public String toString() {
        return "EventsIngestSegmentOptions{"
                + "customer="
                + customer
                + ", allowBackfilling="
                + allowBackfilling
                + ", idempotencyKey="
                + idempotencyKey
                + "}";
    }

    /** Builds {@link EventsIngestSegmentOptions}. */
    public static final class Builder {
        private IngestSegmentEventsCustomer customer;
        private Boolean allowBackfilling;
        private String idempotencyKey;

        private Builder() {}

        /**
         * Which identity is the customer's alias: <code>group</code> (the default) or <code>user
         * </code>.
         *
         * @param customer the value, null to leave it out
         * @return this builder
         */
        public Builder customer(IngestSegmentEventsCustomer customer) {
            this.customer = customer;
            return this;
        }

        /**
         * Accept timestamps up to 13 months ago instead of 24 hours.
         *
         * @param allowBackfilling the value, null to leave it out
         * @return this builder
         */
        public Builder allowBackfilling(Boolean allowBackfilling) {
            this.allowBackfilling = allowBackfilling;
            return this;
        }

        /**
         * Makes a retry safe on operations whose <code>x-idempotency</code> is <code>required
         * </code> (<code>400 idempotency_key_required</code> without it) or <code>optional</code>.
         * Kept 24 hours. - Same key and request: the first response is replayed (<code>
         * Idempotent-Replayed: true</code>), or <code>409 idempotency_response_not_kept</code> if
         * it was not kept (it held a secret, or was larger than 512 KB); read the resource by the
         * problem's <code>id</code>. - Same key, other request: <code>422 idempotency_key_reused
         * </code>. - First still running: <code>409 idempotency_request_in_progress</code>. - First
         * applied, response lost: <code>409 idempotency_response_lost</code>; read the resource.
         *
         * @param idempotencyKey the value, null to leave it out
         * @return this builder
         */
        public Builder idempotencyKey(String idempotencyKey) {
            this.idempotencyKey = idempotencyKey;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public EventsIngestSegmentOptions build() {
            return new EventsIngestSegmentOptions(this);
        }
    }
}
