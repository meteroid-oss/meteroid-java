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
 * What a <code>VALUE</code> feature holds.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class FeatureValueSpec {
    @JsonProperty("higher_is_better")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> higherIsBetter = JsonField.missing();

    @JsonProperty("options")
    private List<String> options;

    @JsonProperty("ordered")
    private Boolean ordered;

    @JsonProperty("type")
    private FeatureValueType type;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FeatureValueSpec() {}

    private FeatureValueSpec(Builder builder) {
        this.higherIsBetter = builder.higherIsBetter;
        this.options = Utils.copyList(builder.options);
        this.ordered = builder.ordered;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FeatureValueSpec}.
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
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Numbers: which way is better, for Raise to and Cap at.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> higherIsBetter() {
        return higherIsBetter.asOptional();
    }

    /**
     * Select: the allowed values, worst first when <code>ordered</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> options() {
        return Optional.ofNullable(options);
    }

    /**
     * The {@code ordered} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> ordered() {
        return Optional.ofNullable(ordered);
    }

    /**
     * The {@code type} property.
     *
     * @return the value, never null
     */
    public FeatureValueType type() {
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
        FeatureValueSpec that = (FeatureValueSpec) o;
        return Objects.equals(higherIsBetter, that.higherIsBetter)
                && Objects.equals(options, that.options)
                && Objects.equals(ordered, that.ordered)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(higherIsBetter, options, ordered, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "FeatureValueSpec{"
                + "higherIsBetter="
                + higherIsBetter
                + ", options="
                + options
                + ", ordered="
                + ordered
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FeatureValueSpec}. */
    public static final class Builder {
        private JsonField<Boolean> higherIsBetter = JsonField.missing();
        private List<String> options;
        private Boolean ordered;
        private FeatureValueType type;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Numbers: which way is better, for Raise to and Cap at.
         *
         * @param higherIsBetter the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder higherIsBetter(Boolean higherIsBetter) {
            this.higherIsBetter = JsonField.ofNullable(higherIsBetter);
            return this;
        }

        /**
         * Select: the allowed values, worst first when <code>ordered</code>.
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
         * The {@code ordered} property.
         *
         * @param ordered the value
         * @return this builder
         */
        public Builder ordered(Boolean ordered) {
            this.ordered = ordered;
            return this;
        }

        /**
         * The {@code type} property.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(FeatureValueType type) {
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
         * The {@code FeatureValueSpec}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FeatureValueSpec build() {
            Utils.checkRequired(type, "type");
            return new FeatureValueSpec(this);
        }
    }

    /**
     * Parse {@code json} as {@code FeatureValueSpec}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static FeatureValueSpec fromJson(String json) {
        return Utils.parse(json, FeatureValueSpec.class);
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
