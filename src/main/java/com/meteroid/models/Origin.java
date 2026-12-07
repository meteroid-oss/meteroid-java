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
 * The row the value comes from.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Origin {
    @JsonProperty("effect")
    private EntitlementEffect effect;

    @JsonProperty("entitlement")
    private String entitlement;

    @JsonProperty("owner")
    private EntitlementOwner owner;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Origin() {}

    private Origin(Builder builder) {
        this.effect = builder.effect;
        this.entitlement = builder.entitlement;
        this.owner = builder.owner;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Origin}.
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
        builder.entitlement = entitlement;
        builder.owner = owner;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code effect} property.
     *
     * @return the value, never null
     */
    public EntitlementEffect effect() {
        return Utils.required(effect, "effect");
    }

    /**
     * The {@code entitlement} property.
     *
     * @return the value, never null
     */
    public String entitlement() {
        return Utils.required(entitlement, "entitlement");
    }

    /**
     * The {@code owner} property.
     *
     * @return the value, never null
     */
    public EntitlementOwner owner() {
        return Utils.required(owner, "owner");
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
        Origin that = (Origin) o;
        return Objects.equals(effect, that.effect)
                && Objects.equals(entitlement, that.entitlement)
                && Objects.equals(owner, that.owner)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(effect, entitlement, owner, additionalProperties);
    }

    @Override
    public String toString() {
        return "Origin{"
                + "effect="
                + effect
                + ", entitlement="
                + entitlement
                + ", owner="
                + owner
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Origin}. */
    public static final class Builder {
        private EntitlementEffect effect;
        private String entitlement;
        private EntitlementOwner owner;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code effect} property.
         *
         * @param effect the value
         * @return this builder
         */
        public Builder effect(EntitlementEffect effect) {
            this.effect = effect;
            return this;
        }

        /**
         * The {@code effect} property.
         *
         * @param effect the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder effect(String effect) {
            return effect(EntitlementEffect.of(effect));
        }

        /**
         * The {@code entitlement} property.
         *
         * @param entitlement the value
         * @return this builder
         */
        public Builder entitlement(String entitlement) {
            this.entitlement = entitlement;
            return this;
        }

        /**
         * The {@code owner} property.
         *
         * @param owner the value
         * @return this builder
         */
        public Builder owner(EntitlementOwner owner) {
            this.owner = owner;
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
         * The {@code Origin}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Origin build() {
            Utils.checkRequired(effect, "effect");
            Utils.checkRequired(entitlement, "entitlement");
            Utils.checkRequired(owner, "owner");
            return new Origin(this);
        }
    }

    /**
     * Parse {@code json} as {@code Origin}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static Origin fromJson(String json) {
        return Utils.parse(json, Origin.class);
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
