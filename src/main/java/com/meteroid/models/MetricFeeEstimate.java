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
 * What one metric would bill for the event.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class MetricFeeEstimate {
    @JsonProperty("fees")
    private List<EventCost> fees;

    @JsonProperty("metric")
    private MetricRef metric;

    @JsonProperty("name")
    private String name;

    @JsonProperty("quantity")
    private BigDecimal quantity;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private MetricFeeEstimate() {}

    private MetricFeeEstimate(Builder builder) {
        this.fees = Utils.copyList(builder.fees);
        this.metric = builder.metric;
        this.name = builder.name;
        this.quantity = builder.quantity;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code MetricFeeEstimate}.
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
        builder.fees = Utils.mutableList(fees);
        builder.metric = metric;
        builder.name = name;
        builder.quantity = quantity;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * What it adds to the next invoice, by currency or credit unit, before discounts and credits;
     * absent with <code>quantity</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<List<EventCost>> fees() {
        return Optional.ofNullable(fees);
    }

    /**
     * The metric.
     *
     * @return the value, never null
     */
    public MetricRef metric() {
        return Utils.required(metric, "metric");
    }

    /**
     * The metric's name.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The billed units the event adds (0 without the property it sums, as metering counts it);
     * absent when the metric does not add events up (max, latest, mean, unique count).
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> quantity() {
        return Optional.ofNullable(quantity);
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
        MetricFeeEstimate that = (MetricFeeEstimate) o;
        return Objects.equals(fees, that.fees)
                && Objects.equals(metric, that.metric)
                && Objects.equals(name, that.name)
                && Objects.equals(quantity, that.quantity)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fees, metric, name, quantity, additionalProperties);
    }

    @Override
    public String toString() {
        return "MetricFeeEstimate{"
                + "fees="
                + fees
                + ", metric="
                + metric
                + ", name="
                + name
                + ", quantity="
                + quantity
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link MetricFeeEstimate}. */
    public static final class Builder {
        private List<EventCost> fees;
        private MetricRef metric;
        private String name;
        private BigDecimal quantity;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * What it adds to the next invoice, by currency or credit unit, before discounts and
         * credits; absent with <code>quantity</code>.
         *
         * @param fees the value
         * @return this builder
         */
        public Builder fees(List<EventCost> fees) {
            this.fees = Utils.mutableList(fees);
            return this;
        }

        /**
         * Adds an item to {@code fees}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFeesItem(EventCost item) {
            if (this.fees == null) {
                this.fees = new ArrayList<>();
            }
            this.fees.add(item);
            return this;
        }

        /**
         * The metric.
         *
         * @param metric the value
         * @return this builder
         */
        public Builder metric(MetricRef metric) {
            this.metric = metric;
            return this;
        }

        /**
         * The metric's name.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The billed units the event adds (0 without the property it sums, as metering counts it);
         * absent when the metric does not add events up (max, latest, mean, unique count).
         *
         * @param quantity the value
         * @return this builder
         */
        public Builder quantity(BigDecimal quantity) {
            this.quantity = quantity;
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
         * The {@code MetricFeeEstimate}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public MetricFeeEstimate build() {
            Utils.checkRequired(metric, "metric");
            Utils.checkRequired(name, "name");
            return new MetricFeeEstimate(this);
        }
    }

    /**
     * Parse {@code json} as {@code MetricFeeEstimate}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static MetricFeeEstimate fromJson(String json) {
        return Utils.parse(json, MetricFeeEstimate.class);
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
