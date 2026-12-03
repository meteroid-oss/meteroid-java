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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Usage rated by its dimensions at rates the price holds, matched as a rate card's keys are: the
 * most specific key wins. Rates a matrix can hold are returned as MATRIX.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DimensionRatesPlanPricing {
    @JsonProperty("dimensions")
    private List<String> dimensions;

    @JsonProperty("on_unmatched")
    private RateCardUnmatched onUnmatched;

    @JsonProperty("rates")
    private List<DimensionRate> rates;

    @JsonProperty("type")
    private String type = "DIMENSION_RATES";

    @JsonProperty("unit_size")
    private BigDecimal unitSize;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DimensionRatesPlanPricing() {}

    private DimensionRatesPlanPricing(Builder builder) {
        this.dimensions = Utils.copyList(builder.dimensions);
        this.onUnmatched = builder.onUnmatched;
        this.rates = Utils.copyList(builder.rates);
        this.type = builder.type;
        this.unitSize = builder.unitSize;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DimensionRatesPlanPricing}.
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
        builder.dimensions = Utils.mutableList(dimensions);
        builder.onUnmatched = onUnmatched;
        builder.rates = Utils.mutableList(rates);
        builder.type = type;
        builder.unitSize = unitSize;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * In the order that decides between keys equally specific on an earlier one.
     *
     * @return the value, never null
     */
    public List<String> dimensions() {
        return Utils.required(dimensions, "dimensions");
    }

    /**
     * The {@code on_unmatched} property.
     *
     * @return the value, empty when unset
     */
    public Optional<RateCardUnmatched> onUnmatched() {
        return Optional.ofNullable(onUnmatched);
    }

    /**
     * The {@code rates} property.
     *
     * @return the value, never null
     */
    public List<DimensionRate> rates() {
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
     * Rates are per this many units of the metric (1000000: per 1M tokens); 1 when absent.
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> unitSize() {
        return Optional.ofNullable(unitSize);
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
        DimensionRatesPlanPricing that = (DimensionRatesPlanPricing) o;
        return Objects.equals(dimensions, that.dimensions)
                && Objects.equals(onUnmatched, that.onUnmatched)
                && Objects.equals(rates, that.rates)
                && Objects.equals(type, that.type)
                && Objects.equals(unitSize, that.unitSize)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dimensions, onUnmatched, rates, type, unitSize, additionalProperties);
    }

    @Override
    public String toString() {
        return "DimensionRatesPlanPricing{"
                + "dimensions="
                + dimensions
                + ", onUnmatched="
                + onUnmatched
                + ", rates="
                + rates
                + ", type="
                + type
                + ", unitSize="
                + unitSize
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DimensionRatesPlanPricing}. */
    public static final class Builder {
        private List<String> dimensions;
        private RateCardUnmatched onUnmatched;
        private List<DimensionRate> rates;
        private String type = "DIMENSION_RATES";
        private BigDecimal unitSize;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * In the order that decides between keys equally specific on an earlier one.
         *
         * @param dimensions the value
         * @return this builder
         */
        public Builder dimensions(List<String> dimensions) {
            this.dimensions = Utils.mutableList(dimensions);
            return this;
        }

        /**
         * Adds an item to {@code dimensions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDimensionsItem(String item) {
            if (this.dimensions == null) {
                this.dimensions = new ArrayList<>();
            }
            this.dimensions.add(item);
            return this;
        }

        /**
         * The {@code on_unmatched} property.
         *
         * @param onUnmatched the value
         * @return this builder
         */
        public Builder onUnmatched(RateCardUnmatched onUnmatched) {
            this.onUnmatched = onUnmatched;
            return this;
        }

        /**
         * The {@code rates} property.
         *
         * @param rates the value
         * @return this builder
         */
        public Builder rates(List<DimensionRate> rates) {
            this.rates = Utils.mutableList(rates);
            return this;
        }

        /**
         * Adds an item to {@code rates}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRatesItem(DimensionRate item) {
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
         * Rates are per this many units of the metric (1000000: per 1M tokens); 1 when absent.
         *
         * @param unitSize the value
         * @return this builder
         */
        public Builder unitSize(BigDecimal unitSize) {
            this.unitSize = unitSize;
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
         * The {@code DimensionRatesPlanPricing}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DimensionRatesPlanPricing build() {
            Utils.checkRequired(dimensions, "dimensions");
            Utils.checkRequired(rates, "rates");
            Utils.checkRequired(type, "type");
            return new DimensionRatesPlanPricing(this);
        }
    }

    /**
     * Parse {@code json} as {@code DimensionRatesPlanPricing}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static DimensionRatesPlanPricing fromJson(String json) {
        return Utils.parse(json, DimensionRatesPlanPricing.class);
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
