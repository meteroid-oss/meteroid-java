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
 * An item of a card, in the order it reads.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CardExtra {
    @JsonProperty("block_size")
    private Long blockSize;

    @JsonProperty("cadence")
    private Cadence cadence;

    @JsonProperty("from_lowest")
    private Boolean fromLowest;

    @JsonProperty("included")
    private BigDecimal included;

    @JsonProperty("kind")
    private ExtraKind kind;

    @JsonProperty("lead")
    private Boolean lead;

    @JsonProperty("name")
    private String name;

    @JsonProperty("percent")
    private BigDecimal percent;

    @JsonProperty("price")
    private BigDecimal price;

    @JsonProperty("unit")
    private String unit;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CardExtra() {}

    private CardExtra(Builder builder) {
        this.blockSize = builder.blockSize;
        this.cadence = builder.cadence;
        this.fromLowest = builder.fromLowest;
        this.included = builder.included;
        this.kind = builder.kind;
        this.lead = builder.lead;
        this.name = builder.name;
        this.percent = builder.percent;
        this.price = builder.price;
        this.unit = builder.unit;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CardExtra}.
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
        builder.blockSize = blockSize;
        builder.cadence = cadence;
        builder.fromLowest = fromLowest;
        builder.included = included;
        builder.kind = kind;
        builder.lead = lead;
        builder.name = name;
        builder.percent = percent;
        builder.price = price;
        builder.unit = unit;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>price</code> is per this many units.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> blockSize() {
        return Optional.ofNullable(blockSize);
    }

    /**
     * How often a recurring item bills.
     *
     * @return the value, empty when unset
     */
    public Optional<Cadence> cadence() {
        return Optional.ofNullable(cadence);
    }

    /**
     * <code>price</code> is the lowest rate of its tiers: "from".
     *
     * @return the value, never null
     */
    public Boolean fromLowest() {
        return Utils.required(fromLowest, "from_lowest");
    }

    /**
     * Units free before <code>price</code> applies ("3 seats included"), a whole decimal string.
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> included() {
        return Optional.ofNullable(included);
    }

    /**
     * What it prices.
     *
     * @return the value, never null
     */
    public ExtraKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The card's price: the others read beside it.
     *
     * @return the value, never null
     */
    public Boolean lead() {
        return Utils.required(lead, "lead");
    }

    /**
     * The charge's name; empty for the base price.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * A share of the amount the usage sums, a decimal string: <code>"0.7"</code> for 0.7% of it.
     * <code>price</code> is then absent.
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> percent() {
        return Optional.ofNullable(percent);
    }

    /**
     * A decimal string in the page's currency: the base price; per seat or unit; once; a pack's.
     * Absent for usage at a rate card's or by-dimension rates, and levels whose overage varies.
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> price() {
        return Optional.ofNullable(price);
    }

    /**
     * What a unit is called ("seat", "request").
     *
     * @return the value, empty when unset
     */
    public Optional<String> unit() {
        return Optional.ofNullable(unit);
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
        CardExtra that = (CardExtra) o;
        return Objects.equals(blockSize, that.blockSize)
                && Objects.equals(cadence, that.cadence)
                && Objects.equals(fromLowest, that.fromLowest)
                && Objects.equals(included, that.included)
                && Objects.equals(kind, that.kind)
                && Objects.equals(lead, that.lead)
                && Objects.equals(name, that.name)
                && Objects.equals(percent, that.percent)
                && Objects.equals(price, that.price)
                && Objects.equals(unit, that.unit)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                blockSize,
                cadence,
                fromLowest,
                included,
                kind,
                lead,
                name,
                percent,
                price,
                unit,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CardExtra{"
                + "blockSize="
                + blockSize
                + ", cadence="
                + cadence
                + ", fromLowest="
                + fromLowest
                + ", included="
                + included
                + ", kind="
                + kind
                + ", lead="
                + lead
                + ", name="
                + name
                + ", percent="
                + percent
                + ", price="
                + price
                + ", unit="
                + unit
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CardExtra}. */
    public static final class Builder {
        private Long blockSize;
        private Cadence cadence;
        private Boolean fromLowest;
        private BigDecimal included;
        private ExtraKind kind;
        private Boolean lead;
        private String name;
        private BigDecimal percent;
        private BigDecimal price;
        private String unit;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>price</code> is per this many units.
         *
         * @param blockSize the value
         * @return this builder
         */
        public Builder blockSize(Long blockSize) {
            this.blockSize = blockSize;
            return this;
        }

        /**
         * How often a recurring item bills.
         *
         * @param cadence the value
         * @return this builder
         */
        public Builder cadence(Cadence cadence) {
            this.cadence = cadence;
            return this;
        }

        /**
         * How often a recurring item bills.
         *
         * @param cadence the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder cadence(String cadence) {
            return cadence(Cadence.of(cadence));
        }

        /**
         * <code>price</code> is the lowest rate of its tiers: "from".
         *
         * @param fromLowest the value
         * @return this builder
         */
        public Builder fromLowest(Boolean fromLowest) {
            this.fromLowest = fromLowest;
            return this;
        }

        /**
         * Units free before <code>price</code> applies ("3 seats included"), a whole decimal
         * string.
         *
         * @param included the value
         * @return this builder
         */
        public Builder included(BigDecimal included) {
            this.included = included;
            return this;
        }

        /**
         * What it prices.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(ExtraKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * What it prices.
         *
         * @param kind the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder kind(String kind) {
            return kind(ExtraKind.of(kind));
        }

        /**
         * The card's price: the others read beside it.
         *
         * @param lead the value
         * @return this builder
         */
        public Builder lead(Boolean lead) {
            this.lead = lead;
            return this;
        }

        /**
         * The charge's name; empty for the base price.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * A share of the amount the usage sums, a decimal string: <code>"0.7"</code> for 0.7% of
         * it. <code>price</code> is then absent.
         *
         * @param percent the value
         * @return this builder
         */
        public Builder percent(BigDecimal percent) {
            this.percent = percent;
            return this;
        }

        /**
         * A decimal string in the page's currency: the base price; per seat or unit; once; a
         * pack's. Absent for usage at a rate card's or by-dimension rates, and levels whose overage
         * varies.
         *
         * @param price the value
         * @return this builder
         */
        public Builder price(BigDecimal price) {
            this.price = price;
            return this;
        }

        /**
         * What a unit is called ("seat", "request").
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
         * The {@code CardExtra}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CardExtra build() {
            Utils.checkRequired(fromLowest, "from_lowest");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(lead, "lead");
            Utils.checkRequired(name, "name");
            return new CardExtra(this);
        }
    }

    /**
     * Parse {@code json} as {@code CardExtra}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CardExtra fromJson(String json) {
        return Utils.parse(json, CardExtra.class);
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
