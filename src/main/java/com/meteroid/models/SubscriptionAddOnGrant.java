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
 * An add-on grant on the subscription.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SubscriptionAddOnGrant {
    @JsonProperty("add_on")
    private AddOnRef addOn;

    @JsonProperty("applied_at")
    private OffsetDateTime appliedAt;

    @JsonProperty("at_end")
    private AddOnEnd atEnd;

    @JsonProperty("dates")
    private GrantDates dates;

    @JsonProperty("id")
    private String id;

    @JsonProperty("quantity")
    private Integer quantity;

    @JsonProperty("source")
    private OfferGrantSource source;

    @JsonProperty("status")
    private SubscriptionGrantStatus status;

    @JsonProperty("subscription_add_on")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private String subscriptionAddOn;

    @JsonProperty("type")
    private String type = "add_on";

    @JsonProperty("window")
    private OfferGrantWindow window;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SubscriptionAddOnGrant() {}

    private SubscriptionAddOnGrant(Builder builder) {
        this.addOn = builder.addOn;
        this.appliedAt = builder.appliedAt;
        this.atEnd = builder.atEnd;
        this.dates = builder.dates;
        this.id = builder.id;
        this.quantity = builder.quantity;
        this.source = builder.source;
        this.status = builder.status;
        this.subscriptionAddOn = builder.subscriptionAddOn;
        this.type = builder.type;
        this.window = builder.window;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SubscriptionAddOnGrant}.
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
        builder.appliedAt = appliedAt;
        builder.atEnd = atEnd;
        builder.dates = dates;
        builder.id = id;
        builder.quantity = quantity;
        builder.source = source;
        builder.status = status;
        builder.subscriptionAddOn = subscriptionAddOn;
        builder.type = type;
        builder.window = window;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code add_on} property.
     *
     * @return the value, never null
     */
    public AddOnRef addOn() {
        return Utils.required(addOn, "add_on");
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
     * The {@code at_end} property.
     *
     * @return the value, never null
     */
    public AddOnEnd atEnd() {
        return Utils.required(atEnd, "at_end");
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
     * The offer's grant.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code quantity} property.
     *
     * @return the value, never null
     */
    public Integer quantity() {
        return Utils.required(quantity, "quantity");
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
     * The add-on given; null once withdrawn before it started.
     *
     * @return the value, empty when null
     */
    public Optional<String> subscriptionAddOn() {
        return Optional.ofNullable(subscriptionAddOn);
    }

    /**
     * <code>add_on</code>: names this variant of <code>SubscriptionGrant</code>.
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
        SubscriptionAddOnGrant that = (SubscriptionAddOnGrant) o;
        return Objects.equals(addOn, that.addOn)
                && Objects.equals(appliedAt, that.appliedAt)
                && Objects.equals(atEnd, that.atEnd)
                && Objects.equals(dates, that.dates)
                && Objects.equals(id, that.id)
                && Objects.equals(quantity, that.quantity)
                && Objects.equals(source, that.source)
                && Objects.equals(status, that.status)
                && Objects.equals(subscriptionAddOn, that.subscriptionAddOn)
                && Objects.equals(type, that.type)
                && Objects.equals(window, that.window)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                addOn,
                appliedAt,
                atEnd,
                dates,
                id,
                quantity,
                source,
                status,
                subscriptionAddOn,
                type,
                window,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SubscriptionAddOnGrant{"
                + "addOn="
                + addOn
                + ", appliedAt="
                + appliedAt
                + ", atEnd="
                + atEnd
                + ", dates="
                + dates
                + ", id="
                + id
                + ", quantity="
                + quantity
                + ", source="
                + source
                + ", status="
                + status
                + ", subscriptionAddOn="
                + subscriptionAddOn
                + ", type="
                + type
                + ", window="
                + window
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SubscriptionAddOnGrant}. */
    public static final class Builder {
        private AddOnRef addOn;
        private OffsetDateTime appliedAt;
        private AddOnEnd atEnd;
        private GrantDates dates;
        private String id;
        private Integer quantity;
        private OfferGrantSource source;
        private SubscriptionGrantStatus status;
        private String subscriptionAddOn;
        private String type = "add_on";
        private OfferGrantWindow window;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * The {@code at_end} property.
         *
         * @param atEnd the value
         * @return this builder
         */
        public Builder atEnd(AddOnEnd atEnd) {
            this.atEnd = atEnd;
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
         * The {@code quantity} property.
         *
         * @param quantity the value
         * @return this builder
         */
        public Builder quantity(Integer quantity) {
            this.quantity = quantity;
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
         * The add-on given; null once withdrawn before it started.
         *
         * @param subscriptionAddOn the value
         * @return this builder
         */
        public Builder subscriptionAddOn(String subscriptionAddOn) {
            this.subscriptionAddOn = subscriptionAddOn;
            return this;
        }

        /**
         * <code>add_on</code>: names this variant of <code>SubscriptionGrant</code>.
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
         * The {@code SubscriptionAddOnGrant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SubscriptionAddOnGrant build() {
            Utils.checkRequired(addOn, "add_on");
            Utils.checkRequired(appliedAt, "applied_at");
            Utils.checkRequired(atEnd, "at_end");
            Utils.checkRequired(dates, "dates");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(quantity, "quantity");
            Utils.checkRequired(source, "source");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(type, "type");
            Utils.checkRequired(window, "window");
            return new SubscriptionAddOnGrant(this);
        }
    }

    /**
     * Parse {@code json} as {@code SubscriptionAddOnGrant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static SubscriptionAddOnGrant fromJson(String json) {
        return Utils.parse(json, SubscriptionAddOnGrant.class);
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
