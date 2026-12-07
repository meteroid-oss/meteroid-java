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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * A discount grant on the subscription, billed through its coupon redemption.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SubscriptionDiscountGrant {
    @JsonProperty("add_ons")
    private List<AddOnRef> addOns;

    @JsonProperty("applied_at")
    private OffsetDateTime appliedAt;

    @JsonProperty("applied_coupon")
    private String appliedCoupon;

    @JsonProperty("dates")
    private GrantDates dates;

    @JsonProperty("discount")
    private DiscountValue discount;

    @JsonProperty("id")
    private String id;

    @JsonProperty("source")
    private OfferGrantSource source;

    @JsonProperty("status")
    private SubscriptionGrantStatus status;

    @JsonProperty("type")
    private String type = "discount";

    @JsonProperty("window")
    private OfferGrantWindow window;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SubscriptionDiscountGrant() {}

    private SubscriptionDiscountGrant(Builder builder) {
        this.addOns = Utils.copyList(builder.addOns);
        this.appliedAt = builder.appliedAt;
        this.appliedCoupon = builder.appliedCoupon;
        this.dates = builder.dates;
        this.discount = builder.discount;
        this.id = builder.id;
        this.source = builder.source;
        this.status = builder.status;
        this.type = builder.type;
        this.window = builder.window;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SubscriptionDiscountGrant}.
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
        builder.addOns = Utils.mutableList(addOns);
        builder.appliedAt = appliedAt;
        builder.appliedCoupon = appliedCoupon;
        builder.dates = dates;
        builder.discount = discount;
        builder.id = id;
        builder.source = source;
        builder.status = status;
        builder.type = type;
        builder.window = window;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Only these add-ons' lines; the whole invoice when empty.
     *
     * @return the value, never null
     */
    public List<AddOnRef> addOns() {
        return Utils.required(addOns, "add_ons");
    }

    /**
     * The {@code applied_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime appliedAt() {
        return Utils.required(appliedAt, "applied_at");
    }

    /**
     * The coupon redemption it bills through.
     *
     * @return the value, never null
     */
    public String appliedCoupon() {
        return Utils.required(appliedCoupon, "applied_coupon");
    }

    /**
     * The {@code dates} property.
     *
     * @return the value, never null
     */
    public GrantDates dates() {
        return Utils.required(dates, "dates");
    }

    /**
     * The {@code discount} property.
     *
     * @return the value, never null
     */
    public DiscountValue discount() {
        return Utils.required(discount, "discount");
    }

    /**
     * The offer's grant.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code source} property.
     *
     * @return the value, never null
     */
    public OfferGrantSource source() {
        return Utils.required(source, "source");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public SubscriptionGrantStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * <code>discount</code>: names this variant of <code>SubscriptionGrant</code>.
     *
     * @return the value, never null
     */
    public String type() {
        return Utils.required(type, "type");
    }

    /**
     * The {@code window} property.
     *
     * @return the value, never null
     */
    public OfferGrantWindow window() {
        return Utils.required(window, "window");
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
        SubscriptionDiscountGrant that = (SubscriptionDiscountGrant) o;
        return Objects.equals(addOns, that.addOns)
                && Objects.equals(appliedAt, that.appliedAt)
                && Objects.equals(appliedCoupon, that.appliedCoupon)
                && Objects.equals(dates, that.dates)
                && Objects.equals(discount, that.discount)
                && Objects.equals(id, that.id)
                && Objects.equals(source, that.source)
                && Objects.equals(status, that.status)
                && Objects.equals(type, that.type)
                && Objects.equals(window, that.window)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                addOns,
                appliedAt,
                appliedCoupon,
                dates,
                discount,
                id,
                source,
                status,
                type,
                window,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SubscriptionDiscountGrant{"
                + "addOns="
                + addOns
                + ", appliedAt="
                + appliedAt
                + ", appliedCoupon="
                + appliedCoupon
                + ", dates="
                + dates
                + ", discount="
                + discount
                + ", id="
                + id
                + ", source="
                + source
                + ", status="
                + status
                + ", type="
                + type
                + ", window="
                + window
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SubscriptionDiscountGrant}. */
    public static final class Builder {
        private List<AddOnRef> addOns;
        private OffsetDateTime appliedAt;
        private String appliedCoupon;
        private GrantDates dates;
        private DiscountValue discount;
        private String id;
        private OfferGrantSource source;
        private SubscriptionGrantStatus status;
        private String type = "discount";
        private OfferGrantWindow window;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Only these add-ons' lines; the whole invoice when empty.
         *
         * @param addOns the value
         * @return this builder
         */
        public Builder addOns(List<AddOnRef> addOns) {
            this.addOns = Utils.mutableList(addOns);
            return this;
        }

        /**
         * Adds an item to {@code add_ons}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAddOnsItem(AddOnRef item) {
            if (this.addOns == null) {
                this.addOns = new ArrayList<>();
            }
            this.addOns.add(item);
            return this;
        }

        /**
         * The {@code applied_at} property.
         *
         * @param appliedAt the value
         * @return this builder
         */
        public Builder appliedAt(OffsetDateTime appliedAt) {
            this.appliedAt = appliedAt;
            return this;
        }

        /**
         * The coupon redemption it bills through.
         *
         * @param appliedCoupon the value
         * @return this builder
         */
        public Builder appliedCoupon(String appliedCoupon) {
            this.appliedCoupon = appliedCoupon;
            return this;
        }

        /**
         * The {@code dates} property.
         *
         * @param dates the value
         * @return this builder
         */
        public Builder dates(GrantDates dates) {
            this.dates = dates;
            return this;
        }

        /**
         * The {@code discount} property.
         *
         * @param discount the value
         * @return this builder
         */
        public Builder discount(DiscountValue discount) {
            this.discount = discount;
            return this;
        }

        /**
         * The offer's grant.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code source} property.
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(OfferGrantSource source) {
            this.source = source;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(SubscriptionGrantStatus status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder status(String status) {
            return status(SubscriptionGrantStatus.of(status));
        }

        /**
         * <code>discount</code>: names this variant of <code>SubscriptionGrant</code>.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        /**
         * The {@code window} property.
         *
         * @param window the value
         * @return this builder
         */
        public Builder window(OfferGrantWindow window) {
            this.window = window;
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
         * The {@code SubscriptionDiscountGrant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SubscriptionDiscountGrant build() {
            Utils.checkRequired(addOns, "add_ons");
            Utils.checkRequired(appliedAt, "applied_at");
            Utils.checkRequired(appliedCoupon, "applied_coupon");
            Utils.checkRequired(dates, "dates");
            Utils.checkRequired(discount, "discount");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(source, "source");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(type, "type");
            Utils.checkRequired(window, "window");
            return new SubscriptionDiscountGrant(this);
        }
    }

    /**
     * Parse {@code json} as {@code SubscriptionDiscountGrant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static SubscriptionDiscountGrant fromJson(String json) {
        return Utils.parse(json, SubscriptionDiscountGrant.class);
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
