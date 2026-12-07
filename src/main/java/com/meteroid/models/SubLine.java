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
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A part of a line: a tier of a seat or usage price, a package, a rate of one dimension value.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SubLine {
    @JsonProperty("amount")
    private Long amount;

    @JsonProperty("dimensions")
    private Map<String, String> dimensions;

    @JsonProperty("id")
    private String id;

    @JsonProperty("name")
    private String name;

    @JsonProperty("quantity")
    private BigDecimal quantity;

    @JsonProperty("raw_usage")
    private BigDecimal rawUsage;

    @JsonProperty("tier")
    private SubLineTier tier;

    @JsonProperty("unit_price")
    private BigDecimal unitPrice;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SubLine() {}

    private SubLine(Builder builder) {
        this.amount = builder.amount;
        this.dimensions = Utils.copyMap(builder.dimensions);
        this.id = builder.id;
        this.name = builder.name;
        this.quantity = builder.quantity;
        this.rawUsage = builder.rawUsage;
        this.tier = builder.tier;
        this.unitPrice = builder.unitPrice;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SubLine}.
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
        builder.amount = amount;
        builder.dimensions = Utils.mutableMap(dimensions);
        builder.id = id;
        builder.name = name;
        builder.quantity = quantity;
        builder.rawUsage = rawUsage;
        builder.tier = tier;
        builder.unitPrice = unitPrice;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * In minor units, before discounts and tax.
     *
     * @return the value, never null
     */
    public Long amount() {
        return Utils.required(amount, "amount");
    }

    /**
     * The dimension values a rate by dimension priced.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, String>> dimensions() {
        return Optional.ofNullable(dimensions);
    }

    /**
     * Its id within its line: a credit note credits it by it (<code>lines[].sub_lines[].id</code>).
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * As printed (<code>First 1000</code>, <code>Next 4000</code>, <code>Packs of 100</code>…).
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The units it prices, as a decimal string.
     *
     * @return the value, never null
     */
    public BigDecimal quantity() {
        return Utils.required(quantity, "quantity");
    }

    /**
     * A package price's usage before it was rounded up to whole packages.
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> rawUsage() {
        return Optional.ofNullable(rawUsage);
    }

    /**
     * The tier it prices, on a tiered or volume price.
     *
     * @return the value, empty when unset
     */
    public Optional<SubLineTier> tier() {
        return Optional.ofNullable(tier);
    }

    /**
     * In the currency's major unit.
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
        SubLine that = (SubLine) o;
        return Objects.equals(amount, that.amount)
                && Objects.equals(dimensions, that.dimensions)
                && Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(quantity, that.quantity)
                && Objects.equals(rawUsage, that.rawUsage)
                && Objects.equals(tier, that.tier)
                && Objects.equals(unitPrice, that.unitPrice)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                amount,
                dimensions,
                id,
                name,
                quantity,
                rawUsage,
                tier,
                unitPrice,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SubLine{"
                + "amount="
                + amount
                + ", dimensions="
                + dimensions
                + ", id="
                + id
                + ", name="
                + name
                + ", quantity="
                + quantity
                + ", rawUsage="
                + rawUsage
                + ", tier="
                + tier
                + ", unitPrice="
                + unitPrice
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SubLine}. */
    public static final class Builder {
        private Long amount;
        private Map<String, String> dimensions;
        private String id;
        private String name;
        private BigDecimal quantity;
        private BigDecimal rawUsage;
        private SubLineTier tier;
        private BigDecimal unitPrice;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * In minor units, before discounts and tax.
         *
         * @param amount the value
         * @return this builder
         */
        public Builder amount(Long amount) {
            this.amount = amount;
            return this;
        }

        /**
         * The dimension values a rate by dimension priced.
         *
         * @param dimensions the value
         * @return this builder
         */
        public Builder dimensions(Map<String, String> dimensions) {
            this.dimensions = Utils.mutableMap(dimensions);
            return this;
        }

        /**
         * Puts an entry in {@code dimensions}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putDimensionsItem(String key, String item) {
            if (this.dimensions == null) {
                this.dimensions = new LinkedHashMap<>();
            }
            this.dimensions.put(key, item);
            return this;
        }

        /**
         * Its id within its line: a credit note credits it by it (<code>lines[].sub_lines[].id
         * </code>).
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * As printed (<code>First 1000</code>, <code>Next 4000</code>, <code>Packs of 100</code>…).
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The units it prices, as a decimal string.
         *
         * @param quantity the value
         * @return this builder
         */
        public Builder quantity(BigDecimal quantity) {
            this.quantity = quantity;
            return this;
        }

        /**
         * A package price's usage before it was rounded up to whole packages.
         *
         * @param rawUsage the value
         * @return this builder
         */
        public Builder rawUsage(BigDecimal rawUsage) {
            this.rawUsage = rawUsage;
            return this;
        }

        /**
         * The tier it prices, on a tiered or volume price.
         *
         * @param tier the value
         * @return this builder
         */
        public Builder tier(SubLineTier tier) {
            this.tier = tier;
            return this;
        }

        /**
         * In the currency's major unit.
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
         * The {@code SubLine}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SubLine build() {
            Utils.checkRequired(amount, "amount");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(quantity, "quantity");
            Utils.checkRequired(unitPrice, "unit_price");
            return new SubLine(this);
        }
    }

    /**
     * Parse {@code json} as {@code SubLine}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static SubLine fromJson(String json) {
        return Utils.parse(json, SubLine.class);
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
