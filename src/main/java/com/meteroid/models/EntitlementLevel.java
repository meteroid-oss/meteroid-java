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
 * A feature at one level: the customer as a whole, or the resource the request names.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EntitlementLevel {
    @JsonProperty("deciding_subscription")
    private SubscriptionRef decidingSubscription;

    @JsonProperty("level")
    private LevelKind level;

    @JsonProperty("origin")
    private Origin origin;

    @JsonProperty("policy")
    private Policy policy;

    @JsonProperty("primary")
    private Boolean primary;

    @JsonProperty("reason")
    private CheckReason reason;

    @JsonProperty("remaining")
    private BigDecimal remaining;

    @JsonProperty("resource")
    private LevelResource resource;

    @JsonProperty("resource_type")
    private ResourceTypeRef resourceType;

    @JsonProperty("used")
    private BigDecimal used;

    @JsonProperty("value")
    private EntitlementValue value;

    @JsonProperty("window")
    private UsageWindow window;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EntitlementLevel() {}

    private EntitlementLevel(Builder builder) {
        this.decidingSubscription = builder.decidingSubscription;
        this.level = builder.level;
        this.origin = builder.origin;
        this.policy = builder.policy;
        this.primary = builder.primary;
        this.reason = builder.reason;
        this.remaining = builder.remaining;
        this.resource = builder.resource;
        this.resourceType = builder.resourceType;
        this.used = builder.used;
        this.value = builder.value;
        this.window = builder.window;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EntitlementLevel}.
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
        builder.decidingSubscription = decidingSubscription;
        builder.level = level;
        builder.origin = origin;
        builder.policy = policy;
        builder.primary = primary;
        builder.reason = reason;
        builder.remaining = remaining;
        builder.resource = resource;
        builder.resourceType = resourceType;
        builder.used = used;
        builder.value = value;
        builder.window = window;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The subscription whose value applies here, when several include the feature.
     *
     * @return the value, empty when unset
     */
    public Optional<SubscriptionRef> decidingSubscription() {
        return Optional.ofNullable(decidingSubscription);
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
     * The {@code origin} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Origin> origin() {
        return Optional.ofNullable(origin);
    }

    /**
     * A limit's policy: the feature's, or the one a <code>set</code> row gives in its place.
     *
     * @return the value, empty when unset
     */
    public Optional<Policy> policy() {
        return Optional.ofNullable(policy);
    }

    /**
     * The level the feature applies per (<code>applies_per</code>, else the customer): its value is
     * the feature's, and none there means not entitled. The other levels can only cap it.
     *
     * @return the value, never null
     */
    public Boolean primary() {
        return Utils.required(primary, "primary");
    }

    /**
     * <code>resource_required</code> or <code>not_subscribed</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<CheckReason> reason() {
        return Optional.ofNullable(reason);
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
     * With <code>level: resource_type</code>: the resource this level is for.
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
     * A limit's usage: the count your app reported, or the metric's events for this level over
     * <code>window</code>. Absent when it could not be read (warning <code>usage_unavailable</code>
     * ).
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> used() {
        return Optional.ofNullable(used);
    }

    /**
     * Absent on the primary level: not entitled (<code>reason</code> tells when a resource is
     * needed). Absent on another level: nothing caps the value there.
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
        EntitlementLevel that = (EntitlementLevel) o;
        return Objects.equals(decidingSubscription, that.decidingSubscription)
                && Objects.equals(level, that.level)
                && Objects.equals(origin, that.origin)
                && Objects.equals(policy, that.policy)
                && Objects.equals(primary, that.primary)
                && Objects.equals(reason, that.reason)
                && Objects.equals(remaining, that.remaining)
                && Objects.equals(resource, that.resource)
                && Objects.equals(resourceType, that.resourceType)
                && Objects.equals(used, that.used)
                && Objects.equals(value, that.value)
                && Objects.equals(window, that.window)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                decidingSubscription,
                level,
                origin,
                policy,
                primary,
                reason,
                remaining,
                resource,
                resourceType,
                used,
                value,
                window,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "EntitlementLevel{"
                + "decidingSubscription="
                + decidingSubscription
                + ", level="
                + level
                + ", origin="
                + origin
                + ", policy="
                + policy
                + ", primary="
                + primary
                + ", reason="
                + reason
                + ", remaining="
                + remaining
                + ", resource="
                + resource
                + ", resourceType="
                + resourceType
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

    /** Builds {@link EntitlementLevel}. */
    public static final class Builder {
        private SubscriptionRef decidingSubscription;
        private LevelKind level;
        private Origin origin;
        private Policy policy;
        private Boolean primary;
        private CheckReason reason;
        private BigDecimal remaining;
        private LevelResource resource;
        private ResourceTypeRef resourceType;
        private BigDecimal used;
        private EntitlementValue value;
        private UsageWindow window;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The subscription whose value applies here, when several include the feature.
         *
         * @param decidingSubscription the value
         * @return this builder
         */
        public Builder decidingSubscription(SubscriptionRef decidingSubscription) {
            this.decidingSubscription = decidingSubscription;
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
         * A limit's policy: the feature's, or the one a <code>set</code> row gives in its place.
         *
         * @param policy the value
         * @return this builder
         */
        public Builder policy(Policy policy) {
            this.policy = policy;
            return this;
        }

        /**
         * The level the feature applies per (<code>applies_per</code>, else the customer): its
         * value is the feature's, and none there means not entitled. The other levels can only cap
         * it.
         *
         * @param primary the value
         * @return this builder
         */
        public Builder primary(Boolean primary) {
            this.primary = primary;
            return this;
        }

        /**
         * <code>resource_required</code> or <code>not_subscribed</code>.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(CheckReason reason) {
            this.reason = reason;
            return this;
        }

        /**
         * <code>resource_required</code> or <code>not_subscribed</code>.
         *
         * @param reason the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder reason(String reason) {
            return reason(CheckReason.of(reason));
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
         * With <code>level: resource_type</code>: the resource this level is for.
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
         * A limit's usage: the count your app reported, or the metric's events for this level over
         * <code>window</code>. Absent when it could not be read (warning <code>usage_unavailable
         * </code>).
         *
         * @param used the value
         * @return this builder
         */
        public Builder used(BigDecimal used) {
            this.used = used;
            return this;
        }

        /**
         * Absent on the primary level: not entitled (<code>reason</code> tells when a resource is
         * needed). Absent on another level: nothing caps the value there.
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
         * The {@code EntitlementLevel}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EntitlementLevel build() {
            Utils.checkRequired(level, "level");
            Utils.checkRequired(primary, "primary");
            return new EntitlementLevel(this);
        }
    }

    /**
     * Parse {@code json} as {@code EntitlementLevel}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static EntitlementLevel fromJson(String json) {
        return Utils.parse(json, EntitlementLevel.class);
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
