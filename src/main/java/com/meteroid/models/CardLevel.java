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
 * A usage level a visitor may pick on a card.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CardLevel {
    @JsonProperty("included")
    private BigDecimal included;

    @JsonProperty("monthly_equivalent")
    private BigDecimal monthlyEquivalent;

    @JsonProperty("overage_rate")
    private BigDecimal overageRate;

    @JsonProperty("price")
    private BigDecimal price;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CardLevel() {}

    private CardLevel(Builder builder) {
        this.included = builder.included;
        this.monthlyEquivalent = builder.monthlyEquivalent;
        this.overageRate = builder.overageRate;
        this.price = builder.price;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CardLevel}.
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
        builder.included = included;
        builder.monthlyEquivalent = monthlyEquivalent;
        builder.overageRate = overageRate;
        builder.price = price;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The usage included each period, in the metric's unit, a whole decimal string.
     *
     * @return the value, never null
     */
    public BigDecimal included() {
        return Utils.required(included, "included");
    }

    /**
     * <code>price</code> per month, for a card billed on a longer period.
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> monthlyEquivalent() {
        return Optional.ofNullable(monthlyEquivalent);
    }

    /**
     * Per unit used above <code>included</code>; none when priced in a credit unit or left off the
     * card.
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> overageRate() {
        return Optional.ofNullable(overageRate);
    }

    /**
     * The card's price with this level, a decimal string in the page's currency.
     *
     * @return the value, never null
     */
    public BigDecimal price() {
        return Utils.required(price, "price");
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
        CardLevel that = (CardLevel) o;
        return Objects.equals(included, that.included)
                && Objects.equals(monthlyEquivalent, that.monthlyEquivalent)
                && Objects.equals(overageRate, that.overageRate)
                && Objects.equals(price, that.price)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(included, monthlyEquivalent, overageRate, price, additionalProperties);
    }

    @Override
    public String toString() {
        return "CardLevel{"
                + "included="
                + included
                + ", monthlyEquivalent="
                + monthlyEquivalent
                + ", overageRate="
                + overageRate
                + ", price="
                + price
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CardLevel}. */
    public static final class Builder {
        private BigDecimal included;
        private BigDecimal monthlyEquivalent;
        private BigDecimal overageRate;
        private BigDecimal price;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The usage included each period, in the metric's unit, a whole decimal string.
         *
         * @param included the value
         * @return this builder
         */
        public Builder included(BigDecimal included) {
            this.included = included;
            return this;
        }

        /**
         * <code>price</code> per month, for a card billed on a longer period.
         *
         * @param monthlyEquivalent the value
         * @return this builder
         */
        public Builder monthlyEquivalent(BigDecimal monthlyEquivalent) {
            this.monthlyEquivalent = monthlyEquivalent;
            return this;
        }

        /**
         * Per unit used above <code>included</code>; none when priced in a credit unit or left off
         * the card.
         *
         * @param overageRate the value
         * @return this builder
         */
        public Builder overageRate(BigDecimal overageRate) {
            this.overageRate = overageRate;
            return this;
        }

        /**
         * The card's price with this level, a decimal string in the page's currency.
         *
         * @param price the value
         * @return this builder
         */
        public Builder price(BigDecimal price) {
            this.price = price;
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
         * The {@code CardLevel}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CardLevel build() {
            Utils.checkRequired(included, "included");
            Utils.checkRequired(price, "price");
            return new CardLevel(this);
        }
    }

    /**
     * Parse {@code json} as {@code CardLevel}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CardLevel fromJson(String json) {
        return Utils.parse(json, CardLevel.class);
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
