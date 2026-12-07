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

import java.math.BigDecimal;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * The least seats of a managed quantity the phase bills, over every charge counting it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PhaseSeatFloor {
    @JsonProperty("managed_quantity")
    private String managedQuantity;

    @JsonProperty("seats")
    private BigDecimal seats;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PhaseSeatFloor() {}

    private PhaseSeatFloor(Builder builder) {
        this.managedQuantity = builder.managedQuantity;
        this.seats = builder.seats;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PhaseSeatFloor}.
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
        builder.managedQuantity = managedQuantity;
        builder.seats = seats;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The managed quantity, by its id or its code; responses name it by code.
     *
     * @return the value, never null
     */
    public String managedQuantity() {
        return Utils.required(managedQuantity, "managed_quantity");
    }

    /**
     * The least count billed, a whole decimal string.
     *
     * @return the value, never null
     */
    public BigDecimal seats() {
        return Utils.required(seats, "seats");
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
        PhaseSeatFloor that = (PhaseSeatFloor) o;
        return Objects.equals(managedQuantity, that.managedQuantity)
                && Objects.equals(seats, that.seats)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(managedQuantity, seats, additionalProperties);
    }

    @Override
    public String toString() {
        return "PhaseSeatFloor{"
                + "managedQuantity="
                + managedQuantity
                + ", seats="
                + seats
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PhaseSeatFloor}. */
    public static final class Builder {
        private String managedQuantity;
        private BigDecimal seats;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The managed quantity, by its id or its code; responses name it by code.
         *
         * @param managedQuantity the value
         * @return this builder
         */
        public Builder managedQuantity(String managedQuantity) {
            this.managedQuantity = managedQuantity;
            return this;
        }

        /**
         * The least count billed, a whole decimal string.
         *
         * @param seats the value
         * @return this builder
         */
        public Builder seats(BigDecimal seats) {
            this.seats = seats;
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
         * The {@code PhaseSeatFloor}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PhaseSeatFloor build() {
            Utils.checkRequired(managedQuantity, "managed_quantity");
            Utils.checkRequired(seats, "seats");
            return new PhaseSeatFloor(this);
        }
    }

    /**
     * Parse {@code json} as {@code PhaseSeatFloor}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static PhaseSeatFloor fromJson(String json) {
        return Utils.parse(json, PhaseSeatFloor.class);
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
