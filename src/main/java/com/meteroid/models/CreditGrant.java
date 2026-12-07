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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * The credit one unit of a credit pack grants once paid.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreditGrant {
    @JsonProperty("amount_decimal")
    private BigDecimal amountDecimal;

    @JsonProperty("credit_unit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> creditUnit = JsonField.missing();

    @JsonProperty("expires_after")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Expiry> expiresAfter = JsonField.missing();

    @JsonProperty("products")
    private List<String> products;

    @JsonProperty("rollover")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Rollover> rollover = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreditGrant() {}

    private CreditGrant(Builder builder) {
        this.amountDecimal = builder.amountDecimal;
        this.creditUnit = builder.creditUnit;
        this.expiresAfter = builder.expiresAfter;
        this.products = Utils.copyList(builder.products);
        this.rollover = builder.rollover;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreditGrant}.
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
        builder.amountDecimal = amountDecimal;
        builder.creditUnit = creditUnit;
        builder.expiresAfter = expiresAfter;
        builder.products = Utils.mutableList(products);
        builder.rollover = rollover;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Positive, a decimal string in the price's currency (major unit), or in <code>credit_unit
     * </code> when set.
     *
     * @return the value, never null
     */
    public BigDecimal amountDecimal() {
        return Utils.required(amountDecimal, "amount_decimal");
    }

    /**
     * The credit unit granted, by code or id; responses name it by code. Left out: credit in the
     * price's currency.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> creditUnit() {
        return creditUnit.asOptional();
    }

    /**
     * When the granted credit expires; none: never.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Expiry> expiresAfter() {
        return expiresAfter.asOptional();
    }

    /**
     * The products whose charges the credit pays, by code or id; responses name them by code. Empty
     * pays for any. Not for credit units.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> products() {
        return Optional.ofNullable(products);
    }

    /**
     * What is left at expiry carried into a new grant; none: nothing carries.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Rollover> rollover() {
        return rollover.asOptional();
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
        CreditGrant that = (CreditGrant) o;
        return Objects.equals(amountDecimal, that.amountDecimal)
                && Objects.equals(creditUnit, that.creditUnit)
                && Objects.equals(expiresAfter, that.expiresAfter)
                && Objects.equals(products, that.products)
                && Objects.equals(rollover, that.rollover)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                amountDecimal, creditUnit, expiresAfter, products, rollover, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreditGrant{"
                + "amountDecimal="
                + amountDecimal
                + ", creditUnit="
                + creditUnit
                + ", expiresAfter="
                + expiresAfter
                + ", products="
                + products
                + ", rollover="
                + rollover
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreditGrant}. */
    public static final class Builder {
        private BigDecimal amountDecimal;
        private JsonField<String> creditUnit = JsonField.missing();
        private JsonField<Expiry> expiresAfter = JsonField.missing();
        private List<String> products;
        private JsonField<Rollover> rollover = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Positive, a decimal string in the price's currency (major unit), or in <code>credit_unit
         * </code> when set.
         *
         * @param amountDecimal the value
         * @return this builder
         */
        public Builder amountDecimal(BigDecimal amountDecimal) {
            this.amountDecimal = amountDecimal;
            return this;
        }

        /**
         * The credit unit granted, by code or id; responses name it by code. Left out: credit in
         * the price's currency.
         *
         * @param creditUnit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder creditUnit(String creditUnit) {
            this.creditUnit = JsonField.ofNullable(creditUnit);
            return this;
        }

        /**
         * When the granted credit expires; none: never.
         *
         * @param expiresAfter the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expiresAfter(Expiry expiresAfter) {
            this.expiresAfter = JsonField.ofNullable(expiresAfter);
            return this;
        }

        /**
         * The products whose charges the credit pays, by code or id; responses name them by code.
         * Empty pays for any. Not for credit units.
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
         * What is left at expiry carried into a new grant; none: nothing carries.
         *
         * @param rollover the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder rollover(Rollover rollover) {
            this.rollover = JsonField.ofNullable(rollover);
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
         * The {@code CreditGrant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreditGrant build() {
            Utils.checkRequired(amountDecimal, "amount_decimal");
            return new CreditGrant(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreditGrant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreditGrant fromJson(String json) {
        return Utils.parse(json, CreditGrant.class);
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
