// this file is @generated
package com.meteroid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code listForSubscription}, immutable: build them with {@link
 * #builder()}.
 */
public final class UsageEventsListForSubscriptionOptions {
    private final Integer limit;
    private final String after;

    private UsageEventsListForSubscriptionOptions(Builder builder) {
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
    public static UsageEventsListForSubscriptionOptions none() {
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
        return builder;
    }

    /**
     * How many events, 1 to 100; 20 by default.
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
        UsageEventsListForSubscriptionOptions that = (UsageEventsListForSubscriptionOptions) o;
        return Objects.equals(limit, that.limit) && Objects.equals(after, that.after);
    }

    @Override
    public int hashCode() {
        return Objects.hash(limit, after);
    }

    @Override
    public String toString() {
        return "UsageEventsListForSubscriptionOptions{"
                + "limit="
                + limit
                + ", after="
                + after
                + "}";
    }

    /** Builds {@link UsageEventsListForSubscriptionOptions}. */
    public static final class Builder {
        private Integer limit;
        private String after;

        private Builder() {}

        /**
         * How many events, 1 to 100; 20 by default.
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
        public UsageEventsListForSubscriptionOptions build() {
            return new UsageEventsListForSubscriptionOptions(this);
        }
    }
}
