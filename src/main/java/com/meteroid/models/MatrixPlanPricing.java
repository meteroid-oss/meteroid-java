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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Rates by dimension a matrix can hold: per unit, one or two dimensions, each key of exact values,
 * <code>*</code> only as the second for a cell of one dimension. Returned for such rates, as before
 * DIMENSION_RATES; other rates are returned as DIMENSION_RATES. Deprecated as input: read as
 * DIMENSION_RATES of exact values.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class MatrixPlanPricing {
    @JsonProperty("rates")
    private List<MatrixRow> rates;

    @JsonProperty("type")
    private String type = "MATRIX";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private MatrixPlanPricing() {}

    private MatrixPlanPricing(Builder builder) {
        this.rates = Utils.copyList(builder.rates);
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code MatrixPlanPricing}.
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
        builder.rates = Utils.mutableList(rates);
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code rates} property.
     *
     * @return the value, never null
     */
    public List<MatrixRow> rates() {
        return Utils.required(rates, "rates");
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
        MatrixPlanPricing that = (MatrixPlanPricing) o;
        return Objects.equals(rates, that.rates)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(rates, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "MatrixPlanPricing{"
                + "rates="
                + rates
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link MatrixPlanPricing}. */
    public static final class Builder {
        private List<MatrixRow> rates;
        private String type = "MATRIX";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code rates} property.
         *
         * @param rates the value
         * @return this builder
         */
        public Builder rates(List<MatrixRow> rates) {
            this.rates = Utils.mutableList(rates);
            return this;
        }

        /**
         * Adds an item to {@code rates}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRatesItem(MatrixRow item) {
            if (this.rates == null) {
                this.rates = new ArrayList<>();
            }
            this.rates.add(item);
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
         * The {@code MatrixPlanPricing}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public MatrixPlanPricing build() {
            Utils.checkRequired(rates, "rates");
            Utils.checkRequired(type, "type");
            return new MatrixPlanPricing(this);
        }
    }

    /**
     * Parse {@code json} as {@code MatrixPlanPricing}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static MatrixPlanPricing fromJson(String json) {
        return Utils.parse(json, MatrixPlanPricing.class);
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
