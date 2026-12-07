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
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A trial of its own terms: <code>days</code> or an <code>end_date</code> (exclusive), one of them.
 * It bills nothing; what it does at its end and without a payment method is the chosen offer's
 * unless given.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CustomTrial {
    @JsonProperty("at_end")
    private TrialAtEndInput atEnd;

    @JsonProperty("days")
    private Integer days;

    @JsonProperty("end_date")
    private LocalDate endDate;

    @JsonProperty("entitlements_from")
    private String entitlementsFrom;

    @JsonProperty("missing_payment_method")
    private TrialMissingPaymentMethodInput missingPaymentMethod;

    @JsonProperty("type")
    private String type = "custom";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CustomTrial() {}

    private CustomTrial(Builder builder) {
        this.atEnd = builder.atEnd;
        this.days = builder.days;
        this.endDate = builder.endDate;
        this.entitlementsFrom = builder.entitlementsFrom;
        this.missingPaymentMethod = builder.missingPaymentMethod;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CustomTrial}.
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
        builder.endDate = endDate;
        builder.entitlementsFrom = entitlementsFrom;
        builder.missingPaymentMethod = missingPaymentMethod;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * What its end does; the chosen offer's trial's when left out, else <code>convert</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<TrialAtEndInput> atEnd() {
        return Optional.ofNullable(atEnd);
    }

    /**
     * 1 to 3,650.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> days() {
        return Optional.ofNullable(days);
    }

    /**
     * After the billing start, 3,650 days at most.
     *
     * @return the value, empty when unset
     */
    public Optional<LocalDate> endDate() {
        return Optional.ofNullable(endDate);
    }

    /**
     * The plan whose entitlements it gives, by code or id; the chosen offer's trial's when left
     * out.
     *
     * @return the value, empty when unset
     */
    public Optional<String> entitlementsFrom() {
        return Optional.ofNullable(entitlementsFrom);
    }

    /**
     * What a converting end does without a payment method; the chosen offer's trial's when left
     * out, else <code>await_payment</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<TrialMissingPaymentMethodInput> missingPaymentMethod() {
        return Optional.ofNullable(missingPaymentMethod);
    }

    /**
     * <code>custom</code>: names this variant of <code>SubscriptionTrialInput</code>.
     *
     * @return the value, never null
     */
    public String type() {
        return Utils.required(type, "type");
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
        CustomTrial that = (CustomTrial) o;
        return Objects.equals(atEnd, that.atEnd)
                && Objects.equals(days, that.days)
                && Objects.equals(endDate, that.endDate)
                && Objects.equals(entitlementsFrom, that.entitlementsFrom)
                && Objects.equals(missingPaymentMethod, that.missingPaymentMethod)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                atEnd,
                days,
                endDate,
                entitlementsFrom,
                missingPaymentMethod,
                type,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CustomTrial{"
                + "atEnd="
                + atEnd
                + ", days="
                + days
                + ", endDate="
                + endDate
                + ", entitlementsFrom="
                + entitlementsFrom
                + ", missingPaymentMethod="
                + missingPaymentMethod
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CustomTrial}. */
    public static final class Builder {
        private TrialAtEndInput atEnd;
        private Integer days;
        private LocalDate endDate;
        private String entitlementsFrom;
        private TrialMissingPaymentMethodInput missingPaymentMethod;
        private String type = "custom";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * What its end does; the chosen offer's trial's when left out, else <code>convert</code>.
         *
         * @param atEnd the value
         * @return this builder
         */
        public Builder atEnd(TrialAtEndInput atEnd) {
            this.atEnd = atEnd;
            return this;
        }

        /**
         * 1 to 3,650.
         *
         * @param days the value
         * @return this builder
         */
        public Builder days(Integer days) {
            this.days = days;
            return this;
        }

        /**
         * After the billing start, 3,650 days at most.
         *
         * @param endDate the value
         * @return this builder
         */
        public Builder endDate(LocalDate endDate) {
            this.endDate = endDate;
            return this;
        }

        /**
         * The plan whose entitlements it gives, by code or id; the chosen offer's trial's when left
         * out.
         *
         * @param entitlementsFrom the value
         * @return this builder
         */
        public Builder entitlementsFrom(String entitlementsFrom) {
            this.entitlementsFrom = entitlementsFrom;
            return this;
        }

        /**
         * What a converting end does without a payment method; the chosen offer's trial's when left
         * out, else <code>await_payment</code>.
         *
         * @param missingPaymentMethod the value
         * @return this builder
         */
        public Builder missingPaymentMethod(TrialMissingPaymentMethodInput missingPaymentMethod) {
            this.missingPaymentMethod = missingPaymentMethod;
            return this;
        }

        /**
         * <code>custom</code>: names this variant of <code>SubscriptionTrialInput</code>.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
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
         * The {@code CustomTrial}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CustomTrial build() {
            Utils.checkRequired(type, "type");
            return new CustomTrial(this);
        }
    }

    /**
     * Parse {@code json} as {@code CustomTrial}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CustomTrial fromJson(String json) {
        return Utils.parse(json, CustomTrial.class);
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
