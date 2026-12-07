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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * An offer's trial as written.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OfferTrialInput {
    @JsonProperty("at_end")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<TrialAtEndInput> atEnd = JsonField.missing();

    @JsonProperty("days")
    private Integer days;

    @JsonProperty("entitlements_from")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> entitlementsFrom = JsonField.missing();

    @JsonProperty("missing_payment_method")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<TrialMissingPaymentMethodInput> missingPaymentMethod = JsonField.missing();

    @JsonProperty("payment_method")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<TrialPaymentMethod> paymentMethod = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OfferTrialInput() {}

    private OfferTrialInput(Builder builder) {
        this.atEnd = builder.atEnd;
        this.days = builder.days;
        this.entitlementsFrom = builder.entitlementsFrom;
        this.missingPaymentMethod = builder.missingPaymentMethod;
        this.paymentMethod = builder.paymentMethod;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OfferTrialInput}.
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
     * <code>convert</code> when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<TrialAtEndInput> atEnd() {
        return atEnd.asOptional();
    }

    /**
     * The {@code days} property.
     *
     * @return the value, never null
     */
    public Integer days() {
        return Utils.required(days, "days");
    }

    /**
     * The plan whose entitlements it gives, by code or id; the subscription's plan's when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> entitlementsFrom() {
        return entitlementsFrom.asOptional();
    }

    /**
     * <code>await_payment</code> when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<TrialMissingPaymentMethodInput> missingPaymentMethod() {
        return missingPaymentMethod.asOptional();
    }

    /**
     * <code>required</code> when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<TrialPaymentMethod> paymentMethod() {
        return paymentMethod.asOptional();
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
        OfferTrialInput that = (OfferTrialInput) o;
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
        return "OfferTrialInput{"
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

    /** Builds {@link OfferTrialInput}. */
    public static final class Builder {
        private JsonField<TrialAtEndInput> atEnd = JsonField.missing();
        private Integer days;
        private JsonField<String> entitlementsFrom = JsonField.missing();
        private JsonField<TrialMissingPaymentMethodInput> missingPaymentMethod =
                JsonField.missing();
        private JsonField<TrialPaymentMethod> paymentMethod = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>convert</code> when left out.
         *
         * @param atEnd the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder atEnd(TrialAtEndInput atEnd) {
            this.atEnd = JsonField.ofNullable(atEnd);
            return this;
        }

        /**
         * The {@code days} property.
         *
         * @param days the value
         * @return this builder
         */
        public Builder days(Integer days) {
            this.days = days;
            return this;
        }

        /**
         * The plan whose entitlements it gives, by code or id; the subscription's plan's when left
         * out.
         *
         * @param entitlementsFrom the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder entitlementsFrom(String entitlementsFrom) {
            this.entitlementsFrom = JsonField.ofNullable(entitlementsFrom);
            return this;
        }

        /**
         * <code>await_payment</code> when left out.
         *
         * @param missingPaymentMethod the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder missingPaymentMethod(TrialMissingPaymentMethodInput missingPaymentMethod) {
            this.missingPaymentMethod = JsonField.ofNullable(missingPaymentMethod);
            return this;
        }

        /**
         * <code>required</code> when left out.
         *
         * @param paymentMethod the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder paymentMethod(TrialPaymentMethod paymentMethod) {
            this.paymentMethod = JsonField.ofNullable(paymentMethod);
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
         * The {@code OfferTrialInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OfferTrialInput build() {
            Utils.checkRequired(days, "days");
            return new OfferTrialInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code OfferTrialInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static OfferTrialInput fromJson(String json) {
        return Utils.parse(json, OfferTrialInput.class);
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
