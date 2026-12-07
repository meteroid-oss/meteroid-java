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
import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A level, as checked: the customer as a whole, or the resource the check names.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CheckLevel {
    @JsonProperty("allowed")
    private Boolean allowed;

    @JsonProperty("deciding_subscription")
    private SubscriptionRef decidingSubscription;

    @JsonProperty("explain")
    private LevelExplain explain;

    @JsonProperty("in_overage")
    private Boolean inOverage;

    @JsonProperty("level")
    private LevelKind level;

    @JsonProperty("limit")
    private BigDecimal limit;

    @JsonProperty("near_limit")
    private Boolean nearLimit;

    @JsonProperty("primary")
    private Boolean primary;

    @JsonProperty("reason")
    private CheckReason reason;

    @JsonProperty("remaining")
    private BigDecimal remaining;

    @JsonProperty("reset_at")
    private OffsetDateTime resetAt;

    @JsonProperty("resource")
    private LevelResource resource;

    @JsonProperty("resource_type")
    private ResourceTypeRef resourceType;

    @JsonProperty("used")
    private BigDecimal used;

    @JsonProperty("value")
    private EntitlementValue value;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CheckLevel() {}

    private CheckLevel(Builder builder) {
        this.allowed = builder.allowed;
        this.decidingSubscription = builder.decidingSubscription;
        this.explain = builder.explain;
        this.inOverage = builder.inOverage;
        this.level = builder.level;
        this.limit = builder.limit;
        this.nearLimit = builder.nearLimit;
        this.primary = builder.primary;
        this.reason = builder.reason;
        this.remaining = builder.remaining;
        this.resetAt = builder.resetAt;
        this.resource = builder.resource;
        this.resourceType = builder.resourceType;
        this.used = builder.used;
        this.value = builder.value;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CheckLevel}.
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
        builder.allowed = allowed;
        builder.decidingSubscription = decidingSubscription;
        builder.explain = explain;
        builder.inOverage = inOverage;
        builder.level = level;
        builder.limit = limit;
        builder.nearLimit = nearLimit;
        builder.primary = primary;
        builder.reason = reason;
        builder.remaining = remaining;
        builder.resetAt = resetAt;
        builder.resource = resource;
        builder.resourceType = resourceType;
        builder.used = used;
        builder.value = value;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code allowed} property.
     *
     * @return the value, never null
     */
    public Boolean allowed() {
        return Utils.required(allowed, "allowed");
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
     * The {@code explain} property.
     *
     * @return the value, empty when unset
     */
    public Optional<LevelExplain> explain() {
        return Optional.ofNullable(explain);
    }

    /**
     * Past the limit of a level that allows usage past it and bills it.
     *
     * @return the value, never null
     */
    public Boolean inOverage() {
        return Utils.required(inOverage, "in_overage");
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
     * The {@code limit} property.
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> limit() {
        return Optional.ofNullable(limit);
    }

    /**
     * The {@code near_limit} property.
     *
     * @return the value, never null
     */
    public Boolean nearLimit() {
        return Utils.required(nearLimit, "near_limit");
    }

    /**
     * The level the feature applies per (<code>applies_per</code>, else the customer): its value is
     * the feature's. The other levels can only cap it.
     *
     * @return the value, never null
     */
    public Boolean primary() {
        return Utils.required(primary, "primary");
    }

    /**
     * The {@code reason} property.
     *
     * @return the value, empty when unset
     */
    public Optional<CheckReason> reason() {
        return Optional.ofNullable(reason);
    }

    /**
     * A limit counted from credits: the credit in its unit the deciding subscription can spend (its
     * own and credit of no subscription, restricted to no product or to the feature's), never below
     * 0.
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> remaining() {
        return Optional.ofNullable(remaining);
    }

    /**
     * The {@code reset_at} property.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> resetAt() {
        return Optional.ofNullable(resetAt);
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
     * The {@code used} property.
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> used() {
        return Optional.ofNullable(used);
    }

    /**
     * The {@code value} property.
     *
     * @return the value, empty when unset
     */
    public Optional<EntitlementValue> value() {
        return Optional.ofNullable(value);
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
        CheckLevel that = (CheckLevel) o;
        return Objects.equals(allowed, that.allowed)
                && Objects.equals(decidingSubscription, that.decidingSubscription)
                && Objects.equals(explain, that.explain)
                && Objects.equals(inOverage, that.inOverage)
                && Objects.equals(level, that.level)
                && Objects.equals(limit, that.limit)
                && Objects.equals(nearLimit, that.nearLimit)
                && Objects.equals(primary, that.primary)
                && Objects.equals(reason, that.reason)
                && Objects.equals(remaining, that.remaining)
                && Objects.equals(resetAt, that.resetAt)
                && Objects.equals(resource, that.resource)
                && Objects.equals(resourceType, that.resourceType)
                && Objects.equals(used, that.used)
                && Objects.equals(value, that.value)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                allowed,
                decidingSubscription,
                explain,
                inOverage,
                level,
                limit,
                nearLimit,
                primary,
                reason,
                remaining,
                resetAt,
                resource,
                resourceType,
                used,
                value,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CheckLevel{"
                + "allowed="
                + allowed
                + ", decidingSubscription="
                + decidingSubscription
                + ", explain="
                + explain
                + ", inOverage="
                + inOverage
                + ", level="
                + level
                + ", limit="
                + limit
                + ", nearLimit="
                + nearLimit
                + ", primary="
                + primary
                + ", reason="
                + reason
                + ", remaining="
                + remaining
                + ", resetAt="
                + resetAt
                + ", resource="
                + resource
                + ", resourceType="
                + resourceType
                + ", used="
                + used
                + ", value="
                + value
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CheckLevel}. */
    public static final class Builder {
        private Boolean allowed;
        private SubscriptionRef decidingSubscription;
        private LevelExplain explain;
        private Boolean inOverage;
        private LevelKind level;
        private BigDecimal limit;
        private Boolean nearLimit;
        private Boolean primary;
        private CheckReason reason;
        private BigDecimal remaining;
        private OffsetDateTime resetAt;
        private LevelResource resource;
        private ResourceTypeRef resourceType;
        private BigDecimal used;
        private EntitlementValue value;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code allowed} property.
         *
         * @param allowed the value
         * @return this builder
         */
        public Builder allowed(Boolean allowed) {
            this.allowed = allowed;
            return this;
        }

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
         * The {@code explain} property.
         *
         * @param explain the value
         * @return this builder
         */
        public Builder explain(LevelExplain explain) {
            this.explain = explain;
            return this;
        }

        /**
         * Past the limit of a level that allows usage past it and bills it.
         *
         * @param inOverage the value
         * @return this builder
         */
        public Builder inOverage(Boolean inOverage) {
            this.inOverage = inOverage;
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
         * The {@code limit} property.
         *
         * @param limit the value
         * @return this builder
         */
        public Builder limit(BigDecimal limit) {
            this.limit = limit;
            return this;
        }

        /**
         * The {@code near_limit} property.
         *
         * @param nearLimit the value
         * @return this builder
         */
        public Builder nearLimit(Boolean nearLimit) {
            this.nearLimit = nearLimit;
            return this;
        }

        /**
         * The level the feature applies per (<code>applies_per</code>, else the customer): its
         * value is the feature's. The other levels can only cap it.
         *
         * @param primary the value
         * @return this builder
         */
        public Builder primary(Boolean primary) {
            this.primary = primary;
            return this;
        }

        /**
         * The {@code reason} property.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(CheckReason reason) {
            this.reason = reason;
            return this;
        }

        /**
         * The {@code reason} property.
         *
         * @param reason the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder reason(String reason) {
            return reason(CheckReason.of(reason));
        }

        /**
         * A limit counted from credits: the credit in its unit the deciding subscription can spend
         * (its own and credit of no subscription, restricted to no product or to the feature's),
         * never below 0.
         *
         * @param remaining the value
         * @return this builder
         */
        public Builder remaining(BigDecimal remaining) {
            this.remaining = remaining;
            return this;
        }

        /**
         * The {@code reset_at} property.
         *
         * @param resetAt the value
         * @return this builder
         */
        public Builder resetAt(OffsetDateTime resetAt) {
            this.resetAt = resetAt;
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
         * The {@code used} property.
         *
         * @param used the value
         * @return this builder
         */
        public Builder used(BigDecimal used) {
            this.used = used;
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
         * The {@code CheckLevel}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CheckLevel build() {
            Utils.checkRequired(allowed, "allowed");
            Utils.checkRequired(inOverage, "in_overage");
            Utils.checkRequired(level, "level");
            Utils.checkRequired(nearLimit, "near_limit");
            Utils.checkRequired(primary, "primary");
            return new CheckLevel(this);
        }
    }

    /**
     * Parse {@code json} as {@code CheckLevel}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CheckLevel fromJson(String json) {
        return Utils.parse(json, CheckLevel.class);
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
