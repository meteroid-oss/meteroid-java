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
 * What a coupon may be redeemed with, and the charges it discounts. Neither plans nor add-ons:
 * anything. Scoped to add-ons only, it discounts their lines alone. A coupon giving an offer is
 * scoped to plans only.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CouponAppliesTo {
    @JsonProperty("add_ons")
    private List<String> addOns;

    @JsonProperty("charge_kinds")
    private List<CouponChargeKind> chargeKinds;

    @JsonProperty("plans")
    private List<String> plans;

    @JsonProperty("products")
    private List<String> products;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CouponAppliesTo() {}

    private CouponAppliesTo(Builder builder) {
        this.addOns = Utils.copyList(builder.addOns);
        this.chargeKinds = Utils.copyList(builder.chargeKinds);
        this.plans = Utils.copyList(builder.plans);
        this.products = Utils.copyList(builder.products);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CouponAppliesTo}.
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
        builder.chargeKinds = Utils.mutableList(chargeKinds);
        builder.plans = Utils.mutableList(plans);
        builder.products = Utils.mutableList(products);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * By code (id or code on input).
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> addOns() {
        return Optional.ofNullable(addOns);
    }

    /**
     * The kinds of charge alone its discount takes off ("fixed fees only"); neither these nor
     * <code>products</code>: every charge. Not with <code>products</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<List<CouponChargeKind>> chargeKinds() {
        return Optional.ofNullable(chargeKinds);
    }

    /**
     * By code (id or code on input).
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> plans() {
        return Optional.ofNullable(plans);
    }

    /**
     * The products whose charges alone its discount takes off, by code (id or code on input). Not
     * with <code>charge_kinds</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> products() {
        return Optional.ofNullable(products);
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
        CouponAppliesTo that = (CouponAppliesTo) o;
        return Objects.equals(addOns, that.addOns)
                && Objects.equals(chargeKinds, that.chargeKinds)
                && Objects.equals(plans, that.plans)
                && Objects.equals(products, that.products)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(addOns, chargeKinds, plans, products, additionalProperties);
    }

    @Override
    public String toString() {
        return "CouponAppliesTo{"
                + "addOns="
                + addOns
                + ", chargeKinds="
                + chargeKinds
                + ", plans="
                + plans
                + ", products="
                + products
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CouponAppliesTo}. */
    public static final class Builder {
        private List<String> addOns;
        private List<CouponChargeKind> chargeKinds;
        private List<String> plans;
        private List<String> products;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * By code (id or code on input).
         *
         * @param addOns the value
         * @return this builder
         */
        public Builder addOns(List<String> addOns) {
            this.addOns = Utils.mutableList(addOns);
            return this;
        }

        /**
         * Adds an item to {@code add_ons}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAddOnsItem(String item) {
            if (this.addOns == null) {
                this.addOns = new ArrayList<>();
            }
            this.addOns.add(item);
            return this;
        }

        /**
         * The kinds of charge alone its discount takes off ("fixed fees only"); neither these nor
         * <code>products</code>: every charge. Not with <code>products</code>.
         *
         * @param chargeKinds the value
         * @return this builder
         */
        public Builder chargeKinds(List<CouponChargeKind> chargeKinds) {
            this.chargeKinds = Utils.mutableList(chargeKinds);
            return this;
        }

        /**
         * Adds an item to {@code charge_kinds}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addChargeKindsItem(CouponChargeKind item) {
            if (this.chargeKinds == null) {
                this.chargeKinds = new ArrayList<>();
            }
            this.chargeKinds.add(item);
            return this;
        }

        /**
         * By code (id or code on input).
         *
         * @param plans the value
         * @return this builder
         */
        public Builder plans(List<String> plans) {
            this.plans = Utils.mutableList(plans);
            return this;
        }

        /**
         * Adds an item to {@code plans}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPlansItem(String item) {
            if (this.plans == null) {
                this.plans = new ArrayList<>();
            }
            this.plans.add(item);
            return this;
        }

        /**
         * The products whose charges alone its discount takes off, by code (id or code on input).
         * Not with <code>charge_kinds</code>.
         *
         * @param products the value
         * @return this builder
         */
        public Builder products(List<String> products) {
            this.products = Utils.mutableList(products);
            return this;
        }

        /**
         * Adds an item to {@code products}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addProductsItem(String item) {
            if (this.products == null) {
                this.products = new ArrayList<>();
            }
            this.products.add(item);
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
         * The {@code CouponAppliesTo}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CouponAppliesTo build() {
            return new CouponAppliesTo(this);
        }
    }

    /**
     * Parse {@code json} as {@code CouponAppliesTo}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CouponAppliesTo fromJson(String json) {
        return Utils.parse(json, CouponAppliesTo.class);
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
