// this file is @generated
package com.meteroid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code listForCustomer}, immutable: build them with {@link #builder()}.
 */
public final class UsageCostsApiListForCustomerOptions {
    private final String groupBy;

    private UsageCostsApiListForCustomerOptions(Builder builder) {
        this.groupBy = builder.groupBy;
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
    public static UsageCostsApiListForCustomerOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.groupBy = groupBy;
        return builder;
    }

    /**
     * An event property to split the usage by.
     *
     * @return the value, empty when unset
     */
    public Optional<String> groupBy() {
        return Optional.ofNullable(groupBy);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        UsageCostsApiListForCustomerOptions that = (UsageCostsApiListForCustomerOptions) o;
        return Objects.equals(groupBy, that.groupBy);
    }

    @Override
    public int hashCode() {
        return Objects.hash(groupBy);
    }

    @Override
    public String toString() {
        return "UsageCostsApiListForCustomerOptions{" + "groupBy=" + groupBy + "}";
    }

    /** Builds {@link UsageCostsApiListForCustomerOptions}. */
    public static final class Builder {
        private String groupBy;

        private Builder() {}

        /**
         * An event property to split the usage by.
         *
         * @param groupBy the value, null to leave it out
         * @return this builder
         */
        public Builder groupBy(String groupBy) {
            this.groupBy = groupBy;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public UsageCostsApiListForCustomerOptions build() {
            return new UsageCostsApiListForCustomerOptions(this);
        }
    }
}
