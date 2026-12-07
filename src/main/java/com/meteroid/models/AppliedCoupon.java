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
import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A code redeemed on the subscription. A code with its own discount carries the discount as it was
 * redeemed (<code>id</code>, <code>duration</code>, its dates and <code>applied_count</code>); a
 * code giving a catalog offer names the offer, its grants carrying what it gives (<code>grants
 * </code>).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AppliedCoupon {
    @JsonProperty("applied_count")
    private Integer appliedCount;

    @JsonProperty("coupon")
    private CouponRef coupon;

    @JsonProperty("duration")
    private DurationModel duration;

    @JsonProperty("end_date")
    private LocalDate endDate;

    @JsonProperty("id")
    private String id;

    @JsonProperty("offer")
    private OfferRef offer;

    @JsonProperty("redeemed_at")
    private OffsetDateTime redeemedAt;

    @JsonProperty("start_date")
    private LocalDate startDate;

    @JsonProperty("status")
    private AppliedCouponStatus status;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AppliedCoupon() {}

    private AppliedCoupon(Builder builder) {
        this.appliedCount = builder.appliedCount;
        this.coupon = builder.coupon;
        this.duration = builder.duration;
        this.endDate = builder.endDate;
        this.id = builder.id;
        this.offer = builder.offer;
        this.redeemedAt = builder.redeemedAt;
        this.startDate = builder.startDate;
        this.status = builder.status;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AppliedCoupon}.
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
        builder.appliedCount = appliedCount;
        builder.coupon = coupon;
        builder.duration = duration;
        builder.endDate = endDate;
        builder.id = id;
        builder.offer = offer;
        builder.redeemedAt = redeemedAt;
        builder.startDate = startDate;
        builder.status = status;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Invoices it discounted; absent before the first.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> appliedCount() {
        return Optional.ofNullable(appliedCount);
    }

    /**
     * The coupon whose code was redeemed.
     *
     * @return the value, never null
     */
    public CouponRef coupon() {
        return Utils.required(coupon, "coupon");
    }

    /**
     * How long it discounts, as redeemed (an edit of the coupon reaches later redemptions only);
     * absent for credit and for a code giving an offer.
     *
     * @return the value, empty when unset
     */
    public Optional<DurationModel> duration() {
        return Optional.ofNullable(duration);
    }

    /**
     * Exclusive: the day it stops discounting, for one lasting months.
     *
     * @return the value, empty when unset
     */
    public Optional<LocalDate> endDate() {
        return Optional.ofNullable(endDate);
    }

    /**
     * The redemption of a code with its own discount, as a grant's <code>applied_coupon</code>
     * names one; absent for a code giving a catalog offer.
     *
     * @return the value, empty when unset
     */
    public Optional<String> id() {
        return Optional.ofNullable(id);
    }

    /**
     * The catalog offer the code gives; absent for a code with its own discount.
     *
     * @return the value, empty when unset
     */
    public Optional<OfferRef> offer() {
        return Optional.ofNullable(offer);
    }

    /**
     * When the code was redeemed.
     *
     * @return the value, never null
     */
    public OffsetDateTime redeemedAt() {
        return Utils.required(redeemedAt, "redeemed_at");
    }

    /**
     * The first day of the first period it discounts.
     *
     * @return the value, empty when unset
     */
    public Optional<LocalDate> startDate() {
        return Optional.ofNullable(startDate);
    }

    /**
     * Where the redemption stands.
     *
     * @return the value, never null
     */
    public AppliedCouponStatus status() {
        return Utils.required(status, "status");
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
        AppliedCoupon that = (AppliedCoupon) o;
        return Objects.equals(appliedCount, that.appliedCount)
                && Objects.equals(coupon, that.coupon)
                && Objects.equals(duration, that.duration)
                && Objects.equals(endDate, that.endDate)
                && Objects.equals(id, that.id)
                && Objects.equals(offer, that.offer)
                && Objects.equals(redeemedAt, that.redeemedAt)
                && Objects.equals(startDate, that.startDate)
                && Objects.equals(status, that.status)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                appliedCount,
                coupon,
                duration,
                endDate,
                id,
                offer,
                redeemedAt,
                startDate,
                status,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AppliedCoupon{"
                + "appliedCount="
                + appliedCount
                + ", coupon="
                + coupon
                + ", duration="
                + duration
                + ", endDate="
                + endDate
                + ", id="
                + id
                + ", offer="
                + offer
                + ", redeemedAt="
                + redeemedAt
                + ", startDate="
                + startDate
                + ", status="
                + status
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AppliedCoupon}. */
    public static final class Builder {
        private Integer appliedCount;
        private CouponRef coupon;
        private DurationModel duration;
        private LocalDate endDate;
        private String id;
        private OfferRef offer;
        private OffsetDateTime redeemedAt;
        private LocalDate startDate;
        private AppliedCouponStatus status;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Invoices it discounted; absent before the first.
         *
         * @param appliedCount the value
         * @return this builder
         */
        public Builder appliedCount(Integer appliedCount) {
            this.appliedCount = appliedCount;
            return this;
        }

        /**
         * The coupon whose code was redeemed.
         *
         * @param coupon the value
         * @return this builder
         */
        public Builder coupon(CouponRef coupon) {
            this.coupon = coupon;
            return this;
        }

        /**
         * How long it discounts, as redeemed (an edit of the coupon reaches later redemptions
         * only); absent for credit and for a code giving an offer.
         *
         * @param duration the value
         * @return this builder
         */
        public Builder duration(DurationModel duration) {
            this.duration = duration;
            return this;
        }

        /**
         * Exclusive: the day it stops discounting, for one lasting months.
         *
         * @param endDate the value
         * @return this builder
         */
        public Builder endDate(LocalDate endDate) {
            this.endDate = endDate;
            return this;
        }

        /**
         * The redemption of a code with its own discount, as a grant's <code>applied_coupon</code>
         * names one; absent for a code giving a catalog offer.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The catalog offer the code gives; absent for a code with its own discount.
         *
         * @param offer the value
         * @return this builder
         */
        public Builder offer(OfferRef offer) {
            this.offer = offer;
            return this;
        }

        /**
         * When the code was redeemed.
         *
         * @param redeemedAt the value
         * @return this builder
         */
        public Builder redeemedAt(OffsetDateTime redeemedAt) {
            this.redeemedAt = redeemedAt;
            return this;
        }

        /**
         * The first day of the first period it discounts.
         *
         * @param startDate the value
         * @return this builder
         */
        public Builder startDate(LocalDate startDate) {
            this.startDate = startDate;
            return this;
        }

        /**
         * Where the redemption stands.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(AppliedCouponStatus status) {
            this.status = status;
            return this;
        }

        /**
         * Where the redemption stands.
         *
         * @param status the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder status(String status) {
            return status(AppliedCouponStatus.of(status));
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
         * The {@code AppliedCoupon}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AppliedCoupon build() {
            Utils.checkRequired(coupon, "coupon");
            Utils.checkRequired(redeemedAt, "redeemed_at");
            Utils.checkRequired(status, "status");
            return new AppliedCoupon(this);
        }
    }

    /**
     * Parse {@code json} as {@code AppliedCoupon}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static AppliedCoupon fromJson(String json) {
        return Utils.parse(json, AppliedCoupon.class);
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
