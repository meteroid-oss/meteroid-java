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
import com.meteroid.internal.JsonField;
import com.meteroid.internal.Utils;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A feature's value for the window, as written.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OfferEntitlementGrantInput {
    @JsonProperty("effect")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<EntitlementEffect> effect = JsonField.missing();

    @JsonProperty("feature")
    private String feature;

    @JsonProperty("type")
    private String type = "entitlement";

    @JsonProperty("value")
    private EntitlementValue value;

    @JsonProperty("window")
    private OfferGrantWindowInput window;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OfferEntitlementGrantInput() {}

    private OfferEntitlementGrantInput(Builder builder) {
        this.effect = builder.effect;
        this.feature = builder.feature;
        this.type = builder.type;
        this.value = builder.value;
        this.window = builder.window;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OfferEntitlementGrantInput}.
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
        builder.effect = effect;
        builder.feature = feature;
        builder.type = type;
        builder.value = value;
        builder.window = window;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>set</code>, the only effect a subscription's row takes, when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<EntitlementEffect> effect() {
        return effect.asOptional();
    }

    /**
     * The feature, by code or id.
     *
     * @return the value, never null
     */
    public String feature() {
        return Utils.required(feature, "feature");
    }

    /**
     * <code>entitlement</code>: names this variant of <code>OfferGrantInput</code>.
     *
     * @return the value, never null
     */
    public String type() {
        return Utils.required(type, "type");
    }

    /**
     * The {@code value} property.
     *
     * @return the value, never null
     */
    public EntitlementValue value() {
        return Utils.required(value, "value");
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
        OfferEntitlementGrantInput that = (OfferEntitlementGrantInput) o;
        return Objects.equals(effect, that.effect)
                && Objects.equals(feature, that.feature)
                && Objects.equals(type, that.type)
                && Objects.equals(value, that.value)
                && Objects.equals(window, that.window)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(effect, feature, type, value, window, additionalProperties);
    }

    @Override
    public String toString() {
        return "OfferEntitlementGrantInput{"
                + "effect="
                + effect
                + ", feature="
                + feature
                + ", type="
                + type
                + ", value="
                + value
                + ", window="
                + window
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OfferEntitlementGrantInput}. */
    public static final class Builder {
        private JsonField<EntitlementEffect> effect = JsonField.missing();
        private String feature;
        private String type = "entitlement";
        private EntitlementValue value;
        private OfferGrantWindowInput window;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>set</code>, the only effect a subscription's row takes, when left out.
         *
         * @param effect the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder effect(EntitlementEffect effect) {
            this.effect = JsonField.ofNullable(effect);
            return this;
        }

        /**
         * The feature, by code or id.
         *
         * @param feature the value
         * @return this builder
         */
        public Builder feature(String feature) {
            this.feature = feature;
            return this;
        }

        /**
         * <code>entitlement</code>: names this variant of <code>OfferGrantInput</code>.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        /**
         * The {@code value} property.
         *
         * @param value the value
         * @return this builder
         */
        public Builder value(EntitlementValue value) {
            this.value = value;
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
         * The {@code OfferEntitlementGrantInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OfferEntitlementGrantInput build() {
            Utils.checkRequired(feature, "feature");
            Utils.checkRequired(type, "type");
            Utils.checkRequired(value, "value");
            Utils.checkRequired(window, "window");
            return new OfferEntitlementGrantInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code OfferEntitlementGrantInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static OfferEntitlementGrantInput fromJson(String json) {
        return Utils.parse(json, OfferEntitlementGrantInput.class);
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
