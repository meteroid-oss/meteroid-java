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
 * A merge patch of the scope: a list sent replaces it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CouponAppliesToPatch {
    @JsonProperty("add_ons")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> addOns = JsonField.missing();

    @JsonProperty("plans")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> plans = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CouponAppliesToPatch() {}

    private CouponAppliesToPatch(Builder builder) {
        this.addOns = builder.addOns.map(Utils::copyList);
        this.plans = builder.plans.map(Utils::copyList);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CouponAppliesToPatch}.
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
        builder.addOns = addOns.map(Utils::mutableList);
        builder.plans = plans.map(Utils::mutableList);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The add-ons, by id or code; replaces the list.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> addOns() {
        return addOns.asOptional();
    }

    /**
     * The plans, by id or code; replaces the list.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> plans() {
        return plans.asOptional();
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
        CouponAppliesToPatch that = (CouponAppliesToPatch) o;
        return Objects.equals(addOns, that.addOns)
                && Objects.equals(plans, that.plans)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(addOns, plans, additionalProperties);
    }

    @Override
    public String toString() {
        return "CouponAppliesToPatch{"
                + "addOns="
                + addOns
                + ", plans="
                + plans
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CouponAppliesToPatch}. */
    public static final class Builder {
        private JsonField<List<String>> addOns = JsonField.missing();
        private JsonField<List<String>> plans = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The add-ons, by id or code; replaces the list.
         *
         * @param addOns the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder addOns(List<String> addOns) {
            this.addOns = JsonField.ofNullable(Utils.mutableList(addOns));
            return this;
        }

        /**
         * Adds an item to {@code add_ons}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAddOnsItem(String item) {
            List<String> items = this.addOns.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.addOns = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The plans, by id or code; replaces the list.
         *
         * @param plans the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder plans(List<String> plans) {
            this.plans = JsonField.ofNullable(Utils.mutableList(plans));
            return this;
        }

        /**
         * Adds an item to {@code plans}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPlansItem(String item) {
            List<String> items = this.plans.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.plans = JsonField.ofNullable(items);
            }
            items.add(item);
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
         * The {@code CouponAppliesToPatch}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CouponAppliesToPatch build() {
            return new CouponAppliesToPatch(this);
        }
    }

    /**
     * Parse {@code json} as {@code CouponAppliesToPatch}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CouponAppliesToPatch fromJson(String json) {
        return Utils.parse(json, CouponAppliesToPatch.class);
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
