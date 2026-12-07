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
 * A credit unit to create, with its product and prices.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateCreditUnit {
    @JsonProperty("code")
    private String code;

    @JsonProperty("name")
    private String name;

    @JsonProperty("plural_name")
    private String pluralName;

    @JsonProperty("precision")
    private Integer precision;

    @JsonProperty("prices")
    private Map<String, BigDecimal> prices;

    @JsonProperty("product")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> product = JsonField.missing();

    @JsonProperty("symbol")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> symbol = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateCreditUnit() {}

    private CreateCreditUnit(Builder builder) {
        this.code = builder.code;
        this.name = builder.name;
        this.pluralName = builder.pluralName;
        this.precision = builder.precision;
        this.prices = Utils.copyMap(builder.prices);
        this.product = builder.product;
        this.symbol = builder.symbol;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateCreditUnit}.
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
        builder.code = code;
        builder.name = name;
        builder.pluralName = pluralName;
        builder.precision = precision;
        builder.prices = Utils.mutableMap(prices);
        builder.product = product;
        builder.symbol = symbol;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * 4 to 64 characters A-Z, 0-9 or <code>_</code>, starting with a letter (upper-cased);
     * immutable.
     *
     * @return the value, never null
     */
    public String code() {
        return Utils.required(code, "code");
    }

    /**
     * What one unit is called ("Credit"), at most 64 characters.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * What several units are called ("Credits"), at most 64 characters.
     *
     * @return the value, never null
     */
    public String pluralName() {
        return Utils.required(pluralName, "plural_name");
    }

    /**
     * Decimal places of an amount in the unit, 0 to 6; immutable.
     *
     * @return the value, never null
     */
    public Integer precision() {
        return Utils.required(precision, "precision");
    }

    /**
     * The price of one unit per currency (<code>{"EUR": "0.01"}</code>).
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, BigDecimal>> prices() {
        return Optional.ofNullable(prices);
    }

    /**
     * The product its sales are booked under, by code or id; without one, top-ups of the unit are
     * refused until it is set.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> product() {
        return product.asOptional();
    }

    /**
     * Printed beside amounts in the unit, at most 8 characters; blank reads as none.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> symbol() {
        return symbol.asOptional();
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
        CreateCreditUnit that = (CreateCreditUnit) o;
        return Objects.equals(code, that.code)
                && Objects.equals(name, that.name)
                && Objects.equals(pluralName, that.pluralName)
                && Objects.equals(precision, that.precision)
                && Objects.equals(prices, that.prices)
                && Objects.equals(product, that.product)
                && Objects.equals(symbol, that.symbol)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                code, name, pluralName, precision, prices, product, symbol, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateCreditUnit{"
                + "code="
                + code
                + ", name="
                + name
                + ", pluralName="
                + pluralName
                + ", precision="
                + precision
                + ", prices="
                + prices
                + ", product="
                + product
                + ", symbol="
                + symbol
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateCreditUnit}. */
    public static final class Builder {
        private String code;
        private String name;
        private String pluralName;
        private Integer precision;
        private Map<String, BigDecimal> prices;
        private JsonField<String> product = JsonField.missing();
        private JsonField<String> symbol = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * 4 to 64 characters A-Z, 0-9 or <code>_</code>, starting with a letter (upper-cased);
         * immutable.
         *
         * @param code the value
         * @return this builder
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * What one unit is called ("Credit"), at most 64 characters.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * What several units are called ("Credits"), at most 64 characters.
         *
         * @param pluralName the value
         * @return this builder
         */
        public Builder pluralName(String pluralName) {
            this.pluralName = pluralName;
            return this;
        }

        /**
         * Decimal places of an amount in the unit, 0 to 6; immutable.
         *
         * @param precision the value
         * @return this builder
         */
        public Builder precision(Integer precision) {
            this.precision = precision;
            return this;
        }

        /**
         * The price of one unit per currency (<code>{"EUR": "0.01"}</code>).
         *
         * @param prices the value
         * @return this builder
         */
        public Builder prices(Map<String, BigDecimal> prices) {
            this.prices = Utils.mutableMap(prices);
            return this;
        }

        /**
         * Puts an entry in {@code prices}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putPricesItem(String key, BigDecimal item) {
            if (this.prices == null) {
                this.prices = new LinkedHashMap<>();
            }
            this.prices.put(key, item);
            return this;
        }

        /**
         * The product its sales are booked under, by code or id; without one, top-ups of the unit
         * are refused until it is set.
         *
         * @param product the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder product(String product) {
            this.product = JsonField.ofNullable(product);
            return this;
        }

        /**
         * Printed beside amounts in the unit, at most 8 characters; blank reads as none.
         *
         * @param symbol the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder symbol(String symbol) {
            this.symbol = JsonField.ofNullable(symbol);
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
         * The {@code CreateCreditUnit}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateCreditUnit build() {
            Utils.checkRequired(code, "code");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(pluralName, "plural_name");
            Utils.checkRequired(precision, "precision");
            return new CreateCreditUnit(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateCreditUnit}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreateCreditUnit fromJson(String json) {
        return Utils.parse(json, CreateCreditUnit.class);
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
