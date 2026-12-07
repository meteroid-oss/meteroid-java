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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A value: a number, a text, one of a select's options, or any JSON.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ValueFeature {
    @JsonProperty("higher_is_better")
    private Boolean higherIsBetter;

    @JsonProperty("options")
    private List<String> options;

    @JsonProperty("ordered")
    private Boolean ordered;

    @JsonProperty("type")
    private String type = "value";

    @JsonProperty("value_type")
    private FeatureValueType valueType;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ValueFeature() {}

    private ValueFeature(Builder builder) {
        this.higherIsBetter = builder.higherIsBetter;
        this.options = Utils.copyList(builder.options);
        this.ordered = builder.ordered;
        this.type = builder.type;
        this.valueType = builder.valueType;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ValueFeature}.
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
        builder.higherIsBetter = higherIsBetter;
        builder.options = Utils.mutableList(options);
        builder.ordered = ordered;
        builder.type = type;
        builder.valueType = valueType;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * A number's direction: a higher one is the better grant (true by default).
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> higherIsBetter() {
        return Optional.ofNullable(higherIsBetter);
    }

    /**
     * A select's options, distinct; one a row still holds cannot be removed.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> options() {
        return Optional.ofNullable(options);
    }

    /**
     * A select's options rank its grants, the last the best (false by default).
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> ordered() {
        return Optional.ofNullable(ordered);
    }

    /**
     * <code>value</code>: names this variant of <code>FeatureType</code>.
     *
     * @return the value, never null
     */
    public String type() {
        return Utils.required(type, "type");
    }

    /**
     * The {@code value_type} property.
     *
     * @return the value, never null
     */
    public FeatureValueType valueType() {
        return Utils.required(valueType, "value_type");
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
        ValueFeature that = (ValueFeature) o;
        return Objects.equals(higherIsBetter, that.higherIsBetter)
                && Objects.equals(options, that.options)
                && Objects.equals(ordered, that.ordered)
                && Objects.equals(type, that.type)
                && Objects.equals(valueType, that.valueType)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                higherIsBetter, options, ordered, type, valueType, additionalProperties);
    }

    @Override
    public String toString() {
        return "ValueFeature{"
                + "higherIsBetter="
                + higherIsBetter
                + ", options="
                + options
                + ", ordered="
                + ordered
                + ", type="
                + type
                + ", valueType="
                + valueType
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ValueFeature}. */
    public static final class Builder {
        private Boolean higherIsBetter;
        private List<String> options;
        private Boolean ordered;
        private String type = "value";
        private FeatureValueType valueType;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * A number's direction: a higher one is the better grant (true by default).
         *
         * @param higherIsBetter the value
         * @return this builder
         */
        public Builder higherIsBetter(Boolean higherIsBetter) {
            this.higherIsBetter = higherIsBetter;
            return this;
        }

        /**
         * A select's options, distinct; one a row still holds cannot be removed.
         *
         * @param options the value
         * @return this builder
         */
        public Builder options(List<String> options) {
            this.options = Utils.mutableList(options);
            return this;
        }

        /**
         * Adds an item to {@code options}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addOptionsItem(String item) {
            if (this.options == null) {
                this.options = new ArrayList<>();
            }
            this.options.add(item);
            return this;
        }

        /**
         * A select's options rank its grants, the last the best (false by default).
         *
         * @param ordered the value
         * @return this builder
         */
        public Builder ordered(Boolean ordered) {
            this.ordered = ordered;
            return this;
        }

        /**
         * <code>value</code>: names this variant of <code>FeatureType</code>.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        /**
         * The {@code value_type} property.
         *
         * @param valueType the value
         * @return this builder
         */
        public Builder valueType(FeatureValueType valueType) {
            this.valueType = valueType;
            return this;
        }

        /**
         * The {@code value_type} property.
         *
         * @param valueType the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder valueType(String valueType) {
            return valueType(FeatureValueType.of(valueType));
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
         * The {@code ValueFeature}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ValueFeature build() {
            Utils.checkRequired(type, "type");
            Utils.checkRequired(valueType, "value_type");
            return new ValueFeature(this);
        }
    }

    /**
     * Parse {@code json} as {@code ValueFeature}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static ValueFeature fromJson(String json) {
        return Utils.parse(json, ValueFeature.class);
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
