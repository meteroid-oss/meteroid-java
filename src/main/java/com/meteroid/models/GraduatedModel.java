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
 * Each unit priced by the tier it falls in.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class GraduatedModel {
    @JsonProperty("tiers")
    private List<Tier> tiers;

    @JsonProperty("type")
    private String type = "graduated";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private GraduatedModel() {}

    private GraduatedModel(Builder builder) {
        this.tiers = Utils.copyList(builder.tiers);
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code GraduatedModel}.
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
        builder.tiers = Utils.mutableList(tiers);
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * 1 to 100 tiers, the first starting at unit 0, ascending.
     *
     * @return the value, never null
     */
    public List<Tier> tiers() {
        return Utils.required(tiers, "tiers");
    }

    /**
     * <code>graduated</code>: names this variant of <code>PriceModel</code>.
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
        GraduatedModel that = (GraduatedModel) o;
        return Objects.equals(tiers, that.tiers)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tiers, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "GraduatedModel{"
                + "tiers="
                + tiers
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link GraduatedModel}. */
    public static final class Builder {
        private List<Tier> tiers;
        private String type = "graduated";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * 1 to 100 tiers, the first starting at unit 0, ascending.
         *
         * @param tiers the value
         * @return this builder
         */
        public Builder tiers(List<Tier> tiers) {
            this.tiers = Utils.mutableList(tiers);
            return this;
        }

        /**
         * Adds an item to {@code tiers}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTiersItem(Tier item) {
            if (this.tiers == null) {
                this.tiers = new ArrayList<>();
            }
            this.tiers.add(item);
            return this;
        }

        /**
         * <code>graduated</code>: names this variant of <code>PriceModel</code>.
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
         * The {@code GraduatedModel}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public GraduatedModel build() {
            Utils.checkRequired(tiers, "tiers");
            Utils.checkRequired(type, "type");
            return new GraduatedModel(this);
        }
    }

    /**
     * Parse {@code json} as {@code GraduatedModel}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static GraduatedModel fromJson(String json) {
        return Utils.parse(json, GraduatedModel.class);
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
