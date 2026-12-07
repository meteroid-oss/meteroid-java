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
 * An add-on given free for the window, as written.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OfferAddOnGrantInput {
    @JsonProperty("add_on")
    private String addOn;

    @JsonProperty("at_end")
    private AddOnEndInput atEnd;

    @JsonProperty("quantity")
    private Integer quantity;

    @JsonProperty("type")
    private String type = "add_on";

    @JsonProperty("window")
    private OfferGrantWindowInput window;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OfferAddOnGrantInput() {}

    private OfferAddOnGrantInput(Builder builder) {
        this.addOn = builder.addOn;
        this.atEnd = builder.atEnd;
        this.quantity = builder.quantity;
        this.type = builder.type;
        this.window = builder.window;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OfferAddOnGrantInput}.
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
        builder.atEnd = atEnd;
        builder.quantity = quantity;
        builder.type = type;
        builder.window = window;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The add-on, by code or id.
     *
     * @return the value, never null
     */
    public String addOn() {
        return Utils.required(addOn, "add_on");
    }

    /**
     * <code>remove</code> when left out; <code>keep</code> stays at its catalog price (<code>price
     * </code> is not taken here).
     *
     * @return the value, empty when unset
     */
    public Optional<AddOnEndInput> atEnd() {
        return Optional.ofNullable(atEnd);
    }

    /**
     * 1 when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> quantity() {
        return Optional.ofNullable(quantity);
    }

    /**
     * <code>add_on</code>: names this variant of <code>OfferGrantInput</code>.
     *
     * @return the value, never null
     */
    public String type() {
        return Utils.required(type, "type");
    }

    /**
     * The {@code window} property.
     *
     * @return the value, never null
     */
    public OfferGrantWindowInput window() {
        return Utils.required(window, "window");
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
        OfferAddOnGrantInput that = (OfferAddOnGrantInput) o;
        return Objects.equals(addOn, that.addOn)
                && Objects.equals(atEnd, that.atEnd)
                && Objects.equals(quantity, that.quantity)
                && Objects.equals(type, that.type)
                && Objects.equals(window, that.window)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(addOn, atEnd, quantity, type, window, additionalProperties);
    }

    @Override
    public String toString() {
        return "OfferAddOnGrantInput{"
                + "addOn="
                + addOn
                + ", atEnd="
                + atEnd
                + ", quantity="
                + quantity
                + ", type="
                + type
                + ", window="
                + window
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OfferAddOnGrantInput}. */
    public static final class Builder {
        private String addOn;
        private AddOnEndInput atEnd;
        private Integer quantity;
        private String type = "add_on";
        private OfferGrantWindowInput window;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The add-on, by code or id.
         *
         * @param addOn the value
         * @return this builder
         */
        public Builder addOn(String addOn) {
            this.addOn = addOn;
            return this;
        }

        /**
         * <code>remove</code> when left out; <code>keep</code> stays at its catalog price (<code>
         * price</code> is not taken here).
         *
         * @param atEnd the value
         * @return this builder
         */
        public Builder atEnd(AddOnEndInput atEnd) {
            this.atEnd = atEnd;
            return this;
        }

        /**
         * 1 when left out.
         *
         * @param quantity the value
         * @return this builder
         */
        public Builder quantity(Integer quantity) {
            this.quantity = quantity;
            return this;
        }

        /**
         * <code>add_on</code>: names this variant of <code>OfferGrantInput</code>.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        /**
         * The {@code window} property.
         *
         * @param window the value
         * @return this builder
         */
        public Builder window(OfferGrantWindowInput window) {
            this.window = window;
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
         * The {@code OfferAddOnGrantInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OfferAddOnGrantInput build() {
            Utils.checkRequired(addOn, "add_on");
            Utils.checkRequired(type, "type");
            Utils.checkRequired(window, "window");
            return new OfferAddOnGrantInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code OfferAddOnGrantInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static OfferAddOnGrantInput fromJson(String json) {
        return Utils.parse(json, OfferAddOnGrantInput.class);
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
