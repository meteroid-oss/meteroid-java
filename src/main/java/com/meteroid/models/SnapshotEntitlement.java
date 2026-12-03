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

/**
 * <code>feature</code> and <code>value</code> keep the shape of the earlier list; <code>scope
 * </code> and <code>levels</code> add each level.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SnapshotEntitlement {
    @JsonProperty("feature")
    private FeatureRef feature;

    @JsonProperty("levels")
    private List<SnapshotLevel> levels;

    @JsonProperty("scope")
    private FeatureScope scope;

    @JsonProperty("value")
    private EffectiveEntitlementValue value;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SnapshotEntitlement() {}

    private SnapshotEntitlement(Builder builder) {
        this.feature = builder.feature;
        this.levels = Utils.copyList(builder.levels);
        this.scope = builder.scope;
        this.value = builder.value;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SnapshotEntitlement}.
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
        builder.feature = feature;
        builder.levels = Utils.mutableList(levels);
        builder.scope = scope;
        builder.value = value;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code feature} property.
     *
     * @return the value, never null
     */
    public FeatureRef feature() {
        return Utils.required(feature, "feature");
    }

    /**
     * The {@code levels} property.
     *
     * @return the value, never null
     */
    public List<SnapshotLevel> levels() {
        return Utils.required(levels, "levels");
    }

    /**
     * The {@code scope} property.
     *
     * @return the value, never null
     */
    public FeatureScope scope() {
        return Utils.required(scope, "scope");
    }

    /**
     * The feature's own level's value capped by the others, with its usage: always present.
     *
     * @return the value, never null
     */
    public EffectiveEntitlementValue value() {
        return Utils.required(value, "value");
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
        SnapshotEntitlement that = (SnapshotEntitlement) o;
        return Objects.equals(feature, that.feature)
                && Objects.equals(levels, that.levels)
                && Objects.equals(scope, that.scope)
                && Objects.equals(value, that.value)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(feature, levels, scope, value, additionalProperties);
    }

    @Override
    public String toString() {
        return "SnapshotEntitlement{"
                + "feature="
                + feature
                + ", levels="
                + levels
                + ", scope="
                + scope
                + ", value="
                + value
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SnapshotEntitlement}. */
    public static final class Builder {
        private FeatureRef feature;
        private List<SnapshotLevel> levels;
        private FeatureScope scope;
        private EffectiveEntitlementValue value;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code feature} property.
         *
         * @param feature the value
         * @return this builder
         */
        public Builder feature(FeatureRef feature) {
            this.feature = feature;
            return this;
        }

        /**
         * The {@code levels} property.
         *
         * @param levels the value
         * @return this builder
         */
        public Builder levels(List<SnapshotLevel> levels) {
            this.levels = Utils.mutableList(levels);
            return this;
        }

        /**
         * Adds an item to {@code levels}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLevelsItem(SnapshotLevel item) {
            if (this.levels == null) {
                this.levels = new ArrayList<>();
            }
            this.levels.add(item);
            return this;
        }

        /**
         * The {@code scope} property.
         *
         * @param scope the value
         * @return this builder
         */
        public Builder scope(FeatureScope scope) {
            this.scope = scope;
            return this;
        }

        /**
         * The feature's own level's value capped by the others, with its usage: always present.
         *
         * @param value the value
         * @return this builder
         */
        public Builder value(EffectiveEntitlementValue value) {
            this.value = value;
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
         * The {@code SnapshotEntitlement}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SnapshotEntitlement build() {
            Utils.checkRequired(feature, "feature");
            Utils.checkRequired(levels, "levels");
            Utils.checkRequired(scope, "scope");
            Utils.checkRequired(value, "value");
            return new SnapshotEntitlement(this);
        }
    }

    /**
     * Parse {@code json} as {@code SnapshotEntitlement}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static SnapshotEntitlement fromJson(String json) {
        return Utils.parse(json, SnapshotEntitlement.class);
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
