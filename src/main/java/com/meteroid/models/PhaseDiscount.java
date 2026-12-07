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
public final class PhaseDiscount {
    @JsonProperty("add_ons")
    private List<AddOnRef> addOns;

    @JsonProperty("discount")
    private DiscountValue discount;

    @JsonProperty("months")
    private Integer months;

    @JsonProperty("type")
    private String type = "discount";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PhaseDiscount() {}

    private PhaseDiscount(Builder builder) {
        this.addOns = Utils.copyList(builder.addOns);
        this.discount = builder.discount;
        this.months = builder.months;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PhaseDiscount}.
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
        builder.discount = discount;
        builder.months = months;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Only these add-ons' lines; the whole invoice when empty.
     *
     * @return the value, never null
     */
    public List<AddOnRef> addOns() {
        return Utils.required(addOns, "add_ons");
    }

    /**
     * The {@code discount} property.
     *
     * @return the value, never null
     */
    public DiscountValue discount() {
        return Utils.required(discount, "discount");
    }

    /**
     * Absent: the whole phase.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> months() {
        return Optional.ofNullable(months);
    }

    /**
     * <code>discount</code>: names this variant of <code>PhasePromotion</code>.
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
        PhaseDiscount that = (PhaseDiscount) o;
        return Objects.equals(addOns, that.addOns)
                && Objects.equals(discount, that.discount)
                && Objects.equals(months, that.months)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(addOns, discount, months, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "PhaseDiscount{"
                + "addOns="
                + addOns
                + ", discount="
                + discount
                + ", months="
                + months
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PhaseDiscount}. */
    public static final class Builder {
        private List<AddOnRef> addOns;
        private DiscountValue discount;
        private Integer months;
        private String type = "discount";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Only these add-ons' lines; the whole invoice when empty.
         *
         * @param addOns the value
         * @return this builder
         */
        public Builder addOns(List<AddOnRef> addOns) {
            this.addOns = Utils.mutableList(addOns);
            return this;
        }

        /**
         * Adds an item to {@code add_ons}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAddOnsItem(AddOnRef item) {
            if (this.addOns == null) {
                this.addOns = new ArrayList<>();
            }
            this.addOns.add(item);
            return this;
        }

        /**
         * The {@code discount} property.
         *
         * @param discount the value
         * @return this builder
         */
        public Builder discount(DiscountValue discount) {
            this.discount = discount;
            return this;
        }

        /**
         * Absent: the whole phase.
         *
         * @param months the value
         * @return this builder
         */
        public Builder months(Integer months) {
            this.months = months;
            return this;
        }

        /**
         * <code>discount</code>: names this variant of <code>PhasePromotion</code>.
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
         * The {@code PhaseDiscount}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PhaseDiscount build() {
            Utils.checkRequired(addOns, "add_ons");
            Utils.checkRequired(discount, "discount");
            Utils.checkRequired(type, "type");
            return new PhaseDiscount(this);
        }
    }

    /**
     * Parse {@code json} as {@code PhaseDiscount}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static PhaseDiscount fromJson(String json) {
        return Utils.parse(json, PhaseDiscount.class);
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
