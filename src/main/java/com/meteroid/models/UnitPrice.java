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
 * The price this customer agreed for one credit of a unit, in major units of <code>currency</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UnitPrice {
    @JsonProperty("currency")
    private String currency;

    @JsonProperty("price")
    private BigDecimal price;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UnitPrice() {}

    private UnitPrice(Builder builder) {
        this.currency = builder.currency;
        this.price = builder.price;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UnitPrice}.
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
        builder.currency = currency;
        builder.price = price;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The customer's currency (ISO 4217).
     *
     * @return the value, never null
     */
    public String currency() {
        return Utils.required(currency, "currency");
    }

    /**
     * The price of one credit, a decimal string.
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
        UnitPrice that = (UnitPrice) o;
        return Objects.equals(currency, that.currency)
                && Objects.equals(price, that.price)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(currency, price, additionalProperties);
    }

    @Override
    public String toString() {
        return "UnitPrice{"
                + "currency="
                + currency
                + ", price="
                + price
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UnitPrice}. */
    public static final class Builder {
        private String currency;
        private BigDecimal price;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The customer's currency (ISO 4217).
         *
         * @param currency the value
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * The price of one credit, a decimal string.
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
         * The {@code UnitPrice}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UnitPrice build() {
            Utils.checkRequired(currency, "currency");
            Utils.checkRequired(price, "price");
            return new UnitPrice(this);
        }
    }

    /**
     * Parse {@code json} as {@code UnitPrice}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static UnitPrice fromJson(String json) {
        return Utils.parse(json, UnitPrice.class);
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
