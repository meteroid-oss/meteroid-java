// this file is @generated
package com.meteroid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code retrieveUnattributed}, immutable: build them with {@link
 * #builder()}.
 */
public final class UsageRetrieveUnattributedOptions {
    private final String from;
    private final String to;

    private UsageRetrieveUnattributedOptions(Builder builder) {
        this.from = builder.from;
        this.to = builder.to;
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
    public static UsageRetrieveUnattributedOptions none() {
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
        return builder;
    }

    /**
     * The start, inclusive; the first day of the current month (UTC) when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<String> from() {
        return Optional.ofNullable(from);
    }

    /**
     * The end, exclusive, at most 366 days after <code>from</code>; the first day of the next month
     * when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<String> to() {
        return Optional.ofNullable(to);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        UsageRetrieveUnattributedOptions that = (UsageRetrieveUnattributedOptions) o;
        return Objects.equals(from, that.from) && Objects.equals(to, that.to);
    }

    @Override
    public int hashCode() {
        return Objects.hash(from, to);
    }

    @Override
    public String toString() {
        return "UsageRetrieveUnattributedOptions{" + "from=" + from + ", to=" + to + "}";
    }

    /** Builds {@link UsageRetrieveUnattributedOptions}. */
    public static final class Builder {
        private String from;
        private String to;

        private Builder() {}

        /**
         * The start, inclusive; the first day of the current month (UTC) when left out.
         *
         * @param from the value, null to leave it out
         * @return this builder
         */
        public Builder from(String from) {
            this.from = from;
            return this;
        }

        /**
         * The end, exclusive, at most 366 days after <code>from</code>; the first day of the next
         * month when left out.
         *
         * @param to the value, null to leave it out
         * @return this builder
         */
        public Builder to(String to) {
            this.to = to;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public UsageRetrieveUnattributedOptions build() {
            return new UsageRetrieveUnattributedOptions(this);
        }
    }
}
