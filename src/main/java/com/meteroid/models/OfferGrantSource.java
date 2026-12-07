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
 * Where a subscription's grant came from: the offer applied, and the coupon whose code gave it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OfferGrantSource {
    @JsonProperty("coupon")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private CouponRef coupon;

    @JsonProperty("offer")
    private OfferRef offer;

    @JsonProperty("type")
    private OfferGrantSourceType type;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OfferGrantSource() {}

    private OfferGrantSource(Builder builder) {
        this.coupon = builder.coupon;
        this.offer = builder.offer;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OfferGrantSource}.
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
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The coupon redeemed; null when no code gave it.
     *
     * @return the value, empty when null
     */
    public Optional<CouponRef> coupon() {
        return Optional.ofNullable(coupon);
    }

    /**
     * The {@code offer} property.
     *
     * @return the value, never null
     */
    public OfferRef offer() {
        return Utils.required(offer, "offer");
    }

    /**
     * The {@code type} property.
     *
     * @return the value, never null
     */
    public OfferGrantSourceType type() {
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
        OfferGrantSource that = (OfferGrantSource) o;
        return Objects.equals(coupon, that.coupon)
                && Objects.equals(offer, that.offer)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(coupon, offer, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "OfferGrantSource{"
                + "coupon="
                + coupon
                + ", offer="
                + offer
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OfferGrantSource}. */
    public static final class Builder {
        private CouponRef coupon;
        private OfferRef offer;
        private OfferGrantSourceType type;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The coupon redeemed; null when no code gave it.
         *
         * @param coupon the value
         * @return this builder
         */
        public Builder coupon(CouponRef coupon) {
            this.coupon = coupon;
            return this;
        }

        /**
         * The {@code offer} property.
         *
         * @param offer the value
         * @return this builder
         */
        public Builder offer(OfferRef offer) {
            this.offer = offer;
            return this;
        }

        /**
         * The {@code type} property.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(OfferGrantSourceType type) {
            this.type = type;
            return this;
        }

        /**
         * The {@code type} property.
         *
         * @param type the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder type(String type) {
            return type(OfferGrantSourceType.of(type));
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
         * The {@code OfferGrantSource}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OfferGrantSource build() {
            Utils.checkRequired(offer, "offer");
            Utils.checkRequired(type, "type");
            return new OfferGrantSource(this);
        }
    }

    /**
     * Parse {@code json} as {@code OfferGrantSource}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static OfferGrantSource fromJson(String json) {
        return Utils.parse(json, OfferGrantSource.class);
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
