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
 * A feature's value given for the window.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OfferEntitlementGrant {
    @JsonProperty("effect")
    private EntitlementEffect effect;

    @JsonProperty("feature")
    private FeatureRef feature;

    @JsonProperty("id")
    private String id;

    @JsonProperty("type")
    private String type = "entitlement";

    @JsonProperty("value")
    private EntitlementValue value;

    @JsonProperty("window")
    private OfferGrantWindow window;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OfferEntitlementGrant() {}

    private OfferEntitlementGrant(Builder builder) {
        this.effect = builder.effect;
        this.feature = builder.feature;
        this.id = builder.id;
        this.type = builder.type;
        this.value = builder.value;
        this.window = builder.window;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OfferEntitlementGrant}.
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
        builder.id = id;
        builder.type = type;
        builder.value = value;
        builder.window = window;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * How the value combines with the plan's: a subscription's row replaces it (<code>set</code>).
     *
     * @return the value, never null
     */
    public EntitlementEffect effect() {
        return Utils.required(effect, "effect");
    }

    /**
     * The {@code feature} property.
     *
     * @return the value, never null
     */
    public FeatureRef feature() {
        return Utils.required(feature, "feature");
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
     * <code>entitlement</code>: names this variant of <code>OfferGrant</code>.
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
        OfferEntitlementGrant that = (OfferEntitlementGrant) o;
        return Objects.equals(effect, that.effect)
                && Objects.equals(feature, that.feature)
                && Objects.equals(id, that.id)
                && Objects.equals(type, that.type)
                && Objects.equals(value, that.value)
                && Objects.equals(window, that.window)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(effect, feature, id, type, value, window, additionalProperties);
    }

    @Override
    public String toString() {
        return "OfferEntitlementGrant{"
                + "effect="
                + effect
                + ", feature="
                + feature
                + ", id="
                + id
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

    /** Builds {@link OfferEntitlementGrant}. */
    public static final class Builder {
        private EntitlementEffect effect;
        private FeatureRef feature;
        private String id;
        private String type = "entitlement";
        private EntitlementValue value;
        private OfferGrantWindow window;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * How the value combines with the plan's: a subscription's row replaces it (<code>set
         * </code>).
         *
         * @param effect the value
         * @return this builder
         */
        public Builder effect(EntitlementEffect effect) {
            this.effect = effect;
            return this;
        }

        /**
         * How the value combines with the plan's: a subscription's row replaces it (<code>set
         * </code>).
         *
         * @param effect the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder effect(String effect) {
            return effect(EntitlementEffect.of(effect));
        }

        /**
         * The {@code feature} property.
         *
         * @param feature the value
         * @return this builder
         */
        public Builder feature(FeatureRef feature) {
            this.feature = feature;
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
         * <code>entitlement</code>: names this variant of <code>OfferGrant</code>.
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
         * The {@code OfferEntitlementGrant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OfferEntitlementGrant build() {
            Utils.checkRequired(effect, "effect");
            Utils.checkRequired(feature, "feature");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(type, "type");
            Utils.checkRequired(value, "value");
            Utils.checkRequired(window, "window");
            return new OfferEntitlementGrant(this);
        }
    }

    /**
     * Parse {@code json} as {@code OfferEntitlementGrant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static OfferEntitlementGrant fromJson(String json) {
        return Utils.parse(json, OfferEntitlementGrant.class);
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
