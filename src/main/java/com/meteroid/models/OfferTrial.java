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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * An offer's trial: a free period before billing, and what its end does.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OfferTrial {
    @JsonProperty("at_end")
    private TrialAtEnd atEnd;

    @JsonProperty("days")
    private Integer days;

    @JsonProperty("entitlements_from")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private PlanRef entitlementsFrom;

    @JsonProperty("missing_payment_method")
    private TrialMissingPaymentMethod missingPaymentMethod;

    @JsonProperty("payment_method")
    private TrialPaymentMethod paymentMethod;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OfferTrial() {}

    private OfferTrial(Builder builder) {
        this.atEnd = builder.atEnd;
        this.days = builder.days;
        this.entitlementsFrom = builder.entitlementsFrom;
        this.missingPaymentMethod = builder.missingPaymentMethod;
        this.paymentMethod = builder.paymentMethod;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OfferTrial}.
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
        builder.atEnd = atEnd;
        builder.days = days;
        builder.entitlementsFrom = entitlementsFrom;
        builder.missingPaymentMethod = missingPaymentMethod;
        builder.paymentMethod = paymentMethod;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code at_end} property.
     *
     * @return the value, never null
     */
    public TrialAtEnd atEnd() {
        return Utils.required(atEnd, "at_end");
    }

    /**
     * Its length in days.
     *
     * @return the value, never null
     */
    public Integer days() {
        return Utils.required(days, "days");
    }

    /**
     * The plan whose entitlements it gives over the subscription's own (a reverse trial); null: the
     * subscription's plan's.
     *
     * @return the value, empty when null
     */
    public Optional<PlanRef> entitlementsFrom() {
        return Optional.ofNullable(entitlementsFrom);
    }

    /**
     * The {@code missing_payment_method} property.
     *
     * @return the value, never null
     */
    public TrialMissingPaymentMethod missingPaymentMethod() {
        return Utils.required(missingPaymentMethod, "missing_payment_method");
    }

    /**
     * The {@code payment_method} property.
     *
     * @return the value, never null
     */
    public TrialPaymentMethod paymentMethod() {
        return Utils.required(paymentMethod, "payment_method");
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
        OfferTrial that = (OfferTrial) o;
        return Objects.equals(atEnd, that.atEnd)
                && Objects.equals(days, that.days)
                && Objects.equals(entitlementsFrom, that.entitlementsFrom)
                && Objects.equals(missingPaymentMethod, that.missingPaymentMethod)
                && Objects.equals(paymentMethod, that.paymentMethod)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                atEnd,
                days,
                entitlementsFrom,
                missingPaymentMethod,
                paymentMethod,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "OfferTrial{"
                + "atEnd="
                + atEnd
                + ", days="
                + days
                + ", entitlementsFrom="
                + entitlementsFrom
                + ", missingPaymentMethod="
                + missingPaymentMethod
                + ", paymentMethod="
                + paymentMethod
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OfferTrial}. */
    public static final class Builder {
        private TrialAtEnd atEnd;
        private Integer days;
        private PlanRef entitlementsFrom;
        private TrialMissingPaymentMethod missingPaymentMethod;
        private TrialPaymentMethod paymentMethod;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code at_end} property.
         *
         * @param atEnd the value
         * @return this builder
         */
        public Builder atEnd(TrialAtEnd atEnd) {
            this.atEnd = atEnd;
            return this;
        }

        /**
         * Its length in days.
         *
         * @param days the value
         * @return this builder
         */
        public Builder days(Integer days) {
            this.days = days;
            return this;
        }

        /**
         * The plan whose entitlements it gives over the subscription's own (a reverse trial); null:
         * the subscription's plan's.
         *
         * @param entitlementsFrom the value
         * @return this builder
         */
        public Builder entitlementsFrom(PlanRef entitlementsFrom) {
            this.entitlementsFrom = entitlementsFrom;
            return this;
        }

        /**
         * The {@code missing_payment_method} property.
         *
         * @param missingPaymentMethod the value
         * @return this builder
         */
        public Builder missingPaymentMethod(TrialMissingPaymentMethod missingPaymentMethod) {
            this.missingPaymentMethod = missingPaymentMethod;
            return this;
        }

        /**
         * The {@code payment_method} property.
         *
         * @param paymentMethod the value
         * @return this builder
         */
        public Builder paymentMethod(TrialPaymentMethod paymentMethod) {
            this.paymentMethod = paymentMethod;
            return this;
        }

        /**
         * The {@code payment_method} property.
         *
         * @param paymentMethod the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder paymentMethod(String paymentMethod) {
            return paymentMethod(TrialPaymentMethod.of(paymentMethod));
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
         * The {@code OfferTrial}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OfferTrial build() {
            Utils.checkRequired(atEnd, "at_end");
            Utils.checkRequired(days, "days");
            Utils.checkRequired(missingPaymentMethod, "missing_payment_method");
            Utils.checkRequired(paymentMethod, "payment_method");
            return new OfferTrial(this);
        }
    }

    /**
     * Parse {@code json} as {@code OfferTrial}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static OfferTrial fromJson(String json) {
        return Utils.parse(json, OfferTrial.class);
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
