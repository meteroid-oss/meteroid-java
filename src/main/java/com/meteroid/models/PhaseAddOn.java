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
 * An add-on over a phase: added at its catalog price, at one amount (<code>price</code>), a price
 * of any model (<code>model</code>), another catalog price of its product (<code>price_id</code>)
 * or <code>free</code>, or <code>removed</code>. One the phase adds and the next leaves out ends
 * there.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PhaseAddOn {
    @JsonProperty("add_on")
    private String addOn;

    @JsonProperty("free")
    private Boolean free;

    @JsonProperty("model")
    private PriceModel model;

    @JsonProperty("name")
    private String name;

    @JsonProperty("price")
    private BigDecimal price;

    @JsonProperty("price_id")
    private String priceId;

    @JsonProperty("quantity")
    private Integer quantity;

    @JsonProperty("removed")
    private Boolean removed;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PhaseAddOn() {}

    private PhaseAddOn(Builder builder) {
        this.addOn = builder.addOn;
        this.free = builder.free;
        this.model = builder.model;
        this.name = builder.name;
        this.price = builder.price;
        this.priceId = builder.priceId;
        this.quantity = builder.quantity;
        this.removed = builder.removed;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PhaseAddOn}.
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
        builder.addOn = addOn;
        builder.free = free;
        builder.model = model;
        builder.name = name;
        builder.price = price;
        builder.priceId = priceId;
        builder.quantity = quantity;
        builder.removed = removed;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * By its id or its code; responses name it by code.
     *
     * @return the value, never null
     */
    public String addOn() {
        return Utils.required(addOn, "add_on");
    }

    /**
     * The {@code free} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> free() {
        return Optional.ofNullable(free);
    }

    /**
     * A price of any model, in the subscription's currency and major units: the add-on keeps how it
     * bills its product.
     *
     * @return the value, empty when unset
     */
    public Optional<PriceModel> model() {
        return Optional.ofNullable(model);
    }

    /**
     * Read only.
     *
     * @return the value, empty when unset
     */
    public Optional<String> name() {
        return Optional.ofNullable(name);
    }

    /**
     * One amount, in the subscription's currency.
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> price() {
        return Optional.ofNullable(price);
    }

    /**
     * A catalog price of the add-on's product, in the subscription's currency.
     *
     * @return the value, empty when unset
     */
    public Optional<String> priceId() {
        return Optional.ofNullable(priceId);
    }

    /**
     * Instances held, 1 to 2147483647; 1 when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> quantity() {
        return Optional.ofNullable(quantity);
    }

    /**
     * The {@code removed} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> removed() {
        return Optional.ofNullable(removed);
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
        PhaseAddOn that = (PhaseAddOn) o;
        return Objects.equals(addOn, that.addOn)
                && Objects.equals(free, that.free)
                && Objects.equals(model, that.model)
                && Objects.equals(name, that.name)
                && Objects.equals(price, that.price)
                && Objects.equals(priceId, that.priceId)
                && Objects.equals(quantity, that.quantity)
                && Objects.equals(removed, that.removed)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                addOn, free, model, name, price, priceId, quantity, removed, additionalProperties);
    }

    @Override
    public String toString() {
        return "PhaseAddOn{"
                + "addOn="
                + addOn
                + ", free="
                + free
                + ", model="
                + model
                + ", name="
                + name
                + ", price="
                + price
                + ", priceId="
                + priceId
                + ", quantity="
                + quantity
                + ", removed="
                + removed
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PhaseAddOn}. */
    public static final class Builder {
        private String addOn;
        private Boolean free;
        private PriceModel model;
        private String name;
        private BigDecimal price;
        private String priceId;
        private Integer quantity;
        private Boolean removed;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * By its id or its code; responses name it by code.
         *
         * @param addOn the value
         * @return this builder
         */
        public Builder addOn(String addOn) {
            this.addOn = addOn;
            return this;
        }

        /**
         * The {@code free} property.
         *
         * @param free the value
         * @return this builder
         */
        public Builder free(Boolean free) {
            this.free = free;
            return this;
        }

        /**
         * A price of any model, in the subscription's currency and major units: the add-on keeps
         * how it bills its product.
         *
         * @param model the value
         * @return this builder
         */
        public Builder model(PriceModel model) {
            this.model = model;
            return this;
        }

        /**
         * Read only.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * One amount, in the subscription's currency.
         *
         * @param price the value
         * @return this builder
         */
        public Builder price(BigDecimal price) {
            this.price = price;
            return this;
        }

        /**
         * A catalog price of the add-on's product, in the subscription's currency.
         *
         * @param priceId the value
         * @return this builder
         */
        public Builder priceId(String priceId) {
            this.priceId = priceId;
            return this;
        }

        /**
         * Instances held, 1 to 2147483647; 1 when left out.
         *
         * @param quantity the value
         * @return this builder
         */
        public Builder quantity(Integer quantity) {
            this.quantity = quantity;
            return this;
        }

        /**
         * The {@code removed} property.
         *
         * @param removed the value
         * @return this builder
         */
        public Builder removed(Boolean removed) {
            this.removed = removed;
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
         * The {@code PhaseAddOn}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PhaseAddOn build() {
            Utils.checkRequired(addOn, "add_on");
            return new PhaseAddOn(this);
        }
    }

    /**
     * Parse {@code json} as {@code PhaseAddOn}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static PhaseAddOn fromJson(String json) {
        return Utils.parse(json, PhaseAddOn.class);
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
