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
 * One metric's usage over the report's range.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class MetricUsage {
    @JsonProperty("costs")
    private List<UsageAmount> costs;

    @JsonProperty("groups")
    private List<UsageGroup> groups;

    @JsonProperty("metric")
    private MetricRef metric;

    @JsonProperty("name")
    private String name;

    @JsonProperty("projected_costs")
    private List<UsageAmount> projectedCosts;

    @JsonProperty("projected_quantity")
    private BigDecimal projectedQuantity;

    @JsonProperty("quantity")
    private BigDecimal quantity;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private MetricUsage() {}

    private MetricUsage(Builder builder) {
        this.costs = Utils.copyList(builder.costs);
        this.groups = Utils.copyList(builder.groups);
        this.metric = builder.metric;
        this.name = builder.name;
        this.projectedCosts = Utils.copyList(builder.projectedCosts);
        this.projectedQuantity = builder.projectedQuantity;
        this.quantity = builder.quantity;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code MetricUsage}.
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
        builder.costs = Utils.mutableList(costs);
        builder.groups = Utils.mutableList(groups);
        builder.metric = metric;
        builder.name = name;
        builder.projectedCosts = Utils.mutableList(projectedCosts);
        builder.projectedQuantity = projectedQuantity;
        builder.quantity = quantity;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Beta, on a subscription's current period only: what the usage adds so far to its next
     * invoice, before discounts and credits; empty while it bills nothing (a free trial).
     *
     * @return the value, empty when unset
     */
    public Optional<List<UsageAmount>> costs() {
        return Optional.ofNullable(costs);
    }

    /**
     * The usage by the values of the metric's dimensions.
     *
     * @return the value, never null
     */
    public List<UsageGroup> groups() {
        return Utils.required(groups, "groups");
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
     * Beta: what <code>costs</code> would reach at that pace, each usage window priced whole as its
     * invoice prices it (tiers and volumes included). Usage priced in credit counts its credits:
     * the money billed once the wallet runs out is not projected.
     *
     * @return the value, empty when unset
     */
    public Optional<List<UsageAmount>> projectedCosts() {
        return Optional.ofNullable(projectedCosts);
    }

    /**
     * Beta, on a subscription's current period only: <code>quantity</code> at its pace so far, at
     * the period's end. Sums and counts grow linearly; max, latest, mean and unique counts stay as
     * they are. Absent until an hour and 5% of every usage window have elapsed.
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> projectedQuantity() {
        return Optional.ofNullable(projectedQuantity);
    }

    /**
     * The usage, aggregated as the metric aggregates.
     *
     * @return the value, never null
     */
    public BigDecimal quantity() {
        return Utils.required(quantity, "quantity");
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
        MetricUsage that = (MetricUsage) o;
        return Objects.equals(costs, that.costs)
                && Objects.equals(groups, that.groups)
                && Objects.equals(metric, that.metric)
                && Objects.equals(name, that.name)
                && Objects.equals(projectedCosts, that.projectedCosts)
                && Objects.equals(projectedQuantity, that.projectedQuantity)
                && Objects.equals(quantity, that.quantity)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                costs,
                groups,
                metric,
                name,
                projectedCosts,
                projectedQuantity,
                quantity,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "MetricUsage{"
                + "costs="
                + costs
                + ", groups="
                + groups
                + ", metric="
                + metric
                + ", name="
                + name
                + ", projectedCosts="
                + projectedCosts
                + ", projectedQuantity="
                + projectedQuantity
                + ", quantity="
                + quantity
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link MetricUsage}. */
    public static final class Builder {
        private List<UsageAmount> costs;
        private List<UsageGroup> groups;
        private MetricRef metric;
        private String name;
        private List<UsageAmount> projectedCosts;
        private BigDecimal projectedQuantity;
        private BigDecimal quantity;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Beta, on a subscription's current period only: what the usage adds so far to its next
         * invoice, before discounts and credits; empty while it bills nothing (a free trial).
         *
         * @param costs the value
         * @return this builder
         */
        public Builder costs(List<UsageAmount> costs) {
            this.costs = Utils.mutableList(costs);
            return this;
        }

        /**
         * Adds an item to {@code costs}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCostsItem(UsageAmount item) {
            if (this.costs == null) {
                this.costs = new ArrayList<>();
            }
            this.costs.add(item);
            return this;
        }

        /**
         * The usage by the values of the metric's dimensions.
         *
         * @param groups the value
         * @return this builder
         */
        public Builder groups(List<UsageGroup> groups) {
            this.groups = Utils.mutableList(groups);
            return this;
        }

        /**
         * Adds an item to {@code groups}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addGroupsItem(UsageGroup item) {
            if (this.groups == null) {
                this.groups = new ArrayList<>();
            }
            this.groups.add(item);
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
         * Beta: what <code>costs</code> would reach at that pace, each usage window priced whole as
         * its invoice prices it (tiers and volumes included). Usage priced in credit counts its
         * credits: the money billed once the wallet runs out is not projected.
         *
         * @param projectedCosts the value
         * @return this builder
         */
        public Builder projectedCosts(List<UsageAmount> projectedCosts) {
            this.projectedCosts = Utils.mutableList(projectedCosts);
            return this;
        }

        /**
         * Adds an item to {@code projected_costs}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addProjectedCostsItem(UsageAmount item) {
            if (this.projectedCosts == null) {
                this.projectedCosts = new ArrayList<>();
            }
            this.projectedCosts.add(item);
            return this;
        }

        /**
         * Beta, on a subscription's current period only: <code>quantity</code> at its pace so far,
         * at the period's end. Sums and counts grow linearly; max, latest, mean and unique counts
         * stay as they are. Absent until an hour and 5% of every usage window have elapsed.
         *
         * @param projectedQuantity the value
         * @return this builder
         */
        public Builder projectedQuantity(BigDecimal projectedQuantity) {
            this.projectedQuantity = projectedQuantity;
            return this;
        }

        /**
         * The usage, aggregated as the metric aggregates.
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
         * The {@code MetricUsage}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public MetricUsage build() {
            Utils.checkRequired(groups, "groups");
            Utils.checkRequired(metric, "metric");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(quantity, "quantity");
            return new MetricUsage(this);
        }
    }

    /**
     * Parse {@code json} as {@code MetricUsage}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static MetricUsage fromJson(String json) {
        return Utils.parse(json, MetricUsage.class);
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
