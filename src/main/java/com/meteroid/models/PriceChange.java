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

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A rollout's price change on a subscription: its date, its prices before and after, and a billing
 * period's recurring amount before and after (coupons taken off, usage aside).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PriceChange {
    @JsonProperty("after_amount")
    private Long afterAmount;

    @JsonProperty("before_amount")
    private Long beforeAmount;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("effective_date")
    private LocalDate effectiveDate;

    @JsonProperty("first_step_amount")
    private Long firstStepAmount;

    @JsonProperty("lines")
    private List<PriceChangeLine> lines;

    @JsonProperty("period_months")
    private Integer periodMonths;

    @JsonProperty("ramp_from")
    private LocalDate rampFrom;

    @JsonProperty("rollout")
    private String rollout;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PriceChange() {}

    private PriceChange(Builder builder) {
        this.afterAmount = builder.afterAmount;
        this.beforeAmount = builder.beforeAmount;
        this.currency = builder.currency;
        this.effectiveDate = builder.effectiveDate;
        this.firstStepAmount = builder.firstStepAmount;
        this.lines = Utils.copyList(builder.lines);
        this.periodMonths = builder.periodMonths;
        this.rampFrom = builder.rampFrom;
        this.rollout = builder.rollout;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PriceChange}.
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
        builder.afterAmount = afterAmount;
        builder.beforeAmount = beforeAmount;
        builder.currency = currency;
        builder.effectiveDate = effectiveDate;
        builder.firstStepAmount = firstStepAmount;
        builder.lines = Utils.mutableList(lines);
        builder.periodMonths = periodMonths;
        builder.rampFrom = rampFrom;
        builder.rollout = rollout;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code after_amount} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> afterAmount() {
        return Optional.ofNullable(afterAmount);
    }

    /**
     * In minor units; absent when the date is past what can be projected.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> beforeAmount() {
        return Optional.ofNullable(beforeAmount);
    }

    /**
     * ISO 4217: the prices' and the amounts'.
     *
     * @return the value, never null
     */
    public String currency() {
        return Utils.required(currency, "currency");
    }

    /**
     * When the whole change is in force: a renewal, or a contract's term end.
     *
     * @return the value, never null
     */
    public LocalDate effectiveDate() {
        return Utils.required(effectiveDate, "effective_date");
    }

    /**
     * A ramp's first step, in minor units.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> firstStepAmount() {
        return Optional.ofNullable(firstStepAmount);
    }

    /**
     * The {@code lines} property.
     *
     * @return the value, never null
     */
    public List<PriceChangeLine> lines() {
        return Utils.required(lines, "lines");
    }

    /**
     * Months in the billing period the amounts are of.
     *
     * @return the value, never null
     */
    public Integer periodMonths() {
        return Utils.required(periodMonths, "period_months");
    }

    /**
     * A ramp's first step, half of each price change, before <code>effective_date</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<LocalDate> rampFrom() {
        return Optional.ofNullable(rampFrom);
    }

    /**
     * The rollout's id.
     *
     * @return the value, never null
     */
    public String rollout() {
        return Utils.required(rollout, "rollout");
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
        PriceChange that = (PriceChange) o;
        return Objects.equals(afterAmount, that.afterAmount)
                && Objects.equals(beforeAmount, that.beforeAmount)
                && Objects.equals(currency, that.currency)
                && Objects.equals(effectiveDate, that.effectiveDate)
                && Objects.equals(firstStepAmount, that.firstStepAmount)
                && Objects.equals(lines, that.lines)
                && Objects.equals(periodMonths, that.periodMonths)
                && Objects.equals(rampFrom, that.rampFrom)
                && Objects.equals(rollout, that.rollout)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                afterAmount,
                beforeAmount,
                currency,
                effectiveDate,
                firstStepAmount,
                lines,
                periodMonths,
                rampFrom,
                rollout,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PriceChange{"
                + "afterAmount="
                + afterAmount
                + ", beforeAmount="
                + beforeAmount
                + ", currency="
                + currency
                + ", effectiveDate="
                + effectiveDate
                + ", firstStepAmount="
                + firstStepAmount
                + ", lines="
                + lines
                + ", periodMonths="
                + periodMonths
                + ", rampFrom="
                + rampFrom
                + ", rollout="
                + rollout
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PriceChange}. */
    public static final class Builder {
        private Long afterAmount;
        private Long beforeAmount;
        private String currency;
        private LocalDate effectiveDate;
        private Long firstStepAmount;
        private List<PriceChangeLine> lines;
        private Integer periodMonths;
        private LocalDate rampFrom;
        private String rollout;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code after_amount} property.
         *
         * @param afterAmount the value
         * @return this builder
         */
        public Builder afterAmount(Long afterAmount) {
            this.afterAmount = afterAmount;
            return this;
        }

        /**
         * In minor units; absent when the date is past what can be projected.
         *
         * @param beforeAmount the value
         * @return this builder
         */
        public Builder beforeAmount(Long beforeAmount) {
            this.beforeAmount = beforeAmount;
            return this;
        }

        /**
         * ISO 4217: the prices' and the amounts'.
         *
         * @param currency the value
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * When the whole change is in force: a renewal, or a contract's term end.
         *
         * @param effectiveDate the value
         * @return this builder
         */
        public Builder effectiveDate(LocalDate effectiveDate) {
            this.effectiveDate = effectiveDate;
            return this;
        }

        /**
         * A ramp's first step, in minor units.
         *
         * @param firstStepAmount the value
         * @return this builder
         */
        public Builder firstStepAmount(Long firstStepAmount) {
            this.firstStepAmount = firstStepAmount;
            return this;
        }

        /**
         * The {@code lines} property.
         *
         * @param lines the value
         * @return this builder
         */
        public Builder lines(List<PriceChangeLine> lines) {
            this.lines = Utils.mutableList(lines);
            return this;
        }

        /**
         * Adds an item to {@code lines}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLinesItem(PriceChangeLine item) {
            if (this.lines == null) {
                this.lines = new ArrayList<>();
            }
            this.lines.add(item);
            return this;
        }

        /**
         * Months in the billing period the amounts are of.
         *
         * @param periodMonths the value
         * @return this builder
         */
        public Builder periodMonths(Integer periodMonths) {
            this.periodMonths = periodMonths;
            return this;
        }

        /**
         * A ramp's first step, half of each price change, before <code>effective_date</code>.
         *
         * @param rampFrom the value
         * @return this builder
         */
        public Builder rampFrom(LocalDate rampFrom) {
            this.rampFrom = rampFrom;
            return this;
        }

        /**
         * The rollout's id.
         *
         * @param rollout the value
         * @return this builder
         */
        public Builder rollout(String rollout) {
            this.rollout = rollout;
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
         * The {@code PriceChange}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PriceChange build() {
            Utils.checkRequired(currency, "currency");
            Utils.checkRequired(effectiveDate, "effective_date");
            Utils.checkRequired(lines, "lines");
            Utils.checkRequired(periodMonths, "period_months");
            Utils.checkRequired(rollout, "rollout");
            return new PriceChange(this);
        }
    }

    /**
     * Parse {@code json} as {@code PriceChange}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static PriceChange fromJson(String json) {
        return Utils.parse(json, PriceChange.class);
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
