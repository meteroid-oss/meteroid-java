// this file is @generated
package com.meteroid.api;

import com.meteroid.models.DeliveryStatus;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code listDeliveries}, immutable: build them with {@link #builder()}. */
public final class WebhooksEndpointsListDeliveriesOptions {
    private final Integer limit;
    private final String after;
    private final List<DeliveryStatus> status;

    private WebhooksEndpointsListDeliveriesOptions(Builder builder) {
        this.limit = builder.limit;
        this.after = builder.after;
        this.status = builder.status;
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
    public static WebhooksEndpointsListDeliveriesOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.limit = limit;
        builder.after = after;
        builder.status = status;
        return builder;
    }

    /**
     * How many items, 1 to 100; 20 by default.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> limit() {
        return Optional.ofNullable(limit);
    }

    /**
     * The <code>next_cursor</code> of the previous page; omit it for the first page. Send it back
     * as is, with the same filters and <code>order</code>: pages never repeat or skip an item as
     * the list changes. A cursor from another list is refused (<code>422 validation_failed</code>,
     * <code>invalid</code> at <code>after</code>). Here a cursor expires with its delivery, purged
     * after 30 days by default (<code>WEBHOOK_RETENTION_DAYS</code> when self-hosted, 2 at least).
     *
     * @return the value, empty when unset
     */
    public Optional<String> after() {
        return Optional.ofNullable(after);
    }

    /**
     * Only the deliveries in one of these states: repeat the parameter for several (<code>
     * ?status=pending&amp;status=failed</code>).
     *
     * @return the value, empty when unset
     */
    public Optional<List<DeliveryStatus>> status() {
        return Optional.ofNullable(status);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        WebhooksEndpointsListDeliveriesOptions that = (WebhooksEndpointsListDeliveriesOptions) o;
        return Objects.equals(limit, that.limit)
                && Objects.equals(after, that.after)
                && Objects.equals(status, that.status);
    }

    @Override
    public int hashCode() {
        return Objects.hash(limit, after, status);
    }

    @Override
    public String toString() {
        return "WebhooksEndpointsListDeliveriesOptions{"
                + "limit="
                + limit
                + ", after="
                + after
                + ", status="
                + status
                + "}";
    }

    /** Builds {@link WebhooksEndpointsListDeliveriesOptions}. */
    public static final class Builder {
        private Integer limit;
        private String after;
        private List<DeliveryStatus> status;

        private Builder() {}

        /**
         * How many items, 1 to 100; 20 by default.
         *
         * @param limit the value, null to leave it out
         * @return this builder
         */
        public Builder limit(Integer limit) {
            this.limit = limit;
            return this;
        }

        /**
         * The <code>next_cursor</code> of the previous page; omit it for the first page. Send it
         * back as is, with the same filters and <code>order</code>: pages never repeat or skip an
         * item as the list changes. A cursor from another list is refused (<code>
         * 422 validation_failed</code>, <code>invalid</code> at <code>after</code>). Here a cursor
         * expires with its delivery, purged after 30 days by default (<code>WEBHOOK_RETENTION_DAYS
         * </code> when self-hosted, 2 at least).
         *
         * @param after the value, null to leave it out
         * @return this builder
         */
        public Builder after(String after) {
            this.after = after;
            return this;
        }

        /**
         * Only the deliveries in one of these states: repeat the parameter for several (<code>
         * ?status=pending&amp;status=failed</code>).
         *
         * @param status the value, null to leave it out
         * @return this builder
         */
        public Builder status(List<DeliveryStatus> status) {
            this.status = status;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public WebhooksEndpointsListDeliveriesOptions build() {
            return new WebhooksEndpointsListDeliveriesOptions(this);
        }
    }
}
