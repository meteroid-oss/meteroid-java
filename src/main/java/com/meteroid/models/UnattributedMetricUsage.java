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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * A stretch of a metric's usage no subscription bills.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UnattributedMetricUsage {
    @JsonProperty("from")
    private OffsetDateTime from;

    @JsonProperty("metric")
    private MetricRef metric;

    @JsonProperty("name")
    private String name;

    @JsonProperty("quantity")
    private BigDecimal quantity;

    @JsonProperty("subscriptions")
    private List<SubscriptionRef> subscriptions;

    @JsonProperty("to")
    private OffsetDateTime to;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UnattributedMetricUsage() {}

    private UnattributedMetricUsage(Builder builder) {
        this.from = builder.from;
        this.metric = builder.metric;
        this.name = builder.name;
        this.quantity = builder.quantity;
        this.subscriptions = Utils.copyList(builder.subscriptions);
        this.to = builder.to;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UnattributedMetricUsage}.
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
        builder.from = from;
        builder.metric = metric;
        builder.name = name;
        builder.quantity = quantity;
        builder.subscriptions = Utils.mutableList(subscriptions);
        builder.to = to;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The stretch's start, inclusive.
     *
     * @return the value, never null
     */
    public OffsetDateTime from() {
        return Utils.required(from, "from");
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
     * The usage no subscription bills, aggregated as the metric aggregates.
     *
     * @return the value, never null
     */
    public BigDecimal quantity() {
        return Utils.required(quantity, "quantity");
    }

    /**
     * The subscriptions for a resource pricing the metric then, none of whose resources the usage
     * is attributed to.
     *
     * @return the value, never null
     */
    public List<SubscriptionRef> subscriptions() {
        return Utils.required(subscriptions, "subscriptions");
    }

    /**
     * The stretch's end, exclusive.
     *
     * @return the value, never null
     */
    public OffsetDateTime to() {
        return Utils.required(to, "to");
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
        UnattributedMetricUsage that = (UnattributedMetricUsage) o;
        return Objects.equals(from, that.from)
                && Objects.equals(metric, that.metric)
                && Objects.equals(name, that.name)
                && Objects.equals(quantity, that.quantity)
                && Objects.equals(subscriptions, that.subscriptions)
                && Objects.equals(to, that.to)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(from, metric, name, quantity, subscriptions, to, additionalProperties);
    }

    @Override
    public String toString() {
        return "UnattributedMetricUsage{"
                + "from="
                + from
                + ", metric="
                + metric
                + ", name="
                + name
                + ", quantity="
                + quantity
                + ", subscriptions="
                + subscriptions
                + ", to="
                + to
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UnattributedMetricUsage}. */
    public static final class Builder {
        private OffsetDateTime from;
        private MetricRef metric;
        private String name;
        private BigDecimal quantity;
        private List<SubscriptionRef> subscriptions;
        private OffsetDateTime to;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The stretch's start, inclusive.
         *
         * @param from the value
         * @return this builder
         */
        public Builder from(OffsetDateTime from) {
            this.from = from;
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
         * The usage no subscription bills, aggregated as the metric aggregates.
         *
         * @param quantity the value
         * @return this builder
         */
        public Builder quantity(BigDecimal quantity) {
            this.quantity = quantity;
            return this;
        }

        /**
         * The subscriptions for a resource pricing the metric then, none of whose resources the
         * usage is attributed to.
         *
         * @param subscriptions the value
         * @return this builder
         */
        public Builder subscriptions(List<SubscriptionRef> subscriptions) {
            this.subscriptions = Utils.mutableList(subscriptions);
            return this;
        }

        /**
         * Adds an item to {@code subscriptions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSubscriptionsItem(SubscriptionRef item) {
            if (this.subscriptions == null) {
                this.subscriptions = new ArrayList<>();
            }
            this.subscriptions.add(item);
            return this;
        }

        /**
         * The stretch's end, exclusive.
         *
         * @param to the value
         * @return this builder
         */
        public Builder to(OffsetDateTime to) {
            this.to = to;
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
         * The {@code UnattributedMetricUsage}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UnattributedMetricUsage build() {
            Utils.checkRequired(from, "from");
            Utils.checkRequired(metric, "metric");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(quantity, "quantity");
            Utils.checkRequired(subscriptions, "subscriptions");
            Utils.checkRequired(to, "to");
            return new UnattributedMetricUsage(this);
        }
    }

    /**
     * Parse {@code json} as {@code UnattributedMetricUsage}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static UnattributedMetricUsage fromJson(String json) {
        return Utils.parse(json, UnattributedMetricUsage.class);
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
