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
import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A bucket of usage and what it costs, priced as its invoice line prices it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CostBucket {
    @JsonProperty("cost")
    private UsageAmount cost;

    @JsonProperty("exact")
    private Boolean exact;

    @JsonProperty("group")
    private String group;

    @JsonProperty("quantity")
    private BigDecimal quantity;

    @JsonProperty("start")
    private OffsetDateTime start;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CostBucket() {}

    private CostBucket(Builder builder) {
        this.cost = builder.cost;
        this.exact = builder.exact;
        this.group = builder.group;
        this.quantity = builder.quantity;
        this.start = builder.start;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CostBucket}.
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
        builder.cost = cost;
        builder.exact = exact;
        builder.group = group;
        builder.quantity = quantity;
        builder.start = start;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Rounded to the minor unit, so a period's buckets add up to what it invoices. Absent when the
     * aggregation cannot be priced per bucket.
     *
     * @return the value, empty when unset
     */
    public Optional<UsageAmount> cost() {
        return Optional.ofNullable(cost);
    }

    /**
     * False when the price depends on the whole period's usage (tiers, volume, packages, levels):
     * the cost is then what the bucket adds to the period's price so far.
     *
     * @return the value, never null
     */
    public Boolean exact() {
        return Utils.required(exact, "exact");
    }

    /**
     * The value of <code>group_by</code>; absent when not grouped, or for usage without the
     * property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> group() {
        return Optional.ofNullable(group);
    }

    /**
     * The bucket's usage, aggregated as the metric aggregates.
     *
     * @return the value, never null
     */
    public BigDecimal quantity() {
        return Utils.required(quantity, "quantity");
    }

    /**
     * When the bucket starts; it lasts the read's <code>granularity</code>.
     *
     * @return the value, never null
     */
    public OffsetDateTime start() {
        return Utils.required(start, "start");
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
        CostBucket that = (CostBucket) o;
        return Objects.equals(cost, that.cost)
                && Objects.equals(exact, that.exact)
                && Objects.equals(group, that.group)
                && Objects.equals(quantity, that.quantity)
                && Objects.equals(start, that.start)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cost, exact, group, quantity, start, additionalProperties);
    }

    @Override
    public String toString() {
        return "CostBucket{"
                + "cost="
                + cost
                + ", exact="
                + exact
                + ", group="
                + group
                + ", quantity="
                + quantity
                + ", start="
                + start
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CostBucket}. */
    public static final class Builder {
        private UsageAmount cost;
        private Boolean exact;
        private String group;
        private BigDecimal quantity;
        private OffsetDateTime start;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Rounded to the minor unit, so a period's buckets add up to what it invoices. Absent when
         * the aggregation cannot be priced per bucket.
         *
         * @param cost the value
         * @return this builder
         */
        public Builder cost(UsageAmount cost) {
            this.cost = cost;
            return this;
        }

        /**
         * False when the price depends on the whole period's usage (tiers, volume, packages,
         * levels): the cost is then what the bucket adds to the period's price so far.
         *
         * @param exact the value
         * @return this builder
         */
        public Builder exact(Boolean exact) {
            this.exact = exact;
            return this;
        }

        /**
         * The value of <code>group_by</code>; absent when not grouped, or for usage without the
         * property.
         *
         * @param group the value
         * @return this builder
         */
        public Builder group(String group) {
            this.group = group;
            return this;
        }

        /**
         * The bucket's usage, aggregated as the metric aggregates.
         *
         * @param quantity the value
         * @return this builder
         */
        public Builder quantity(BigDecimal quantity) {
            this.quantity = quantity;
            return this;
        }

        /**
         * When the bucket starts; it lasts the read's <code>granularity</code>.
         *
         * @param start the value
         * @return this builder
         */
        public Builder start(OffsetDateTime start) {
            this.start = start;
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
         * The {@code CostBucket}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CostBucket build() {
            Utils.checkRequired(exact, "exact");
            Utils.checkRequired(quantity, "quantity");
            Utils.checkRequired(start, "start");
            return new CostBucket(this);
        }
    }

    /**
     * Parse {@code json} as {@code CostBucket}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CostBucket fromJson(String json) {
        return Utils.parse(json, CostBucket.class);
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
