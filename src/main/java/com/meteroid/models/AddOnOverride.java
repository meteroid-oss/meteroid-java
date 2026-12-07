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
 * Another price for an add-on bought: the add-on keeps how it bills its product, and a seat add-on
 * the seats <code>quantities</code> sets.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AddOnOverride {
    @JsonProperty("cadence")
    private Cadence cadence;

    @JsonProperty("name")
    private String name;

    @JsonProperty("price")
    private PriceModel price;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AddOnOverride() {}

    private AddOnOverride(Builder builder) {
        this.cadence = builder.cadence;
        this.name = builder.name;
        this.price = builder.price;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AddOnOverride}.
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
        builder.cadence = cadence;
        builder.name = name;
        builder.price = price;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The cadence of the add-on's catalog price in that currency when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<Cadence> cadence() {
        return Optional.ofNullable(cadence);
    }

    /**
     * Its name on invoices; the add-on's when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<String> name() {
        return Optional.ofNullable(name);
    }

    /**
     * Its price, in the subscription's currency and major units.
     *
     * @return the value, never null
     */
    public PriceModel price() {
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
        AddOnOverride that = (AddOnOverride) o;
        return Objects.equals(cadence, that.cadence)
                && Objects.equals(name, that.name)
                && Objects.equals(price, that.price)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cadence, name, price, additionalProperties);
    }

    @Override
    public String toString() {
        return "AddOnOverride{"
                + "cadence="
                + cadence
                + ", name="
                + name
                + ", price="
                + price
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AddOnOverride}. */
    public static final class Builder {
        private Cadence cadence;
        private String name;
        private PriceModel price;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The cadence of the add-on's catalog price in that currency when left out.
         *
         * @param cadence the value
         * @return this builder
         */
        public Builder cadence(Cadence cadence) {
            this.cadence = cadence;
            return this;
        }

        /**
         * The cadence of the add-on's catalog price in that currency when left out.
         *
         * @param cadence the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder cadence(String cadence) {
            return cadence(Cadence.of(cadence));
        }

        /**
         * Its name on invoices; the add-on's when left out.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Its price, in the subscription's currency and major units.
         *
         * @param price the value
         * @return this builder
         */
        public Builder price(PriceModel price) {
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
         * The {@code AddOnOverride}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AddOnOverride build() {
            Utils.checkRequired(price, "price");
            return new AddOnOverride(this);
        }
    }

    /**
     * Parse {@code json} as {@code AddOnOverride}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static AddOnOverride fromJson(String json) {
        return Utils.parse(json, AddOnOverride.class);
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
