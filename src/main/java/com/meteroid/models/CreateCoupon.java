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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A coupon to create: exactly one of <code>discount</code> and <code>offer</code>. Its code, what
 * it gives, its redemption limit and <code>reusable</code> never change after, but the offer a
 * coupon gives.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateCoupon {
    @JsonProperty("applies_to")
    private CouponAppliesTo appliesTo;

    @JsonProperty("code")
    private String code;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("discount")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CouponDiscount> discount = JsonField.missing();

    @JsonProperty("duration")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DurationInput> duration = JsonField.missing();

    @JsonProperty("eligibility")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CouponEligibility> eligibility = JsonField.missing();

    @JsonProperty("expires_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> expiresAt = JsonField.missing();

    @JsonProperty("offer")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> offer = JsonField.missing();

    @JsonProperty("redemption_limit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> redemptionLimit = JsonField.missing();

    @JsonProperty("reusable")
    private Boolean reusable;

    @JsonProperty("valid_from")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> validFrom = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateCoupon() {}

    private CreateCoupon(Builder builder) {
        this.appliesTo = builder.appliesTo;
        this.code = builder.code;
        this.description = builder.description;
        this.discount = builder.discount;
        this.duration = builder.duration;
        this.eligibility = builder.eligibility;
        this.expiresAt = builder.expiresAt;
        this.offer = builder.offer;
        this.redemptionLimit = builder.redemptionLimit;
        this.reusable = builder.reusable;
        this.validFrom = builder.validFrom;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateCoupon}.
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
        builder.code = code;
        builder.description = description;
        builder.discount = discount;
        builder.duration = duration;
        builder.eligibility = eligibility;
        builder.expiresAt = expiresAt;
        builder.offer = offer;
        builder.redemptionLimit = redemptionLimit;
        builder.reusable = reusable;
        builder.validFrom = validFrom;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The plans and add-ons it may be redeemed with; anything when left out. A coupon giving an
     * offer is scoped to plans only.
     *
     * @return the value, empty when unset
     */
    public Optional<CouponAppliesTo> appliesTo() {
        return Optional.ofNullable(appliesTo);
    }

    /**
     * 1 to 64 ASCII letters, digits, <code>-</code> or <code>_</code>, unique among live coupons
     * ignoring case.
     *
     * @return the value, never null
     */
    public String code() {
        return Utils.required(code, "code");
    }

    /**
     * The {@code description} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * Its own discount or promotional credit.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CouponDiscount> discount() {
        return discount.asOptional();
    }

    /**
     * With a discount: <code>forever</code> when left out, else <code>months</code>. Promotional
     * credit and a coupon giving an offer take none.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DurationInput> duration() {
        return duration.asOptional();
    }

    /**
     * Who may redeem it; anyone with the code when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CouponEligibility> eligibility() {
        return eligibility.asOptional();
    }

    /**
     * Not redeemable from then on.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> expiresAt() {
        return expiresAt.asOptional();
    }

    /**
     * The catalog offer it gives, by code or id: live, not archived.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> offer() {
        return offer.asOptional();
    }

    /**
     * How many subscriptions may redeem it, 1 at least; no limit when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> redemptionLimit() {
        return redemptionLimit.asOptional();
    }

    /**
     * Never on promotional credit, nor on a coupon giving an offer that gives credit.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> reusable() {
        return Optional.ofNullable(reusable);
    }

    /**
     * Not redeemable before; before <code>expires_at</code> when both are sent.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> validFrom() {
        return validFrom.asOptional();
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
        CreateCoupon that = (CreateCoupon) o;
        return Objects.equals(appliesTo, that.appliesTo)
                && Objects.equals(code, that.code)
                && Objects.equals(description, that.description)
                && Objects.equals(discount, that.discount)
                && Objects.equals(duration, that.duration)
                && Objects.equals(eligibility, that.eligibility)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(offer, that.offer)
                && Objects.equals(redemptionLimit, that.redemptionLimit)
                && Objects.equals(reusable, that.reusable)
                && Objects.equals(validFrom, that.validFrom)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                appliesTo,
                code,
                description,
                discount,
                duration,
                eligibility,
                expiresAt,
                offer,
                redemptionLimit,
                reusable,
                validFrom,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateCoupon{"
                + "appliesTo="
                + appliesTo
                + ", code="
                + code
                + ", description="
                + description
                + ", discount="
                + discount
                + ", duration="
                + duration
                + ", eligibility="
                + eligibility
                + ", expiresAt="
                + expiresAt
                + ", offer="
                + offer
                + ", redemptionLimit="
                + redemptionLimit
                + ", reusable="
                + reusable
                + ", validFrom="
                + validFrom
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateCoupon}. */
    public static final class Builder {
        private CouponAppliesTo appliesTo;
        private String code;
        private JsonField<String> description = JsonField.missing();
        private JsonField<CouponDiscount> discount = JsonField.missing();
        private JsonField<DurationInput> duration = JsonField.missing();
        private JsonField<CouponEligibility> eligibility = JsonField.missing();
        private JsonField<OffsetDateTime> expiresAt = JsonField.missing();
        private JsonField<String> offer = JsonField.missing();
        private JsonField<Integer> redemptionLimit = JsonField.missing();
        private Boolean reusable;
        private JsonField<OffsetDateTime> validFrom = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The plans and add-ons it may be redeemed with; anything when left out. A coupon giving an
         * offer is scoped to plans only.
         *
         * @param appliesTo the value
         * @return this builder
         */
        public Builder appliesTo(CouponAppliesTo appliesTo) {
            this.appliesTo = appliesTo;
            return this;
        }

        /**
         * 1 to 64 ASCII letters, digits, <code>-</code> or <code>_</code>, unique among live
         * coupons ignoring case.
         *
         * @param code the value
         * @return this builder
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * The {@code description} property.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * Its own discount or promotional credit.
         *
         * @param discount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder discount(CouponDiscount discount) {
            this.discount = JsonField.ofNullable(discount);
            return this;
        }

        /**
         * With a discount: <code>forever</code> when left out, else <code>months</code>.
         * Promotional credit and a coupon giving an offer take none.
         *
         * @param duration the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder duration(DurationInput duration) {
            this.duration = JsonField.ofNullable(duration);
            return this;
        }

        /**
         * Who may redeem it; anyone with the code when left out.
         *
         * @param eligibility the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder eligibility(CouponEligibility eligibility) {
            this.eligibility = JsonField.ofNullable(eligibility);
            return this;
        }

        /**
         * Not redeemable from then on.
         *
         * @param expiresAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expiresAt(OffsetDateTime expiresAt) {
            this.expiresAt = JsonField.ofNullable(expiresAt);
            return this;
        }

        /**
         * The catalog offer it gives, by code or id: live, not archived.
         *
         * @param offer the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder offer(String offer) {
            this.offer = JsonField.ofNullable(offer);
            return this;
        }

        /**
         * How many subscriptions may redeem it, 1 at least; no limit when left out.
         *
         * @param redemptionLimit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder redemptionLimit(Integer redemptionLimit) {
            this.redemptionLimit = JsonField.ofNullable(redemptionLimit);
            return this;
        }

        /**
         * Never on promotional credit, nor on a coupon giving an offer that gives credit.
         *
         * @param reusable the value
         * @return this builder
         */
        public Builder reusable(Boolean reusable) {
            this.reusable = reusable;
            return this;
        }

        /**
         * Not redeemable before; before <code>expires_at</code> when both are sent.
         *
         * @param validFrom the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder validFrom(OffsetDateTime validFrom) {
            this.validFrom = JsonField.ofNullable(validFrom);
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
         * The {@code CreateCoupon}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateCoupon build() {
            Utils.checkRequired(code, "code");
            return new CreateCoupon(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateCoupon}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreateCoupon fromJson(String json) {
        return Utils.parse(json, CreateCoupon.class);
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
