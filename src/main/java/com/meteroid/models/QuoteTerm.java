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
 * The contract term the quote signs (Enterprise): its subscription ends <code>term_months</code>
 * after its start, and renews by <code>renewal_months</code> when <code>auto_renew</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class QuoteTerm {
    @JsonProperty("auto_renew")
    private Boolean autoRenew;

    @JsonProperty("cancellation")
    private TermCancellation cancellation;

    @JsonProperty("notice_days")
    private Integer noticeDays;

    @JsonProperty("renewal_months")
    private Integer renewalMonths;

    @JsonProperty("term_months")
    private Integer termMonths;

    @JsonProperty("uplift_percent")
    private BigDecimal upliftPercent;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private QuoteTerm() {}

    private QuoteTerm(Builder builder) {
        this.autoRenew = builder.autoRenew;
        this.cancellation = builder.cancellation;
        this.noticeDays = builder.noticeDays;
        this.renewalMonths = builder.renewalMonths;
        this.termMonths = builder.termMonths;
        this.upliftPercent = builder.upliftPercent;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code QuoteTerm}.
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
        builder.autoRenew = autoRenew;
        builder.cancellation = cancellation;
        builder.noticeDays = noticeDays;
        builder.renewalMonths = renewalMonths;
        builder.termMonths = termMonths;
        builder.upliftPercent = upliftPercent;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * True when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> autoRenew() {
        return Optional.ofNullable(autoRenew);
    }

    /**
     * When it may be cancelled before its term ends; <code>anytime</code> when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<TermCancellation> cancellation() {
        return Optional.ofNullable(cancellation);
    }

    /**
     * Days before a term's end an opt-out is still accepted, fewer than the term lasts (28 days a
     * month of <code>term_months</code>); 0 when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> noticeDays() {
        return Optional.ofNullable(noticeDays);
    }

    /**
     * Each renewal's length, 1 to 120; <code>term_months</code> when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> renewalMonths() {
        return Optional.ofNullable(renewalMonths);
    }

    /**
     * 1 to 120, a whole number of every period its charges bill on.
     *
     * @return the value, never null
     */
    public Integer termMonths() {
        return Utils.required(termMonths, "term_months");
    }

    /**
     * The price rise at each renewal, in percent.
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> upliftPercent() {
        return Optional.ofNullable(upliftPercent);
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
        QuoteTerm that = (QuoteTerm) o;
        return Objects.equals(autoRenew, that.autoRenew)
                && Objects.equals(cancellation, that.cancellation)
                && Objects.equals(noticeDays, that.noticeDays)
                && Objects.equals(renewalMonths, that.renewalMonths)
                && Objects.equals(termMonths, that.termMonths)
                && Objects.equals(upliftPercent, that.upliftPercent)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                autoRenew,
                cancellation,
                noticeDays,
                renewalMonths,
                termMonths,
                upliftPercent,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "QuoteTerm{"
                + "autoRenew="
                + autoRenew
                + ", cancellation="
                + cancellation
                + ", noticeDays="
                + noticeDays
                + ", renewalMonths="
                + renewalMonths
                + ", termMonths="
                + termMonths
                + ", upliftPercent="
                + upliftPercent
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link QuoteTerm}. */
    public static final class Builder {
        private Boolean autoRenew;
        private TermCancellation cancellation;
        private Integer noticeDays;
        private Integer renewalMonths;
        private Integer termMonths;
        private BigDecimal upliftPercent;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * True when left out.
         *
         * @param autoRenew the value
         * @return this builder
         */
        public Builder autoRenew(Boolean autoRenew) {
            this.autoRenew = autoRenew;
            return this;
        }

        /**
         * When it may be cancelled before its term ends; <code>anytime</code> when left out.
         *
         * @param cancellation the value
         * @return this builder
         */
        public Builder cancellation(TermCancellation cancellation) {
            this.cancellation = cancellation;
            return this;
        }

        /**
         * Days before a term's end an opt-out is still accepted, fewer than the term lasts (28 days
         * a month of <code>term_months</code>); 0 when left out.
         *
         * @param noticeDays the value
         * @return this builder
         */
        public Builder noticeDays(Integer noticeDays) {
            this.noticeDays = noticeDays;
            return this;
        }

        /**
         * Each renewal's length, 1 to 120; <code>term_months</code> when left out.
         *
         * @param renewalMonths the value
         * @return this builder
         */
        public Builder renewalMonths(Integer renewalMonths) {
            this.renewalMonths = renewalMonths;
            return this;
        }

        /**
         * 1 to 120, a whole number of every period its charges bill on.
         *
         * @param termMonths the value
         * @return this builder
         */
        public Builder termMonths(Integer termMonths) {
            this.termMonths = termMonths;
            return this;
        }

        /**
         * The price rise at each renewal, in percent.
         *
         * @param upliftPercent the value
         * @return this builder
         */
        public Builder upliftPercent(BigDecimal upliftPercent) {
            this.upliftPercent = upliftPercent;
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
         * The {@code QuoteTerm}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public QuoteTerm build() {
            Utils.checkRequired(termMonths, "term_months");
            return new QuoteTerm(this);
        }
    }

    /**
     * Parse {@code json} as {@code QuoteTerm}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static QuoteTerm fromJson(String json) {
        return Utils.parse(json, QuoteTerm.class);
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
