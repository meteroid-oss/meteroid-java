// this file is @generated
package com.meteroid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code retrieveForSubscription}, immutable: build them with {@link
 * #builder()}.
 */
public final class UsageRetrieveForSubscriptionOptions {
    private final String from;
    private final String to;
    private final String metric;

    private UsageRetrieveForSubscriptionOptions(Builder builder) {
        this.from = builder.from;
        this.to = builder.to;
        this.metric = builder.metric;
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
    public static UsageRetrieveForSubscriptionOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.from = from;
        builder.to = to;
        builder.metric = metric;
        return builder;
    }

    /**
     * The start, inclusive: a date or an RFC 3339 date-time; the current period's start when left
     * out.
     *
     * @return the value, empty when unset
     */
    public Optional<String> from() {
        return Optional.ofNullable(from);
    }

    /**
     * The end, exclusive, at most 366 days after <code>from</code>; the current period's end when
     * left out.
     *
     * @return the value, empty when unset
     */
    public Optional<String> to() {
        return Optional.ofNullable(to);
    }

    /**
     * Only this metric, by code (or id).
     *
     * @return the value, empty when unset
     */
    public Optional<String> metric() {
        return Optional.ofNullable(metric);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        UsageRetrieveForSubscriptionOptions that = (UsageRetrieveForSubscriptionOptions) o;
        return Objects.equals(from, that.from)
                && Objects.equals(to, that.to)
                && Objects.equals(metric, that.metric);
    }

    @Override
    public int hashCode() {
        return Objects.hash(from, to, metric);
    }

    @Override
    public String toString() {
        return "UsageRetrieveForSubscriptionOptions{"
                + "from="
                + from
                + ", to="
                + to
                + ", metric="
                + metric
                + "}";
    }

    /** Builds {@link UsageRetrieveForSubscriptionOptions}. */
    public static final class Builder {
        private String from;
        private String to;
        private String metric;

        private Builder() {}

        /**
         * The start, inclusive: a date or an RFC 3339 date-time; the current period's start when
         * left out.
         *
         * @param from the value, null to leave it out
         * @return this builder
         */
        public Builder from(String from) {
            this.from = from;
            return this;
        }

        /**
         * The end, exclusive, at most 366 days after <code>from</code>; the current period's end
         * when left out.
         *
         * @param to the value, null to leave it out
         * @return this builder
         */
        public Builder to(String to) {
            this.to = to;
            return this;
        }

        /**
         * Only this metric, by code (or id).
         *
         * @param metric the value, null to leave it out
         * @return this builder
         */
        public Builder metric(String metric) {
            this.metric = metric;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public UsageRetrieveForSubscriptionOptions build() {
            return new UsageRetrieveForSubscriptionOptions(this);
        }
    }
}
