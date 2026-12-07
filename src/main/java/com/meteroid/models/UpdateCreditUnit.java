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
 * A merge patch: a field left out is unchanged, <code>null</code> clears it. In <code>prices</code>
 * , a currency set replaces its price (the previous one is kept for what pinned it) and <code>null
 * </code> stops selling the unit in that currency; currencies left out keep theirs.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateCreditUnit {
    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> name = JsonField.missing();

    @JsonProperty("plural_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> pluralName = JsonField.missing();

    @JsonProperty("prices")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, BigDecimal>> prices = JsonField.missing();

    @JsonProperty("product")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> product = JsonField.missing();

    @JsonProperty("symbol")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> symbol = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateCreditUnit() {}

    private UpdateCreditUnit(Builder builder) {
        this.name = builder.name;
        this.pluralName = builder.pluralName;
        this.prices = builder.prices.map(Utils::copyMap);
        this.product = builder.product;
        this.symbol = builder.symbol;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateCreditUnit}.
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
        builder.name = name;
        builder.pluralName = pluralName;
        builder.prices = prices.map(Utils::mutableMap);
        builder.product = product;
        builder.symbol = symbol;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> name() {
        return name.asOptional();
    }

    /**
     * The {@code plural_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> pluralName() {
        return pluralName.asOptional();
    }

    /**
     * The prices to set, by currency; <code>null</code> archives a currency's price.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, BigDecimal>> prices() {
        return prices.asOptional();
    }

    /**
     * The product its sales are booked under, by code or id; <code>null</code>: the unit is no
     * longer sold.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> product() {
        return product.asOptional();
    }

    /**
     * The {@code symbol} property.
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
        UpdateCreditUnit that = (UpdateCreditUnit) o;
        return Objects.equals(name, that.name)
                && Objects.equals(pluralName, that.pluralName)
                && Objects.equals(prices, that.prices)
                && Objects.equals(product, that.product)
                && Objects.equals(symbol, that.symbol)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, pluralName, prices, product, symbol, additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateCreditUnit{"
                + "name="
                + name
                + ", pluralName="
                + pluralName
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

    /** Builds {@link UpdateCreditUnit}. */
    public static final class Builder {
        private JsonField<String> name = JsonField.missing();
        private JsonField<String> pluralName = JsonField.missing();
        private JsonField<Map<String, BigDecimal>> prices = JsonField.missing();
        private JsonField<String> product = JsonField.missing();
        private JsonField<String> symbol = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code name} property.
         *
         * @param name the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder name(String name) {
            this.name = JsonField.ofNullable(name);
            return this;
        }

        /**
         * The {@code plural_name} property.
         *
         * @param pluralName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder pluralName(String pluralName) {
            this.pluralName = JsonField.ofNullable(pluralName);
            return this;
        }

        /**
         * The prices to set, by currency; <code>null</code> archives a currency's price.
         *
         * @param prices the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder prices(Map<String, BigDecimal> prices) {
            this.prices = JsonField.ofNullable(Utils.mutableMap(prices));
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
            Map<String, BigDecimal> items = this.prices.orNull();
            if (items == null) {
                items = new LinkedHashMap<>();
                this.prices = JsonField.ofNullable(items);
            }
            items.put(key, item);
            return this;
        }

        /**
         * The product its sales are booked under, by code or id; <code>null</code>: the unit is no
         * longer sold.
         *
         * @param product the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder product(String product) {
            this.product = JsonField.ofNullable(product);
            return this;
        }

        /**
         * The {@code symbol} property.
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
         * The {@code UpdateCreditUnit}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateCreditUnit build() {
            return new UpdateCreditUnit(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateCreditUnit}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static UpdateCreditUnit fromJson(String json) {
        return Utils.parse(json, UpdateCreditUnit.class);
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
