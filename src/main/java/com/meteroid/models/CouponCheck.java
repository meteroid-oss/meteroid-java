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
 * Whether a code would be redeemed, what it names and gives, or why it is refused.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CouponCheck {
    @JsonProperty("coupon")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private CouponRef coupon;

    @JsonProperty("offer")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private OfferRef offer;

    @JsonProperty("refusal")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private CouponRefusal refusal;

    @JsonProperty("valid")
    private Boolean valid;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CouponCheck() {}

    private CouponCheck(Builder builder) {
        this.coupon = builder.coupon;
        this.offer = builder.offer;
        this.refusal = builder.refusal;
        this.valid = builder.valid;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CouponCheck}.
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
        builder.coupon = coupon;
        builder.offer = offer;
        builder.refusal = refusal;
        builder.valid = valid;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The coupon the code names; null when it names none.
     *
     * @return the value, empty when null
     */
    public Optional<CouponRef> coupon() {
        return Optional.ofNullable(coupon);
    }

    /**
     * The catalog offer the coupon gives; null for a coupon with a discount of its own.
     *
     * @return the value, empty when null
     */
    public Optional<OfferRef> offer() {
        return Optional.ofNullable(offer);
    }

    /**
     * Null when <code>valid</code>.
     *
     * @return the value, empty when null
     */
    public Optional<CouponRefusal> refusal() {
        return Optional.ofNullable(refusal);
    }

    /**
     * The {@code valid} property.
     *
     * @return the value, never null
     */
    public Boolean valid() {
        return Utils.required(valid, "valid");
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
        CouponCheck that = (CouponCheck) o;
        return Objects.equals(coupon, that.coupon)
                && Objects.equals(offer, that.offer)
                && Objects.equals(refusal, that.refusal)
                && Objects.equals(valid, that.valid)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(coupon, offer, refusal, valid, additionalProperties);
    }

    @Override
    public String toString() {
        return "CouponCheck{"
                + "coupon="
                + coupon
                + ", offer="
                + offer
                + ", refusal="
                + refusal
                + ", valid="
                + valid
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CouponCheck}. */
    public static final class Builder {
        private CouponRef coupon;
        private OfferRef offer;
        private CouponRefusal refusal;
        private Boolean valid;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The coupon the code names; null when it names none.
         *
         * @param coupon the value
         * @return this builder
         */
        public Builder coupon(CouponRef coupon) {
            this.coupon = coupon;
            return this;
        }

        /**
         * The catalog offer the coupon gives; null for a coupon with a discount of its own.
         *
         * @param offer the value
         * @return this builder
         */
        public Builder offer(OfferRef offer) {
            this.offer = offer;
            return this;
        }

        /**
         * Null when <code>valid</code>.
         *
         * @param refusal the value
         * @return this builder
         */
        public Builder refusal(CouponRefusal refusal) {
            this.refusal = refusal;
            return this;
        }

        /**
         * The {@code valid} property.
         *
         * @param valid the value
         * @return this builder
         */
        public Builder valid(Boolean valid) {
            this.valid = valid;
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
         * The {@code CouponCheck}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CouponCheck build() {
            Utils.checkRequired(valid, "valid");
            return new CouponCheck(this);
        }
    }

    /**
     * Parse {@code json} as {@code CouponCheck}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CouponCheck fromJson(String json) {
        return Utils.parse(json, CouponCheck.class);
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
