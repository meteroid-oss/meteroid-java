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

/**
 * A level of a price sold in levels: a fee each period including some usage, with an overage rate
 * beyond it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Level {
    @JsonProperty("included")
    private BigDecimal included;

    @JsonProperty("overage_unit_price")
    private BigDecimal overageUnitPrice;

    @JsonProperty("price")
    private BigDecimal price;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Level() {}

    private Level(Builder builder) {
        this.included = builder.included;
        this.overageUnitPrice = builder.overageUnitPrice;
        this.price = builder.price;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Level}.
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
        builder.overageUnitPrice = overageUnitPrice;
        builder.price = price;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The usage the level includes each period, a whole decimal string.
     *
     * @return the value, never null
     */
    public BigDecimal included() {
        return Utils.required(included, "included");
    }

    /**
     * Per unit used beyond <code>included</code>, billed in arrears; a decimal string in the
     * currency's major unit.
     *
     * @return the value, never null
     */
    public BigDecimal overageUnitPrice() {
        return Utils.required(overageUnitPrice, "overage_unit_price");
    }

    /**
     * The level's fee each period, billed in advance; a decimal string in the currency's major
     * unit.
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
        Level that = (Level) o;
        return Objects.equals(included, that.included)
                && Objects.equals(overageUnitPrice, that.overageUnitPrice)
                && Objects.equals(price, that.price)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(included, overageUnitPrice, price, additionalProperties);
    }

    @Override
    public String toString() {
        return "Level{"
                + "included="
                + included
                + ", overageUnitPrice="
                + overageUnitPrice
                + ", price="
                + price
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Level}. */
    public static final class Builder {
        private BigDecimal included;
        private BigDecimal overageUnitPrice;
        private BigDecimal price;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The usage the level includes each period, a whole decimal string.
         *
         * @param included the value
         * @return this builder
         */
        public Builder included(BigDecimal included) {
            this.included = included;
            return this;
        }

        /**
         * Per unit used beyond <code>included</code>, billed in arrears; a decimal string in the
         * currency's major unit.
         *
         * @param overageUnitPrice the value
         * @return this builder
         */
        public Builder overageUnitPrice(BigDecimal overageUnitPrice) {
            this.overageUnitPrice = overageUnitPrice;
            return this;
        }

        /**
         * The level's fee each period, billed in advance; a decimal string in the currency's major
         * unit.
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
         * The {@code Level}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Level build() {
            Utils.checkRequired(included, "included");
            Utils.checkRequired(overageUnitPrice, "overage_unit_price");
            Utils.checkRequired(price, "price");
            return new Level(this);
        }
    }

    /**
     * Parse {@code json} as {@code Level}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static Level fromJson(String json) {
        return Utils.parse(json, Level.class);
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
