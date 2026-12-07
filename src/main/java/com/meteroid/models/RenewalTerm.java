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
 * How the contract term renews.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RenewalTerm {
    @JsonProperty("auto_renew")
    private Boolean autoRenew;

    @JsonProperty("notice_days")
    private Integer noticeDays;

    @JsonProperty("renewal_months")
    private Integer renewalMonths;

    @JsonProperty("uplift_percent")
    private BigDecimal upliftPercent;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RenewalTerm() {}

    private RenewalTerm(Builder builder) {
        this.autoRenew = builder.autoRenew;
        this.noticeDays = builder.noticeDays;
        this.renewalMonths = builder.renewalMonths;
        this.upliftPercent = builder.upliftPercent;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RenewalTerm}.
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
        builder.noticeDays = noticeDays;
        builder.renewalMonths = renewalMonths;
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
     * Days before the term's end an opt-out is still taken.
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
     * Percent added at the renewal to each fee priced by one amount.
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
        RenewalTerm that = (RenewalTerm) o;
        return Objects.equals(autoRenew, that.autoRenew)
                && Objects.equals(noticeDays, that.noticeDays)
                && Objects.equals(renewalMonths, that.renewalMonths)
                && Objects.equals(upliftPercent, that.upliftPercent)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                autoRenew, noticeDays, renewalMonths, upliftPercent, additionalProperties);
    }

    @Override
    public String toString() {
        return "RenewalTerm{"
                + "autoRenew="
                + autoRenew
                + ", noticeDays="
                + noticeDays
                + ", renewalMonths="
                + renewalMonths
                + ", upliftPercent="
                + upliftPercent
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RenewalTerm}. */
    public static final class Builder {
        private Boolean autoRenew;
        private Integer noticeDays;
        private Integer renewalMonths;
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
         * Days before the term's end an opt-out is still taken.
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
         * Percent added at the renewal to each fee priced by one amount.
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
         * The {@code RenewalTerm}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RenewalTerm build() {
            Utils.checkRequired(autoRenew, "auto_renew");
            Utils.checkRequired(noticeDays, "notice_days");
            Utils.checkRequired(renewalMonths, "renewal_months");
            return new RenewalTerm(this);
        }
    }

    /**
     * Parse {@code json} as {@code RenewalTerm}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static RenewalTerm fromJson(String json) {
        return Utils.parse(json, RenewalTerm.class);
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
