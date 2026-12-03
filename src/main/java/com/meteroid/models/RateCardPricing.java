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
 * Usage rated by a rate card's entries in force each day, each rate scaled by <code>multiplier
 * </code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RateCardPricing {
    @JsonProperty("multiplier")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BigDecimal> multiplier = JsonField.missing();

    @JsonProperty("rate_card_id")
    private String rateCardId;

    @JsonProperty("type")
    private String type = "RATE_CARD";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RateCardPricing() {}

    private RateCardPricing(Builder builder) {
        this.multiplier = builder.multiplier;
        this.rateCardId = builder.rateCardId;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RateCardPricing}.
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
        builder.multiplier = multiplier;
        builder.rateCardId = rateCardId;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code multiplier} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BigDecimal> multiplier() {
        return multiplier.asOptional();
    }

    /**
     * The {@code rate_card_id} property.
     *
     * @return the value, never null
     */
    public String rateCardId() {
        return Utils.required(rateCardId, "rate_card_id");
    }

    /**
     * The {@code type} property.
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
        RateCardPricing that = (RateCardPricing) o;
        return Objects.equals(multiplier, that.multiplier)
                && Objects.equals(rateCardId, that.rateCardId)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(multiplier, rateCardId, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "RateCardPricing{"
                + "multiplier="
                + multiplier
                + ", rateCardId="
                + rateCardId
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RateCardPricing}. */
    public static final class Builder {
        private JsonField<BigDecimal> multiplier = JsonField.missing();
        private String rateCardId;
        private String type = "RATE_CARD";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code multiplier} property.
         *
         * @param multiplier the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder multiplier(BigDecimal multiplier) {
            this.multiplier = JsonField.ofNullable(multiplier);
            return this;
        }

        /**
         * The {@code rate_card_id} property.
         *
         * @param rateCardId the value
         * @return this builder
         */
        public Builder rateCardId(String rateCardId) {
            this.rateCardId = rateCardId;
            return this;
        }

        /**
         * The {@code type} property.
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
         * The {@code RateCardPricing}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RateCardPricing build() {
            Utils.checkRequired(rateCardId, "rate_card_id");
            Utils.checkRequired(type, "type");
            return new RateCardPricing(this);
        }
    }

    /**
     * Parse {@code json} as {@code RateCardPricing}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static RateCardPricing fromJson(String json) {
        return Utils.parse(json, RateCardPricing.class);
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
