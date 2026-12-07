// this file is @generated
package com.meteroid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code check}, immutable: build them with {@link #builder()}. */
public final class CreditsWalletsCheckOptions {
    private final String currency;
    private final String creditUnit;
    private final String product;
    private final String subscription;

    private CreditsWalletsCheckOptions(Builder builder) {
        this.currency = builder.currency;
        this.creditUnit = builder.creditUnit;
        this.product = builder.product;
        this.subscription = builder.subscription;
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
    public static CreditsWalletsCheckOptions none() {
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
        builder.product = product;
        builder.subscription = subscription;
        return builder;
    }

    /**
     * An ISO 4217 currency; the customer's own when neither it nor <code>credit_unit</code> is
     * sent.
     *
     * @return the value, empty when unset
     */
    public Optional<String> currency() {
        return Optional.ofNullable(currency);
    }

    /**
     * Checks the wallet of this credit unit (its code) instead of a currency.
     *
     * @return the value, empty when unset
     */
    public Optional<String> creditUnit() {
        return Optional.ofNullable(creditUnit);
    }

    /**
     * Checks only the credit that can pay for this product (code or id): credit not restricted to
     * products, and credit restricted to it.
     *
     * @return the value, empty when unset
     */
    public Optional<String> product() {
        return Optional.ofNullable(product);
    }

    /**
     * Checks only the credit this subscription (id or external id) can spend, net of its own usage
     * no credit pays: <code>allowed</code> is then the decision the access gate makes for that
     * subscription's usage.
     *
     * @return the value, empty when unset
     */
    public Optional<String> subscription() {
        return Optional.ofNullable(subscription);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CreditsWalletsCheckOptions that = (CreditsWalletsCheckOptions) o;
        return Objects.equals(currency, that.currency)
                && Objects.equals(creditUnit, that.creditUnit)
                && Objects.equals(product, that.product)
                && Objects.equals(subscription, that.subscription);
    }

    @Override
    public int hashCode() {
        return Objects.hash(currency, creditUnit, product, subscription);
    }

    @Override
    public String toString() {
        return "CreditsWalletsCheckOptions{"
                + "currency="
                + currency
                + ", creditUnit="
                + creditUnit
                + ", product="
                + product
                + ", subscription="
                + subscription
                + "}";
    }

    /** Builds {@link CreditsWalletsCheckOptions}. */
    public static final class Builder {
        private String currency;
        private String creditUnit;
        private String product;
        private String subscription;

        private Builder() {}

        /**
         * An ISO 4217 currency; the customer's own when neither it nor <code>credit_unit</code> is
         * sent.
         *
         * @param currency the value, null to leave it out
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * Checks the wallet of this credit unit (its code) instead of a currency.
         *
         * @param creditUnit the value, null to leave it out
         * @return this builder
         */
        public Builder creditUnit(String creditUnit) {
            this.creditUnit = creditUnit;
            return this;
        }

        /**
         * Checks only the credit that can pay for this product (code or id): credit not restricted
         * to products, and credit restricted to it.
         *
         * @param product the value, null to leave it out
         * @return this builder
         */
        public Builder product(String product) {
            this.product = product;
            return this;
        }

        /**
         * Checks only the credit this subscription (id or external id) can spend, net of its own
         * usage no credit pays: <code>allowed</code> is then the decision the access gate makes for
         * that subscription's usage.
         *
         * @param subscription the value, null to leave it out
         * @return this builder
         */
        public Builder subscription(String subscription) {
            this.subscription = subscription;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public CreditsWalletsCheckOptions build() {
            return new CreditsWalletsCheckOptions(this);
        }
    }
}
