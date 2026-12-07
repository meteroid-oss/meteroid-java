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
 * How a limit behaves: when its usage resets and what reaching it does. The feature holds it; a
 * <code>set</code> row may give one of its own.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Policy {
    @JsonProperty("at_limit")
    private AtLimit atLimit;

    @JsonProperty("grace_percent")
    private BigDecimal gracePercent;

    @JsonProperty("resets")
    private Reset resets;

    @JsonProperty("threshold_percents")
    private List<String> thresholdPercents;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Policy() {}

    private Policy(Builder builder) {
        this.atLimit = builder.atLimit;
        this.gracePercent = builder.gracePercent;
        this.resets = builder.resets;
        this.thresholdPercents = Utils.copyList(builder.thresholdPercents);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Policy}.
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
        builder.atLimit = atLimit;
        builder.gracePercent = gracePercent;
        builder.resets = resets;
        builder.thresholdPercents = Utils.mutableList(thresholdPercents);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code at_limit} property.
     *
     * @return the value, never null
     */
    public AtLimit atLimit() {
        return Utils.required(atLimit, "at_limit");
    }

    /**
     * <code>deny</code> only: how far past the limit usage is still allowed, a whole percent of the
     * limit (<code>"10"</code>); <code>"0"</code> when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> gracePercent() {
        return Optional.ofNullable(gracePercent);
    }

    /**
     * When the usage counted against the limit starts again from zero. A limit your app counts
     * never resets. <code>billing_cycle</code> follows the subscription; with none, each calendar
     * month.
     *
     * @return the value, never null
     */
    public Reset resets() {
        return Utils.required(resets, "resets");
    }

    /**
     * Whole percents of the limit at which an alert is sent (<code>["80", "100"]</code>), at most
     * 10.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> thresholdPercents() {
        return Optional.ofNullable(thresholdPercents);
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
        Policy that = (Policy) o;
        return Objects.equals(atLimit, that.atLimit)
                && Objects.equals(gracePercent, that.gracePercent)
                && Objects.equals(resets, that.resets)
                && Objects.equals(thresholdPercents, that.thresholdPercents)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(atLimit, gracePercent, resets, thresholdPercents, additionalProperties);
    }

    @Override
    public String toString() {
        return "Policy{"
                + "atLimit="
                + atLimit
                + ", gracePercent="
                + gracePercent
                + ", resets="
                + resets
                + ", thresholdPercents="
                + thresholdPercents
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Policy}. */
    public static final class Builder {
        private AtLimit atLimit;
        private BigDecimal gracePercent;
        private Reset resets;
        private List<String> thresholdPercents;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code at_limit} property.
         *
         * @param atLimit the value
         * @return this builder
         */
        public Builder atLimit(AtLimit atLimit) {
            this.atLimit = atLimit;
            return this;
        }

        /**
         * The {@code at_limit} property.
         *
         * @param atLimit the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder atLimit(String atLimit) {
            return atLimit(AtLimit.of(atLimit));
        }

        /**
         * <code>deny</code> only: how far past the limit usage is still allowed, a whole percent of
         * the limit (<code>"10"</code>); <code>"0"</code> when left out.
         *
         * @param gracePercent the value
         * @return this builder
         */
        public Builder gracePercent(BigDecimal gracePercent) {
            this.gracePercent = gracePercent;
            return this;
        }

        /**
         * When the usage counted against the limit starts again from zero. A limit your app counts
         * never resets. <code>billing_cycle</code> follows the subscription; with none, each
         * calendar month.
         *
         * @param resets the value
         * @return this builder
         */
        public Builder resets(Reset resets) {
            this.resets = resets;
            return this;
        }

        /**
         * Whole percents of the limit at which an alert is sent (<code>["80", "100"]</code>), at
         * most 10.
         *
         * @param thresholdPercents the value
         * @return this builder
         */
        public Builder thresholdPercents(List<String> thresholdPercents) {
            this.thresholdPercents = Utils.mutableList(thresholdPercents);
            return this;
        }

        /**
         * Adds an item to {@code threshold_percents}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addThresholdPercentsItem(String item) {
            if (this.thresholdPercents == null) {
                this.thresholdPercents = new ArrayList<>();
            }
            this.thresholdPercents.add(item);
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
         * The {@code Policy}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Policy build() {
            Utils.checkRequired(atLimit, "at_limit");
            Utils.checkRequired(resets, "resets");
            return new Policy(this);
        }
    }

    /**
     * Parse {@code json} as {@code Policy}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static Policy fromJson(String json) {
        return Utils.parse(json, Policy.class);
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
