// this file is @generated
package com.meteroid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code retrieve}, immutable: build them with {@link #builder()}. */
public final class SubscriptionsTimelineRetrieveOptions {
    private final Integer months;

    private SubscriptionsTimelineRetrieveOptions(Builder builder) {
        this.months = builder.months;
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
    public static SubscriptionsTimelineRetrieveOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.months = months;
        return builder;
    }

    /**
     * How far the projection reads, 1 to 60 months; 12 by default.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> months() {
        return Optional.ofNullable(months);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        SubscriptionsTimelineRetrieveOptions that = (SubscriptionsTimelineRetrieveOptions) o;
        return Objects.equals(months, that.months);
    }

    @Override
    public int hashCode() {
        return Objects.hash(months);
    }

    @Override
    public String toString() {
        return "SubscriptionsTimelineRetrieveOptions{" + "months=" + months + "}";
    }

    /** Builds {@link SubscriptionsTimelineRetrieveOptions}. */
    public static final class Builder {
        private Integer months;

        private Builder() {}

        /**
         * How far the projection reads, 1 to 60 months; 12 by default.
         *
         * @param months the value, null to leave it out
         * @return this builder
         */
        public Builder months(Integer months) {
            this.months = months;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public SubscriptionsTimelineRetrieveOptions build() {
            return new SubscriptionsTimelineRetrieveOptions(this);
        }
    }
}
