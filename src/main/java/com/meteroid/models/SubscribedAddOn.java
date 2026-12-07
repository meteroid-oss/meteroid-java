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

/**
 * An add-on the subscription holds.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SubscribedAddOn {
    @JsonProperty("add_on")
    private AddOnRef addOn;

    @JsonProperty("name")
    private String name;

    @JsonProperty("quantity")
    private Integer quantity;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SubscribedAddOn() {}

    private SubscribedAddOn(Builder builder) {
        this.addOn = builder.addOn;
        this.name = builder.name;
        this.quantity = builder.quantity;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SubscribedAddOn}.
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
        builder.name = name;
        builder.quantity = quantity;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The add-on held.
     *
     * @return the value, never null
     */
    public AddOnRef addOn() {
        return Utils.required(addOn, "add_on");
    }

    /**
     * Its name on invoices.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * Instances held, a whole number: the one count v2 reads as an integer.
     *
     * @return the value, never null
     */
    public Integer quantity() {
        return Utils.required(quantity, "quantity");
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
        SubscribedAddOn that = (SubscribedAddOn) o;
        return Objects.equals(addOn, that.addOn)
                && Objects.equals(name, that.name)
                && Objects.equals(quantity, that.quantity)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(addOn, name, quantity, additionalProperties);
    }

    @Override
    public String toString() {
        return "SubscribedAddOn{"
                + "addOn="
                + addOn
                + ", name="
                + name
                + ", quantity="
                + quantity
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SubscribedAddOn}. */
    public static final class Builder {
        private AddOnRef addOn;
        private String name;
        private Integer quantity;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The add-on held.
         *
         * @param addOn the value
         * @return this builder
         */
        public Builder addOn(AddOnRef addOn) {
            this.addOn = addOn;
            return this;
        }

        /**
         * Its name on invoices.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Instances held, a whole number: the one count v2 reads as an integer.
         *
         * @param quantity the value
         * @return this builder
         */
        public Builder quantity(Integer quantity) {
            this.quantity = quantity;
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
         * The {@code SubscribedAddOn}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SubscribedAddOn build() {
            Utils.checkRequired(addOn, "add_on");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(quantity, "quantity");
            return new SubscribedAddOn(this);
        }
    }

    /**
     * Parse {@code json} as {@code SubscribedAddOn}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static SubscribedAddOn fromJson(String json) {
        return Utils.parse(json, SubscribedAddOn.class);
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
