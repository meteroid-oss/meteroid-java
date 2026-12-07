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
import com.meteroid.internal.Unions;
import com.meteroid.internal.Utils;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Dated rates of a metric's usage by its dimensions: each usage event is rated by the key its
 * dimensions' values match. What it rates is fixed once created.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RateCard {
    @JsonProperty("at")
    private LocalDate at;

    @JsonProperty("rates")
    private List<Rate> rates;

    @JsonProperty("scheduled")
    private List<Rate> scheduled;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RateCard() {}

    private RateCard(Builder builder) {
        this.at = builder.at;
        this.rates = Utils.copyList(builder.rates);
        this.scheduled = Utils.copyList(builder.scheduled);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RateCard}.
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
        builder.at = at;
        builder.rates = Utils.mutableList(rates);
        builder.scheduled = Utils.mutableList(scheduled);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The properties of {@link RateCardSummary}, which this schema extends.
     *
     * @return the properties of this part
     */
    public RateCardSummary rateCardSummary() {
        return Unions.convert(additionalProperties, RateCardSummary.class);
    }

    /**
     * The day <code>rates</code> are in force on.
     *
     * @return the value, never null
     */
    public LocalDate at() {
        return Utils.required(at, "at");
    }

    /**
     * The rate of each key and currency in force on <code>at</code>.
     *
     * @return the value, never null
     */
    public List<Rate> rates() {
        return Utils.required(rates, "rates");
    }

    /**
     * The changes dated after <code>at</code>.
     *
     * @return the value, never null
     */
    public List<Rate> scheduled() {
        return Utils.required(scheduled, "scheduled");
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        Map<String, JsonNode> unknown = new LinkedHashMap<>(additionalProperties);
        unknown.keySet().retainAll(rateCardSummary().additionalProperties().keySet());
        return Collections.unmodifiableMap(unknown);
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
        RateCard that = (RateCard) o;
        return Objects.equals(at, that.at)
                && Objects.equals(rates, that.rates)
                && Objects.equals(scheduled, that.scheduled)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(at, rates, scheduled, additionalProperties);
    }

    @Override
    public String toString() {
        return "RateCard{"
                + "at="
                + at
                + ", rates="
                + rates
                + ", scheduled="
                + scheduled
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RateCard}. */
    public static final class Builder {
        private LocalDate at;
        private List<Rate> rates;
        private List<Rate> scheduled;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Sets the properties of {@link RateCardSummary}, which this schema extends.
         *
         * @param rateCardSummary the properties
         * @return this builder
         */
        public Builder rateCardSummary(RateCardSummary rateCardSummary) {
            additionalProperties.putAll(Utils.properties(rateCardSummary));
            return this;
        }

        /**
         * The day <code>rates</code> are in force on.
         *
         * @param at the value
         * @return this builder
         */
        public Builder at(LocalDate at) {
            this.at = at;
            return this;
        }

        /**
         * The rate of each key and currency in force on <code>at</code>.
         *
         * @param rates the value
         * @return this builder
         */
        public Builder rates(List<Rate> rates) {
            this.rates = Utils.mutableList(rates);
            return this;
        }

        /**
         * Adds an item to {@code rates}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRatesItem(Rate item) {
            if (this.rates == null) {
                this.rates = new ArrayList<>();
            }
            this.rates.add(item);
            return this;
        }

        /**
         * The changes dated after <code>at</code>.
         *
         * @param scheduled the value
         * @return this builder
         */
        public Builder scheduled(List<Rate> scheduled) {
            this.scheduled = Utils.mutableList(scheduled);
            return this;
        }

        /**
         * Adds an item to {@code scheduled}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addScheduledItem(Rate item) {
            if (this.scheduled == null) {
                this.scheduled = new ArrayList<>();
            }
            this.scheduled.add(item);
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
         * The {@code RateCard}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RateCard build() {
            Utils.checkRequired(at, "at");
            Utils.checkRequired(rates, "rates");
            Utils.checkRequired(scheduled, "scheduled");
            return new RateCard(this);
        }
    }

    /**
     * Parse {@code json} as {@code RateCard}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static RateCard fromJson(String json) {
        return Utils.parse(json, RateCard.class);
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
