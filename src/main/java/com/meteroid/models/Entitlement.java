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
 * One row. <code>id</code> is its lineage: an edit revokes the row and writes a successor under the
 * same id.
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
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, List<String>>> condition = JsonField.missing();

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("created_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Actor> createdBy = JsonField.missing();

    @JsonProperty("effect")
    private EntitlementEffect effect;

    @JsonProperty("feature_id")
    private String featureId;

    @JsonProperty("id")
    private String id;

    @JsonProperty("level")
    private EntitlementLevel level;

    @JsonProperty("level_type_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> levelTypeId = JsonField.missing();

    @JsonProperty("policy_override")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<FeaturePolicy> policyOverride = JsonField.missing();

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reason = JsonField.missing();

    @JsonProperty("resource_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> resourceId = JsonField.missing();

    @JsonProperty("revoked_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> revokedAt = JsonField.missing();

    @JsonProperty("revoked_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> revokedBy = JsonField.missing();

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    @JsonProperty("valid_from")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> validFrom = JsonField.missing();

    @JsonProperty("valid_until")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> validUntil = JsonField.missing();

    @JsonProperty("value")
    private EntitlementValue value;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Entitlement() {}

    private Entitlement(Builder builder) {
        this.condition = builder.condition.map(Utils::copyMap);
        this.createdAt = builder.createdAt;
        this.createdBy = builder.createdBy;
        this.effect = builder.effect;
        this.featureId = builder.featureId;
        this.id = builder.id;
        this.level = builder.level;
        this.levelTypeId = builder.levelTypeId;
        this.policyOverride = builder.policyOverride;
        this.reason = builder.reason;
        this.resourceId = builder.resourceId;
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
        builder.condition = condition.map(Utils::mutableMap);
        builder.createdAt = createdAt;
        builder.createdBy = createdBy;
        builder.effect = effect;
        builder.featureId = featureId;
        builder.id = id;
        builder.level = level;
        builder.levelTypeId = levelTypeId;
        builder.policyOverride = policyOverride;
        builder.reason = reason;
        builder.resourceId = resourceId;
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
     * The {@code condition} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, List<String>>> condition() {
        return condition.asOptional();
    }

    /**
     * When the lineage was created.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The {@code created_by} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Actor> createdBy() {
        return createdBy.asOptional();
    }

    /**
     * The {@code effect} property.
     *
     * @return the value, never null
     */
    public EntitlementEffect effect() {
        return Utils.required(effect, "effect");
    }

    /**
     * The {@code feature_id} property.
     *
     * @return the value, never null
     */
    public String featureId() {
        return Utils.required(featureId, "feature_id");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code level} property.
     *
     * @return the value, never null
     */
    public EntitlementLevel level() {
        return Utils.required(level, "level");
    }

    /**
     * The {@code level_type_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> levelTypeId() {
        return levelTypeId.asOptional();
    }

    /**
     * The {@code policy_override} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<FeaturePolicy> policyOverride() {
        return policyOverride.asOptional();
    }

    /**
     * The {@code reason} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reason() {
        return reason.asOptional();
    }

    /**
     * A customer override on one stored resource.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> resourceId() {
        return resourceId.asOptional();
    }

    /**
     * History rows: when an edit replaced the row, or it was deleted.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> revokedAt() {
        return revokedAt.asOptional();
    }

    /**
     * The {@code revoked_by} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> revokedBy() {
        return revokedBy.asOptional();
    }

    /**
     * When this row was written.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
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
     * The {@code valid_until} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> validUntil() {
        return validUntil.asOptional();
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
                && Objects.equals(effect, that.effect)
                && Objects.equals(featureId, that.featureId)
                && Objects.equals(id, that.id)
                && Objects.equals(level, that.level)
                && Objects.equals(levelTypeId, that.levelTypeId)
                && Objects.equals(policyOverride, that.policyOverride)
                && Objects.equals(reason, that.reason)
                && Objects.equals(resourceId, that.resourceId)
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
                effect,
                featureId,
                id,
                level,
                levelTypeId,
                policyOverride,
                reason,
                resourceId,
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
                + ", effect="
                + effect
                + ", featureId="
                + featureId
                + ", id="
                + id
                + ", level="
                + level
                + ", levelTypeId="
                + levelTypeId
                + ", policyOverride="
                + policyOverride
                + ", reason="
                + reason
                + ", resourceId="
                + resourceId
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
        private JsonField<Map<String, List<String>>> condition = JsonField.missing();
        private OffsetDateTime createdAt;
        private JsonField<Actor> createdBy = JsonField.missing();
        private EntitlementEffect effect;
        private String featureId;
        private String id;
        private EntitlementLevel level;
        private JsonField<String> levelTypeId = JsonField.missing();
        private JsonField<FeaturePolicy> policyOverride = JsonField.missing();
        private JsonField<String> reason = JsonField.missing();
        private JsonField<String> resourceId = JsonField.missing();
        private JsonField<OffsetDateTime> revokedAt = JsonField.missing();
        private JsonField<String> revokedBy = JsonField.missing();
        private OffsetDateTime updatedAt;
        private JsonField<OffsetDateTime> validFrom = JsonField.missing();
        private JsonField<OffsetDateTime> validUntil = JsonField.missing();
        private EntitlementValue value;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code condition} property.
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
         * When the lineage was created.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The {@code created_by} property.
         *
         * @param createdBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder createdBy(Actor createdBy) {
            this.createdBy = JsonField.ofNullable(createdBy);
            return this;
        }

        /**
         * The {@code effect} property.
         *
         * @param effect the value
         * @return this builder
         */
        public Builder effect(EntitlementEffect effect) {
            this.effect = effect;
            return this;
        }

        /**
         * The {@code feature_id} property.
         *
         * @param featureId the value
         * @return this builder
         */
        public Builder featureId(String featureId) {
            this.featureId = featureId;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code level} property.
         *
         * @param level the value
         * @return this builder
         */
        public Builder level(EntitlementLevel level) {
            this.level = level;
            return this;
        }

        /**
         * The {@code level_type_id} property.
         *
         * @param levelTypeId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder levelTypeId(String levelTypeId) {
            this.levelTypeId = JsonField.ofNullable(levelTypeId);
            return this;
        }

        /**
         * The {@code policy_override} property.
         *
         * @param policyOverride the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder policyOverride(FeaturePolicy policyOverride) {
            this.policyOverride = JsonField.ofNullable(policyOverride);
            return this;
        }

        /**
         * The {@code reason} property.
         *
         * @param reason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = JsonField.ofNullable(reason);
            return this;
        }

        /**
         * A customer override on one stored resource.
         *
         * @param resourceId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = JsonField.ofNullable(resourceId);
            return this;
        }

        /**
         * History rows: when an edit replaced the row, or it was deleted.
         *
         * @param revokedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder revokedAt(OffsetDateTime revokedAt) {
            this.revokedAt = JsonField.ofNullable(revokedAt);
            return this;
        }

        /**
         * The {@code revoked_by} property.
         *
         * @param revokedBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder revokedBy(String revokedBy) {
            this.revokedBy = JsonField.ofNullable(revokedBy);
            return this;
        }

        /**
         * When this row was written.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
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
         * The {@code valid_until} property.
         *
         * @param validUntil the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder validUntil(OffsetDateTime validUntil) {
            this.validUntil = JsonField.ofNullable(validUntil);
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
         * The {@code Entitlement}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Entitlement build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(effect, "effect");
            Utils.checkRequired(featureId, "feature_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(level, "level");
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
