// this file is @generated
package com.meteroid.api;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code retrieve}, immutable: build them with {@link #builder()}. */
public final class RateCardsRetrieveOptions {
    private final LocalDate at;

    private RateCardsRetrieveOptions(Builder builder) {
        this.at = builder.at;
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
    public static RateCardsRetrieveOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.at = at;
        return builder;
    }

    /**
     * The day the rates are read on; today when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<LocalDate> at() {
        return Optional.ofNullable(at);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        RateCardsRetrieveOptions that = (RateCardsRetrieveOptions) o;
        return Objects.equals(at, that.at);
    }

    @Override
    public int hashCode() {
        return Objects.hash(at);
    }

    @Override
    public String toString() {
        return "RateCardsRetrieveOptions{" + "at=" + at + "}";
    }

    /** Builds {@link RateCardsRetrieveOptions}. */
    public static final class Builder {
        private LocalDate at;

        private Builder() {}

        /**
         * The day the rates are read on; today when left out.
         *
         * @param at the value, null to leave it out
         * @return this builder
         */
        public Builder at(LocalDate at) {
            this.at = at;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public RateCardsRetrieveOptions build() {
            return new RateCardsRetrieveOptions(this);
        }
    }
}
