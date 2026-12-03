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
import com.meteroid.internal.JsonField;
import com.meteroid.internal.Utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A limit's policy. A limit counted by your app never resets and is <code>DENY_NEW</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class FeaturePolicy {
    @JsonProperty("at_limit")
    private PolicyAtLimit atLimit;

    @JsonProperty("grace_pct")
    private Integer gracePct;

    @JsonProperty("period")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PolicyPeriod> period = JsonField.missing();

    @JsonProperty("resets")
    private PolicyResets resets;

    @JsonProperty("thresholds")
    private List<Integer> thresholds;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FeaturePolicy() {}

    private FeaturePolicy(Builder builder) {
        this.atLimit = builder.atLimit;
        this.gracePct = builder.gracePct;
        this.period = builder.period;
        this.resets = builder.resets;
        this.thresholds = Utils.copyList(builder.thresholds);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FeaturePolicy}.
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
        builder.gracePct = gracePct;
        builder.period = period;
        builder.resets = resets;
        builder.thresholds = Utils.mutableList(thresholds);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code at_limit} property.
     *
     * @return the value, never null
     */
    public PolicyAtLimit atLimit() {
        return Utils.required(atLimit, "at_limit");
    }

    /**
     * The {@code grace_pct} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> gracePct() {
        return Optional.ofNullable(gracePct);
    }

    /**
     * <code>CALENDAR</code>, <code>FIXED</code> and <code>SLIDING</code> only.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PolicyPeriod> period() {
        return period.asOptional();
    }

    /**
     * The {@code resets} property.
     *
     * @return the value, never null
     */
    public PolicyResets resets() {
        return Utils.required(resets, "resets");
    }

    /**
     * Percents of the limit at which an alert is sent, ascending.
     *
     * @return the value, empty when unset
     */
    public Optional<List<Integer>> thresholds() {
        return Optional.ofNullable(thresholds);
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
        FeaturePolicy that = (FeaturePolicy) o;
        return Objects.equals(atLimit, that.atLimit)
                && Objects.equals(gracePct, that.gracePct)
                && Objects.equals(period, that.period)
                && Objects.equals(resets, that.resets)
                && Objects.equals(thresholds, that.thresholds)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(atLimit, gracePct, period, resets, thresholds, additionalProperties);
    }

    @Override
    public String toString() {
        return "FeaturePolicy{"
                + "atLimit="
                + atLimit
                + ", gracePct="
                + gracePct
                + ", period="
                + period
                + ", resets="
                + resets
                + ", thresholds="
                + thresholds
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FeaturePolicy}. */
    public static final class Builder {
        private PolicyAtLimit atLimit;
        private Integer gracePct;
        private JsonField<PolicyPeriod> period = JsonField.missing();
        private PolicyResets resets;
        private List<Integer> thresholds;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code at_limit} property.
         *
         * @param atLimit the value
         * @return this builder
         */
        public Builder atLimit(PolicyAtLimit atLimit) {
            this.atLimit = atLimit;
            return this;
        }

        /**
         * The {@code grace_pct} property.
         *
         * @param gracePct the value
         * @return this builder
         */
        public Builder gracePct(Integer gracePct) {
            this.gracePct = gracePct;
            return this;
        }

        /**
         * <code>CALENDAR</code>, <code>FIXED</code> and <code>SLIDING</code> only.
         *
         * @param period the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder period(PolicyPeriod period) {
            this.period = JsonField.ofNullable(period);
            return this;
        }

        /**
         * The {@code resets} property.
         *
         * @param resets the value
         * @return this builder
         */
        public Builder resets(PolicyResets resets) {
            this.resets = resets;
            return this;
        }

        /**
         * Percents of the limit at which an alert is sent, ascending.
         *
         * @param thresholds the value
         * @return this builder
         */
        public Builder thresholds(List<Integer> thresholds) {
            this.thresholds = Utils.mutableList(thresholds);
            return this;
        }

        /**
         * Adds an item to {@code thresholds}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addThresholdsItem(Integer item) {
            if (this.thresholds == null) {
                this.thresholds = new ArrayList<>();
            }
            this.thresholds.add(item);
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
         * The {@code FeaturePolicy}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FeaturePolicy build() {
            Utils.checkRequired(atLimit, "at_limit");
            Utils.checkRequired(resets, "resets");
            return new FeaturePolicy(this);
        }
    }

    /**
     * Parse {@code json} as {@code FeaturePolicy}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static FeaturePolicy fromJson(String json) {
        return Utils.parse(json, FeaturePolicy.class);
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
