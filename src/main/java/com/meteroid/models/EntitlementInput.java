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
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A row written on its owner. A row read back can be sent as is: its read-only fields are ignored.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EntitlementInput {
    @JsonProperty("condition")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, List<String>>> condition = JsonField.missing();

    @JsonProperty("created_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> createdAt = JsonField.missing();

    @JsonProperty("created_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ChangeActor> createdBy = JsonField.missing();

    @JsonProperty("credits")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<GrantedCredits> credits = JsonField.missing();

    @JsonProperty("effect")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<EntitlementEffect> effect = JsonField.missing();

    @JsonProperty("feature")
    private String feature;

    @JsonProperty("id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> id = JsonField.missing();

    @JsonProperty("level")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<LevelKind> level = JsonField.missing();

    @JsonProperty("owner")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<EntitlementOwner> owner = JsonField.missing();

    @JsonProperty("policy")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Policy> policy = JsonField.missing();

    @JsonProperty("reach")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DefaultReach> reach = JsonField.missing();

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reason = JsonField.missing();

    @JsonProperty("resource_type")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> resourceType = JsonField.missing();

    @JsonProperty("revoked_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> revokedAt = JsonField.missing();

    @JsonProperty("revoked_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> revokedBy = JsonField.missing();

    @JsonProperty("updated_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> updatedAt = JsonField.missing();

    @JsonProperty("valid_from")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> validFrom = JsonField.missing();

    @JsonProperty("valid_until")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> validUntil = JsonField.missing();

    @JsonProperty("value")
    private EntitlementValue value;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EntitlementInput() {}

    private EntitlementInput(Builder builder) {
        this.condition = builder.condition.map(Utils::copyMap);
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
     * A builder of {@code EntitlementInput}.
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
        builder.condition = condition.map(Utils::mutableMap);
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
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, List<String>>> condition() {
        return condition.asOptional();
    }

    /**
     * Read-only: ignored.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> createdAt() {
        return createdAt.asOptional();
    }

    /**
     * Read-only: ignored.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ChangeActor> createdBy() {
        return createdBy.asOptional();
    }

    /**
     * Read-only: ignored. Credits are set on the credit charges.
     *
     * @return the value, empty when unset or null
     */
    public Optional<GrantedCredits> credits() {
        return credits.asOptional();
    }

    /**
     * Left out, the owner's usual one: <code>set</code> on a feature's defaults, a plan version and
     * a subscription; <code>add</code> on an add-on bought in several instances, <code>raise_to
     * </code> on another add-on and on a customer override.
     *
     * @return the value, empty when unset or null
     */
    public Optional<EntitlementEffect> effect() {
        return effect.asOptional();
    }

    /**
     * The feature, by code or id.
     *
     * @return the value, never null
     */
    public String feature() {
        return Utils.required(feature, "feature");
    }

    /**
     * Read-only: ignored.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> id() {
        return id.asOptional();
    }

    /**
     * Left out, the feature's level: per resource of its <code>applies_per</code> type, else the
     * customer. Set it for a value at another level, e.g. a cap across all sites on a feature per
     * site; an on/off feature takes none.
     *
     * @return the value, empty when unset or null
     */
    public Optional<LevelKind> level() {
        return level.asOptional();
    }

    /**
     * Read-only: ignored.
     *
     * @return the value, empty when unset or null
     */
    public Optional<EntitlementOwner> owner() {
        return owner.asOptional();
    }

    /**
     * A limit's <code>set</code> row only.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Policy> policy() {
        return policy.asOptional();
    }

    /**
     * A feature's default row only: who it reaches. Left out, <code>held</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DefaultReach> reach() {
        return reach.asOptional();
    }

    /**
     * Why the row is written, kept with it; 4,096 characters at most.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reason() {
        return reason.asOptional();
    }

    /**
     * With <code>level: resource_type</code>: the type, by code or id.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> resourceType() {
        return resourceType.asOptional();
    }

    /**
     * Read-only: ignored.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> revokedAt() {
        return revokedAt.asOptional();
    }

    /**
     * Read-only: ignored.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> revokedBy() {
        return revokedBy.asOptional();
    }

    /**
     * Read-only: ignored.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> updatedAt() {
        return updatedAt.asOptional();
    }

    /**
     * When the row starts applying; from its creation when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> validFrom() {
        return validFrom.asOptional();
    }

    /**
     * When the row stops applying; it does not end when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> validUntil() {
        return validUntil.asOptional();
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
        EntitlementInput that = (EntitlementInput) o;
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
        return "EntitlementInput{"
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

    /** Builds {@link EntitlementInput}. */
    public static final class Builder {
        private JsonField<Map<String, List<String>>> condition = JsonField.missing();
        private JsonField<OffsetDateTime> createdAt = JsonField.missing();
        private JsonField<ChangeActor> createdBy = JsonField.missing();
        private JsonField<GrantedCredits> credits = JsonField.missing();
        private JsonField<EntitlementEffect> effect = JsonField.missing();
        private String feature;
        private JsonField<String> id = JsonField.missing();
        private JsonField<LevelKind> level = JsonField.missing();
        private JsonField<EntitlementOwner> owner = JsonField.missing();
        private JsonField<Policy> policy = JsonField.missing();
        private JsonField<DefaultReach> reach = JsonField.missing();
        private JsonField<String> reason = JsonField.missing();
        private JsonField<String> resourceType = JsonField.missing();
        private JsonField<OffsetDateTime> revokedAt = JsonField.missing();
        private JsonField<String> revokedBy = JsonField.missing();
        private JsonField<OffsetDateTime> updatedAt = JsonField.missing();
        private JsonField<OffsetDateTime> validFrom = JsonField.missing();
        private JsonField<OffsetDateTime> validUntil = JsonField.missing();
        private EntitlementValue value;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>{"&lt;type&gt;.&lt;attribute&gt;": [values]}</code>: the row applies only where
         * each attribute holds one of its values.
         *
         * @param condition the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder condition(Map<String, List<String>> condition) {
            this.condition = JsonField.ofNullable(Utils.mutableMap(condition));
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
            Map<String, List<String>> items = this.condition.orNull();
            if (items == null) {
                items = new LinkedHashMap<>();
                this.condition = JsonField.ofNullable(items);
            }
            items.put(key, item);
            return this;
        }

        /**
         * Read-only: ignored.
         *
         * @param createdAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = JsonField.ofNullable(createdAt);
            return this;
        }

        /**
         * Read-only: ignored.
         *
         * @param createdBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder createdBy(ChangeActor createdBy) {
            this.createdBy = JsonField.ofNullable(createdBy);
            return this;
        }

        /**
         * Read-only: ignored. Credits are set on the credit charges.
         *
         * @param credits the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder credits(GrantedCredits credits) {
            this.credits = JsonField.ofNullable(credits);
            return this;
        }

        /**
         * Left out, the owner's usual one: <code>set</code> on a feature's defaults, a plan version
         * and a subscription; <code>add</code> on an add-on bought in several instances, <code>
         * raise_to</code> on another add-on and on a customer override.
         *
         * @param effect the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder effect(EntitlementEffect effect) {
            this.effect = JsonField.ofNullable(effect);
            return this;
        }

        /**
         * The feature, by code or id.
         *
         * @param feature the value
         * @return this builder
         */
        public Builder feature(String feature) {
            this.feature = feature;
            return this;
        }

        /**
         * Read-only: ignored.
         *
         * @param id the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder id(String id) {
            this.id = JsonField.ofNullable(id);
            return this;
        }

        /**
         * Left out, the feature's level: per resource of its <code>applies_per</code> type, else
         * the customer. Set it for a value at another level, e.g. a cap across all sites on a
         * feature per site; an on/off feature takes none.
         *
         * @param level the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder level(LevelKind level) {
            this.level = JsonField.ofNullable(level);
            return this;
        }

        /**
         * Read-only: ignored.
         *
         * @param owner the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder owner(EntitlementOwner owner) {
            this.owner = JsonField.ofNullable(owner);
            return this;
        }

        /**
         * A limit's <code>set</code> row only.
         *
         * @param policy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder policy(Policy policy) {
            this.policy = JsonField.ofNullable(policy);
            return this;
        }

        /**
         * A feature's default row only: who it reaches. Left out, <code>held</code>.
         *
         * @param reach the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reach(DefaultReach reach) {
            this.reach = JsonField.ofNullable(reach);
            return this;
        }

        /**
         * Why the row is written, kept with it; 4,096 characters at most.
         *
         * @param reason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = JsonField.ofNullable(reason);
            return this;
        }

        /**
         * With <code>level: resource_type</code>: the type, by code or id.
         *
         * @param resourceType the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resourceType(String resourceType) {
            this.resourceType = JsonField.ofNullable(resourceType);
            return this;
        }

        /**
         * Read-only: ignored.
         *
         * @param revokedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder revokedAt(OffsetDateTime revokedAt) {
            this.revokedAt = JsonField.ofNullable(revokedAt);
            return this;
        }

        /**
         * Read-only: ignored.
         *
         * @param revokedBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder revokedBy(String revokedBy) {
            this.revokedBy = JsonField.ofNullable(revokedBy);
            return this;
        }

        /**
         * Read-only: ignored.
         *
         * @param updatedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = JsonField.ofNullable(updatedAt);
            return this;
        }

        /**
         * When the row starts applying; from its creation when left out.
         *
         * @param validFrom the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder validFrom(OffsetDateTime validFrom) {
            this.validFrom = JsonField.ofNullable(validFrom);
            return this;
        }

        /**
         * When the row stops applying; it does not end when left out.
         *
         * @param validUntil the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder validUntil(OffsetDateTime validUntil) {
            this.validUntil = JsonField.ofNullable(validUntil);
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
         * The {@code EntitlementInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EntitlementInput build() {
            Utils.checkRequired(feature, "feature");
            Utils.checkRequired(value, "value");
            return new EntitlementInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code EntitlementInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static EntitlementInput fromJson(String json) {
        return Utils.parse(json, EntitlementInput.class);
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
