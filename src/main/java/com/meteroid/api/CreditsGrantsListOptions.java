// this file is @generated
package com.meteroid.api;

import com.meteroid.models.GrantStatus;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class CreditsGrantsListOptions {
    private final String currency;
    private final String creditUnit;
    private final List<GrantStatus> status;
    private final String subscription;
    private final Integer limit;
    private final String after;

    private CreditsGrantsListOptions(Builder builder) {
        this.currency = builder.currency;
        this.creditUnit = builder.creditUnit;
        this.status = builder.status;
        this.subscription = builder.subscription;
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
    public static CreditsGrantsListOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.currency = currency;
        builder.creditUnit = creditUnit;
        builder.status = status;
        builder.subscription = subscription;
        builder.limit = limit;
        builder.after = after;
        return builder;
    }

    /**
     * Only the grants in this currency (ISO 4217).
     *
     * @return the value, empty when unset
     */
    public Optional<String> currency() {
        return Optional.ofNullable(currency);
    }

    /**
     * Only the grants in this credit unit (its code); excludes <code>currency</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<String> creditUnit() {
        return Optional.ofNullable(creditUnit);
    }

    /**
     * Only the grants in one of these statuses: repeat the parameter for several (<code>
     * ?status=pending&amp;status=active</code>).
     *
     * @return the value, empty when unset
     */
    public Optional<List<GrantStatus>> status() {
        return Optional.ofNullable(status);
    }

    /**
     * Only the grants that belong to this subscription, by id or external id.
     *
     * @return the value, empty when unset
     */
    public Optional<String> subscription() {
        return Optional.ofNullable(subscription);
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
        CreditsGrantsListOptions that = (CreditsGrantsListOptions) o;
        return Objects.equals(currency, that.currency)
                && Objects.equals(creditUnit, that.creditUnit)
                && Objects.equals(status, that.status)
                && Objects.equals(subscription, that.subscription)
                && Objects.equals(limit, that.limit)
                && Objects.equals(after, that.after);
    }

    @Override
    public int hashCode() {
        return Objects.hash(currency, creditUnit, status, subscription, limit, after);
    }

    @Override
    public String toString() {
        return "CreditsGrantsListOptions{"
                + "currency="
                + currency
                + ", creditUnit="
                + creditUnit
                + ", status="
                + status
                + ", subscription="
                + subscription
                + ", limit="
                + limit
                + ", after="
                + after
                + "}";
    }

    /** Builds {@link CreditsGrantsListOptions}. */
    public static final class Builder {
        private String currency;
        private String creditUnit;
        private List<GrantStatus> status;
        private String subscription;
        private Integer limit;
        private String after;

        private Builder() {}

        /**
         * Only the grants in this currency (ISO 4217).
         *
         * @param currency the value, null to leave it out
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * Only the grants in this credit unit (its code); excludes <code>currency</code>.
         *
         * @param creditUnit the value, null to leave it out
         * @return this builder
         */
        public Builder creditUnit(String creditUnit) {
            this.creditUnit = creditUnit;
            return this;
        }

        /**
         * Only the grants in one of these statuses: repeat the parameter for several (<code>
         * ?status=pending&amp;status=active</code>).
         *
         * @param status the value, null to leave it out
         * @return this builder
         */
        public Builder status(List<GrantStatus> status) {
            this.status = status;
            return this;
        }

        /**
         * Only the grants that belong to this subscription, by id or external id.
         *
         * @param subscription the value, null to leave it out
         * @return this builder
         */
        public Builder subscription(String subscription) {
            this.subscription = subscription;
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
        public CreditsGrantsListOptions build() {
            return new CreditsGrantsListOptions(this);
        }
    }
}
