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
 * A card's details, as its provider tells them.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PaymentCard {
    @JsonProperty("brand")
    private String brand;

    @JsonProperty("exp_month")
    private Integer expMonth;

    @JsonProperty("exp_year")
    private Integer expYear;

    @JsonProperty("last4")
    private String last4;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PaymentCard() {}

    private PaymentCard(Builder builder) {
        this.brand = builder.brand;
        this.expMonth = builder.expMonth;
        this.expYear = builder.expYear;
        this.last4 = builder.last4;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PaymentCard}.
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
        builder.brand = brand;
        builder.expMonth = expMonth;
        builder.expYear = expYear;
        builder.last4 = last4;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code brand} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> brand() {
        return Optional.ofNullable(brand);
    }

    /**
     * 1 to 12.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> expMonth() {
        return Optional.ofNullable(expMonth);
    }

    /**
     * The {@code exp_year} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> expYear() {
        return Optional.ofNullable(expYear);
    }

    /**
     * Its last four digits.
     *
     * @return the value, empty when unset
     */
    public Optional<String> last4() {
        return Optional.ofNullable(last4);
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
        PaymentCard that = (PaymentCard) o;
        return Objects.equals(brand, that.brand)
                && Objects.equals(expMonth, that.expMonth)
                && Objects.equals(expYear, that.expYear)
                && Objects.equals(last4, that.last4)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(brand, expMonth, expYear, last4, additionalProperties);
    }

    @Override
    public String toString() {
        return "PaymentCard{"
                + "brand="
                + brand
                + ", expMonth="
                + expMonth
                + ", expYear="
                + expYear
                + ", last4="
                + last4
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PaymentCard}. */
    public static final class Builder {
        private String brand;
        private Integer expMonth;
        private Integer expYear;
        private String last4;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code brand} property.
         *
         * @param brand the value
         * @return this builder
         */
        public Builder brand(String brand) {
            this.brand = brand;
            return this;
        }

        /**
         * 1 to 12.
         *
         * @param expMonth the value
         * @return this builder
         */
        public Builder expMonth(Integer expMonth) {
            this.expMonth = expMonth;
            return this;
        }

        /**
         * The {@code exp_year} property.
         *
         * @param expYear the value
         * @return this builder
         */
        public Builder expYear(Integer expYear) {
            this.expYear = expYear;
            return this;
        }

        /**
         * Its last four digits.
         *
         * @param last4 the value
         * @return this builder
         */
        public Builder last4(String last4) {
            this.last4 = last4;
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
         * The {@code PaymentCard}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PaymentCard build() {
            return new PaymentCard(this);
        }
    }

    /**
     * Parse {@code json} as {@code PaymentCard}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static PaymentCard fromJson(String json) {
        return Utils.parse(json, PaymentCard.class);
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
