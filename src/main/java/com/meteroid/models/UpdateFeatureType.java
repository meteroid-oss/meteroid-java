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
 * A merge patch of the type's fields that change; the others, sent, must read as they are.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateFeatureType {
    @JsonProperty("counted_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<LimitCountedBy> countedBy = JsonField.missing();

    @JsonProperty("credit_unit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> creditUnit = JsonField.missing();

    @JsonProperty("higher_is_better")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> higherIsBetter = JsonField.missing();

    @JsonProperty("metric")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> metric = JsonField.missing();

    @JsonProperty("options")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> options = JsonField.missing();

    @JsonProperty("ordered")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> ordered = JsonField.missing();

    @JsonProperty("per_unit_of")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> perUnitOf = JsonField.missing();

    @JsonProperty("policy")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Policy> policy = JsonField.missing();

    @JsonProperty("type")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<FeatureKind> type = JsonField.missing();

    @JsonProperty("value_type")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<FeatureValueType> valueType = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateFeatureType() {}

    private UpdateFeatureType(Builder builder) {
        this.countedBy = builder.countedBy;
        this.creditUnit = builder.creditUnit;
        this.higherIsBetter = builder.higherIsBetter;
        this.metric = builder.metric;
        this.options = builder.options.map(Utils::copyList);
        this.ordered = builder.ordered;
        this.perUnitOf = builder.perUnitOf;
        this.policy = builder.policy;
        this.type = builder.type;
        this.valueType = builder.valueType;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateFeatureType}.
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
        builder.higherIsBetter = higherIsBetter;
        builder.metric = metric;
        builder.options = options.map(Utils::mutableList);
        builder.ordered = ordered;
        builder.perUnitOf = perUnitOf;
        builder.policy = policy;
        builder.type = type;
        builder.valueType = valueType;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Fixed.
     *
     * @return the value, empty when unset or null
     */
    public Optional<LimitCountedBy> countedBy() {
        return countedBy.asOptional();
    }

    /**
     * Fixed.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> creditUnit() {
        return creditUnit.asOptional();
    }

    /**
     * The {@code higher_is_better} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> higherIsBetter() {
        return higherIsBetter.asOptional();
    }

    /**
     * Fixed.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> metric() {
        return metric.asOptional();
    }

    /**
     * The {@code options} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> options() {
        return options.asOptional();
    }

    /**
     * The {@code ordered} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> ordered() {
        return ordered.asOptional();
    }

    /**
     * <code>null</code>: per subscription again.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> perUnitOf() {
        return perUnitOf.asOptional();
    }

    /**
     * The {@code policy} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Policy> policy() {
        return policy.asOptional();
    }

    /**
     * Fixed.
     *
     * @return the value, empty when unset or null
     */
    public Optional<FeatureKind> type() {
        return type.asOptional();
    }

    /**
     * Fixed.
     *
     * @return the value, empty when unset or null
     */
    public Optional<FeatureValueType> valueType() {
        return valueType.asOptional();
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
        UpdateFeatureType that = (UpdateFeatureType) o;
        return Objects.equals(countedBy, that.countedBy)
                && Objects.equals(creditUnit, that.creditUnit)
                && Objects.equals(higherIsBetter, that.higherIsBetter)
                && Objects.equals(metric, that.metric)
                && Objects.equals(options, that.options)
                && Objects.equals(ordered, that.ordered)
                && Objects.equals(perUnitOf, that.perUnitOf)
                && Objects.equals(policy, that.policy)
                && Objects.equals(type, that.type)
                && Objects.equals(valueType, that.valueType)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                countedBy,
                creditUnit,
                higherIsBetter,
                metric,
                options,
                ordered,
                perUnitOf,
                policy,
                type,
                valueType,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateFeatureType{"
                + "countedBy="
                + countedBy
                + ", creditUnit="
                + creditUnit
                + ", higherIsBetter="
                + higherIsBetter
                + ", metric="
                + metric
                + ", options="
                + options
                + ", ordered="
                + ordered
                + ", perUnitOf="
                + perUnitOf
                + ", policy="
                + policy
                + ", type="
                + type
                + ", valueType="
                + valueType
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateFeatureType}. */
    public static final class Builder {
        private JsonField<LimitCountedBy> countedBy = JsonField.missing();
        private JsonField<String> creditUnit = JsonField.missing();
        private JsonField<Boolean> higherIsBetter = JsonField.missing();
        private JsonField<String> metric = JsonField.missing();
        private JsonField<List<String>> options = JsonField.missing();
        private JsonField<Boolean> ordered = JsonField.missing();
        private JsonField<String> perUnitOf = JsonField.missing();
        private JsonField<Policy> policy = JsonField.missing();
        private JsonField<FeatureKind> type = JsonField.missing();
        private JsonField<FeatureValueType> valueType = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Fixed.
         *
         * @param countedBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder countedBy(LimitCountedBy countedBy) {
            this.countedBy = JsonField.ofNullable(countedBy);
            return this;
        }

        /**
         * Fixed.
         *
         * @param creditUnit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder creditUnit(String creditUnit) {
            this.creditUnit = JsonField.ofNullable(creditUnit);
            return this;
        }

        /**
         * The {@code higher_is_better} property.
         *
         * @param higherIsBetter the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder higherIsBetter(Boolean higherIsBetter) {
            this.higherIsBetter = JsonField.ofNullable(higherIsBetter);
            return this;
        }

        /**
         * Fixed.
         *
         * @param metric the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder metric(String metric) {
            this.metric = JsonField.ofNullable(metric);
            return this;
        }

        /**
         * The {@code options} property.
         *
         * @param options the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder options(List<String> options) {
            this.options = JsonField.ofNullable(Utils.mutableList(options));
            return this;
        }

        /**
         * Adds an item to {@code options}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addOptionsItem(String item) {
            List<String> items = this.options.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.options = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code ordered} property.
         *
         * @param ordered the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ordered(Boolean ordered) {
            this.ordered = JsonField.ofNullable(ordered);
            return this;
        }

        /**
         * <code>null</code>: per subscription again.
         *
         * @param perUnitOf the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder perUnitOf(String perUnitOf) {
            this.perUnitOf = JsonField.ofNullable(perUnitOf);
            return this;
        }

        /**
         * The {@code policy} property.
         *
         * @param policy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder policy(Policy policy) {
            this.policy = JsonField.ofNullable(policy);
            return this;
        }

        /**
         * Fixed.
         *
         * @param type the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder type(FeatureKind type) {
            this.type = JsonField.ofNullable(type);
            return this;
        }

        /**
         * Fixed.
         *
         * @param valueType the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder valueType(FeatureValueType valueType) {
            this.valueType = JsonField.ofNullable(valueType);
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
         * The {@code UpdateFeatureType}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateFeatureType build() {
            return new UpdateFeatureType(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateFeatureType}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static UpdateFeatureType fromJson(String json) {
        return Utils.parse(json, UpdateFeatureType.class);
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
