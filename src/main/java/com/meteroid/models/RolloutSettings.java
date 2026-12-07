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
import java.time.LocalDate;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * How a rollout moves each subscription: dates, prices and who decides.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RolloutSettings {
    @JsonProperty("cap_percent")
    private BigDecimal capPercent;

    @JsonProperty("contract_cap")
    private RolloutContractCap contractCap;

    @JsonProperty("delay_months")
    private Integer delayMonths;

    @JsonProperty("negotiated")
    private RolloutNegotiatedPrices negotiated;

    @JsonProperty("notice_days")
    private Integer noticeDays;

    @JsonProperty("notify")
    private Boolean notify_;

    @JsonProperty("ramp")
    private Boolean ramp;

    @JsonProperty("review_days")
    private Integer reviewDays;

    @JsonProperty("review_default")
    private RolloutReviewDefault reviewDefault;

    @JsonProperty("sales_led")
    private RolloutSalesLed salesLed;

    @JsonProperty("shock_percent")
    private Integer shockPercent;

    @JsonProperty("start_after")
    private LocalDate startAfter;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RolloutSettings() {}

    private RolloutSettings(Builder builder) {
        this.capPercent = builder.capPercent;
        this.contractCap = builder.contractCap;
        this.delayMonths = builder.delayMonths;
        this.negotiated = builder.negotiated;
        this.noticeDays = builder.noticeDays;
        this.notify_ = builder.notify_;
        this.ramp = builder.ramp;
        this.reviewDays = builder.reviewDays;
        this.reviewDefault = builder.reviewDefault;
        this.salesLed = builder.salesLed;
        this.shockPercent = builder.shockPercent;
        this.startAfter = builder.startAfter;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RolloutSettings}.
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
        builder.capPercent = capPercent;
        builder.contractCap = contractCap;
        builder.delayMonths = delayMonths;
        builder.negotiated = negotiated;
        builder.noticeDays = noticeDays;
        builder.notify_ = notify_;
        builder.ramp = ramp;
        builder.reviewDays = reviewDays;
        builder.reviewDefault = reviewDefault;
        builder.salesLed = salesLed;
        builder.shockPercent = shockPercent;
        builder.startAfter = startAfter;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * No price rises more than this percent.
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> capPercent() {
        return Optional.ofNullable(capPercent);
    }

    /**
     * The {@code contract_cap} property.
     *
     * @return the value, never null
     */
    public RolloutContractCap contractCap() {
        return Utils.required(contractCap, "contract_cap");
    }

    /**
     * The {@code delay_months} property.
     *
     * @return the value, never null
     */
    public Integer delayMonths() {
        return Utils.required(delayMonths, "delay_months");
    }

    /**
     * The {@code negotiated} property.
     *
     * @return the value, never null
     */
    public RolloutNegotiatedPrices negotiated() {
        return Utils.required(negotiated, "negotiated");
    }

    /**
     * Days its customer is told ahead: nothing moves sooner.
     *
     * @return the value, never null
     */
    public Integer noticeDays() {
        return Utils.required(noticeDays, "notice_days");
    }

    /**
     * Whether customers are told of their change.
     *
     * @return the value, never null
     */
    public Boolean notify_() {
        return Utils.required(notify_, "notify");
    }

    /**
     * Between half the shock line and it, half of each price change first.
     *
     * @return the value, never null
     */
    public Boolean ramp() {
        return Utils.required(ramp, "ramp");
    }

    /**
     * Days an owner has to decide once scheduled.
     *
     * @return the value, never null
     */
    public Integer reviewDays() {
        return Utils.required(reviewDays, "review_days");
    }

    /**
     * The {@code review_default} property.
     *
     * @return the value, never null
     */
    public RolloutReviewDefault reviewDefault() {
        return Utils.required(reviewDefault, "review_default");
    }

    /**
     * The {@code sales_led} property.
     *
     * @return the value, never null
     */
    public RolloutSalesLed salesLed() {
        return Utils.required(salesLed, "sales_led");
    }

    /**
     * Over it, a self-serve increase is delayed by <code>delay_months</code>; absent: never.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> shockPercent() {
        return Optional.ofNullable(shockPercent);
    }

    /**
     * Nothing moves before it.
     *
     * @return the value, empty when unset
     */
    public Optional<LocalDate> startAfter() {
        return Optional.ofNullable(startAfter);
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
        RolloutSettings that = (RolloutSettings) o;
        return Objects.equals(capPercent, that.capPercent)
                && Objects.equals(contractCap, that.contractCap)
                && Objects.equals(delayMonths, that.delayMonths)
                && Objects.equals(negotiated, that.negotiated)
                && Objects.equals(noticeDays, that.noticeDays)
                && Objects.equals(notify_, that.notify_)
                && Objects.equals(ramp, that.ramp)
                && Objects.equals(reviewDays, that.reviewDays)
                && Objects.equals(reviewDefault, that.reviewDefault)
                && Objects.equals(salesLed, that.salesLed)
                && Objects.equals(shockPercent, that.shockPercent)
                && Objects.equals(startAfter, that.startAfter)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                capPercent,
                contractCap,
                delayMonths,
                negotiated,
                noticeDays,
                notify_,
                ramp,
                reviewDays,
                reviewDefault,
                salesLed,
                shockPercent,
                startAfter,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RolloutSettings{"
                + "capPercent="
                + capPercent
                + ", contractCap="
                + contractCap
                + ", delayMonths="
                + delayMonths
                + ", negotiated="
                + negotiated
                + ", noticeDays="
                + noticeDays
                + ", notify_="
                + notify_
                + ", ramp="
                + ramp
                + ", reviewDays="
                + reviewDays
                + ", reviewDefault="
                + reviewDefault
                + ", salesLed="
                + salesLed
                + ", shockPercent="
                + shockPercent
                + ", startAfter="
                + startAfter
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RolloutSettings}. */
    public static final class Builder {
        private BigDecimal capPercent;
        private RolloutContractCap contractCap;
        private Integer delayMonths;
        private RolloutNegotiatedPrices negotiated;
        private Integer noticeDays;
        private Boolean notify_;
        private Boolean ramp;
        private Integer reviewDays;
        private RolloutReviewDefault reviewDefault;
        private RolloutSalesLed salesLed;
        private Integer shockPercent;
        private LocalDate startAfter;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * No price rises more than this percent.
         *
         * @param capPercent the value
         * @return this builder
         */
        public Builder capPercent(BigDecimal capPercent) {
            this.capPercent = capPercent;
            return this;
        }

        /**
         * The {@code contract_cap} property.
         *
         * @param contractCap the value
         * @return this builder
         */
        public Builder contractCap(RolloutContractCap contractCap) {
            this.contractCap = contractCap;
            return this;
        }

        /**
         * The {@code contract_cap} property.
         *
         * @param contractCap the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder contractCap(String contractCap) {
            return contractCap(RolloutContractCap.of(contractCap));
        }

        /**
         * The {@code delay_months} property.
         *
         * @param delayMonths the value
         * @return this builder
         */
        public Builder delayMonths(Integer delayMonths) {
            this.delayMonths = delayMonths;
            return this;
        }

        /**
         * The {@code negotiated} property.
         *
         * @param negotiated the value
         * @return this builder
         */
        public Builder negotiated(RolloutNegotiatedPrices negotiated) {
            this.negotiated = negotiated;
            return this;
        }

        /**
         * The {@code negotiated} property.
         *
         * @param negotiated the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder negotiated(String negotiated) {
            return negotiated(RolloutNegotiatedPrices.of(negotiated));
        }

        /**
         * Days its customer is told ahead: nothing moves sooner.
         *
         * @param noticeDays the value
         * @return this builder
         */
        public Builder noticeDays(Integer noticeDays) {
            this.noticeDays = noticeDays;
            return this;
        }

        /**
         * Whether customers are told of their change.
         *
         * @param notify_ the value
         * @return this builder
         */
        public Builder notify_(Boolean notify_) {
            this.notify_ = notify_;
            return this;
        }

        /**
         * Between half the shock line and it, half of each price change first.
         *
         * @param ramp the value
         * @return this builder
         */
        public Builder ramp(Boolean ramp) {
            this.ramp = ramp;
            return this;
        }

        /**
         * Days an owner has to decide once scheduled.
         *
         * @param reviewDays the value
         * @return this builder
         */
        public Builder reviewDays(Integer reviewDays) {
            this.reviewDays = reviewDays;
            return this;
        }

        /**
         * The {@code review_default} property.
         *
         * @param reviewDefault the value
         * @return this builder
         */
        public Builder reviewDefault(RolloutReviewDefault reviewDefault) {
            this.reviewDefault = reviewDefault;
            return this;
        }

        /**
         * The {@code review_default} property.
         *
         * @param reviewDefault the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder reviewDefault(String reviewDefault) {
            return reviewDefault(RolloutReviewDefault.of(reviewDefault));
        }

        /**
         * The {@code sales_led} property.
         *
         * @param salesLed the value
         * @return this builder
         */
        public Builder salesLed(RolloutSalesLed salesLed) {
            this.salesLed = salesLed;
            return this;
        }

        /**
         * The {@code sales_led} property.
         *
         * @param salesLed the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder salesLed(String salesLed) {
            return salesLed(RolloutSalesLed.of(salesLed));
        }

        /**
         * Over it, a self-serve increase is delayed by <code>delay_months</code>; absent: never.
         *
         * @param shockPercent the value
         * @return this builder
         */
        public Builder shockPercent(Integer shockPercent) {
            this.shockPercent = shockPercent;
            return this;
        }

        /**
         * Nothing moves before it.
         *
         * @param startAfter the value
         * @return this builder
         */
        public Builder startAfter(LocalDate startAfter) {
            this.startAfter = startAfter;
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
         * The {@code RolloutSettings}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RolloutSettings build() {
            Utils.checkRequired(contractCap, "contract_cap");
            Utils.checkRequired(delayMonths, "delay_months");
            Utils.checkRequired(negotiated, "negotiated");
            Utils.checkRequired(noticeDays, "notice_days");
            Utils.checkRequired(notify_, "notify");
            Utils.checkRequired(ramp, "ramp");
            Utils.checkRequired(reviewDays, "review_days");
            Utils.checkRequired(reviewDefault, "review_default");
            Utils.checkRequired(salesLed, "sales_led");
            return new RolloutSettings(this);
        }
    }

    /**
     * Parse {@code json} as {@code RolloutSettings}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static RolloutSettings fromJson(String json) {
        return Utils.parse(json, RolloutSettings.class);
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
