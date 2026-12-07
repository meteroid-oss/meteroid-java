// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import com.meteroid.internal.Utils;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * An amount in minor units of its currency, or of its credit unit for usage priced in credit.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UsageAmount {
    @JsonProperty("amount")
    private Long amount;

    @JsonProperty("credit_unit")
    private CreditUnitRef creditUnit;

    @JsonProperty("currency")
    private String currency;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UsageAmount() {}

    private UsageAmount(Builder builder) {
        this.amount = builder.amount;
        this.creditUnit = builder.creditUnit;
        this.currency = builder.currency;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UsageAmount}.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder starting from this value.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.amount = amount;
        builder.creditUnit = creditUnit;
        builder.currency = currency;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * In minor units of <code>currency</code>, or of <code>credit_unit</code>.
     *
     * @return the value, never null
     */
    public Long amount() {
        return Utils.required(amount, "amount");
    }

    /**
     * The credit unit; what credit leaves uncovered is invoiced in money, not counted here.
     *
     * @return the value, empty when unset
     */
    public Optional<CreditUnitRef> creditUnit() {
        return Optional.ofNullable(creditUnit);
    }

    /**
     * ISO 4217, for an amount in money; absent beside <code>credit_unit</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<String> currency() {
        return Optional.ofNullable(currency);
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        return Collections.unmodifiableMap(additionalProperties);
    }

    @JsonAnyGetter
    private Map<String, JsonNode> anyProperties() {
        return additionalProperties;
    }

    @JsonAnySetter
    private void putAnyProperty(String name, JsonNode value) {
        additionalProperties.put(name, value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        UsageAmount that = (UsageAmount) o;
        return Objects.equals(amount, that.amount)
                && Objects.equals(creditUnit, that.creditUnit)
                && Objects.equals(currency, that.currency)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount, creditUnit, currency, additionalProperties);
    }

    @Override
    public String toString() {
        return "UsageAmount{"
                + "amount="
                + amount
                + ", creditUnit="
                + creditUnit
                + ", currency="
                + currency
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UsageAmount}. */
    public static final class Builder {
        private Long amount;
        private CreditUnitRef creditUnit;
        private String currency;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * In minor units of <code>currency</code>, or of <code>credit_unit</code>.
         *
         * @param amount the value
         * @return this builder
         */
        public Builder amount(Long amount) {
            this.amount = amount;
            return this;
        }

        /**
         * The credit unit; what credit leaves uncovered is invoiced in money, not counted here.
         *
         * @param creditUnit the value
         * @return this builder
         */
        public Builder creditUnit(CreditUnitRef creditUnit) {
            this.creditUnit = creditUnit;
            return this;
        }

        /**
         * ISO 4217, for an amount in money; absent beside <code>credit_unit</code>.
         *
         * @param currency the value
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * A property the SDK does not know, sent along.
         *
         * @param name the property name
         * @param value the JSON value
         * @return this builder
         */
        public Builder putAdditionalProperty(String name, JsonNode value) {
            additionalProperties.put(name, value);
            return this;
        }

        /**
         * Properties the SDK does not know, sent along.
         *
         * @param additionalProperties the properties by name
         * @return this builder
         */
        public Builder putAllAdditionalProperties(Map<String, JsonNode> additionalProperties) {
            this.additionalProperties.putAll(additionalProperties);
            return this;
        }

        /**
         * Leaves out a property the SDK does not know.
         *
         * @param name the property name
         * @return this builder
         */
        public Builder removeAdditionalProperty(String name) {
            additionalProperties.remove(name);
            return this;
        }

        /**
         * The {@code UsageAmount}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UsageAmount build() {
            Utils.checkRequired(amount, "amount");
            return new UsageAmount(this);
        }
    }

    /**
     * Parse {@code json} as {@code UsageAmount}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static UsageAmount fromJson(String json) {
        return Utils.parse(json, UsageAmount.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }
}
