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

import java.math.BigDecimal;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * An event's cost at the price in force, unrounded: a decimal string in the currency's (or the
 * credit unit's) major unit.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EventCost {
    @JsonProperty("amount_decimal")
    private BigDecimal amountDecimal;

    @JsonProperty("credit_unit")
    private CreditUnitRef creditUnit;

    @JsonProperty("currency")
    private String currency;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EventCost() {}

    private EventCost(Builder builder) {
        this.amountDecimal = builder.amountDecimal;
        this.creditUnit = builder.creditUnit;
        this.currency = builder.currency;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EventCost}.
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
        builder.amountDecimal = amountDecimal;
        builder.creditUnit = creditUnit;
        builder.currency = currency;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * In the major unit of <code>currency</code> or <code>credit_unit</code>.
     *
     * @return the value, never null
     */
    public BigDecimal amountDecimal() {
        return Utils.required(amountDecimal, "amount_decimal");
    }

    /**
     * The credit unit, for usage priced in credit.
     *
     * @return the value, empty when unset
     */
    public Optional<CreditUnitRef> creditUnit() {
        return Optional.ofNullable(creditUnit);
    }

    /**
     * ISO 4217, for a cost in money; absent beside <code>credit_unit</code>.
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
        EventCost that = (EventCost) o;
        return Objects.equals(amountDecimal, that.amountDecimal)
                && Objects.equals(creditUnit, that.creditUnit)
                && Objects.equals(currency, that.currency)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(amountDecimal, creditUnit, currency, additionalProperties);
    }

    @Override
    public String toString() {
        return "EventCost{"
                + "amountDecimal="
                + amountDecimal
                + ", creditUnit="
                + creditUnit
                + ", currency="
                + currency
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EventCost}. */
    public static final class Builder {
        private BigDecimal amountDecimal;
        private CreditUnitRef creditUnit;
        private String currency;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * In the major unit of <code>currency</code> or <code>credit_unit</code>.
         *
         * @param amountDecimal the value
         * @return this builder
         */
        public Builder amountDecimal(BigDecimal amountDecimal) {
            this.amountDecimal = amountDecimal;
            return this;
        }

        /**
         * The credit unit, for usage priced in credit.
         *
         * @param creditUnit the value
         * @return this builder
         */
        public Builder creditUnit(CreditUnitRef creditUnit) {
            this.creditUnit = creditUnit;
            return this;
        }

        /**
         * ISO 4217, for a cost in money; absent beside <code>credit_unit</code>.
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
         * The {@code EventCost}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EventCost build() {
            Utils.checkRequired(amountDecimal, "amount_decimal");
            return new EventCost(this);
        }
    }

    /**
     * Parse {@code json} as {@code EventCost}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static EventCost fromJson(String json) {
        return Utils.parse(json, EventCost.class);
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
