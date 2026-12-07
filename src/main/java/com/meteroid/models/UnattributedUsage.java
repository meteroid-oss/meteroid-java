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
 * A customer's usage over <code>[from, to)</code> that no subscription bills.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UnattributedUsage {
    @JsonProperty("from")
    private OffsetDateTime from;

    @JsonProperty("metrics")
    private List<UnattributedMetricUsage> metrics;

    @JsonProperty("to")
    private OffsetDateTime to;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UnattributedUsage() {}

    private UnattributedUsage(Builder builder) {
        this.from = builder.from;
        this.metrics = Utils.copyList(builder.metrics);
        this.to = builder.to;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UnattributedUsage}.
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
        builder.metrics = Utils.mutableList(metrics);
        builder.to = to;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * The stretches of usage no subscription bills, by metric.
     *
     * @return the value, never null
     */
    public List<UnattributedMetricUsage> metrics() {
        return Utils.required(metrics, "metrics");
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
        UnattributedUsage that = (UnattributedUsage) o;
        return Objects.equals(from, that.from)
                && Objects.equals(metrics, that.metrics)
                && Objects.equals(to, that.to)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(from, metrics, to, additionalProperties);
    }

    @Override
    public String toString() {
        return "UnattributedUsage{"
                + "from="
                + from
                + ", metrics="
                + metrics
                + ", to="
                + to
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UnattributedUsage}. */
    public static final class Builder {
        private OffsetDateTime from;
        private List<UnattributedMetricUsage> metrics;
        private OffsetDateTime to;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * The stretches of usage no subscription bills, by metric.
         *
         * @param metrics the value
         * @return this builder
         */
        public Builder metrics(List<UnattributedMetricUsage> metrics) {
            this.metrics = Utils.mutableList(metrics);
            return this;
        }

        /**
         * Adds an item to {@code metrics}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addMetricsItem(UnattributedMetricUsage item) {
            if (this.metrics == null) {
                this.metrics = new ArrayList<>();
            }
            this.metrics.add(item);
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
         * The {@code UnattributedUsage}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UnattributedUsage build() {
            Utils.checkRequired(from, "from");
            Utils.checkRequired(metrics, "metrics");
            Utils.checkRequired(to, "to");
            return new UnattributedUsage(this);
        }
    }

    /**
     * Parse {@code json} as {@code UnattributedUsage}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static UnattributedUsage fromJson(String json) {
        return Utils.parse(json, UnattributedUsage.class);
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
