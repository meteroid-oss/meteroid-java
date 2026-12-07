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
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A value given to a feature by its owner (a plan version, an add-on, a subscription, a customer
 * override or the feature's defaults). Editing a row keeps its id: the edit becomes a new version,
 * and <code>GET /entitlements/{id}/history</code> lists them all.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Entitlement {
    @JsonProperty("condition")
    private Map<String, List<String>> condition;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("created_by")
    private ChangeActor createdBy;

    @JsonProperty("credits")
    private GrantedCredits credits;

    @JsonProperty("effect")
    private EntitlementEffect effect;

    @JsonProperty("feature")
    private String feature;

    @JsonProperty("id")
    private String id;

    @JsonProperty("level")
    private LevelKind level;

    @JsonProperty("owner")
    private EntitlementOwner owner;

    @JsonProperty("policy")
    private Policy policy;

    @JsonProperty("reach")
    private DefaultReach reach;

    @JsonProperty("reason")
    private String reason;

    @JsonProperty("resource")
    private ResourceRef resource;

    @JsonProperty("resource_type")
    private String resourceType;

    @JsonProperty("revoked_at")
    private OffsetDateTime revokedAt;

    @JsonProperty("revoked_by")
    private String revokedBy;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    @JsonProperty("valid_from")
    private OffsetDateTime validFrom;

    @JsonProperty("valid_until")
    private OffsetDateTime validUntil;

    @JsonProperty("value")
    private EntitlementValue value;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Entitlement() {}

    private Entitlement(Builder builder) {
        this.condition = Utils.copyMap(builder.condition);
        this.createdAt = builder.createdAt;
        this.createdBy = builder.createdBy;
        this.credits = builder.credits;
        this.effect = builder.effect;
        this.feature = builder.feature;
        this.id = builder.id;
        this.level = builder.level;
        this.owner = builder.owner;
        this.policy = builder.policy;
        this.reach = builder.reach;
        this.reason = builder.reason;
        this.resource = builder.resource;
        this.resourceType = builder.resourceType;
        this.revokedAt = builder.revokedAt;
        this.revokedBy = builder.revokedBy;
        this.updatedAt = builder.updatedAt;
        this.validFrom = builder.validFrom;
        this.validUntil = builder.validUntil;
        this.value = builder.value;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Entitlement}.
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
        builder.condition = Utils.mutableMap(condition);
        builder.createdAt = createdAt;
        builder.createdBy = createdBy;
        builder.credits = credits;
        builder.effect = effect;
        builder.feature = feature;
        builder.id = id;
        builder.level = level;
        builder.owner = owner;
        builder.policy = policy;
        builder.reach = reach;
        builder.reason = reason;
        builder.resource = resource;
        builder.resourceType = resourceType;
        builder.revokedAt = revokedAt;
        builder.revokedBy = revokedBy;
        builder.updatedAt = updatedAt;
        builder.validFrom = validFrom;
        builder.validUntil = validUntil;
        builder.value = value;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>{"&lt;type&gt;.&lt;attribute&gt;": [values]}</code>: the row applies only where each
     * attribute holds one of its values.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, List<String>>> condition() {
        return Optional.ofNullable(condition);
    }

    /**
     * When the row was first written.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * Who wrote this version; absent when it was not recorded.
     *
     * @return the value, empty when unset
     */
    public Optional<ChangeActor> createdBy() {
        return Optional.ofNullable(createdBy);
    }

    /**
     * A limit counted from credits, in a plan version's or an add-on's list: the credits its credit
     * charges grant of the unit.
     *
     * @return the value, empty when unset
     */
    public Optional<GrantedCredits> credits() {
        return Optional.ofNullable(credits);
    }

    /**
     * How the value combines with the rows before it.
     *
     * @return the value, never null
     */
    public EntitlementEffect effect() {
        return Utils.required(effect, "effect");
    }

    /**
     * The feature, by code.
     *
     * @return the value, never null
     */
    public String feature() {
        return Utils.required(feature, "feature");
    }

    /**
     * The row's id, kept by its edits.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * Where the value applies. A row written without <code>level</code> reads at its feature's
     * level (<code>applies_per</code>).
     *
     * @return the value, never null
     */
    public LevelKind level() {
        return Utils.required(level, "level");
    }

    /**
     * What the row belongs to.
     *
     * @return the value, never null
     */
    public EntitlementOwner owner() {
        return Utils.required(owner, "owner");
    }

    /**
     * A <code>set</code> row's own policy for its limit, in place of the feature's.
     *
     * @return the value, empty when unset
     */
    public Optional<Policy> policy() {
        return Optional.ofNullable(policy);
    }

    /**
     * A feature's default row: who it reaches.
     *
     * @return the value, empty when unset
     */
    public Optional<DefaultReach> reach() {
        return Optional.ofNullable(reach);
    }

    /**
     * Why the row was written, as its writer said.
     *
     * @return the value, empty when unset
     */
    public Optional<String> reason() {
        return Optional.ofNullable(reason);
    }

    /**
     * A customer's override for one of its stored resources only.
     *
     * @return the value, empty when unset
     */
    public Optional<ResourceRef> resource() {
        return Optional.ofNullable(resource);
    }

    /**
     * With <code>level: resource_type</code>: the type's code.
     *
     * @return the value, empty when unset
     */
    public Optional<String> resourceType() {
        return Optional.ofNullable(resourceType);
    }

    /**
     * When this version stopped applying: replaced by an edit, or revoked.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> revokedAt() {
        return Optional.ofNullable(revokedAt);
    }

    /**
     * Who revoked it, when it was revoked rather than edited.
     *
     * @return the value, empty when unset
     */
    public Optional<String> revokedBy() {
        return Optional.ofNullable(revokedBy);
    }

    /**
     * When this version was written.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
    }

    /**
     * When the row starts applying; absent: from its creation.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> validFrom() {
        return Optional.ofNullable(validFrom);
    }

    /**
     * When the row stops applying; absent: it does not end.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> validUntil() {
        return Optional.ofNullable(validUntil);
    }

    /**
     * What the row gives the feature.
     *
     * @return the value, never null
     */
    public EntitlementValue value() {
        return Utils.required(value, "value");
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
        Entitlement that = (Entitlement) o;
        return Objects.equals(condition, that.condition)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(createdBy, that.createdBy)
                && Objects.equals(credits, that.credits)
                && Objects.equals(effect, that.effect)
                && Objects.equals(feature, that.feature)
                && Objects.equals(id, that.id)
                && Objects.equals(level, that.level)
                && Objects.equals(owner, that.owner)
                && Objects.equals(policy, that.policy)
                && Objects.equals(reach, that.reach)
                && Objects.equals(reason, that.reason)
                && Objects.equals(resource, that.resource)
                && Objects.equals(resourceType, that.resourceType)
                && Objects.equals(revokedAt, that.revokedAt)
                && Objects.equals(revokedBy, that.revokedBy)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(validFrom, that.validFrom)
                && Objects.equals(validUntil, that.validUntil)
                && Objects.equals(value, that.value)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                condition,
                createdAt,
                createdBy,
                credits,
                effect,
                feature,
                id,
                level,
                owner,
                policy,
                reach,
                reason,
                resource,
                resourceType,
                revokedAt,
                revokedBy,
                updatedAt,
                validFrom,
                validUntil,
                value,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "Entitlement{"
                + "condition="
                + condition
                + ", createdAt="
                + createdAt
                + ", createdBy="
                + createdBy
                + ", credits="
                + credits
                + ", effect="
                + effect
                + ", feature="
                + feature
                + ", id="
                + id
                + ", level="
                + level
                + ", owner="
                + owner
                + ", policy="
                + policy
                + ", reach="
                + reach
                + ", reason="
                + reason
                + ", resource="
                + resource
                + ", resourceType="
                + resourceType
                + ", revokedAt="
                + revokedAt
                + ", revokedBy="
                + revokedBy
                + ", updatedAt="
                + updatedAt
                + ", validFrom="
                + validFrom
                + ", validUntil="
                + validUntil
                + ", value="
                + value
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Entitlement}. */
    public static final class Builder {
        private Map<String, List<String>> condition;
        private OffsetDateTime createdAt;
        private ChangeActor createdBy;
        private GrantedCredits credits;
        private EntitlementEffect effect;
        private String feature;
        private String id;
        private LevelKind level;
        private EntitlementOwner owner;
        private Policy policy;
        private DefaultReach reach;
        private String reason;
        private ResourceRef resource;
        private String resourceType;
        private OffsetDateTime revokedAt;
        private String revokedBy;
        private OffsetDateTime updatedAt;
        private OffsetDateTime validFrom;
        private OffsetDateTime validUntil;
        private EntitlementValue value;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>{"&lt;type&gt;.&lt;attribute&gt;": [values]}</code>: the row applies only where
         * each attribute holds one of its values.
         *
         * @param condition the value
         * @return this builder
         */
        public Builder condition(Map<String, List<String>> condition) {
            this.condition = Utils.mutableMap(condition);
            return this;
        }

        /**
         * Puts an entry in {@code condition}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putConditionItem(String key, List<String> item) {
            if (this.condition == null) {
                this.condition = new LinkedHashMap<>();
            }
            this.condition.put(key, item);
            return this;
        }

        /**
         * When the row was first written.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * Who wrote this version; absent when it was not recorded.
         *
         * @param createdBy the value
         * @return this builder
         */
        public Builder createdBy(ChangeActor createdBy) {
            this.createdBy = createdBy;
            return this;
        }

        /**
         * A limit counted from credits, in a plan version's or an add-on's list: the credits its
         * credit charges grant of the unit.
         *
         * @param credits the value
         * @return this builder
         */
        public Builder credits(GrantedCredits credits) {
            this.credits = credits;
            return this;
        }

        /**
         * How the value combines with the rows before it.
         *
         * @param effect the value
         * @return this builder
         */
        public Builder effect(EntitlementEffect effect) {
            this.effect = effect;
            return this;
        }

        /**
         * How the value combines with the rows before it.
         *
         * @param effect the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder effect(String effect) {
            return effect(EntitlementEffect.of(effect));
        }

        /**
         * The feature, by code.
         *
         * @param feature the value
         * @return this builder
         */
        public Builder feature(String feature) {
            this.feature = feature;
            return this;
        }

        /**
         * The row's id, kept by its edits.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * Where the value applies. A row written without <code>level</code> reads at its feature's
         * level (<code>applies_per</code>).
         *
         * @param level the value
         * @return this builder
         */
        public Builder level(LevelKind level) {
            this.level = level;
            return this;
        }

        /**
         * Where the value applies. A row written without <code>level</code> reads at its feature's
         * level (<code>applies_per</code>).
         *
         * @param level the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder level(String level) {
            return level(LevelKind.of(level));
        }

        /**
         * What the row belongs to.
         *
         * @param owner the value
         * @return this builder
         */
        public Builder owner(EntitlementOwner owner) {
            this.owner = owner;
            return this;
        }

        /**
         * A <code>set</code> row's own policy for its limit, in place of the feature's.
         *
         * @param policy the value
         * @return this builder
         */
        public Builder policy(Policy policy) {
            this.policy = policy;
            return this;
        }

        /**
         * A feature's default row: who it reaches.
         *
         * @param reach the value
         * @return this builder
         */
        public Builder reach(DefaultReach reach) {
            this.reach = reach;
            return this;
        }

        /**
         * A feature's default row: who it reaches.
         *
         * @param reach the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder reach(String reach) {
            return reach(DefaultReach.of(reach));
        }

        /**
         * Why the row was written, as its writer said.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = reason;
            return this;
        }

        /**
         * A customer's override for one of its stored resources only.
         *
         * @param resource the value
         * @return this builder
         */
        public Builder resource(ResourceRef resource) {
            this.resource = resource;
            return this;
        }

        /**
         * With <code>level: resource_type</code>: the type's code.
         *
         * @param resourceType the value
         * @return this builder
         */
        public Builder resourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }

        /**
         * When this version stopped applying: replaced by an edit, or revoked.
         *
         * @param revokedAt the value
         * @return this builder
         */
        public Builder revokedAt(OffsetDateTime revokedAt) {
            this.revokedAt = revokedAt;
            return this;
        }

        /**
         * Who revoked it, when it was revoked rather than edited.
         *
         * @param revokedBy the value
         * @return this builder
         */
        public Builder revokedBy(String revokedBy) {
            this.revokedBy = revokedBy;
            return this;
        }

        /**
         * When this version was written.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        /**
         * When the row starts applying; absent: from its creation.
         *
         * @param validFrom the value
         * @return this builder
         */
        public Builder validFrom(OffsetDateTime validFrom) {
            this.validFrom = validFrom;
            return this;
        }

        /**
         * When the row stops applying; absent: it does not end.
         *
         * @param validUntil the value
         * @return this builder
         */
        public Builder validUntil(OffsetDateTime validUntil) {
            this.validUntil = validUntil;
            return this;
        }

        /**
         * What the row gives the feature.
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
         * The {@code Entitlement}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Entitlement build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(effect, "effect");
            Utils.checkRequired(feature, "feature");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(level, "level");
            Utils.checkRequired(owner, "owner");
            Utils.checkRequired(updatedAt, "updated_at");
            Utils.checkRequired(value, "value");
            return new Entitlement(this);
        }
    }

    /**
     * Parse {@code json} as {@code Entitlement}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static Entitlement fromJson(String json) {
        return Utils.parse(json, Entitlement.class);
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
