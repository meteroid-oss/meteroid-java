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
 * An add-on the version offers.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VersionAddOn {
    @JsonProperty("add_on")
    private String addOn;

    @JsonProperty("max_instances")
    private Integer maxInstances;

    @JsonProperty("self_serviceable")
    private Boolean selfServiceable;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VersionAddOn() {}

    private VersionAddOn(Builder builder) {
        this.addOn = builder.addOn;
        this.maxInstances = builder.maxInstances;
        this.selfServiceable = builder.selfServiceable;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VersionAddOn}.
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
        builder.maxInstances = maxInstances;
        builder.selfServiceable = selfServiceable;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The add-on, by code (id or code on input).
     *
     * @return the value, never null
     */
    public String addOn() {
        return Utils.required(addOn, "add_on");
    }

    /**
     * How many of it a subscription may hold; overrides the add-on's own.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> maxInstances() {
        return Optional.ofNullable(maxInstances);
    }

    /**
     * Customers may add it themselves (portal, checkout); overrides the add-on's own.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> selfServiceable() {
        return Optional.ofNullable(selfServiceable);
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
        VersionAddOn that = (VersionAddOn) o;
        return Objects.equals(addOn, that.addOn)
                && Objects.equals(maxInstances, that.maxInstances)
                && Objects.equals(selfServiceable, that.selfServiceable)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(addOn, maxInstances, selfServiceable, additionalProperties);
    }

    @Override
    public String toString() {
        return "VersionAddOn{"
                + "addOn="
                + addOn
                + ", maxInstances="
                + maxInstances
                + ", selfServiceable="
                + selfServiceable
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VersionAddOn}. */
    public static final class Builder {
        private String addOn;
        private Integer maxInstances;
        private Boolean selfServiceable;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The add-on, by code (id or code on input).
         *
         * @param addOn the value
         * @return this builder
         */
        public Builder addOn(String addOn) {
            this.addOn = addOn;
            return this;
        }

        /**
         * How many of it a subscription may hold; overrides the add-on's own.
         *
         * @param maxInstances the value
         * @return this builder
         */
        public Builder maxInstances(Integer maxInstances) {
            this.maxInstances = maxInstances;
            return this;
        }

        /**
         * Customers may add it themselves (portal, checkout); overrides the add-on's own.
         *
         * @param selfServiceable the value
         * @return this builder
         */
        public Builder selfServiceable(Boolean selfServiceable) {
            this.selfServiceable = selfServiceable;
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
         * The {@code VersionAddOn}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VersionAddOn build() {
            Utils.checkRequired(addOn, "add_on");
            return new VersionAddOn(this);
        }
    }

    /**
     * Parse {@code json} as {@code VersionAddOn}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static VersionAddOn fromJson(String json) {
        return Utils.parse(json, VersionAddOn.class);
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
