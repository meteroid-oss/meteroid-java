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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A limit on usage.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class LimitFeature {
    @JsonProperty("counted_by")
    private LimitCountedBy countedBy;

    @JsonProperty("credit_unit")
    private String creditUnit;

    @JsonProperty("metric")
    private String metric;

    @JsonProperty("per_unit_of")
    private String perUnitOf;

    @JsonProperty("policy")
    private Policy policy;

    @JsonProperty("type")
    private String type = "limit";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LimitFeature() {}

    private LimitFeature(Builder builder) {
        this.countedBy = builder.countedBy;
        this.creditUnit = builder.creditUnit;
        this.metric = builder.metric;
        this.perUnitOf = builder.perUnitOf;
        this.policy = builder.policy;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LimitFeature}.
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
        builder.countedBy = countedBy;
        builder.creditUnit = creditUnit;
        builder.metric = metric;
        builder.perUnitOf = perUnitOf;
        builder.policy = policy;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code counted_by} property.
     *
     * @return the value, never null
     */
    public LimitCountedBy countedBy() {
        return Utils.required(countedBy, "counted_by");
    }

    /**
     * <code>credits</code> only: the credit unit whose balance is the limit, by code (id or code on
     * input).
     *
     * @return the value, empty when unset
     */
    public Optional<String> creditUnit() {
        return Optional.ofNullable(creditUnit);
    }

    /**
     * <code>events</code> only: the metric counted, by code (id or code on input).
     *
     * @return the value, empty when unset
     */
    public Optional<String> metric() {
        return Optional.ofNullable(metric);
    }

    /**
     * A managed quantity, by code (id or code on input): the limit is then per unit a subscription
     * holds ("5 projects per seat"), as an add-on's rows count per instance.
     *
     * @return the value, empty when unset
     */
    public Optional<String> perUnitOf() {
        return Optional.ofNullable(perUnitOf);
    }

    /**
     * Always read; on create, left out: <code>{resets: billing_cycle, at_limit: deny}</code> from
     * events, <code>{resets: never, at_limit: deny_new}</code> by the app and from credits (<code>
     * allow_and_bill</code> from credits outside the Enterprise edition). From credits, <code>
     * at_limit</code> is <code>deny_new</code> (deny access at zero, Enterprise edition: <code>
     * credit_deny_needs_enterprise</code> otherwise) or <code>allow_and_bill</code> (allow overage:
     * usage priced in the unit is invoiced past zero); the features counted from one credit unit
     * make the same choice (<code>credit_rule_disagreement</code> otherwise).
     *
     * @return the value, empty when unset
     */
    public Optional<Policy> policy() {
        return Optional.ofNullable(policy);
    }

    /**
     * <code>limit</code>: names this variant of <code>FeatureType</code>.
     *
     * @return the value, never null
     */
    public String type() {
        return Utils.required(type, "type");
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
        LimitFeature that = (LimitFeature) o;
        return Objects.equals(countedBy, that.countedBy)
                && Objects.equals(creditUnit, that.creditUnit)
                && Objects.equals(metric, that.metric)
                && Objects.equals(perUnitOf, that.perUnitOf)
                && Objects.equals(policy, that.policy)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                countedBy, creditUnit, metric, perUnitOf, policy, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "LimitFeature{"
                + "countedBy="
                + countedBy
                + ", creditUnit="
                + creditUnit
                + ", metric="
                + metric
                + ", perUnitOf="
                + perUnitOf
                + ", policy="
                + policy
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LimitFeature}. */
    public static final class Builder {
        private LimitCountedBy countedBy;
        private String creditUnit;
        private String metric;
        private String perUnitOf;
        private Policy policy;
        private String type = "limit";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code counted_by} property.
         *
         * @param countedBy the value
         * @return this builder
         */
        public Builder countedBy(LimitCountedBy countedBy) {
            this.countedBy = countedBy;
            return this;
        }

        /**
         * The {@code counted_by} property.
         *
         * @param countedBy the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder countedBy(String countedBy) {
            return countedBy(LimitCountedBy.of(countedBy));
        }

        /**
         * <code>credits</code> only: the credit unit whose balance is the limit, by code (id or
         * code on input).
         *
         * @param creditUnit the value
         * @return this builder
         */
        public Builder creditUnit(String creditUnit) {
            this.creditUnit = creditUnit;
            return this;
        }

        /**
         * <code>events</code> only: the metric counted, by code (id or code on input).
         *
         * @param metric the value
         * @return this builder
         */
        public Builder metric(String metric) {
            this.metric = metric;
            return this;
        }

        /**
         * A managed quantity, by code (id or code on input): the limit is then per unit a
         * subscription holds ("5 projects per seat"), as an add-on's rows count per instance.
         *
         * @param perUnitOf the value
         * @return this builder
         */
        public Builder perUnitOf(String perUnitOf) {
            this.perUnitOf = perUnitOf;
            return this;
        }

        /**
         * Always read; on create, left out: <code>{resets: billing_cycle, at_limit: deny}</code>
         * from events, <code>{resets: never, at_limit: deny_new}</code> by the app and from credits
         * (<code>allow_and_bill</code> from credits outside the Enterprise edition). From credits,
         * <code>at_limit</code> is <code>deny_new</code> (deny access at zero, Enterprise edition:
         * <code>credit_deny_needs_enterprise</code> otherwise) or <code>allow_and_bill</code>
         * (allow overage: usage priced in the unit is invoiced past zero); the features counted
         * from one credit unit make the same choice (<code>credit_rule_disagreement</code>
         * otherwise).
         *
         * @param policy the value
         * @return this builder
         */
        public Builder policy(Policy policy) {
            this.policy = policy;
            return this;
        }

        /**
         * <code>limit</code>: names this variant of <code>FeatureType</code>.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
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
         * The {@code LimitFeature}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LimitFeature build() {
            Utils.checkRequired(countedBy, "counted_by");
            Utils.checkRequired(type, "type");
            return new LimitFeature(this);
        }
    }

    /**
     * Parse {@code json} as {@code LimitFeature}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static LimitFeature fromJson(String json) {
        return Utils.parse(json, LimitFeature.class);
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
