// this file is @generated
package com.meteroid.api;

import com.meteroid.models.RolloutSegment;
import com.meteroid.models.RolloutSubscriptionStatus;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code listSubscriptions}, immutable: build them with {@link #builder()}.
 */
public final class RolloutsListSubscriptionsOptions {
    private final List<RolloutSubscriptionStatus> status;
    private final RolloutSegment segment;
    private final Integer limit;
    private final String after;

    private RolloutsListSubscriptionsOptions(Builder builder) {
        this.status = builder.status;
        this.segment = builder.segment;
        this.limit = builder.limit;
        this.after = builder.after;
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
    public static RolloutsListSubscriptionsOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.status = status;
        builder.segment = segment;
        builder.limit = limit;
        builder.after = after;
        return builder;
    }

    /**
     * Only those in one of these statuses: repeat the parameter for several.
     *
     * @return the value, empty when unset
     */
    public Optional<List<RolloutSubscriptionStatus>> status() {
        return Optional.ofNullable(status);
    }

    /**
     * The {@code segment} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<RolloutSegment> segment() {
        return Optional.ofNullable(segment);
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
     * <code>invalid</code> at <code>after</code>).
     *
     * @return the value, empty when unset
     */
    public Optional<String> after() {
        return Optional.ofNullable(after);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        RolloutsListSubscriptionsOptions that = (RolloutsListSubscriptionsOptions) o;
        return Objects.equals(status, that.status)
                && Objects.equals(segment, that.segment)
                && Objects.equals(limit, that.limit)
                && Objects.equals(after, that.after);
    }

    @Override
    public int hashCode() {
        return Objects.hash(status, segment, limit, after);
    }

    @Override
    public String toString() {
        return "RolloutsListSubscriptionsOptions{"
                + "status="
                + status
                + ", segment="
                + segment
                + ", limit="
                + limit
                + ", after="
                + after
                + "}";
    }

    /** Builds {@link RolloutsListSubscriptionsOptions}. */
    public static final class Builder {
        private List<RolloutSubscriptionStatus> status;
        private RolloutSegment segment;
        private Integer limit;
        private String after;

        private Builder() {}

        /**
         * Only those in one of these statuses: repeat the parameter for several.
         *
         * @param status the value, null to leave it out
         * @return this builder
         */
        public Builder status(List<RolloutSubscriptionStatus> status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code segment} parameter.
         *
         * @param segment the value, null to leave it out
         * @return this builder
         */
        public Builder segment(RolloutSegment segment) {
            this.segment = segment;
            return this;
        }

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
         * 422 validation_failed</code>, <code>invalid</code> at <code>after</code>).
         *
         * @param after the value, null to leave it out
         * @return this builder
         */
        public Builder after(String after) {
            this.after = after;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public RolloutsListSubscriptionsOptions build() {
            return new RolloutsListSubscriptionsOptions(this);
        }
    }
}
