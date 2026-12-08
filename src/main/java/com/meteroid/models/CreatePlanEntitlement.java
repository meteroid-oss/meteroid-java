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
 * A row of the plan, on every version: it sets the feature's value (<code>set</code>) for each
 * subscription to the plan, whichever version it is on.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreatePlanEntitlement {
    @JsonProperty("condition")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, List<String>>> condition = JsonField.missing();

    @JsonProperty("feature")
    private String feature;

    @JsonProperty("level")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<LevelKind> level = JsonField.missing();

    @JsonProperty("policy")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Policy> policy = JsonField.missing();

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reason = JsonField.missing();

    @JsonProperty("resource_type")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> resourceType = JsonField.missing();

    @JsonProperty("valid_from")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> validFrom = JsonField.missing();

    @JsonProperty("valid_until")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> validUntil = JsonField.missing();

    @JsonProperty("value")
    private EntitlementValue value;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreatePlanEntitlement() {}

    private CreatePlanEntitlement(Builder builder) {
        this.condition = builder.condition.map(Utils::copyMap);
        this.feature = builder.feature;
        this.level = builder.level;
        this.policy = builder.policy;
        this.reason = builder.reason;
        this.resourceType = builder.resourceType;
        this.validFrom = builder.validFrom;
        this.validUntil = builder.validUntil;
        this.value = builder.value;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreatePlanEntitlement}.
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
        builder.feature = feature;
        builder.level = level;
        builder.policy = policy;
        builder.reason = reason;
        builder.resourceType = resourceType;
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
     * The feature, by code or id.
     *
     * @return the value, never null
     */
    public String feature() {
        return Utils.required(feature, "feature");
    }

    /**
     * Left out, the feature's level: per resource of its <code>applies_per</code>, else the
     * customer. An on/off feature takes none.
     *
     * @return the value, empty when unset or null
     */
    public Optional<LevelKind> level() {
        return level.asOptional();
    }

    /**
     * A limit's own policy, in place of the feature's.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Policy> policy() {
        return policy.asOptional();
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
     * With <code>level: resource_type</code>: the type, by code or id.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> resourceType() {
        return resourceType.asOptional();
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
        CreatePlanEntitlement that = (CreatePlanEntitlement) o;
        return Objects.equals(condition, that.condition)
                && Objects.equals(feature, that.feature)
                && Objects.equals(level, that.level)
                && Objects.equals(policy, that.policy)
                && Objects.equals(reason, that.reason)
                && Objects.equals(resourceType, that.resourceType)
                && Objects.equals(validFrom, that.validFrom)
                && Objects.equals(validUntil, that.validUntil)
                && Objects.equals(value, that.value)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                condition,
                feature,
                level,
                policy,
                reason,
                resourceType,
                validFrom,
                validUntil,
                value,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreatePlanEntitlement{"
                + "condition="
                + condition
                + ", feature="
                + feature
                + ", level="
                + level
                + ", policy="
                + policy
                + ", reason="
                + reason
                + ", resourceType="
                + resourceType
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

    /** Builds {@link CreatePlanEntitlement}. */
    public static final class Builder {
        private JsonField<Map<String, List<String>>> condition = JsonField.missing();
        private String feature;
        private JsonField<LevelKind> level = JsonField.missing();
        private JsonField<Policy> policy = JsonField.missing();
        private JsonField<String> reason = JsonField.missing();
        private JsonField<String> resourceType = JsonField.missing();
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
         * Left out, the feature's level: per resource of its <code>applies_per</code>, else the
         * customer. An on/off feature takes none.
         *
         * @param level the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder level(LevelKind level) {
            this.level = JsonField.ofNullable(level);
            return this;
        }

        /**
         * A limit's own policy, in place of the feature's.
         *
         * @param policy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder policy(Policy policy) {
            this.policy = JsonField.ofNullable(policy);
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
         * The {@code CreatePlanEntitlement}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreatePlanEntitlement build() {
            Utils.checkRequired(feature, "feature");
            Utils.checkRequired(value, "value");
            return new CreatePlanEntitlement(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreatePlanEntitlement}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreatePlanEntitlement fromJson(String json) {
        return Utils.parse(json, CreatePlanEntitlement.class);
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
