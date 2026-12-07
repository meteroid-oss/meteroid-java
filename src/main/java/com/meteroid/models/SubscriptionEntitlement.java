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

import java.math.BigDecimal;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A feature the subscription includes, at the level it includes it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SubscriptionEntitlement {
    @JsonProperty("applies_per")
    private ResourceTypeRef appliesPer;

    @JsonProperty("deciding_subscription")
    private SubscriptionRef decidingSubscription;

    @JsonProperty("feature")
    private FeatureRef feature;

    @JsonProperty("level")
    private LevelKind level;

    @JsonProperty("name")
    private String name;

    @JsonProperty("origin")
    private Origin origin;

    @JsonProperty("own_grant")
    private OwnGrant ownGrant;

    @JsonProperty("policy")
    private Policy policy;

    @JsonProperty("product")
    private ProductRef product;

    @JsonProperty("remaining")
    private BigDecimal remaining;

    @JsonProperty("resource")
    private LevelResource resource;

    @JsonProperty("resource_type")
    private ResourceTypeRef resourceType;

    @JsonProperty("type")
    private FeatureKind type;

    @JsonProperty("unit")
    private String unit;

    @JsonProperty("used")
    private BigDecimal used;

    @JsonProperty("value")
    private EntitlementValue value;

    @JsonProperty("window")
    private UsageWindow window;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SubscriptionEntitlement() {}

    private SubscriptionEntitlement(Builder builder) {
        this.appliesPer = builder.appliesPer;
        this.decidingSubscription = builder.decidingSubscription;
        this.feature = builder.feature;
        this.level = builder.level;
        this.name = builder.name;
        this.origin = builder.origin;
        this.ownGrant = builder.ownGrant;
        this.policy = builder.policy;
        this.product = builder.product;
        this.remaining = builder.remaining;
        this.resource = builder.resource;
        this.resourceType = builder.resourceType;
        this.type = builder.type;
        this.unit = builder.unit;
        this.used = builder.used;
        this.value = builder.value;
        this.window = builder.window;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SubscriptionEntitlement}.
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
        builder.appliesPer = appliesPer;
        builder.decidingSubscription = decidingSubscription;
        builder.feature = feature;
        builder.level = level;
        builder.name = name;
        builder.origin = origin;
        builder.ownGrant = ownGrant;
        builder.policy = policy;
        builder.product = product;
        builder.remaining = remaining;
        builder.resource = resource;
        builder.resourceType = resourceType;
        builder.type = type;
        builder.unit = unit;
        builder.used = used;
        builder.value = value;
        builder.window = window;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The resource type the feature applies per; none: the customer.
     *
     * @return the value, empty when unset
     */
    public Optional<ResourceTypeRef> appliesPer() {
        return Optional.ofNullable(appliesPer);
    }

    /**
     * The {@code deciding_subscription} property.
     *
     * @return the value, empty when unset
     */
    public Optional<SubscriptionRef> decidingSubscription() {
        return Optional.ofNullable(decidingSubscription);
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
     * The {@code level} property.
     *
     * @return the value, never null
     */
    public LevelKind level() {
        return Utils.required(level, "level");
    }

    /**
     * The feature's name.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code origin} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Origin> origin() {
        return Optional.ofNullable(origin);
    }

    /**
     * The {@code own_grant} property.
     *
     * @return the value, empty when unset
     */
    public Optional<OwnGrant> ownGrant() {
        return Optional.ofNullable(ownGrant);
    }

    /**
     * The {@code policy} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Policy> policy() {
        return Optional.ofNullable(policy);
    }

    /**
     * The product the feature belongs to; none for a feature of the whole catalog.
     *
     * @return the value, empty when unset
     */
    public Optional<ProductRef> product() {
        return Optional.ofNullable(product);
    }

    /**
     * A limit counted from credits that is <code>on</code>: the credit in its unit the deciding
     * subscription can spend, never below 0.
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> remaining() {
        return Optional.ofNullable(remaining);
    }

    /**
     * With <code>level: resource_type</code>: the resource the subscription is for.
     *
     * @return the value, empty when unset
     */
    public Optional<LevelResource> resource() {
        return Optional.ofNullable(resource);
    }

    /**
     * With <code>level: resource_type</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<ResourceTypeRef> resourceType() {
        return Optional.ofNullable(resourceType);
    }

    /**
     * The {@code type} property.
     *
     * @return the value, never null
     */
    public FeatureKind type() {
        return Utils.required(type, "type");
    }

    /**
     * What a number or a limit counts.
     *
     * @return the value, empty when unset
     */
    public Optional<String> unit() {
        return Optional.ofNullable(unit);
    }

    /**
     * A limit's usage at the level: the count your app reported, or the metric's events over <code>
     * window</code>; absent when it could not be read.
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> used() {
        return Optional.ofNullable(used);
    }

    /**
     * The deciding subscription's value at the level.
     *
     * @return the value, empty when unset
     */
    public Optional<EntitlementValue> value() {
        return Optional.ofNullable(value);
    }

    /**
     * The {@code window} property.
     *
     * @return the value, empty when unset
     */
    public Optional<UsageWindow> window() {
        return Optional.ofNullable(window);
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
        SubscriptionEntitlement that = (SubscriptionEntitlement) o;
        return Objects.equals(appliesPer, that.appliesPer)
                && Objects.equals(decidingSubscription, that.decidingSubscription)
                && Objects.equals(feature, that.feature)
                && Objects.equals(level, that.level)
                && Objects.equals(name, that.name)
                && Objects.equals(origin, that.origin)
                && Objects.equals(ownGrant, that.ownGrant)
                && Objects.equals(policy, that.policy)
                && Objects.equals(product, that.product)
                && Objects.equals(remaining, that.remaining)
                && Objects.equals(resource, that.resource)
                && Objects.equals(resourceType, that.resourceType)
                && Objects.equals(type, that.type)
                && Objects.equals(unit, that.unit)
                && Objects.equals(used, that.used)
                && Objects.equals(value, that.value)
                && Objects.equals(window, that.window)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                appliesPer,
                decidingSubscription,
                feature,
                level,
                name,
                origin,
                ownGrant,
                policy,
                product,
                remaining,
                resource,
                resourceType,
                type,
                unit,
                used,
                value,
                window,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SubscriptionEntitlement{"
                + "appliesPer="
                + appliesPer
                + ", decidingSubscription="
                + decidingSubscription
                + ", feature="
                + feature
                + ", level="
                + level
                + ", name="
                + name
                + ", origin="
                + origin
                + ", ownGrant="
                + ownGrant
                + ", policy="
                + policy
                + ", product="
                + product
                + ", remaining="
                + remaining
                + ", resource="
                + resource
                + ", resourceType="
                + resourceType
                + ", type="
                + type
                + ", unit="
                + unit
                + ", used="
                + used
                + ", value="
                + value
                + ", window="
                + window
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SubscriptionEntitlement}. */
    public static final class Builder {
        private ResourceTypeRef appliesPer;
        private SubscriptionRef decidingSubscription;
        private FeatureRef feature;
        private LevelKind level;
        private String name;
        private Origin origin;
        private OwnGrant ownGrant;
        private Policy policy;
        private ProductRef product;
        private BigDecimal remaining;
        private LevelResource resource;
        private ResourceTypeRef resourceType;
        private FeatureKind type;
        private String unit;
        private BigDecimal used;
        private EntitlementValue value;
        private UsageWindow window;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The resource type the feature applies per; none: the customer.
         *
         * @param appliesPer the value
         * @return this builder
         */
        public Builder appliesPer(ResourceTypeRef appliesPer) {
            this.appliesPer = appliesPer;
            return this;
        }

        /**
         * The {@code deciding_subscription} property.
         *
         * @param decidingSubscription the value
         * @return this builder
         */
        public Builder decidingSubscription(SubscriptionRef decidingSubscription) {
            this.decidingSubscription = decidingSubscription;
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
         * The {@code level} property.
         *
         * @param level the value
         * @return this builder
         */
        public Builder level(LevelKind level) {
            this.level = level;
            return this;
        }

        /**
         * The {@code level} property.
         *
         * @param level the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder level(String level) {
            return level(LevelKind.of(level));
        }

        /**
         * The feature's name.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code origin} property.
         *
         * @param origin the value
         * @return this builder
         */
        public Builder origin(Origin origin) {
            this.origin = origin;
            return this;
        }

        /**
         * The {@code own_grant} property.
         *
         * @param ownGrant the value
         * @return this builder
         */
        public Builder ownGrant(OwnGrant ownGrant) {
            this.ownGrant = ownGrant;
            return this;
        }

        /**
         * The {@code policy} property.
         *
         * @param policy the value
         * @return this builder
         */
        public Builder policy(Policy policy) {
            this.policy = policy;
            return this;
        }

        /**
         * The product the feature belongs to; none for a feature of the whole catalog.
         *
         * @param product the value
         * @return this builder
         */
        public Builder product(ProductRef product) {
            this.product = product;
            return this;
        }

        /**
         * A limit counted from credits that is <code>on</code>: the credit in its unit the deciding
         * subscription can spend, never below 0.
         *
         * @param remaining the value
         * @return this builder
         */
        public Builder remaining(BigDecimal remaining) {
            this.remaining = remaining;
            return this;
        }

        /**
         * With <code>level: resource_type</code>: the resource the subscription is for.
         *
         * @param resource the value
         * @return this builder
         */
        public Builder resource(LevelResource resource) {
            this.resource = resource;
            return this;
        }

        /**
         * With <code>level: resource_type</code>.
         *
         * @param resourceType the value
         * @return this builder
         */
        public Builder resourceType(ResourceTypeRef resourceType) {
            this.resourceType = resourceType;
            return this;
        }

        /**
         * The {@code type} property.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(FeatureKind type) {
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
            return type(FeatureKind.of(type));
        }

        /**
         * What a number or a limit counts.
         *
         * @param unit the value
         * @return this builder
         */
        public Builder unit(String unit) {
            this.unit = unit;
            return this;
        }

        /**
         * A limit's usage at the level: the count your app reported, or the metric's events over
         * <code>window</code>; absent when it could not be read.
         *
         * @param used the value
         * @return this builder
         */
        public Builder used(BigDecimal used) {
            this.used = used;
            return this;
        }

        /**
         * The deciding subscription's value at the level.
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
        public Builder window(UsageWindow window) {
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
         * The {@code SubscriptionEntitlement}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SubscriptionEntitlement build() {
            Utils.checkRequired(feature, "feature");
            Utils.checkRequired(level, "level");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(type, "type");
            return new SubscriptionEntitlement(this);
        }
    }

    /**
     * Parse {@code json} as {@code SubscriptionEntitlement}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static SubscriptionEntitlement fromJson(String json) {
        return Utils.parse(json, SubscriptionEntitlement.class);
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
