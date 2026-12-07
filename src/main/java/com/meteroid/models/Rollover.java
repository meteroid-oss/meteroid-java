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

import java.math.BigDecimal;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Included credit left at expiry, carried once into a new grant.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Rollover {
    @JsonProperty("expires_after")
    private Expiry expiresAfter;

    @JsonProperty("max_amount_decimal")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BigDecimal> maxAmountDecimal = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Rollover() {}

    private Rollover(Builder builder) {
        this.expiresAfter = builder.expiresAfter;
        this.maxAmountDecimal = builder.maxAmountDecimal;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Rollover}.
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
        builder.expiresAfter = expiresAfter;
        builder.maxAmountDecimal = maxAmountDecimal;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * When the rolled-over credit expires.
     *
     * @return the value, never null
     */
    public Expiry expiresAfter() {
        return Utils.required(expiresAfter, "expires_after");
    }

    /**
     * Cap per rolled grant, positive, a decimal string in the grant's currency (major unit) or
     * credit unit; none carries all that is left.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BigDecimal> maxAmountDecimal() {
        return maxAmountDecimal.asOptional();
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
        Rollover that = (Rollover) o;
        return Objects.equals(expiresAfter, that.expiresAfter)
                && Objects.equals(maxAmountDecimal, that.maxAmountDecimal)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(expiresAfter, maxAmountDecimal, additionalProperties);
    }

    @Override
    public String toString() {
        return "Rollover{"
                + "expiresAfter="
                + expiresAfter
                + ", maxAmountDecimal="
                + maxAmountDecimal
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Rollover}. */
    public static final class Builder {
        private Expiry expiresAfter;
        private JsonField<BigDecimal> maxAmountDecimal = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * When the rolled-over credit expires.
         *
         * @param expiresAfter the value
         * @return this builder
         */
        public Builder expiresAfter(Expiry expiresAfter) {
            this.expiresAfter = expiresAfter;
            return this;
        }

        /**
         * Cap per rolled grant, positive, a decimal string in the grant's currency (major unit) or
         * credit unit; none carries all that is left.
         *
         * @param maxAmountDecimal the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxAmountDecimal(BigDecimal maxAmountDecimal) {
            this.maxAmountDecimal = JsonField.ofNullable(maxAmountDecimal);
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
         * The {@code Rollover}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Rollover build() {
            Utils.checkRequired(expiresAfter, "expires_after");
            return new Rollover(this);
        }
    }

    /**
     * Parse {@code json} as {@code Rollover}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static Rollover fromJson(String json) {
        return Utils.parse(json, Rollover.class);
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
