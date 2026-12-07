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
import java.util.Optional;

/**
 * Usage by metric over <code>[from, to)</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UsageReport {
    @JsonProperty("computed_at")
    private OffsetDateTime computedAt;

    @JsonProperty("from")
    private OffsetDateTime from;

    @JsonProperty("metrics")
    private List<MetricUsage> metrics;

    @JsonProperty("projected_totals")
    private List<UsageAmount> projectedTotals;

    @JsonProperty("to")
    private OffsetDateTime to;

    @JsonProperty("totals")
    private List<UsageAmount> totals;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UsageReport() {}

    private UsageReport(Builder builder) {
        this.computedAt = builder.computedAt;
        this.from = builder.from;
        this.metrics = Utils.copyList(builder.metrics);
        this.projectedTotals = Utils.copyList(builder.projectedTotals);
        this.to = builder.to;
        this.totals = Utils.copyList(builder.totals);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UsageReport}.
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
        builder.computedAt = computedAt;
        builder.from = from;
        builder.metrics = Utils.mutableList(metrics);
        builder.projectedTotals = Utils.mutableList(projectedTotals);
        builder.to = to;
        builder.totals = Utils.mutableList(totals);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * On a subscription's current period only: when the reading, quantities included, was computed;
     * it is shared for up to 30 seconds.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> computedAt() {
        return Optional.ofNullable(computedAt);
    }

    /**
     * The start, inclusive.
     *
     * @return the value, never null
     */
    public OffsetDateTime from() {
        return Utils.required(from, "from");
    }

    /**
     * The usage of each metric.
     *
     * @return the value, never null
     */
    public List<MetricUsage> metrics() {
        return Utils.required(metrics, "metrics");
    }

    /**
     * Beta: the metrics' projected costs added up; absent unless every metric has one.
     *
     * @return the value, empty when unset
     */
    public Optional<List<UsageAmount>> projectedTotals() {
        return Optional.ofNullable(projectedTotals);
    }

    /**
     * The end, exclusive.
     *
     * @return the value, never null
     */
    public OffsetDateTime to() {
        return Utils.required(to, "to");
    }

    /**
     * Beta: the metrics' costs added up, per currency or credit unit.
     *
     * @return the value, empty when unset
     */
    public Optional<List<UsageAmount>> totals() {
        return Optional.ofNullable(totals);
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
        UsageReport that = (UsageReport) o;
        return Objects.equals(computedAt, that.computedAt)
                && Objects.equals(from, that.from)
                && Objects.equals(metrics, that.metrics)
                && Objects.equals(projectedTotals, that.projectedTotals)
                && Objects.equals(to, that.to)
                && Objects.equals(totals, that.totals)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                computedAt, from, metrics, projectedTotals, to, totals, additionalProperties);
    }

    @Override
    public String toString() {
        return "UsageReport{"
                + "computedAt="
                + computedAt
                + ", from="
                + from
                + ", metrics="
                + metrics
                + ", projectedTotals="
                + projectedTotals
                + ", to="
                + to
                + ", totals="
                + totals
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UsageReport}. */
    public static final class Builder {
        private OffsetDateTime computedAt;
        private OffsetDateTime from;
        private List<MetricUsage> metrics;
        private List<UsageAmount> projectedTotals;
        private OffsetDateTime to;
        private List<UsageAmount> totals;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * On a subscription's current period only: when the reading, quantities included, was
         * computed; it is shared for up to 30 seconds.
         *
         * @param computedAt the value
         * @return this builder
         */
        public Builder computedAt(OffsetDateTime computedAt) {
            this.computedAt = computedAt;
            return this;
        }

        /**
         * The start, inclusive.
         *
         * @param from the value
         * @return this builder
         */
        public Builder from(OffsetDateTime from) {
            this.from = from;
            return this;
        }

        /**
         * The usage of each metric.
         *
         * @param metrics the value
         * @return this builder
         */
        public Builder metrics(List<MetricUsage> metrics) {
            this.metrics = Utils.mutableList(metrics);
            return this;
        }

        /**
         * Adds an item to {@code metrics}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addMetricsItem(MetricUsage item) {
            if (this.metrics == null) {
                this.metrics = new ArrayList<>();
            }
            this.metrics.add(item);
            return this;
        }

        /**
         * Beta: the metrics' projected costs added up; absent unless every metric has one.
         *
         * @param projectedTotals the value
         * @return this builder
         */
        public Builder projectedTotals(List<UsageAmount> projectedTotals) {
            this.projectedTotals = Utils.mutableList(projectedTotals);
            return this;
        }

        /**
         * Adds an item to {@code projected_totals}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addProjectedTotalsItem(UsageAmount item) {
            if (this.projectedTotals == null) {
                this.projectedTotals = new ArrayList<>();
            }
            this.projectedTotals.add(item);
            return this;
        }

        /**
         * The end, exclusive.
         *
         * @param to the value
         * @return this builder
         */
        public Builder to(OffsetDateTime to) {
            this.to = to;
            return this;
        }

        /**
         * Beta: the metrics' costs added up, per currency or credit unit.
         *
         * @param totals the value
         * @return this builder
         */
        public Builder totals(List<UsageAmount> totals) {
            this.totals = Utils.mutableList(totals);
            return this;
        }

        /**
         * Adds an item to {@code totals}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTotalsItem(UsageAmount item) {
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
         * The {@code UsageReport}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UsageReport build() {
            Utils.checkRequired(from, "from");
            Utils.checkRequired(metrics, "metrics");
            Utils.checkRequired(to, "to");
            return new UsageReport(this);
        }
    }

    /**
     * Parse {@code json} as {@code UsageReport}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static UsageReport fromJson(String json) {
        return Utils.parse(json, UsageReport.class);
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
