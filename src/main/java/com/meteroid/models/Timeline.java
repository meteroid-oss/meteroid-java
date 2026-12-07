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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Timeline {
    @JsonProperty("add_ons")
    private List<DatedAddOn> addOns;

    @JsonProperty("discounts")
    private List<DatedDiscount> discounts;

    @JsonProperty("phases")
    private List<Phase> phases;

    @JsonProperty("projection")
    private ProjectionOut projection;

    @JsonProperty("term")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private Term term;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Timeline() {}

    private Timeline(Builder builder) {
        this.addOns = Utils.copyList(builder.addOns);
        this.discounts = Utils.copyList(builder.discounts);
        this.phases = Utils.copyList(builder.phases);
        this.projection = builder.projection;
        this.term = builder.term;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Timeline}.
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
        builder.addOns = Utils.mutableList(addOns);
        builder.discounts = Utils.mutableList(discounts);
        builder.phases = Utils.mutableList(phases);
        builder.projection = projection;
        builder.term = term;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code add_ons} property.
     *
     * @return the value, never null
     */
    public List<DatedAddOn> addOns() {
        return Utils.required(addOns, "add_ons");
    }

    /**
     * The {@code discounts} property.
     *
     * @return the value, never null
     */
    public List<DatedDiscount> discounts() {
        return Utils.required(discounts, "discounts");
    }

    /**
     * In order; a creation's phase at offset 0 included, from the billing start.
     *
     * @return the value, never null
     */
    public List<Phase> phases() {
        return Utils.required(phases, "phases");
    }

    /**
     * The {@code projection} property.
     *
     * @return the value, never null
     */
    public ProjectionOut projection() {
        return Utils.required(projection, "projection");
    }

    /**
     * The {@code term} property.
     *
     * @return the value, empty when null
     */
    public Optional<Term> term() {
        return Optional.ofNullable(term);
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
        Timeline that = (Timeline) o;
        return Objects.equals(addOns, that.addOns)
                && Objects.equals(discounts, that.discounts)
                && Objects.equals(phases, that.phases)
                && Objects.equals(projection, that.projection)
                && Objects.equals(term, that.term)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(addOns, discounts, phases, projection, term, additionalProperties);
    }

    @Override
    public String toString() {
        return "Timeline{"
                + "addOns="
                + addOns
                + ", discounts="
                + discounts
                + ", phases="
                + phases
                + ", projection="
                + projection
                + ", term="
                + term
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Timeline}. */
    public static final class Builder {
        private List<DatedAddOn> addOns;
        private List<DatedDiscount> discounts;
        private List<Phase> phases;
        private ProjectionOut projection;
        private Term term;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code add_ons} property.
         *
         * @param addOns the value
         * @return this builder
         */
        public Builder addOns(List<DatedAddOn> addOns) {
            this.addOns = Utils.mutableList(addOns);
            return this;
        }

        /**
         * Adds an item to {@code add_ons}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAddOnsItem(DatedAddOn item) {
            if (this.addOns == null) {
                this.addOns = new ArrayList<>();
            }
            this.addOns.add(item);
            return this;
        }

        /**
         * The {@code discounts} property.
         *
         * @param discounts the value
         * @return this builder
         */
        public Builder discounts(List<DatedDiscount> discounts) {
            this.discounts = Utils.mutableList(discounts);
            return this;
        }

        /**
         * Adds an item to {@code discounts}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDiscountsItem(DatedDiscount item) {
            if (this.discounts == null) {
                this.discounts = new ArrayList<>();
            }
            this.discounts.add(item);
            return this;
        }

        /**
         * In order; a creation's phase at offset 0 included, from the billing start.
         *
         * @param phases the value
         * @return this builder
         */
        public Builder phases(List<Phase> phases) {
            this.phases = Utils.mutableList(phases);
            return this;
        }

        /**
         * Adds an item to {@code phases}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPhasesItem(Phase item) {
            if (this.phases == null) {
                this.phases = new ArrayList<>();
            }
            this.phases.add(item);
            return this;
        }

        /**
         * The {@code projection} property.
         *
         * @param projection the value
         * @return this builder
         */
        public Builder projection(ProjectionOut projection) {
            this.projection = projection;
            return this;
        }

        /**
         * The {@code term} property.
         *
         * @param term the value
         * @return this builder
         */
        public Builder term(Term term) {
            this.term = term;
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
         * The {@code Timeline}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Timeline build() {
            Utils.checkRequired(addOns, "add_ons");
            Utils.checkRequired(discounts, "discounts");
            Utils.checkRequired(phases, "phases");
            Utils.checkRequired(projection, "projection");
            return new Timeline(this);
        }
    }

    /**
     * Parse {@code json} as {@code Timeline}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static Timeline fromJson(String json) {
        return Utils.parse(json, Timeline.class);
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
