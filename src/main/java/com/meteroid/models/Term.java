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
 * The contract term: where it ends and whether it renews.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Term {
    @JsonProperty("auto_renew")
    private Boolean autoRenew;

    @JsonProperty("cancellation")
    private TermCancellation cancellation;

    @JsonProperty("notice_cutoff")
    private LocalDate noticeCutoff;

    @JsonProperty("notice_days")
    private Integer noticeDays;

    @JsonProperty("renewal_months")
    private Integer renewalMonths;

    @JsonProperty("term_end")
    private LocalDate termEnd;

    @JsonProperty("uplift_percent")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private BigDecimal upliftPercent;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Term() {}

    private Term(Builder builder) {
        this.autoRenew = builder.autoRenew;
        this.cancellation = builder.cancellation;
        this.noticeCutoff = builder.noticeCutoff;
        this.noticeDays = builder.noticeDays;
        this.renewalMonths = builder.renewalMonths;
        this.termEnd = builder.termEnd;
        this.upliftPercent = builder.upliftPercent;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Term}.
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
        builder.noticeCutoff = noticeCutoff;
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
     * When it may be cancelled before the term ends: <code>anytime</code>, <code>at_term_end</code>
     * (a lock-in, ended earlier only with <code>end_term_early</code> on <code>POST …/cancel</code>
     * ), or <code>with_fee</code>.
     *
     * @return the value, never null
     */
    public TermCancellation cancellation() {
        return Utils.required(cancellation, "cancellation");
    }

    /**
     * The last day an opt-out is taken.
     *
     * @return the value, never null
     */
    public LocalDate noticeCutoff() {
        return Utils.required(noticeCutoff, "notice_cutoff");
    }

    /**
     * The {@code notice_days} property.
     *
     * @return the value, never null
     */
    public Integer noticeDays() {
        return Utils.required(noticeDays, "notice_days");
    }

    /**
     * The {@code renewal_months} property.
     *
     * @return the value, never null
     */
    public Integer renewalMonths() {
        return Utils.required(renewalMonths, "renewal_months");
    }

    /**
     * The {@code term_end} property.
     *
     * @return the value, never null
     */
    public LocalDate termEnd() {
        return Utils.required(termEnd, "term_end");
    }

    /**
     * The {@code uplift_percent} property.
     *
     * @return the value, empty when null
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
        Term that = (Term) o;
        return Objects.equals(autoRenew, that.autoRenew)
                && Objects.equals(cancellation, that.cancellation)
                && Objects.equals(noticeCutoff, that.noticeCutoff)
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
                noticeCutoff,
                noticeDays,
                renewalMonths,
                termEnd,
                upliftPercent,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "Term{"
                + "autoRenew="
                + autoRenew
                + ", cancellation="
                + cancellation
                + ", noticeCutoff="
                + noticeCutoff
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

    /** Builds {@link Term}. */
    public static final class Builder {
        private Boolean autoRenew;
        private TermCancellation cancellation;
        private LocalDate noticeCutoff;
        private Integer noticeDays;
        private Integer renewalMonths;
        private LocalDate termEnd;
        private BigDecimal upliftPercent;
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
         * When it may be cancelled before the term ends: <code>anytime</code>, <code>at_term_end
         * </code> (a lock-in, ended earlier only with <code>end_term_early</code> on <code>
         * POST …/cancel</code>), or <code>with_fee</code>.
         *
         * @param cancellation the value
         * @return this builder
         */
        public Builder cancellation(TermCancellation cancellation) {
            this.cancellation = cancellation;
            return this;
        }

        /**
         * The last day an opt-out is taken.
         *
         * @param noticeCutoff the value
         * @return this builder
         */
        public Builder noticeCutoff(LocalDate noticeCutoff) {
            this.noticeCutoff = noticeCutoff;
            return this;
        }

        /**
         * The {@code notice_days} property.
         *
         * @param noticeDays the value
         * @return this builder
         */
        public Builder noticeDays(Integer noticeDays) {
            this.noticeDays = noticeDays;
            return this;
        }

        /**
         * The {@code renewal_months} property.
         *
         * @param renewalMonths the value
         * @return this builder
         */
        public Builder renewalMonths(Integer renewalMonths) {
            this.renewalMonths = renewalMonths;
            return this;
        }

        /**
         * The {@code term_end} property.
         *
         * @param termEnd the value
         * @return this builder
         */
        public Builder termEnd(LocalDate termEnd) {
            this.termEnd = termEnd;
            return this;
        }

        /**
         * The {@code uplift_percent} property.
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
         * The {@code Term}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Term build() {
            Utils.checkRequired(autoRenew, "auto_renew");
            Utils.checkRequired(cancellation, "cancellation");
            Utils.checkRequired(noticeCutoff, "notice_cutoff");
            Utils.checkRequired(noticeDays, "notice_days");
            Utils.checkRequired(renewalMonths, "renewal_months");
            Utils.checkRequired(termEnd, "term_end");
            return new Term(this);
        }
    }

    /**
     * Parse {@code json} as {@code Term}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static Term fromJson(String json) {
        return Utils.parse(json, Term.class);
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
