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
 * A count each subscription holds and changes (seats), shared by the charges naming it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ManagedQuantityRef {
    @JsonProperty("initial")
    private Integer initial;

    @JsonProperty("max")
    private Integer max;

    @JsonProperty("min")
    private Integer min;

    @JsonProperty("quantity")
    private String quantity;

    @JsonProperty("type")
    private String type = "managed";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ManagedQuantityRef() {}

    private ManagedQuantityRef(Builder builder) {
        this.initial = builder.initial;
        this.max = builder.max;
        this.min = builder.min;
        this.quantity = builder.quantity;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ManagedQuantityRef}.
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
        builder.initial = initial;
        builder.max = max;
        builder.min = min;
        builder.quantity = quantity;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Refused: a subscription sets its starting count.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> initial() {
        return Optional.ofNullable(initial);
    }

    /**
     * The most units a subscription holds.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> max() {
        return Optional.ofNullable(max);
    }

    /**
     * The fewest units a subscription holds.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> min() {
        return Optional.ofNullable(min);
    }

    /**
     * The managed quantity, by code or id.
     *
     * @return the value, never null
     */
    public String quantity() {
        return Utils.required(quantity, "quantity");
    }

    /**
     * <code>managed</code>: names this variant of <code>Quantity</code>.
     *
     * @return the value, never null
     */
    public String type() {
        return Utils.required(type, "type");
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
        ManagedQuantityRef that = (ManagedQuantityRef) o;
        return Objects.equals(initial, that.initial)
                && Objects.equals(max, that.max)
                && Objects.equals(min, that.min)
                && Objects.equals(quantity, that.quantity)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(initial, max, min, quantity, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "ManagedQuantityRef{"
                + "initial="
                + initial
                + ", max="
                + max
                + ", min="
                + min
                + ", quantity="
                + quantity
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ManagedQuantityRef}. */
    public static final class Builder {
        private Integer initial;
        private Integer max;
        private Integer min;
        private String quantity;
        private String type = "managed";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Refused: a subscription sets its starting count.
         *
         * @param initial the value
         * @return this builder
         */
        public Builder initial(Integer initial) {
            this.initial = initial;
            return this;
        }

        /**
         * The most units a subscription holds.
         *
         * @param max the value
         * @return this builder
         */
        public Builder max(Integer max) {
            this.max = max;
            return this;
        }

        /**
         * The fewest units a subscription holds.
         *
         * @param min the value
         * @return this builder
         */
        public Builder min(Integer min) {
            this.min = min;
            return this;
        }

        /**
         * The managed quantity, by code or id.
         *
         * @param quantity the value
         * @return this builder
         */
        public Builder quantity(String quantity) {
            this.quantity = quantity;
            return this;
        }

        /**
         * <code>managed</code>: names this variant of <code>Quantity</code>.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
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
         * The {@code ManagedQuantityRef}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ManagedQuantityRef build() {
            Utils.checkRequired(quantity, "quantity");
            Utils.checkRequired(type, "type");
            return new ManagedQuantityRef(this);
        }
    }

    /**
     * Parse {@code json} as {@code ManagedQuantityRef}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static ManagedQuantityRef fromJson(String json) {
        return Utils.parse(json, ManagedQuantityRef.class);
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
