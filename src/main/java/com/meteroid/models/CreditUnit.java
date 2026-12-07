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

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A denomination usage is priced and credit granted in instead of money, with its selling price per
 * currency.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreditUnit {
    @JsonProperty("archived")
    private Boolean archived;

    @JsonProperty("code")
    private String code;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("id")
    private String id;

    @JsonProperty("name")
    private String name;

    @JsonProperty("plural_name")
    private String pluralName;

    @JsonProperty("precision")
    private Integer precision;

    @JsonProperty("prices")
    private Map<String, BigDecimal> prices;

    @JsonProperty("product")
    private ProductRef product;

    @JsonProperty("symbol")
    private String symbol;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreditUnit() {}

    private CreditUnit(Builder builder) {
        this.archived = builder.archived;
        this.code = builder.code;
        this.createdAt = builder.createdAt;
        this.id = builder.id;
        this.name = builder.name;
        this.pluralName = builder.pluralName;
        this.precision = builder.precision;
        this.prices = Utils.copyMap(builder.prices);
        this.product = builder.product;
        this.symbol = builder.symbol;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreditUnit}.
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
        builder.archived = archived;
        builder.code = code;
        builder.createdAt = createdAt;
        builder.id = id;
        builder.name = name;
        builder.pluralName = pluralName;
        builder.precision = precision;
        builder.prices = Utils.mutableMap(prices);
        builder.product = product;
        builder.symbol = symbol;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * No new price, pack or grant may use it; what uses it keeps working.
     *
     * @return the value, never null
     */
    public Boolean archived() {
        return Utils.required(archived, "archived");
    }

    /**
     * 4 to 64 characters A-Z, 0-9 or <code>_</code>, starting with a letter; immutable.
     *
     * @return the value, never null
     */
    public String code() {
        return Utils.required(code, "code");
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * "Credit".
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * "Credits".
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
     * The price of one unit per currency, in its major unit.
     *
     * @return the value, never null
     */
    public Map<String, BigDecimal> prices() {
        return Utils.required(prices, "prices");
    }

    /**
     * The product its sales are booked under (tax category, accounting code); none: the unit is not
     * sold.
     *
     * @return the value, empty when unset
     */
    public Optional<ProductRef> product() {
        return Optional.ofNullable(product);
    }

    /**
     * Printed beside amounts in the unit, at most 8 characters.
     *
     * @return the value, empty when unset
     */
    public Optional<String> symbol() {
        return Optional.ofNullable(symbol);
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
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
        CreditUnit that = (CreditUnit) o;
        return Objects.equals(archived, that.archived)
                && Objects.equals(code, that.code)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(pluralName, that.pluralName)
                && Objects.equals(precision, that.precision)
                && Objects.equals(prices, that.prices)
                && Objects.equals(product, that.product)
                && Objects.equals(symbol, that.symbol)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                archived,
                code,
                createdAt,
                id,
                name,
                pluralName,
                precision,
                prices,
                product,
                symbol,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreditUnit{"
                + "archived="
                + archived
                + ", code="
                + code
                + ", createdAt="
                + createdAt
                + ", id="
                + id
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
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreditUnit}. */
    public static final class Builder {
        private Boolean archived;
        private String code;
        private OffsetDateTime createdAt;
        private String id;
        private String name;
        private String pluralName;
        private Integer precision;
        private Map<String, BigDecimal> prices;
        private ProductRef product;
        private String symbol;
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * No new price, pack or grant may use it; what uses it keeps working.
         *
         * @param archived the value
         * @return this builder
         */
        public Builder archived(Boolean archived) {
            this.archived = archived;
            return this;
        }

        /**
         * 4 to 64 characters A-Z, 0-9 or <code>_</code>, starting with a letter; immutable.
         *
         * @param code the value
         * @return this builder
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * "Credit".
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * "Credits".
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
         * The price of one unit per currency, in its major unit.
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
         * The product its sales are booked under (tax category, accounting code); none: the unit is
         * not sold.
         *
         * @param product the value
         * @return this builder
         */
        public Builder product(ProductRef product) {
            this.product = product;
            return this;
        }

        /**
         * Printed beside amounts in the unit, at most 8 characters.
         *
         * @param symbol the value
         * @return this builder
         */
        public Builder symbol(String symbol) {
            this.symbol = symbol;
            return this;
        }

        /**
         * The {@code updated_at} property.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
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
         * The {@code CreditUnit}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreditUnit build() {
            Utils.checkRequired(archived, "archived");
            Utils.checkRequired(code, "code");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(pluralName, "plural_name");
            Utils.checkRequired(precision, "precision");
            Utils.checkRequired(prices, "prices");
            Utils.checkRequired(updatedAt, "updated_at");
            return new CreditUnit(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreditUnit}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreditUnit fromJson(String json) {
        return Utils.parse(json, CreditUnit.class);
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
