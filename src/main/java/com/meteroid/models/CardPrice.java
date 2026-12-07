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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * What a card reads as its price.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CardPrice {
    @JsonProperty("cadence")
    private Cadence cadence;

    @JsonProperty("extras")
    private List<CardExtra> extras;

    @JsonProperty("from_lowest")
    private Boolean fromLowest;

    @JsonProperty("lead_price")
    private BigDecimal leadPrice;

    @JsonProperty("levels")
    private CardLevels levels;

    @JsonProperty("monthly_equivalent")
    private BigDecimal monthlyEquivalent;

    @JsonProperty("partial")
    private Boolean partial;

    @JsonProperty("saving_percent")
    private BigDecimal savingPercent;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CardPrice() {}

    private CardPrice(Builder builder) {
        this.cadence = builder.cadence;
        this.extras = Utils.copyList(builder.extras);
        this.fromLowest = builder.fromLowest;
        this.leadPrice = builder.leadPrice;
        this.levels = builder.levels;
        this.monthlyEquivalent = builder.monthlyEquivalent;
        this.partial = builder.partial;
        this.savingPercent = builder.savingPercent;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CardPrice}.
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
        builder.cadence = cadence;
        builder.extras = Utils.mutableList(extras);
        builder.fromLowest = fromLowest;
        builder.leadPrice = leadPrice;
        builder.levels = levels;
        builder.monthlyEquivalent = monthlyEquivalent;
        builder.partial = partial;
        builder.savingPercent = savingPercent;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * How often it bills; absent for a plan billing only usage or one-time charges.
     *
     * @return the value, empty when unset
     */
    public Optional<Cadence> cadence() {
        return Optional.ofNullable(cadence);
    }

    /**
     * The card's items in the order they read, one of them its <code>lead</code>.
     *
     * @return the value, never null
     */
    public List<CardExtra> extras() {
        return Utils.required(extras, "extras");
    }

    /**
     * The price is the lowest of several levels: "from".
     *
     * @return the value, never null
     */
    public Boolean fromLowest() {
        return Utils.required(fromLowest, "from_lowest");
    }

    /**
     * A decimal string in the page's currency: the card's lead price.
     *
     * @return the value, never null
     */
    public BigDecimal leadPrice() {
        return Utils.required(leadPrice, "lead_price");
    }

    /**
     * The usage levels a visitor picks between, the card's amount reading the lowest.
     *
     * @return the value, empty when unset
     */
    public Optional<CardLevels> levels() {
        return Optional.ofNullable(levels);
    }

    /**
     * <code>lead_price</code> per month, for a price billed on a longer period.
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> monthlyEquivalent() {
        return Optional.ofNullable(monthlyEquivalent);
    }

    /**
     * A charge could not be shown: never read as free.
     *
     * @return the value, never null
     */
    public Boolean partial() {
        return Utils.required(partial, "partial");
    }

    /**
     * The percent saved paying <code>lead_price</code> each <code>cadence</code> rather than the
     * monthly price each month, whole, rounded down (<code>"16"</code>); none unless something is
     * saved.
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> savingPercent() {
        return Optional.ofNullable(savingPercent);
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
        CardPrice that = (CardPrice) o;
        return Objects.equals(cadence, that.cadence)
                && Objects.equals(extras, that.extras)
                && Objects.equals(fromLowest, that.fromLowest)
                && Objects.equals(leadPrice, that.leadPrice)
                && Objects.equals(levels, that.levels)
                && Objects.equals(monthlyEquivalent, that.monthlyEquivalent)
                && Objects.equals(partial, that.partial)
                && Objects.equals(savingPercent, that.savingPercent)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                cadence,
                extras,
                fromLowest,
                leadPrice,
                levels,
                monthlyEquivalent,
                partial,
                savingPercent,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CardPrice{"
                + "cadence="
                + cadence
                + ", extras="
                + extras
                + ", fromLowest="
                + fromLowest
                + ", leadPrice="
                + leadPrice
                + ", levels="
                + levels
                + ", monthlyEquivalent="
                + monthlyEquivalent
                + ", partial="
                + partial
                + ", savingPercent="
                + savingPercent
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CardPrice}. */
    public static final class Builder {
        private Cadence cadence;
        private List<CardExtra> extras;
        private Boolean fromLowest;
        private BigDecimal leadPrice;
        private CardLevels levels;
        private BigDecimal monthlyEquivalent;
        private Boolean partial;
        private BigDecimal savingPercent;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * How often it bills; absent for a plan billing only usage or one-time charges.
         *
         * @param cadence the value
         * @return this builder
         */
        public Builder cadence(Cadence cadence) {
            this.cadence = cadence;
            return this;
        }

        /**
         * How often it bills; absent for a plan billing only usage or one-time charges.
         *
         * @param cadence the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder cadence(String cadence) {
            return cadence(Cadence.of(cadence));
        }

        /**
         * The card's items in the order they read, one of them its <code>lead</code>.
         *
         * @param extras the value
         * @return this builder
         */
        public Builder extras(List<CardExtra> extras) {
            this.extras = Utils.mutableList(extras);
            return this;
        }

        /**
         * Adds an item to {@code extras}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addExtrasItem(CardExtra item) {
            if (this.extras == null) {
                this.extras = new ArrayList<>();
            }
            this.extras.add(item);
            return this;
        }

        /**
         * The price is the lowest of several levels: "from".
         *
         * @param fromLowest the value
         * @return this builder
         */
        public Builder fromLowest(Boolean fromLowest) {
            this.fromLowest = fromLowest;
            return this;
        }

        /**
         * A decimal string in the page's currency: the card's lead price.
         *
         * @param leadPrice the value
         * @return this builder
         */
        public Builder leadPrice(BigDecimal leadPrice) {
            this.leadPrice = leadPrice;
            return this;
        }

        /**
         * The usage levels a visitor picks between, the card's amount reading the lowest.
         *
         * @param levels the value
         * @return this builder
         */
        public Builder levels(CardLevels levels) {
            this.levels = levels;
            return this;
        }

        /**
         * <code>lead_price</code> per month, for a price billed on a longer period.
         *
         * @param monthlyEquivalent the value
         * @return this builder
         */
        public Builder monthlyEquivalent(BigDecimal monthlyEquivalent) {
            this.monthlyEquivalent = monthlyEquivalent;
            return this;
        }

        /**
         * A charge could not be shown: never read as free.
         *
         * @param partial the value
         * @return this builder
         */
        public Builder partial(Boolean partial) {
            this.partial = partial;
            return this;
        }

        /**
         * The percent saved paying <code>lead_price</code> each <code>cadence</code> rather than
         * the monthly price each month, whole, rounded down (<code>"16"</code>); none unless
         * something is saved.
         *
         * @param savingPercent the value
         * @return this builder
         */
        public Builder savingPercent(BigDecimal savingPercent) {
            this.savingPercent = savingPercent;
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
         * The {@code CardPrice}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CardPrice build() {
            Utils.checkRequired(extras, "extras");
            Utils.checkRequired(fromLowest, "from_lowest");
            Utils.checkRequired(leadPrice, "lead_price");
            Utils.checkRequired(partial, "partial");
            return new CardPrice(this);
        }
    }

    /**
     * Parse {@code json} as {@code CardPrice}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CardPrice fromJson(String json) {
        return Utils.parse(json, CardPrice.class);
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
