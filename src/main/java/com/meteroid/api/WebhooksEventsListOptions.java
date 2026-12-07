// this file is @generated
package com.meteroid.api;

import com.meteroid.models.EventType;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class WebhooksEventsListOptions {
    private final Integer limit;
    private final String after;
    private final List<EventType> type;

    private WebhooksEventsListOptions(Builder builder) {
        this.limit = builder.limit;
        this.after = builder.after;
        this.type = builder.type;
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
    public static WebhooksEventsListOptions none() {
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
        builder.type = type;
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
     * <code>invalid</code> at <code>after</code>). Here a cursor expires with its event, after 30
     * days by default.
     *
     * @return the value, empty when unset
     */
    public Optional<String> after() {
        return Optional.ofNullable(after);
    }

    /**
     * Only the events of these types: repeat the parameter for several (<code>
     * ?type=invoice.paid&amp;type=invoice.voided</code>).
     *
     * @return the value, empty when unset
     */
    public Optional<List<EventType>> type() {
        return Optional.ofNullable(type);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        WebhooksEventsListOptions that = (WebhooksEventsListOptions) o;
        return Objects.equals(limit, that.limit)
                && Objects.equals(after, that.after)
                && Objects.equals(type, that.type);
    }

    @Override
    public int hashCode() {
        return Objects.hash(limit, after, type);
    }

    @Override
    public String toString() {
        return "WebhooksEventsListOptions{"
                + "limit="
                + limit
                + ", after="
                + after
                + ", type="
                + type
                + "}";
    }

    /** Builds {@link WebhooksEventsListOptions}. */
    public static final class Builder {
        private Integer limit;
        private String after;
        private List<EventType> type;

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
         * expires with its event, after 30 days by default.
         *
         * @param after the value, null to leave it out
         * @return this builder
         */
        public Builder after(String after) {
            this.after = after;
            return this;
        }

        /**
         * Only the events of these types: repeat the parameter for several (<code>
         * ?type=invoice.paid&amp;type=invoice.voided</code>).
         *
         * @param type the value, null to leave it out
         * @return this builder
         */
        public Builder type(List<EventType> type) {
            this.type = type;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public WebhooksEventsListOptions build() {
            return new WebhooksEventsListOptions(this);
        }
    }
}
