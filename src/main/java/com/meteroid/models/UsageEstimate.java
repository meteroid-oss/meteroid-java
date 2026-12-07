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

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * What an event would add to the subscription's next invoice, were it ingested now.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UsageEstimate {
    @JsonProperty("complete")
    private Boolean complete;

    @JsonProperty("computed_at")
    private OffsetDateTime computedAt;

    @JsonProperty("metrics")
    private List<MetricFeeEstimate> metrics;

    @JsonProperty("timestamp")
    private OffsetDateTime timestamp;

    @JsonProperty("totals")
    private List<EventCost> totals;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UsageEstimate() {}

    private UsageEstimate(Builder builder) {
        this.complete = builder.complete;
        this.computedAt = builder.computedAt;
        this.metrics = Utils.copyList(builder.metrics);
        this.timestamp = builder.timestamp;
        this.totals = Utils.copyList(builder.totals);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UsageEstimate}.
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
        builder.complete = complete;
        builder.computedAt = computedAt;
        builder.metrics = Utils.mutableList(metrics);
        builder.timestamp = timestamp;
        builder.totals = Utils.mutableList(totals);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * False when a metric's fee could not be estimated: <code>totals</code> then leaves it out.
     *
     * @return the value, never null
     */
    public Boolean complete() {
        return Utils.required(complete, "complete");
    }

    /**
     * When the usage it adds to was read.
     *
     * @return the value, never null
     */
    public OffsetDateTime computedAt() {
        return Utils.required(computedAt, "computed_at");
    }

    /**
     * The metrics that would bill it; empty when none would: filtered out, outside the
     * subscription's scope, or nothing invoiced (a subscription cancelled or paused). Empty means
     * "not billed", not "free".
     *
     * @return the value, never null
     */
    public List<MetricFeeEstimate> metrics() {
        return Utils.required(metrics, "metrics");
    }

    /**
     * The time the event is priced at.
     *
     * @return the value, never null
     */
    public OffsetDateTime timestamp() {
        return Utils.required(timestamp, "timestamp");
    }

    /**
     * The metrics' fees added up, per currency or credit unit.
     *
     * @return the value, never null
     */
    public List<EventCost> totals() {
        return Utils.required(totals, "totals");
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
        UsageEstimate that = (UsageEstimate) o;
        return Objects.equals(complete, that.complete)
                && Objects.equals(computedAt, that.computedAt)
                && Objects.equals(metrics, that.metrics)
                && Objects.equals(timestamp, that.timestamp)
                && Objects.equals(totals, that.totals)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(complete, computedAt, metrics, timestamp, totals, additionalProperties);
    }

    @Override
    public String toString() {
        return "UsageEstimate{"
                + "complete="
                + complete
                + ", computedAt="
                + computedAt
                + ", metrics="
                + metrics
                + ", timestamp="
                + timestamp
                + ", totals="
                + totals
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UsageEstimate}. */
    public static final class Builder {
        private Boolean complete;
        private OffsetDateTime computedAt;
        private List<MetricFeeEstimate> metrics;
        private OffsetDateTime timestamp;
        private List<EventCost> totals;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * False when a metric's fee could not be estimated: <code>totals</code> then leaves it out.
         *
         * @param complete the value
         * @return this builder
         */
        public Builder complete(Boolean complete) {
            this.complete = complete;
            return this;
        }

        /**
         * When the usage it adds to was read.
         *
         * @param computedAt the value
         * @return this builder
         */
        public Builder computedAt(OffsetDateTime computedAt) {
            this.computedAt = computedAt;
            return this;
        }

        /**
         * The metrics that would bill it; empty when none would: filtered out, outside the
         * subscription's scope, or nothing invoiced (a subscription cancelled or paused). Empty
         * means "not billed", not "free".
         *
         * @param metrics the value
         * @return this builder
         */
        public Builder metrics(List<MetricFeeEstimate> metrics) {
            this.metrics = Utils.mutableList(metrics);
            return this;
        }

        /**
         * Adds an item to {@code metrics}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addMetricsItem(MetricFeeEstimate item) {
            if (this.metrics == null) {
                this.metrics = new ArrayList<>();
            }
            this.metrics.add(item);
            return this;
        }

        /**
         * The time the event is priced at.
         *
         * @param timestamp the value
         * @return this builder
         */
        public Builder timestamp(OffsetDateTime timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        /**
         * The metrics' fees added up, per currency or credit unit.
         *
         * @param totals the value
         * @return this builder
         */
        public Builder totals(List<EventCost> totals) {
            this.totals = Utils.mutableList(totals);
            return this;
        }

        /**
         * Adds an item to {@code totals}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTotalsItem(EventCost item) {
            if (this.totals == null) {
                this.totals = new ArrayList<>();
            }
            this.totals.add(item);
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
         * The {@code UsageEstimate}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UsageEstimate build() {
            Utils.checkRequired(complete, "complete");
            Utils.checkRequired(computedAt, "computed_at");
            Utils.checkRequired(metrics, "metrics");
            Utils.checkRequired(timestamp, "timestamp");
            Utils.checkRequired(totals, "totals");
            return new UsageEstimate(this);
        }
    }

    /**
     * Parse {@code json} as {@code UsageEstimate}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static UsageEstimate fromJson(String json) {
        return Utils.parse(json, UsageEstimate.class);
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
