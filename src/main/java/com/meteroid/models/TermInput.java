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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TermInput {
    @JsonProperty("auto_renew")
    private Boolean autoRenew;

    @JsonProperty("cancellation")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<TermCancellation> cancellation = JsonField.missing();

    @JsonProperty("notice_days")
    private Integer noticeDays;

    @JsonProperty("renewal_months")
    private Integer renewalMonths;

    @JsonProperty("term_end")
    private LocalDate termEnd;

    @JsonProperty("uplift_percent")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BigDecimal> upliftPercent = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TermInput() {}

    private TermInput(Builder builder) {
        this.autoRenew = builder.autoRenew;
        this.cancellation = builder.cancellation;
        this.noticeDays = builder.noticeDays;
        this.renewalMonths = builder.renewalMonths;
        this.termEnd = builder.termEnd;
        this.upliftPercent = builder.upliftPercent;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TermInput}.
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
        builder.termEnd = termEnd;
        builder.upliftPercent = upliftPercent;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code auto_renew} property.
     *
     * @return the value, never null
     */
    public Boolean autoRenew() {
        return Utils.required(autoRenew, "auto_renew");
    }

    /**
     * When it may be cancelled before the term ends; the term's own when left out. A lock-in or an
     * early-termination fee other than the term's needs full contract terms.
     *
     * @return the value, empty when unset or null
     */
    public Optional<TermCancellation> cancellation() {
        return cancellation.asOptional();
    }

    /**
     * Days before the term's end an opt-out is still taken, at most 366.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> noticeDays() {
        return Optional.ofNullable(noticeDays);
    }

    /**
     * Each renewal's length.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> renewalMonths() {
        return Optional.ofNullable(renewalMonths);
    }

    /**
     * A renewal after today.
     *
     * @return the value, never null
     */
    public LocalDate termEnd() {
        return Utils.required(termEnd, "term_end");
    }

    /**
     * Prices raised by this percentage at each renewal.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BigDecimal> upliftPercent() {
        return upliftPercent.asOptional();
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
        TermInput that = (TermInput) o;
        return Objects.equals(autoRenew, that.autoRenew)
                && Objects.equals(cancellation, that.cancellation)
                && Objects.equals(noticeDays, that.noticeDays)
                && Objects.equals(renewalMonths, that.renewalMonths)
                && Objects.equals(termEnd, that.termEnd)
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
                termEnd,
                upliftPercent,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "TermInput{"
                + "autoRenew="
                + autoRenew
                + ", cancellation="
                + cancellation
                + ", noticeDays="
                + noticeDays
                + ", renewalMonths="
                + renewalMonths
                + ", termEnd="
                + termEnd
                + ", upliftPercent="
                + upliftPercent
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TermInput}. */
    public static final class Builder {
        private Boolean autoRenew;
        private JsonField<TermCancellation> cancellation = JsonField.missing();
        private Integer noticeDays;
        private Integer renewalMonths;
        private LocalDate termEnd;
        private JsonField<BigDecimal> upliftPercent = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code auto_renew} property.
         *
         * @param autoRenew the value
         * @return this builder
         */
        public Builder autoRenew(Boolean autoRenew) {
            this.autoRenew = autoRenew;
            return this;
        }

        /**
         * When it may be cancelled before the term ends; the term's own when left out. A lock-in or
         * an early-termination fee other than the term's needs full contract terms.
         *
         * @param cancellation the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cancellation(TermCancellation cancellation) {
            this.cancellation = JsonField.ofNullable(cancellation);
            return this;
        }

        /**
         * Days before the term's end an opt-out is still taken, at most 366.
         *
         * @param noticeDays the value
         * @return this builder
         */
        public Builder noticeDays(Integer noticeDays) {
            this.noticeDays = noticeDays;
            return this;
        }

        /**
         * Each renewal's length.
         *
         * @param renewalMonths the value
         * @return this builder
         */
        public Builder renewalMonths(Integer renewalMonths) {
            this.renewalMonths = renewalMonths;
            return this;
        }

        /**
         * A renewal after today.
         *
         * @param termEnd the value
         * @return this builder
         */
        public Builder termEnd(LocalDate termEnd) {
            this.termEnd = termEnd;
            return this;
        }

        /**
         * Prices raised by this percentage at each renewal.
         *
         * @param upliftPercent the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder upliftPercent(BigDecimal upliftPercent) {
            this.upliftPercent = JsonField.ofNullable(upliftPercent);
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
         * The {@code TermInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TermInput build() {
            Utils.checkRequired(autoRenew, "auto_renew");
            Utils.checkRequired(termEnd, "term_end");
            return new TermInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code TermInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static TermInput fromJson(String json) {
        return Utils.parse(json, TermInput.class);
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
