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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A charge for a product the phase makes, in the plan's product family and outside the catalog,
 * when the phase is set: a charge's composition and its one price in the subscription's currency.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PhaseNewProduct {
    @JsonProperty("included")
    private BigDecimal included;

    @JsonProperty("name")
    private String name;

    @JsonProperty("preset")
    private Preset preset;

    @JsonProperty("prices")
    private List<ChargePrice> prices;

    @JsonProperty("quantity")
    private Quantity quantity;

    @JsonProperty("timing")
    private Timing timing;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PhaseNewProduct() {}

    private PhaseNewProduct(Builder builder) {
        this.included = builder.included;
        this.name = builder.name;
        this.preset = builder.preset;
        this.prices = Utils.copyList(builder.prices);
        this.quantity = builder.quantity;
        this.timing = builder.timing;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PhaseNewProduct}.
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
        builder.name = name;
        builder.preset = preset;
        builder.prices = Utils.mutableList(prices);
        builder.quantity = quantity;
        builder.timing = timing;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Usage free each period before a per-unit price applies (metered quantities only).
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> included() {
        return Optional.ofNullable(included);
    }

    /**
     * The product's name, 1 to 255 characters; the charge's too.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code preset} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Preset> preset() {
        return Optional.ofNullable(preset);
    }

    /**
     * One, in the subscription's currency, <code>*</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<List<ChargePrice>> prices() {
        return Optional.ofNullable(prices);
    }

    /**
     * The {@code quantity} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Quantity> quantity() {
        return Optional.ofNullable(quantity);
    }

    /**
     * The {@code timing} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Timing> timing() {
        return Optional.ofNullable(timing);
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
        PhaseNewProduct that = (PhaseNewProduct) o;
        return Objects.equals(included, that.included)
                && Objects.equals(name, that.name)
                && Objects.equals(preset, that.preset)
                && Objects.equals(prices, that.prices)
                && Objects.equals(quantity, that.quantity)
                && Objects.equals(timing, that.timing)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(included, name, preset, prices, quantity, timing, additionalProperties);
    }

    @Override
    public String toString() {
        return "PhaseNewProduct{"
                + "included="
                + included
                + ", name="
                + name
                + ", preset="
                + preset
                + ", prices="
                + prices
                + ", quantity="
                + quantity
                + ", timing="
                + timing
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PhaseNewProduct}. */
    public static final class Builder {
        private BigDecimal included;
        private String name;
        private Preset preset;
        private List<ChargePrice> prices;
        private Quantity quantity;
        private Timing timing;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Usage free each period before a per-unit price applies (metered quantities only).
         *
         * @param included the value
         * @return this builder
         */
        public Builder included(BigDecimal included) {
            this.included = included;
            return this;
        }

        /**
         * The product's name, 1 to 255 characters; the charge's too.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code preset} property.
         *
         * @param preset the value
         * @return this builder
         */
        public Builder preset(Preset preset) {
            this.preset = preset;
            return this;
        }

        /**
         * The {@code preset} property.
         *
         * @param preset the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder preset(String preset) {
            return preset(Preset.of(preset));
        }

        /**
         * One, in the subscription's currency, <code>*</code>.
         *
         * @param prices the value
         * @return this builder
         */
        public Builder prices(List<ChargePrice> prices) {
            this.prices = Utils.mutableList(prices);
            return this;
        }

        /**
         * Adds an item to {@code prices}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPricesItem(ChargePrice item) {
            if (this.prices == null) {
                this.prices = new ArrayList<>();
            }
            this.prices.add(item);
            return this;
        }

        /**
         * The {@code quantity} property.
         *
         * @param quantity the value
         * @return this builder
         */
        public Builder quantity(Quantity quantity) {
            this.quantity = quantity;
            return this;
        }

        /**
         * The {@code timing} property.
         *
         * @param timing the value
         * @return this builder
         */
        public Builder timing(Timing timing) {
            this.timing = timing;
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
         * The {@code PhaseNewProduct}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PhaseNewProduct build() {
            Utils.checkRequired(name, "name");
            return new PhaseNewProduct(this);
        }
    }

    /**
     * Parse {@code json} as {@code PhaseNewProduct}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static PhaseNewProduct fromJson(String json) {
        return Utils.parse(json, PhaseNewProduct.class);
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
