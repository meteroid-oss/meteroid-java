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
import java.time.LocalDate;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A setting left out takes its default.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RolloutSettingsInput {
    @JsonProperty("cap_percent")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BigDecimal> capPercent = JsonField.missing();

    @JsonProperty("contract_cap")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RolloutContractCap> contractCap = JsonField.missing();

    @JsonProperty("delay_months")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> delayMonths = JsonField.missing();

    @JsonProperty("negotiated")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RolloutNegotiatedPrices> negotiated = JsonField.missing();

    @JsonProperty("notice_days")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> noticeDays = JsonField.missing();

    @JsonProperty("notify")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> notify_ = JsonField.missing();

    @JsonProperty("ramp")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> ramp = JsonField.missing();

    @JsonProperty("review_days")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> reviewDays = JsonField.missing();

    @JsonProperty("review_default")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RolloutReviewDefault> reviewDefault = JsonField.missing();

    @JsonProperty("sales_led")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RolloutSalesLed> salesLed = JsonField.missing();

    @JsonProperty("shock_percent")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> shockPercent = JsonField.missing();

    @JsonProperty("start_after")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<LocalDate> startAfter = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RolloutSettingsInput() {}

    private RolloutSettingsInput(Builder builder) {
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
     * A builder of {@code RolloutSettingsInput}.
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
     * No cap when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BigDecimal> capPercent() {
        return capPercent.asOptional();
    }

    /**
     * <code>contract_uplift</code> by default.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RolloutContractCap> contractCap() {
        return contractCap.asOptional();
    }

    /**
     * 6 by default, at most 36.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> delayMonths() {
        return delayMonths.asOptional();
    }

    /**
     * <code>keep_discount</code> by default.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RolloutNegotiatedPrices> negotiated() {
        return negotiated.asOptional();
    }

    /**
     * 30 by default, at most 365.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> noticeDays() {
        return noticeDays.asOptional();
    }

    /**
     * True by default: customers are told of their change.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> notify_() {
        return notify_.asOptional();
    }

    /**
     * False by default.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> ramp() {
        return ramp.asOptional();
    }

    /**
     * 14 by default, at most 90.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> reviewDays() {
        return reviewDays.asOptional();
    }

    /**
     * <code>keep</code> by default.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RolloutReviewDefault> reviewDefault() {
        return reviewDefault.asOptional();
    }

    /**
     * <code>owner_review</code> by default.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RolloutSalesLed> salesLed() {
        return salesLed.asOptional();
    }

    /**
     * Left out, no increase is delayed.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> shockPercent() {
        return shockPercent.asOptional();
    }

    /**
     * The {@code start_after} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<LocalDate> startAfter() {
        return startAfter.asOptional();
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
        RolloutSettingsInput that = (RolloutSettingsInput) o;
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
        return "RolloutSettingsInput{"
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

    /** Builds {@link RolloutSettingsInput}. */
    public static final class Builder {
        private JsonField<BigDecimal> capPercent = JsonField.missing();
        private JsonField<RolloutContractCap> contractCap = JsonField.missing();
        private JsonField<Integer> delayMonths = JsonField.missing();
        private JsonField<RolloutNegotiatedPrices> negotiated = JsonField.missing();
        private JsonField<Integer> noticeDays = JsonField.missing();
        private JsonField<Boolean> notify_ = JsonField.missing();
        private JsonField<Boolean> ramp = JsonField.missing();
        private JsonField<Integer> reviewDays = JsonField.missing();
        private JsonField<RolloutReviewDefault> reviewDefault = JsonField.missing();
        private JsonField<RolloutSalesLed> salesLed = JsonField.missing();
        private JsonField<Integer> shockPercent = JsonField.missing();
        private JsonField<LocalDate> startAfter = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * No cap when left out.
         *
         * @param capPercent the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder capPercent(BigDecimal capPercent) {
            this.capPercent = JsonField.ofNullable(capPercent);
            return this;
        }

        /**
         * <code>contract_uplift</code> by default.
         *
         * @param contractCap the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder contractCap(RolloutContractCap contractCap) {
            this.contractCap = JsonField.ofNullable(contractCap);
            return this;
        }

        /**
         * 6 by default, at most 36.
         *
         * @param delayMonths the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder delayMonths(Integer delayMonths) {
            this.delayMonths = JsonField.ofNullable(delayMonths);
            return this;
        }

        /**
         * <code>keep_discount</code> by default.
         *
         * @param negotiated the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder negotiated(RolloutNegotiatedPrices negotiated) {
            this.negotiated = JsonField.ofNullable(negotiated);
            return this;
        }

        /**
         * 30 by default, at most 365.
         *
         * @param noticeDays the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder noticeDays(Integer noticeDays) {
            this.noticeDays = JsonField.ofNullable(noticeDays);
            return this;
        }

        /**
         * True by default: customers are told of their change.
         *
         * @param notify_ the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder notify_(Boolean notify_) {
            this.notify_ = JsonField.ofNullable(notify_);
            return this;
        }

        /**
         * False by default.
         *
         * @param ramp the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ramp(Boolean ramp) {
            this.ramp = JsonField.ofNullable(ramp);
            return this;
        }

        /**
         * 14 by default, at most 90.
         *
         * @param reviewDays the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reviewDays(Integer reviewDays) {
            this.reviewDays = JsonField.ofNullable(reviewDays);
            return this;
        }

        /**
         * <code>keep</code> by default.
         *
         * @param reviewDefault the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reviewDefault(RolloutReviewDefault reviewDefault) {
            this.reviewDefault = JsonField.ofNullable(reviewDefault);
            return this;
        }

        /**
         * <code>owner_review</code> by default.
         *
         * @param salesLed the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder salesLed(RolloutSalesLed salesLed) {
            this.salesLed = JsonField.ofNullable(salesLed);
            return this;
        }

        /**
         * Left out, no increase is delayed.
         *
         * @param shockPercent the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder shockPercent(Integer shockPercent) {
            this.shockPercent = JsonField.ofNullable(shockPercent);
            return this;
        }

        /**
         * The {@code start_after} property.
         *
         * @param startAfter the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder startAfter(LocalDate startAfter) {
            this.startAfter = JsonField.ofNullable(startAfter);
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
         * The {@code RolloutSettingsInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RolloutSettingsInput build() {
            return new RolloutSettingsInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code RolloutSettingsInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static RolloutSettingsInput fromJson(String json) {
        return Utils.parse(json, RolloutSettingsInput.class);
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
