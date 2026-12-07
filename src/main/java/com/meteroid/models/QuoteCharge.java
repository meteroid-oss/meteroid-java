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
import com.meteroid.internal.Unions;
import com.meteroid.internal.Utils;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A charge the quote sells, as a plan's charge reads: its one price is the one quoted.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class QuoteCharge {
    @JsonProperty("add_on")
    private AddOnRef addOn;

    @JsonProperty("discount_percent")
    private BigDecimal discountPercent;

    @JsonProperty("origin")
    private QuoteChargeOrigin origin;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private QuoteCharge() {}

    private QuoteCharge(Builder builder) {
        this.addOn = builder.addOn;
        this.discountPercent = builder.discountPercent;
        this.origin = builder.origin;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code QuoteCharge}.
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
        builder.addOn = addOn;
        builder.discountPercent = discountPercent;
        builder.origin = origin;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The properties of {@link Charge}, which this schema extends.
     *
     * @return the properties of this part
     */
    public Charge charge() {
        return Unions.convert(additionalProperties, Charge.class);
    }

    /**
     * The {@code add_on} property.
     *
     * @return the value, empty when unset
     */
    public Optional<AddOnRef> addOn() {
        return Optional.ofNullable(addOn);
    }

    /**
     * The discount taken off its list price on the document, in percent.
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> discountPercent() {
        return Optional.ofNullable(discountPercent);
    }

    /**
     * The {@code origin} property.
     *
     * @return the value, never null
     */
    public QuoteChargeOrigin origin() {
        return Utils.required(origin, "origin");
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        Map<String, JsonNode> unknown = new LinkedHashMap<>(additionalProperties);
        unknown.keySet().retainAll(charge().additionalProperties().keySet());
        return Collections.unmodifiableMap(unknown);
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
        QuoteCharge that = (QuoteCharge) o;
        return Objects.equals(addOn, that.addOn)
                && Objects.equals(discountPercent, that.discountPercent)
                && Objects.equals(origin, that.origin)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(addOn, discountPercent, origin, additionalProperties);
    }

    @Override
    public String toString() {
        return "QuoteCharge{"
                + "addOn="
                + addOn
                + ", discountPercent="
                + discountPercent
                + ", origin="
                + origin
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link QuoteCharge}. */
    public static final class Builder {
        private AddOnRef addOn;
        private BigDecimal discountPercent;
        private QuoteChargeOrigin origin;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Sets the properties of {@link Charge}, which this schema extends.
         *
         * @param charge the properties
         * @return this builder
         */
        public Builder charge(Charge charge) {
            additionalProperties.putAll(Utils.properties(charge));
            return this;
        }

        /**
         * The {@code add_on} property.
         *
         * @param addOn the value
         * @return this builder
         */
        public Builder addOn(AddOnRef addOn) {
            this.addOn = addOn;
            return this;
        }

        /**
         * The discount taken off its list price on the document, in percent.
         *
         * @param discountPercent the value
         * @return this builder
         */
        public Builder discountPercent(BigDecimal discountPercent) {
            this.discountPercent = discountPercent;
            return this;
        }

        /**
         * The {@code origin} property.
         *
         * @param origin the value
         * @return this builder
         */
        public Builder origin(QuoteChargeOrigin origin) {
            this.origin = origin;
            return this;
        }

        /**
         * The {@code origin} property.
         *
         * @param origin the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder origin(String origin) {
            return origin(QuoteChargeOrigin.of(origin));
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
         * The {@code QuoteCharge}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public QuoteCharge build() {
            Utils.checkRequired(origin, "origin");
            return new QuoteCharge(this);
        }
    }

    /**
     * Parse {@code json} as {@code QuoteCharge}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static QuoteCharge fromJson(String json) {
        return Utils.parse(json, QuoteCharge.class);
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
