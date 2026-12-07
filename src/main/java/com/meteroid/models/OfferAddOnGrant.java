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
 * An add-on given free for the window.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OfferAddOnGrant {
    @JsonProperty("add_on")
    private AddOnRef addOn;

    @JsonProperty("at_end")
    private AddOnEnd atEnd;

    @JsonProperty("id")
    private String id;

    @JsonProperty("quantity")
    private Integer quantity;

    @JsonProperty("type")
    private String type = "add_on";

    @JsonProperty("window")
    private OfferGrantWindow window;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OfferAddOnGrant() {}

    private OfferAddOnGrant(Builder builder) {
        this.addOn = builder.addOn;
        this.atEnd = builder.atEnd;
        this.id = builder.id;
        this.quantity = builder.quantity;
        this.type = builder.type;
        this.window = builder.window;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OfferAddOnGrant}.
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
        builder.id = id;
        builder.quantity = quantity;
        builder.type = type;
        builder.window = window;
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
     * The {@code at_end} property.
     *
     * @return the value, never null
     */
    public AddOnEnd atEnd() {
        return Utils.required(atEnd, "at_end");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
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
     * <code>add_on</code>: names this variant of <code>OfferGrant</code>.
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
    public OfferGrantWindow window() {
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
        OfferAddOnGrant that = (OfferAddOnGrant) o;
        return Objects.equals(addOn, that.addOn)
                && Objects.equals(atEnd, that.atEnd)
                && Objects.equals(id, that.id)
                && Objects.equals(quantity, that.quantity)
                && Objects.equals(type, that.type)
                && Objects.equals(window, that.window)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(addOn, atEnd, id, quantity, type, window, additionalProperties);
    }

    @Override
    public String toString() {
        return "OfferAddOnGrant{"
                + "addOn="
                + addOn
                + ", atEnd="
                + atEnd
                + ", id="
                + id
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

    /** Builds {@link OfferAddOnGrant}. */
    public static final class Builder {
        private AddOnRef addOn;
        private AddOnEnd atEnd;
        private String id;
        private Integer quantity;
        private String type = "add_on";
        private OfferGrantWindow window;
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
         * The {@code at_end} property.
         *
         * @param atEnd the value
         * @return this builder
         */
        public Builder atEnd(AddOnEnd atEnd) {
            this.atEnd = atEnd;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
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
         * <code>add_on</code>: names this variant of <code>OfferGrant</code>.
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
        public Builder window(OfferGrantWindow window) {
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
         * The {@code OfferAddOnGrant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OfferAddOnGrant build() {
            Utils.checkRequired(addOn, "add_on");
            Utils.checkRequired(atEnd, "at_end");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(quantity, "quantity");
            Utils.checkRequired(type, "type");
            Utils.checkRequired(window, "window");
            return new OfferAddOnGrant(this);
        }
    }

    /**
     * Parse {@code json} as {@code OfferAddOnGrant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static OfferAddOnGrant fromJson(String json) {
        return Utils.parse(json, OfferAddOnGrant.class);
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
