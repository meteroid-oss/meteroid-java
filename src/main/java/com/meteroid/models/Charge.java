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
 * A product billed by a quantity, on a timing, at its prices. Responses always carry the canonical
 * composition (<code>quantity</code>, <code>timing</code>, <code>prices</code>) with <code>preset
 * </code> as a hint; a request may send a <code>preset</code> instead of <code>quantity</code> and
 * <code>timing</code>. A charge without a quantity, a preset or a price includes its product for
 * free.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Charge {
    @JsonProperty("included")
    private BigDecimal included;

    @JsonProperty("name")
    private String name;

    @JsonProperty("preset")
    private Preset preset;

    @JsonProperty("prices")
    private List<ChargePrice> prices;

    @JsonProperty("product")
    private String product;

    @JsonProperty("quantity")
    private Quantity quantity;

    @JsonProperty("timing")
    private Timing timing;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Charge() {}

    private Charge(Builder builder) {
        this.included = builder.included;
        this.name = builder.name;
        this.preset = builder.preset;
        this.prices = Utils.copyList(builder.prices);
        this.product = builder.product;
        this.quantity = builder.quantity;
        this.timing = builder.timing;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Charge}.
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
        builder.product = product;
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
     * Unique within the version; the product's name when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<String> name() {
        return Optional.ofNullable(name);
    }

    /**
     * The common composition the charge reads as; on a request, it fills <code>quantity</code> and
     * <code>timing</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<Preset> preset() {
        return Optional.ofNullable(preset);
    }

    /**
     * One per option, currency and cadence, 100 at most; ordered by option position, currency,
     * cadence. Empty: the product is included for free.
     *
     * @return the value, empty when unset
     */
    public Optional<List<ChargePrice>> prices() {
        return Optional.ofNullable(prices);
    }

    /**
     * The product, by code or id; responses name it by code.
     *
     * @return the value, never null
     */
    public String product() {
        return Utils.required(product, "product");
    }

    /**
     * How many units it bills; none on a charge that includes its product for free.
     *
     * @return the value, empty when unset
     */
    public Optional<Quantity> quantity() {
        return Optional.ofNullable(quantity);
    }

    /**
     * When it bills; left out of a request, as the quantity implies.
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
        Charge that = (Charge) o;
        return Objects.equals(included, that.included)
                && Objects.equals(name, that.name)
                && Objects.equals(preset, that.preset)
                && Objects.equals(prices, that.prices)
                && Objects.equals(product, that.product)
                && Objects.equals(quantity, that.quantity)
                && Objects.equals(timing, that.timing)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                included, name, preset, prices, product, quantity, timing, additionalProperties);
    }

    @Override
    public String toString() {
        return "Charge{"
                + "included="
                + included
                + ", name="
                + name
                + ", preset="
                + preset
                + ", prices="
                + prices
                + ", product="
                + product
                + ", quantity="
                + quantity
                + ", timing="
                + timing
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Charge}. */
    public static final class Builder {
        private BigDecimal included;
        private String name;
        private Preset preset;
        private List<ChargePrice> prices;
        private String product;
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
         * Unique within the version; the product's name when left out.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The common composition the charge reads as; on a request, it fills <code>quantity</code>
         * and <code>timing</code>.
         *
         * @param preset the value
         * @return this builder
         */
        public Builder preset(Preset preset) {
            this.preset = preset;
            return this;
        }

        /**
         * The common composition the charge reads as; on a request, it fills <code>quantity</code>
         * and <code>timing</code>.
         *
         * @param preset the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder preset(String preset) {
            return preset(Preset.of(preset));
        }

        /**
         * One per option, currency and cadence, 100 at most; ordered by option position, currency,
         * cadence. Empty: the product is included for free.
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
         * The product, by code or id; responses name it by code.
         *
         * @param product the value
         * @return this builder
         */
        public Builder product(String product) {
            this.product = product;
            return this;
        }

        /**
         * How many units it bills; none on a charge that includes its product for free.
         *
         * @param quantity the value
         * @return this builder
         */
        public Builder quantity(Quantity quantity) {
            this.quantity = quantity;
            return this;
        }

        /**
         * When it bills; left out of a request, as the quantity implies.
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
         * The {@code Charge}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Charge build() {
            Utils.checkRequired(product, "product");
            return new Charge(this);
        }
    }

    /**
     * Parse {@code json} as {@code Charge}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static Charge fromJson(String json) {
        return Utils.parse(json, Charge.class);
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
