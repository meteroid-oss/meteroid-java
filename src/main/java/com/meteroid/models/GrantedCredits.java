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
 * What a plan version's or an add-on's credit charges grant of a limit's credit unit. Read only:
 * the credits are written on the charges.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class GrantedCredits {
    @JsonProperty("once")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<GrantedCreditAmount> once = JsonField.missing();

    @JsonProperty("overage_prices")
    private List<CreditOveragePrice> overagePrices;

    @JsonProperty("per_cycle")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<GrantedCreditAmount> perCycle = JsonField.missing();

    @JsonProperty("unit")
    private String unit;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private GrantedCredits() {}

    private GrantedCredits(Builder builder) {
        this.once = builder.once;
        this.overagePrices = Utils.copyList(builder.overagePrices);
        this.perCycle = builder.perCycle;
        this.unit = builder.unit;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code GrantedCredits}.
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
        builder.once = once;
        builder.overagePrices = Utils.mutableList(overagePrices);
        builder.perCycle = perCycle;
        builder.unit = unit;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Those granted once, on the subscription's first invoice; absent without one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<GrantedCreditAmount> once() {
        return once.asOptional();
    }

    /**
     * A plan version's, when the feature allows overage: one per currency its usage in the unit is
     * priced in.
     *
     * @return the value, empty when unset
     */
    public Optional<List<CreditOveragePrice>> overagePrices() {
        return Optional.ofNullable(overagePrices);
    }

    /**
     * Included credits and credit packs granted every billing period; absent without one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<GrantedCreditAmount> perCycle() {
        return perCycle.asOptional();
    }

    /**
     * The credit unit, by code.
     *
     * @return the value, never null
     */
    public String unit() {
        return Utils.required(unit, "unit");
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
        GrantedCredits that = (GrantedCredits) o;
        return Objects.equals(once, that.once)
                && Objects.equals(overagePrices, that.overagePrices)
                && Objects.equals(perCycle, that.perCycle)
                && Objects.equals(unit, that.unit)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(once, overagePrices, perCycle, unit, additionalProperties);
    }

    @Override
    public String toString() {
        return "GrantedCredits{"
                + "once="
                + once
                + ", overagePrices="
                + overagePrices
                + ", perCycle="
                + perCycle
                + ", unit="
                + unit
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link GrantedCredits}. */
    public static final class Builder {
        private JsonField<GrantedCreditAmount> once = JsonField.missing();
        private List<CreditOveragePrice> overagePrices;
        private JsonField<GrantedCreditAmount> perCycle = JsonField.missing();
        private String unit;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Those granted once, on the subscription's first invoice; absent without one.
         *
         * @param once the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder once(GrantedCreditAmount once) {
            this.once = JsonField.ofNullable(once);
            return this;
        }

        /**
         * A plan version's, when the feature allows overage: one per currency its usage in the unit
         * is priced in.
         *
         * @param overagePrices the value
         * @return this builder
         */
        public Builder overagePrices(List<CreditOveragePrice> overagePrices) {
            this.overagePrices = Utils.mutableList(overagePrices);
            return this;
        }

        /**
         * Adds an item to {@code overage_prices}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addOveragePricesItem(CreditOveragePrice item) {
            if (this.overagePrices == null) {
                this.overagePrices = new ArrayList<>();
            }
            this.overagePrices.add(item);
            return this;
        }

        /**
         * Included credits and credit packs granted every billing period; absent without one.
         *
         * @param perCycle the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder perCycle(GrantedCreditAmount perCycle) {
            this.perCycle = JsonField.ofNullable(perCycle);
            return this;
        }

        /**
         * The credit unit, by code.
         *
         * @param unit the value
         * @return this builder
         */
        public Builder unit(String unit) {
            this.unit = unit;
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
         * The {@code GrantedCredits}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public GrantedCredits build() {
            Utils.checkRequired(unit, "unit");
            return new GrantedCredits(this);
        }
    }

    /**
     * Parse {@code json} as {@code GrantedCredits}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static GrantedCredits fromJson(String json) {
        return Utils.parse(json, GrantedCredits.class);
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
