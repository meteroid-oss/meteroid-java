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

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A rollout's price change on a subscription: written on it to apply on <code>effective_date</code>
 * (<code>.scheduled</code>), in force (<code>.applied</code>), or withdrawn before its date (<code>
 * .withdrawn</code>).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PriceChangeEventData {
    @JsonProperty("after_amount")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> afterAmount = JsonField.missing();

    @JsonProperty("before_amount")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> beforeAmount = JsonField.missing();

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("customer_id")
    private String customerId;

    @JsonProperty("effective_date")
    private LocalDate effectiveDate;

    @JsonProperty("first_step_amount")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> firstStepAmount = JsonField.missing();

    @JsonProperty("lines")
    private List<PriceChangeLine> lines;

    @JsonProperty("occurred_at")
    private OffsetDateTime occurredAt;

    @JsonProperty("period_months")
    private Integer periodMonths;

    @JsonProperty("ramp_from")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<LocalDate> rampFrom = JsonField.missing();

    @JsonProperty("rollout_id")
    private String rolloutId;

    @JsonProperty("subscription_id")
    private String subscriptionId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PriceChangeEventData() {}

    private PriceChangeEventData(Builder builder) {
        this.afterAmount = builder.afterAmount;
        this.beforeAmount = builder.beforeAmount;
        this.currency = builder.currency;
        this.customerId = builder.customerId;
        this.effectiveDate = builder.effectiveDate;
        this.firstStepAmount = builder.firstStepAmount;
        this.lines = Utils.copyList(builder.lines);
        this.occurredAt = builder.occurredAt;
        this.periodMonths = builder.periodMonths;
        this.rampFrom = builder.rampFrom;
        this.rolloutId = builder.rolloutId;
        this.subscriptionId = builder.subscriptionId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PriceChangeEventData}.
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
        builder.customerId = customerId;
        builder.effectiveDate = effectiveDate;
        builder.firstStepAmount = firstStepAmount;
        builder.lines = Utils.mutableList(lines);
        builder.occurredAt = occurredAt;
        builder.periodMonths = periodMonths;
        builder.rampFrom = rampFrom;
        builder.rolloutId = rolloutId;
        builder.subscriptionId = subscriptionId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The same after the change.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> afterAmount() {
        return afterAmount.asOptional();
    }

    /**
     * A billing period's recurring amount before the change, in minor units, coupons taken off and
     * usage aside; absent when the date is past what can be projected.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> beforeAmount() {
        return beforeAmount.asOptional();
    }

    /**
     * The {@code currency} property.
     *
     * @return the value, never null
     */
    public String currency() {
        return Utils.required(currency, "currency");
    }

    /**
     * The {@code customer_id} property.
     *
     * @return the value, never null
     */
    public String customerId() {
        return Utils.required(customerId, "customer_id");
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
     * The same at a ramp's first step.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> firstStepAmount() {
        return firstStepAmount.asOptional();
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
     * The {@code occurred_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime occurredAt() {
        return Utils.required(occurredAt, "occurred_at");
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
     * @return the value, empty when unset or null
     */
    public Optional<LocalDate> rampFrom() {
        return rampFrom.asOptional();
    }

    /**
     * The {@code rollout_id} property.
     *
     * @return the value, never null
     */
    public String rolloutId() {
        return Utils.required(rolloutId, "rollout_id");
    }

    /**
     * The {@code subscription_id} property.
     *
     * @return the value, never null
     */
    public String subscriptionId() {
        return Utils.required(subscriptionId, "subscription_id");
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
        PriceChangeEventData that = (PriceChangeEventData) o;
        return Objects.equals(afterAmount, that.afterAmount)
                && Objects.equals(beforeAmount, that.beforeAmount)
                && Objects.equals(currency, that.currency)
                && Objects.equals(customerId, that.customerId)
                && Objects.equals(effectiveDate, that.effectiveDate)
                && Objects.equals(firstStepAmount, that.firstStepAmount)
                && Objects.equals(lines, that.lines)
                && Objects.equals(occurredAt, that.occurredAt)
                && Objects.equals(periodMonths, that.periodMonths)
                && Objects.equals(rampFrom, that.rampFrom)
                && Objects.equals(rolloutId, that.rolloutId)
                && Objects.equals(subscriptionId, that.subscriptionId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                afterAmount,
                beforeAmount,
                currency,
                customerId,
                effectiveDate,
                firstStepAmount,
                lines,
                occurredAt,
                periodMonths,
                rampFrom,
                rolloutId,
                subscriptionId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PriceChangeEventData{"
                + "afterAmount="
                + afterAmount
                + ", beforeAmount="
                + beforeAmount
                + ", currency="
                + currency
                + ", customerId="
                + customerId
                + ", effectiveDate="
                + effectiveDate
                + ", firstStepAmount="
                + firstStepAmount
                + ", lines="
                + lines
                + ", occurredAt="
                + occurredAt
                + ", periodMonths="
                + periodMonths
                + ", rampFrom="
                + rampFrom
                + ", rolloutId="
                + rolloutId
                + ", subscriptionId="
                + subscriptionId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PriceChangeEventData}. */
    public static final class Builder {
        private JsonField<Long> afterAmount = JsonField.missing();
        private JsonField<Long> beforeAmount = JsonField.missing();
        private String currency;
        private String customerId;
        private LocalDate effectiveDate;
        private JsonField<Long> firstStepAmount = JsonField.missing();
        private List<PriceChangeLine> lines;
        private OffsetDateTime occurredAt;
        private Integer periodMonths;
        private JsonField<LocalDate> rampFrom = JsonField.missing();
        private String rolloutId;
        private String subscriptionId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The same after the change.
         *
         * @param afterAmount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder afterAmount(Long afterAmount) {
            this.afterAmount = JsonField.ofNullable(afterAmount);
            return this;
        }

        /**
         * A billing period's recurring amount before the change, in minor units, coupons taken off
         * and usage aside; absent when the date is past what can be projected.
         *
         * @param beforeAmount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder beforeAmount(Long beforeAmount) {
            this.beforeAmount = JsonField.ofNullable(beforeAmount);
            return this;
        }

        /**
         * The {@code currency} property.
         *
         * @param currency the value
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * The {@code customer_id} property.
         *
         * @param customerId the value
         * @return this builder
         */
        public Builder customerId(String customerId) {
            this.customerId = customerId;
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
         * The same at a ramp's first step.
         *
         * @param firstStepAmount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder firstStepAmount(Long firstStepAmount) {
            this.firstStepAmount = JsonField.ofNullable(firstStepAmount);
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
         * The {@code occurred_at} property.
         *
         * @param occurredAt the value
         * @return this builder
         */
        public Builder occurredAt(OffsetDateTime occurredAt) {
            this.occurredAt = occurredAt;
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
         * @param rampFrom the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder rampFrom(LocalDate rampFrom) {
            this.rampFrom = JsonField.ofNullable(rampFrom);
            return this;
        }

        /**
         * The {@code rollout_id} property.
         *
         * @param rolloutId the value
         * @return this builder
         */
        public Builder rolloutId(String rolloutId) {
            this.rolloutId = rolloutId;
            return this;
        }

        /**
         * The {@code subscription_id} property.
         *
         * @param subscriptionId the value
         * @return this builder
         */
        public Builder subscriptionId(String subscriptionId) {
            this.subscriptionId = subscriptionId;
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
         * The {@code PriceChangeEventData}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PriceChangeEventData build() {
            Utils.checkRequired(currency, "currency");
            Utils.checkRequired(customerId, "customer_id");
            Utils.checkRequired(effectiveDate, "effective_date");
            Utils.checkRequired(lines, "lines");
            Utils.checkRequired(occurredAt, "occurred_at");
            Utils.checkRequired(periodMonths, "period_months");
            Utils.checkRequired(rolloutId, "rollout_id");
            Utils.checkRequired(subscriptionId, "subscription_id");
            return new PriceChangeEventData(this);
        }
    }

    /**
     * Parse {@code json} as {@code PriceChangeEventData}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static PriceChangeEventData fromJson(String json) {
        return Utils.parse(json, PriceChangeEventData.class);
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
