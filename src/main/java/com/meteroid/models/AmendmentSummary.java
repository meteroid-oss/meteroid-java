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
 * The names of what a scheduled amendment adds and removes.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AmendmentSummary {
    @JsonProperty("added_add_ons")
    private List<String> addedAddOns;

    @JsonProperty("added_charges")
    private List<String> addedCharges;

    @JsonProperty("removed_add_ons")
    private List<String> removedAddOns;

    @JsonProperty("removed_charges")
    private List<String> removedCharges;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AmendmentSummary() {}

    private AmendmentSummary(Builder builder) {
        this.addedAddOns = Utils.copyList(builder.addedAddOns);
        this.addedCharges = Utils.copyList(builder.addedCharges);
        this.removedAddOns = Utils.copyList(builder.removedAddOns);
        this.removedCharges = Utils.copyList(builder.removedCharges);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AmendmentSummary}.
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
        builder.addedAddOns = Utils.mutableList(addedAddOns);
        builder.addedCharges = Utils.mutableList(addedCharges);
        builder.removedAddOns = Utils.mutableList(removedAddOns);
        builder.removedCharges = Utils.mutableList(removedCharges);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The names of the add-ons it adds.
     *
     * @return the value, never null
     */
    public List<String> addedAddOns() {
        return Utils.required(addedAddOns, "added_add_ons");
    }

    /**
     * The names of the charges it adds.
     *
     * @return the value, never null
     */
    public List<String> addedCharges() {
        return Utils.required(addedCharges, "added_charges");
    }

    /**
     * The names of the add-ons it removes.
     *
     * @return the value, never null
     */
    public List<String> removedAddOns() {
        return Utils.required(removedAddOns, "removed_add_ons");
    }

    /**
     * The names of the charges it removes.
     *
     * @return the value, never null
     */
    public List<String> removedCharges() {
        return Utils.required(removedCharges, "removed_charges");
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
        AmendmentSummary that = (AmendmentSummary) o;
        return Objects.equals(addedAddOns, that.addedAddOns)
                && Objects.equals(addedCharges, that.addedCharges)
                && Objects.equals(removedAddOns, that.removedAddOns)
                && Objects.equals(removedCharges, that.removedCharges)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                addedAddOns, addedCharges, removedAddOns, removedCharges, additionalProperties);
    }

    @Override
    public String toString() {
        return "AmendmentSummary{"
                + "addedAddOns="
                + addedAddOns
                + ", addedCharges="
                + addedCharges
                + ", removedAddOns="
                + removedAddOns
                + ", removedCharges="
                + removedCharges
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AmendmentSummary}. */
    public static final class Builder {
        private List<String> addedAddOns;
        private List<String> addedCharges;
        private List<String> removedAddOns;
        private List<String> removedCharges;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The names of the add-ons it adds.
         *
         * @param addedAddOns the value
         * @return this builder
         */
        public Builder addedAddOns(List<String> addedAddOns) {
            this.addedAddOns = Utils.mutableList(addedAddOns);
            return this;
        }

        /**
         * Adds an item to {@code added_add_ons}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAddedAddOnsItem(String item) {
            if (this.addedAddOns == null) {
                this.addedAddOns = new ArrayList<>();
            }
            this.addedAddOns.add(item);
            return this;
        }

        /**
         * The names of the charges it adds.
         *
         * @param addedCharges the value
         * @return this builder
         */
        public Builder addedCharges(List<String> addedCharges) {
            this.addedCharges = Utils.mutableList(addedCharges);
            return this;
        }

        /**
         * Adds an item to {@code added_charges}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAddedChargesItem(String item) {
            if (this.addedCharges == null) {
                this.addedCharges = new ArrayList<>();
            }
            this.addedCharges.add(item);
            return this;
        }

        /**
         * The names of the add-ons it removes.
         *
         * @param removedAddOns the value
         * @return this builder
         */
        public Builder removedAddOns(List<String> removedAddOns) {
            this.removedAddOns = Utils.mutableList(removedAddOns);
            return this;
        }

        /**
         * Adds an item to {@code removed_add_ons}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRemovedAddOnsItem(String item) {
            if (this.removedAddOns == null) {
                this.removedAddOns = new ArrayList<>();
            }
            this.removedAddOns.add(item);
            return this;
        }

        /**
         * The names of the charges it removes.
         *
         * @param removedCharges the value
         * @return this builder
         */
        public Builder removedCharges(List<String> removedCharges) {
            this.removedCharges = Utils.mutableList(removedCharges);
            return this;
        }

        /**
         * Adds an item to {@code removed_charges}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRemovedChargesItem(String item) {
            if (this.removedCharges == null) {
                this.removedCharges = new ArrayList<>();
            }
            this.removedCharges.add(item);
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
         * The {@code AmendmentSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AmendmentSummary build() {
            Utils.checkRequired(addedAddOns, "added_add_ons");
            Utils.checkRequired(addedCharges, "added_charges");
            Utils.checkRequired(removedAddOns, "removed_add_ons");
            Utils.checkRequired(removedCharges, "removed_charges");
            return new AmendmentSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code AmendmentSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static AmendmentSummary fromJson(String json) {
        return Utils.parse(json, AmendmentSummary.class);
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
