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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A code customers redeem: it gives its own discount or promotional credit, or a catalog offer,
 * fixed when it is created.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Coupon {
    @JsonProperty("applies_to")
    private CouponAppliesTo appliesTo;

    @JsonProperty("archived")
    private Boolean archived;

    @JsonProperty("code")
    private String code;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("description")
    private String description;

    @JsonProperty("disabled")
    private Boolean disabled;

    @JsonProperty("discount")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private CouponDiscount discount;

    @JsonProperty("duration")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private DurationModel duration;

    @JsonProperty("eligibility")
    private CouponEligibility eligibility;

    @JsonProperty("expires_at")
    private OffsetDateTime expiresAt;

    @JsonProperty("id")
    private String id;

    @JsonProperty("last_redemption_at")
    private OffsetDateTime lastRedemptionAt;

    @JsonProperty("offer")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private OfferRef offer;

    @JsonProperty("redemption_count")
    private Integer redemptionCount;

    @JsonProperty("redemption_limit")
    private Integer redemptionLimit;

    @JsonProperty("reusable")
    private Boolean reusable;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    @JsonProperty("valid_from")
    private OffsetDateTime validFrom;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Coupon() {}

    private Coupon(Builder builder) {
        this.appliesTo = builder.appliesTo;
        this.archived = builder.archived;
        this.code = builder.code;
        this.createdAt = builder.createdAt;
        this.description = builder.description;
        this.disabled = builder.disabled;
        this.discount = builder.discount;
        this.duration = builder.duration;
        this.eligibility = builder.eligibility;
        this.expiresAt = builder.expiresAt;
        this.id = builder.id;
        this.lastRedemptionAt = builder.lastRedemptionAt;
        this.offer = builder.offer;
        this.redemptionCount = builder.redemptionCount;
        this.redemptionLimit = builder.redemptionLimit;
        this.reusable = builder.reusable;
        this.updatedAt = builder.updatedAt;
        this.validFrom = builder.validFrom;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Coupon}.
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
        builder.appliesTo = appliesTo;
        builder.archived = archived;
        builder.code = code;
        builder.createdAt = createdAt;
        builder.description = description;
        builder.disabled = disabled;
        builder.discount = discount;
        builder.duration = duration;
        builder.eligibility = eligibility;
        builder.expiresAt = expiresAt;
        builder.id = id;
        builder.lastRedemptionAt = lastRedemptionAt;
        builder.offer = offer;
        builder.redemptionCount = redemptionCount;
        builder.redemptionLimit = redemptionLimit;
        builder.reusable = reusable;
        builder.updatedAt = updatedAt;
        builder.validFrom = validFrom;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The plans and add-ons it may be redeemed with.
     *
     * @return the value, never null
     */
    public CouponAppliesTo appliesTo() {
        return Utils.required(appliesTo, "applies_to");
    }

    /**
     * Archived: no longer redeemable, its code free for a new coupon.
     *
     * @return the value, never null
     */
    public Boolean archived() {
        return Utils.required(archived, "archived");
    }

    /**
     * What customers redeem: exactly, else ignoring the case of ASCII letters when one live coupon
     * matches so. A promotional credit code is stored upper-case.
     *
     * @return the value, never null
     */
    public String code() {
        return Utils.required(code, "code");
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The {@code description} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> description() {
        return Optional.ofNullable(description);
    }

    /**
     * Not redeemable until enabled again; its redemptions keep what they were given.
     *
     * @return the value, never null
     */
    public Boolean disabled() {
        return Utils.required(disabled, "disabled");
    }

    /**
     * What it takes off; null for a coupon giving an offer.
     *
     * @return the value, empty when null
     */
    public Optional<CouponDiscount> discount() {
        return Optional.ofNullable(discount);
    }

    /**
     * How long it discounts a subscription it is redeemed on; null for promotional credit and a
     * coupon giving an offer (its grants have their windows).
     *
     * @return the value, empty when null
     */
    public Optional<DurationModel> duration() {
        return Optional.ofNullable(duration);
    }

    /**
     * Absent: anyone with the code.
     *
     * @return the value, empty when unset
     */
    public Optional<CouponEligibility> eligibility() {
        return Optional.ofNullable(eligibility);
    }

    /**
     * Not redeemable from then on; its redemptions keep what they were given. Absent: it never
     * expires.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> expiresAt() {
        return Optional.ofNullable(expiresAt);
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * Absent: never redeemed.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> lastRedemptionAt() {
        return Optional.ofNullable(lastRedemptionAt);
    }

    /**
     * The catalog offer it gives; null for a coupon with a discount of its own.
     *
     * @return the value, empty when null
     */
    public Optional<OfferRef> offer() {
        return Optional.ofNullable(offer);
    }

    /**
     * How many times it was redeemed.
     *
     * @return the value, never null
     */
    public Integer redemptionCount() {
        return Utils.required(redemptionCount, "redemption_count");
    }

    /**
     * How many subscriptions may redeem it; none: no limit.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> redemptionLimit() {
        return Optional.ofNullable(redemptionLimit);
    }

    /**
     * One customer may redeem it more than once.
     *
     * @return the value, never null
     */
    public Boolean reusable() {
        return Utils.required(reusable, "reusable");
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
    }

    /**
     * Not redeemable before; none: from its creation.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> validFrom() {
        return Optional.ofNullable(validFrom);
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
        Coupon that = (Coupon) o;
        return Objects.equals(appliesTo, that.appliesTo)
                && Objects.equals(archived, that.archived)
                && Objects.equals(code, that.code)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(description, that.description)
                && Objects.equals(disabled, that.disabled)
                && Objects.equals(discount, that.discount)
                && Objects.equals(duration, that.duration)
                && Objects.equals(eligibility, that.eligibility)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(id, that.id)
                && Objects.equals(lastRedemptionAt, that.lastRedemptionAt)
                && Objects.equals(offer, that.offer)
                && Objects.equals(redemptionCount, that.redemptionCount)
                && Objects.equals(redemptionLimit, that.redemptionLimit)
                && Objects.equals(reusable, that.reusable)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(validFrom, that.validFrom)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                appliesTo,
                archived,
                code,
                createdAt,
                description,
                disabled,
                discount,
                duration,
                eligibility,
                expiresAt,
                id,
                lastRedemptionAt,
                offer,
                redemptionCount,
                redemptionLimit,
                reusable,
                updatedAt,
                validFrom,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "Coupon{"
                + "appliesTo="
                + appliesTo
                + ", archived="
                + archived
                + ", code="
                + code
                + ", createdAt="
                + createdAt
                + ", description="
                + description
                + ", disabled="
                + disabled
                + ", discount="
                + discount
                + ", duration="
                + duration
                + ", eligibility="
                + eligibility
                + ", expiresAt="
                + expiresAt
                + ", id="
                + id
                + ", lastRedemptionAt="
                + lastRedemptionAt
                + ", offer="
                + offer
                + ", redemptionCount="
                + redemptionCount
                + ", redemptionLimit="
                + redemptionLimit
                + ", reusable="
                + reusable
                + ", updatedAt="
                + updatedAt
                + ", validFrom="
                + validFrom
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Coupon}. */
    public static final class Builder {
        private CouponAppliesTo appliesTo;
        private Boolean archived;
        private String code;
        private OffsetDateTime createdAt;
        private String description;
        private Boolean disabled;
        private CouponDiscount discount;
        private DurationModel duration;
        private CouponEligibility eligibility;
        private OffsetDateTime expiresAt;
        private String id;
        private OffsetDateTime lastRedemptionAt;
        private OfferRef offer;
        private Integer redemptionCount;
        private Integer redemptionLimit;
        private Boolean reusable;
        private OffsetDateTime updatedAt;
        private OffsetDateTime validFrom;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The plans and add-ons it may be redeemed with.
         *
         * @param appliesTo the value
         * @return this builder
         */
        public Builder appliesTo(CouponAppliesTo appliesTo) {
            this.appliesTo = appliesTo;
            return this;
        }

        /**
         * Archived: no longer redeemable, its code free for a new coupon.
         *
         * @param archived the value
         * @return this builder
         */
        public Builder archived(Boolean archived) {
            this.archived = archived;
            return this;
        }

        /**
         * What customers redeem: exactly, else ignoring the case of ASCII letters when one live
         * coupon matches so. A promotional credit code is stored upper-case.
         *
         * @param code the value
         * @return this builder
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The {@code description} property.
         *
         * @param description the value
         * @return this builder
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * Not redeemable until enabled again; its redemptions keep what they were given.
         *
         * @param disabled the value
         * @return this builder
         */
        public Builder disabled(Boolean disabled) {
            this.disabled = disabled;
            return this;
        }

        /**
         * What it takes off; null for a coupon giving an offer.
         *
         * @param discount the value
         * @return this builder
         */
        public Builder discount(CouponDiscount discount) {
            this.discount = discount;
            return this;
        }

        /**
         * How long it discounts a subscription it is redeemed on; null for promotional credit and a
         * coupon giving an offer (its grants have their windows).
         *
         * @param duration the value
         * @return this builder
         */
        public Builder duration(DurationModel duration) {
            this.duration = duration;
            return this;
        }

        /**
         * Absent: anyone with the code.
         *
         * @param eligibility the value
         * @return this builder
         */
        public Builder eligibility(CouponEligibility eligibility) {
            this.eligibility = eligibility;
            return this;
        }

        /**
         * Not redeemable from then on; its redemptions keep what they were given. Absent: it never
         * expires.
         *
         * @param expiresAt the value
         * @return this builder
         */
        public Builder expiresAt(OffsetDateTime expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * Absent: never redeemed.
         *
         * @param lastRedemptionAt the value
         * @return this builder
         */
        public Builder lastRedemptionAt(OffsetDateTime lastRedemptionAt) {
            this.lastRedemptionAt = lastRedemptionAt;
            return this;
        }

        /**
         * The catalog offer it gives; null for a coupon with a discount of its own.
         *
         * @param offer the value
         * @return this builder
         */
        public Builder offer(OfferRef offer) {
            this.offer = offer;
            return this;
        }

        /**
         * How many times it was redeemed.
         *
         * @param redemptionCount the value
         * @return this builder
         */
        public Builder redemptionCount(Integer redemptionCount) {
            this.redemptionCount = redemptionCount;
            return this;
        }

        /**
         * How many subscriptions may redeem it; none: no limit.
         *
         * @param redemptionLimit the value
         * @return this builder
         */
        public Builder redemptionLimit(Integer redemptionLimit) {
            this.redemptionLimit = redemptionLimit;
            return this;
        }

        /**
         * One customer may redeem it more than once.
         *
         * @param reusable the value
         * @return this builder
         */
        public Builder reusable(Boolean reusable) {
            this.reusable = reusable;
            return this;
        }

        /**
         * The {@code updated_at} property.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        /**
         * Not redeemable before; none: from its creation.
         *
         * @param validFrom the value
         * @return this builder
         */
        public Builder validFrom(OffsetDateTime validFrom) {
            this.validFrom = validFrom;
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
         * The {@code Coupon}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Coupon build() {
            Utils.checkRequired(appliesTo, "applies_to");
            Utils.checkRequired(archived, "archived");
            Utils.checkRequired(code, "code");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(disabled, "disabled");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(redemptionCount, "redemption_count");
            Utils.checkRequired(reusable, "reusable");
            Utils.checkRequired(updatedAt, "updated_at");
            return new Coupon(this);
        }
    }

    /**
     * Parse {@code json} as {@code Coupon}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static Coupon fromJson(String json) {
        return Utils.parse(json, Coupon.class);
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
