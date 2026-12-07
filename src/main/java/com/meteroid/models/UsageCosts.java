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
 * A metric's usage and cost per bucket over <code>[from, to)</code>, cut at UTC boundaries, within
 * the billing periods pricing it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UsageCosts {
    @JsonProperty("buckets")
    private List<CostBucket> buckets;

    @JsonProperty("from")
    private OffsetDateTime from;

    @JsonProperty("granularity")
    private Granularity granularity;

    @JsonProperty("metric")
    private MetricRef metric;

    @JsonProperty("to")
    private OffsetDateTime to;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UsageCosts() {}

    private UsageCosts(Builder builder) {
        this.buckets = Utils.copyList(builder.buckets);
        this.from = builder.from;
        this.granularity = builder.granularity;
        this.metric = builder.metric;
        this.to = builder.to;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UsageCosts}.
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
        builder.buckets = Utils.mutableList(buckets);
        builder.from = from;
        builder.granularity = granularity;
        builder.metric = metric;
        builder.to = to;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The buckets, oldest first.
     *
     * @return the value, never null
     */
    public List<CostBucket> buckets() {
        return Utils.required(buckets, "buckets");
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
     * How long each bucket is.
     *
     * @return the value, never null
     */
    public Granularity granularity() {
        return Utils.required(granularity, "granularity");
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
     * The end, exclusive.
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
        UsageCosts that = (UsageCosts) o;
        return Objects.equals(buckets, that.buckets)
                && Objects.equals(from, that.from)
                && Objects.equals(granularity, that.granularity)
                && Objects.equals(metric, that.metric)
                && Objects.equals(to, that.to)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(buckets, from, granularity, metric, to, additionalProperties);
    }

    @Override
    public String toString() {
        return "UsageCosts{"
                + "buckets="
                + buckets
                + ", from="
                + from
                + ", granularity="
                + granularity
                + ", metric="
                + metric
                + ", to="
                + to
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UsageCosts}. */
    public static final class Builder {
        private List<CostBucket> buckets;
        private OffsetDateTime from;
        private Granularity granularity;
        private MetricRef metric;
        private OffsetDateTime to;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The buckets, oldest first.
         *
         * @param buckets the value
         * @return this builder
         */
        public Builder buckets(List<CostBucket> buckets) {
            this.buckets = Utils.mutableList(buckets);
            return this;
        }

        /**
         * Adds an item to {@code buckets}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addBucketsItem(CostBucket item) {
            if (this.buckets == null) {
                this.buckets = new ArrayList<>();
            }
            this.buckets.add(item);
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
         * How long each bucket is.
         *
         * @param granularity the value
         * @return this builder
         */
        public Builder granularity(Granularity granularity) {
            this.granularity = granularity;
            return this;
        }

        /**
         * How long each bucket is.
         *
         * @param granularity the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder granularity(String granularity) {
            return granularity(Granularity.of(granularity));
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
         * The {@code UsageCosts}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UsageCosts build() {
            Utils.checkRequired(buckets, "buckets");
            Utils.checkRequired(from, "from");
            Utils.checkRequired(granularity, "granularity");
            Utils.checkRequired(metric, "metric");
            Utils.checkRequired(to, "to");
            return new UsageCosts(this);
        }
    }

    /**
     * Parse {@code json} as {@code UsageCosts}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static UsageCosts fromJson(String json) {
        return Utils.parse(json, UsageCosts.class);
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
