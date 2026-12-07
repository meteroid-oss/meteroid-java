// this file is @generated
package com.meteroid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code retrieveSummary}, immutable: build them with {@link #builder()}.
 */
public final class UsageRetrieveSummaryOptions {
    private final String metric;

    private UsageRetrieveSummaryOptions(Builder builder) {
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
    public static UsageRetrieveSummaryOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.metric = metric;
        return builder;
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
        UsageRetrieveSummaryOptions that = (UsageRetrieveSummaryOptions) o;
        return Objects.equals(metric, that.metric);
    }

    @Override
    public int hashCode() {
        return Objects.hash(metric);
    }

    @Override
    public String toString() {
        return "UsageRetrieveSummaryOptions{" + "metric=" + metric + "}";
    }

    /** Builds {@link UsageRetrieveSummaryOptions}. */
    public static final class Builder {
        private String metric;

        private Builder() {}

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
        public UsageRetrieveSummaryOptions build() {
            return new UsageRetrieveSummaryOptions(this);
        }
    }
}
