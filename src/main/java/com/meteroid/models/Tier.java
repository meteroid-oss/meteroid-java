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

import java.math.BigDecimal;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A tier of a graduated or volume price: it runs from <code>first_unit</code> up to the next
 * tier's.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Tier {
    @JsonProperty("first_unit")
    private BigDecimal firstUnit;

    @JsonProperty("flat_cap")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BigDecimal> flatCap = JsonField.missing();

    @JsonProperty("flat_fee")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BigDecimal> flatFee = JsonField.missing();

    @JsonProperty("unit_price")
    private BigDecimal unitPrice;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Tier() {}

    private Tier(Builder builder) {
        this.firstUnit = builder.firstUnit;
        this.flatCap = builder.flatCap;
        this.flatFee = builder.flatFee;
        this.unitPrice = builder.unitPrice;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Tier}.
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
        builder.firstUnit = firstUnit;
        builder.flatCap = flatCap;
        builder.flatFee = flatFee;
        builder.unitPrice = unitPrice;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The first unit the tier prices, a whole decimal string; the first tier starts at <code>"0"
     * </code>, the next ones strictly above.
     *
     * @return the value, never null
     */
    public BigDecimal firstUnit() {
        return Utils.required(firstUnit, "first_unit");
    }

    /**
     * The most the tier bills: its units' amount and <code>flat_fee</code> together, capped.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BigDecimal> flatCap() {
        return flatCap.asOptional();
    }

    /**
     * A fee for reaching the tier, added to its units' amount.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BigDecimal> flatFee() {
        return flatFee.asOptional();
    }

    /**
     * Per unit in the tier, a decimal string in the currency's major unit.
     *
     * @return the value, never null
     */
    public BigDecimal unitPrice() {
        return Utils.required(unitPrice, "unit_price");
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
        Tier that = (Tier) o;
        return Objects.equals(firstUnit, that.firstUnit)
                && Objects.equals(flatCap, that.flatCap)
                && Objects.equals(flatFee, that.flatFee)
                && Objects.equals(unitPrice, that.unitPrice)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstUnit, flatCap, flatFee, unitPrice, additionalProperties);
    }

    @Override
    public String toString() {
        return "Tier{"
                + "firstUnit="
                + firstUnit
                + ", flatCap="
                + flatCap
                + ", flatFee="
                + flatFee
                + ", unitPrice="
                + unitPrice
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Tier}. */
    public static final class Builder {
        private BigDecimal firstUnit;
        private JsonField<BigDecimal> flatCap = JsonField.missing();
        private JsonField<BigDecimal> flatFee = JsonField.missing();
        private BigDecimal unitPrice;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The first unit the tier prices, a whole decimal string; the first tier starts at <code>
         * "0"</code>, the next ones strictly above.
         *
         * @param firstUnit the value
         * @return this builder
         */
        public Builder firstUnit(BigDecimal firstUnit) {
            this.firstUnit = firstUnit;
            return this;
        }

        /**
         * The most the tier bills: its units' amount and <code>flat_fee</code> together, capped.
         *
         * @param flatCap the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder flatCap(BigDecimal flatCap) {
            this.flatCap = JsonField.ofNullable(flatCap);
            return this;
        }

        /**
         * A fee for reaching the tier, added to its units' amount.
         *
         * @param flatFee the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder flatFee(BigDecimal flatFee) {
            this.flatFee = JsonField.ofNullable(flatFee);
            return this;
        }

        /**
         * Per unit in the tier, a decimal string in the currency's major unit.
         *
         * @param unitPrice the value
         * @return this builder
         */
        public Builder unitPrice(BigDecimal unitPrice) {
            this.unitPrice = unitPrice;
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
         * The {@code Tier}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Tier build() {
            Utils.checkRequired(firstUnit, "first_unit");
            Utils.checkRequired(unitPrice, "unit_price");
            return new Tier(this);
        }
    }

    /**
     * Parse {@code json} as {@code Tier}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static Tier fromJson(String json) {
        return Utils.parse(json, Tier.class);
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
