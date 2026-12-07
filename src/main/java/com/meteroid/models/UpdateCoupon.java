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
 * A merge patch: a field left out is unchanged, <code>null</code> clears it. The code, the
 * redemption limit and <code>reusable</code> never change. A coupon with a discount takes <code>
 * discount</code> (replaced whole, never switching between promotional credit and an invoice
 * discount) and <code>duration</code>; a coupon giving an offer takes <code>offer</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateCoupon {
    @JsonProperty("applies_to")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CouponAppliesToPatch> appliesTo = JsonField.missing();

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

    @JsonProperty("valid_from")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> validFrom = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateCoupon() {}

    private UpdateCoupon(Builder builder) {
        this.appliesTo = builder.appliesTo;
        this.description = builder.description;
        this.discount = builder.discount;
        this.duration = builder.duration;
        this.eligibility = builder.eligibility;
        this.expiresAt = builder.expiresAt;
        this.offer = builder.offer;
        this.validFrom = builder.validFrom;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateCoupon}.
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
        builder.description = description;
        builder.discount = discount;
        builder.duration = duration;
        builder.eligibility = eligibility;
        builder.expiresAt = expiresAt;
        builder.offer = offer;
        builder.validFrom = validFrom;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code applies_to} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CouponAppliesToPatch> appliesTo() {
        return appliesTo.asOptional();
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
     * The {@code discount} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CouponDiscount> discount() {
        return discount.asOptional();
    }

    /**
     * <code>forever</code> or <code>months</code>; past redemptions keep theirs.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DurationInput> duration() {
        return duration.asOptional();
    }

    /**
     * The {@code eligibility} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CouponEligibility> eligibility() {
        return eligibility.asOptional();
    }

    /**
     * The {@code expires_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> expiresAt() {
        return expiresAt.asOptional();
    }

    /**
     * The catalog offer it gives from its next redemption, by code or id; past redemptions keep
     * what they were given.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> offer() {
        return offer.asOptional();
    }

    /**
     * The {@code valid_from} property.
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
        UpdateCoupon that = (UpdateCoupon) o;
        return Objects.equals(appliesTo, that.appliesTo)
                && Objects.equals(description, that.description)
                && Objects.equals(discount, that.discount)
                && Objects.equals(duration, that.duration)
                && Objects.equals(eligibility, that.eligibility)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(offer, that.offer)
                && Objects.equals(validFrom, that.validFrom)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                appliesTo,
                description,
                discount,
                duration,
                eligibility,
                expiresAt,
                offer,
                validFrom,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateCoupon{"
                + "appliesTo="
                + appliesTo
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
                + ", validFrom="
                + validFrom
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateCoupon}. */
    public static final class Builder {
        private JsonField<CouponAppliesToPatch> appliesTo = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private JsonField<CouponDiscount> discount = JsonField.missing();
        private JsonField<DurationInput> duration = JsonField.missing();
        private JsonField<CouponEligibility> eligibility = JsonField.missing();
        private JsonField<OffsetDateTime> expiresAt = JsonField.missing();
        private JsonField<String> offer = JsonField.missing();
        private JsonField<OffsetDateTime> validFrom = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code applies_to} property.
         *
         * @param appliesTo the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder appliesTo(CouponAppliesToPatch appliesTo) {
            this.appliesTo = JsonField.ofNullable(appliesTo);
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
         * The {@code discount} property.
         *
         * @param discount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder discount(CouponDiscount discount) {
            this.discount = JsonField.ofNullable(discount);
            return this;
        }

        /**
         * <code>forever</code> or <code>months</code>; past redemptions keep theirs.
         *
         * @param duration the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder duration(DurationInput duration) {
            this.duration = JsonField.ofNullable(duration);
            return this;
        }

        /**
         * The {@code eligibility} property.
         *
         * @param eligibility the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder eligibility(CouponEligibility eligibility) {
            this.eligibility = JsonField.ofNullable(eligibility);
            return this;
        }

        /**
         * The {@code expires_at} property.
         *
         * @param expiresAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expiresAt(OffsetDateTime expiresAt) {
            this.expiresAt = JsonField.ofNullable(expiresAt);
            return this;
        }

        /**
         * The catalog offer it gives from its next redemption, by code or id; past redemptions keep
         * what they were given.
         *
         * @param offer the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder offer(String offer) {
            this.offer = JsonField.ofNullable(offer);
            return this;
        }

        /**
         * The {@code valid_from} property.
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
         * The {@code UpdateCoupon}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateCoupon build() {
            return new UpdateCoupon(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateCoupon}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static UpdateCoupon fromJson(String json) {
        return Utils.parse(json, UpdateCoupon.class);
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
