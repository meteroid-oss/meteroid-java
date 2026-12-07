// this file is @generated
package com.meteroid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code retrieve}, immutable: build them with {@link #builder()}. */
public final class PricingPagesRetrieveOptions {
    private final String currency;
    private final String option;

    private PricingPagesRetrieveOptions(Builder builder) {
        this.currency = builder.currency;
        this.option = builder.option;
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
    public static PricingPagesRetrieveOptions none() {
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
        builder.option = option;
        return builder;
    }

    /**
     * A currency the ladder is sold in; the default when left out or not sold in.
     *
     * @return the value, empty when unset
     */
    public Optional<String> currency() {
        return Optional.ofNullable(currency);
    }

    /**
     * An option alias of the page's switch; the first when left out or not on it.
     *
     * @return the value, empty when unset
     */
    public Optional<String> option() {
        return Optional.ofNullable(option);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        PricingPagesRetrieveOptions that = (PricingPagesRetrieveOptions) o;
        return Objects.equals(currency, that.currency) && Objects.equals(option, that.option);
    }

    @Override
    public int hashCode() {
        return Objects.hash(currency, option);
    }

    @Override
    public String toString() {
        return "PricingPagesRetrieveOptions{" + "currency=" + currency + ", option=" + option + "}";
    }

    /** Builds {@link PricingPagesRetrieveOptions}. */
    public static final class Builder {
        private String currency;
        private String option;

        private Builder() {}

        /**
         * A currency the ladder is sold in; the default when left out or not sold in.
         *
         * @param currency the value, null to leave it out
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * An option alias of the page's switch; the first when left out or not on it.
         *
         * @param option the value, null to leave it out
         * @return this builder
         */
        public Builder option(String option) {
            this.option = option;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public PricingPagesRetrieveOptions build() {
            return new PricingPagesRetrieveOptions(this);
        }
    }
}
