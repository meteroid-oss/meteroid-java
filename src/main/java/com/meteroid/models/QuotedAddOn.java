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
 * An add-on the quote sells.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class QuotedAddOn {
    @JsonProperty("add_on")
    private AddOnRef addOn;

    @JsonProperty("name")
    private String name;

    @JsonProperty("override")
    private AddOnOverride override;

    @JsonProperty("quantity")
    private Integer quantity;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private QuotedAddOn() {}

    private QuotedAddOn(Builder builder) {
        this.addOn = builder.addOn;
        this.name = builder.name;
        this.override = builder.override;
        this.quantity = builder.quantity;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code QuotedAddOn}.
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
        builder.override = override;
        builder.quantity = quantity;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code add_on} property.
     *
     * @return the value, never null
     */
    public AddOnRef addOn() {
        return Utils.required(addOn, "add_on");
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * Its price when the quote sells it at its own, not one of the add-on's, as a write takes it;
     * absent at the add-on's price.
     *
     * @return the value, empty when unset
     */
    public Optional<AddOnOverride> override() {
        return Optional.ofNullable(override);
    }

    /**
     * The {@code quantity} property.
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
        QuotedAddOn that = (QuotedAddOn) o;
        return Objects.equals(addOn, that.addOn)
                && Objects.equals(name, that.name)
                && Objects.equals(override, that.override)
                && Objects.equals(quantity, that.quantity)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(addOn, name, override, quantity, additionalProperties);
    }

    @Override
    public String toString() {
        return "QuotedAddOn{"
                + "addOn="
                + addOn
                + ", name="
                + name
                + ", override="
                + override
                + ", quantity="
                + quantity
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link QuotedAddOn}. */
    public static final class Builder {
        private AddOnRef addOn;
        private String name;
        private AddOnOverride override;
        private Integer quantity;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code add_on} property.
         *
         * @param addOn the value
         * @return this builder
         */
        public Builder addOn(AddOnRef addOn) {
            this.addOn = addOn;
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Its price when the quote sells it at its own, not one of the add-on's, as a write takes
         * it; absent at the add-on's price.
         *
         * @param override the value
         * @return this builder
         */
        public Builder override(AddOnOverride override) {
            this.override = override;
            return this;
        }

        /**
         * The {@code quantity} property.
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
         * The {@code QuotedAddOn}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public QuotedAddOn build() {
            Utils.checkRequired(addOn, "add_on");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(quantity, "quantity");
            return new QuotedAddOn(this);
        }
    }

    /**
     * Parse {@code json} as {@code QuotedAddOn}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static QuotedAddOn fromJson(String json) {
        return Utils.parse(json, QuotedAddOn.class);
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
