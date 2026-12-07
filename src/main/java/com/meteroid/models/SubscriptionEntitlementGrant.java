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
 * An entitlement grant on the subscription.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SubscriptionEntitlementGrant {
    @JsonProperty("applied_at")
    private OffsetDateTime appliedAt;

    @JsonProperty("dates")
    private GrantDates dates;

    @JsonProperty("effect")
    private EntitlementEffect effect;

    @JsonProperty("entitlement")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private String entitlement;

    @JsonProperty("feature")
    private FeatureRef feature;

    @JsonProperty("id")
    private String id;

    @JsonProperty("source")
    private OfferGrantSource source;

    @JsonProperty("status")
    private SubscriptionGrantStatus status;

    @JsonProperty("type")
    private String type = "entitlement";

    @JsonProperty("value")
    private EntitlementValue value;

    @JsonProperty("window")
    private OfferGrantWindow window;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SubscriptionEntitlementGrant() {}

    private SubscriptionEntitlementGrant(Builder builder) {
        this.appliedAt = builder.appliedAt;
        this.dates = builder.dates;
        this.effect = builder.effect;
        this.entitlement = builder.entitlement;
        this.feature = builder.feature;
        this.id = builder.id;
        this.source = builder.source;
        this.status = builder.status;
        this.type = builder.type;
        this.value = builder.value;
        this.window = builder.window;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SubscriptionEntitlementGrant}.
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
        builder.appliedAt = appliedAt;
        builder.dates = dates;
        builder.effect = effect;
        builder.entitlement = entitlement;
        builder.feature = feature;
        builder.id = id;
        builder.source = source;
        builder.status = status;
        builder.type = type;
        builder.value = value;
        builder.window = window;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * The {@code dates} property.
     *
     * @return the value, never null
     */
    public GrantDates dates() {
        return Utils.required(dates, "dates");
    }

    /**
     * How the value combines with the plan's: a subscription's row replaces it (<code>set</code>).
     *
     * @return the value, never null
     */
    public EntitlementEffect effect() {
        return Utils.required(effect, "effect");
    }

    /**
     * The entitlement row; null until the subscription starts.
     *
     * @return the value, empty when null
     */
    public Optional<String> entitlement() {
        return Optional.ofNullable(entitlement);
    }

    /**
     * The {@code feature} property.
     *
     * @return the value, never null
     */
    public FeatureRef feature() {
        return Utils.required(feature, "feature");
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
     * <code>entitlement</code>: names this variant of <code>SubscriptionGrant</code>.
     *
     * @return the value, never null
     */
    public String type() {
        return Utils.required(type, "type");
    }

    /**
     * The {@code value} property.
     *
     * @return the value, never null
     */
    public EntitlementValue value() {
        return Utils.required(value, "value");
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
        SubscriptionEntitlementGrant that = (SubscriptionEntitlementGrant) o;
        return Objects.equals(appliedAt, that.appliedAt)
                && Objects.equals(dates, that.dates)
                && Objects.equals(effect, that.effect)
                && Objects.equals(entitlement, that.entitlement)
                && Objects.equals(feature, that.feature)
                && Objects.equals(id, that.id)
                && Objects.equals(source, that.source)
                && Objects.equals(status, that.status)
                && Objects.equals(type, that.type)
                && Objects.equals(value, that.value)
                && Objects.equals(window, that.window)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                appliedAt,
                dates,
                effect,
                entitlement,
                feature,
                id,
                source,
                status,
                type,
                value,
                window,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SubscriptionEntitlementGrant{"
                + "appliedAt="
                + appliedAt
                + ", dates="
                + dates
                + ", effect="
                + effect
                + ", entitlement="
                + entitlement
                + ", feature="
                + feature
                + ", id="
                + id
                + ", source="
                + source
                + ", status="
                + status
                + ", type="
                + type
                + ", value="
                + value
                + ", window="
                + window
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SubscriptionEntitlementGrant}. */
    public static final class Builder {
        private OffsetDateTime appliedAt;
        private GrantDates dates;
        private EntitlementEffect effect;
        private String entitlement;
        private FeatureRef feature;
        private String id;
        private OfferGrantSource source;
        private SubscriptionGrantStatus status;
        private String type = "entitlement";
        private EntitlementValue value;
        private OfferGrantWindow window;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * How the value combines with the plan's: a subscription's row replaces it (<code>set
         * </code>).
         *
         * @param effect the value
         * @return this builder
         */
        public Builder effect(EntitlementEffect effect) {
            this.effect = effect;
            return this;
        }

        /**
         * How the value combines with the plan's: a subscription's row replaces it (<code>set
         * </code>).
         *
         * @param effect the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder effect(String effect) {
            return effect(EntitlementEffect.of(effect));
        }

        /**
         * The entitlement row; null until the subscription starts.
         *
         * @param entitlement the value
         * @return this builder
         */
        public Builder entitlement(String entitlement) {
            this.entitlement = entitlement;
            return this;
        }

        /**
         * The {@code feature} property.
         *
         * @param feature the value
         * @return this builder
         */
        public Builder feature(FeatureRef feature) {
            this.feature = feature;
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
         * <code>entitlement</code>: names this variant of <code>SubscriptionGrant</code>.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        /**
         * The {@code value} property.
         *
         * @param value the value
         * @return this builder
         */
        public Builder value(EntitlementValue value) {
            this.value = value;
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
         * The {@code SubscriptionEntitlementGrant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SubscriptionEntitlementGrant build() {
            Utils.checkRequired(appliedAt, "applied_at");
            Utils.checkRequired(dates, "dates");
            Utils.checkRequired(effect, "effect");
            Utils.checkRequired(feature, "feature");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(source, "source");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(type, "type");
            Utils.checkRequired(value, "value");
            Utils.checkRequired(window, "window");
            return new SubscriptionEntitlementGrant(this);
        }
    }

    /**
     * Parse {@code json} as {@code SubscriptionEntitlementGrant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static SubscriptionEntitlementGrant fromJson(String json) {
        return Utils.parse(json, SubscriptionEntitlementGrant.class);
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
