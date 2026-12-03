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

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A feature at one level, as the snapshot reads it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SnapshotLevel {
    @JsonProperty("deciding_subscription_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> decidingSubscriptionId = JsonField.missing();

    @JsonProperty("level")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> level = JsonField.missing();

    @JsonProperty("origin")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<EntitlementContribution> origin = JsonField.missing();

    @JsonProperty("path")
    private String path;

    @JsonProperty("policy")
    private FeaturePolicy policy;

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<EntitlementCheckReason> reason = JsonField.missing();

    @JsonProperty("remaining")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BigDecimal> remaining = JsonField.missing();

    @JsonProperty("reset_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> resetAt = JsonField.missing();

    @JsonProperty("used")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BigDecimal> used = JsonField.missing();

    @JsonProperty("value")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<EntitlementValue> value = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SnapshotLevel() {}

    private SnapshotLevel(Builder builder) {
        this.decidingSubscriptionId = builder.decidingSubscriptionId;
        this.level = builder.level;
        this.origin = builder.origin;
        this.path = builder.path;
        this.policy = builder.policy;
        this.reason = builder.reason;
        this.remaining = builder.remaining;
        this.resetAt = builder.resetAt;
        this.used = builder.used;
        this.value = builder.value;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SnapshotLevel}.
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
        builder.decidingSubscriptionId = decidingSubscriptionId;
        builder.level = level;
        builder.origin = origin;
        builder.path = path;
        builder.policy = policy;
        builder.reason = reason;
        builder.remaining = remaining;
        builder.resetAt = resetAt;
        builder.used = used;
        builder.value = value;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code deciding_subscription_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> decidingSubscriptionId() {
        return decidingSubscriptionId.asOptional();
    }

    /**
     * The level's resource type code, e.g. <code>site</code>; absent for the customer level.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> level() {
        return level.asOptional();
    }

    /**
     * The row that set the value, with its source's name; absent without a value.
     *
     * @return the value, empty when unset or null
     */
    public Optional<EntitlementContribution> origin() {
        return origin.asOptional();
    }

    /**
     * <code>""</code> for the customer, else <code>&lt;type code&gt;=&lt;key value&gt;</code>.
     *
     * @return the value, never null
     */
    public String path() {
        return Utils.required(path, "path");
    }

    /**
     * The {@code policy} property.
     *
     * @return the value, never null
     */
    public FeaturePolicy policy() {
        return Utils.required(policy, "policy");
    }

    /**
     * <code>RESOURCE_REQUIRED</code> or <code>NOT_SUBSCRIBED</code> when the level needs another
     * resource.
     *
     * @return the value, empty when unset or null
     */
    public Optional<EntitlementCheckReason> reason() {
        return reason.asOptional();
    }

    /**
     * A limit counted from a credit balance: the balance, never below 0.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BigDecimal> remaining() {
        return remaining.asOptional();
    }

    /**
     * The {@code reset_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> resetAt() {
        return resetAt.asOptional();
    }

    /**
     * The {@code used} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BigDecimal> used() {
        return used.asOptional();
    }

    /**
     * Absent without a value: see <code>reason</code>; else nothing is imposed, or on the feature's
     * own level, it is not entitled.
     *
     * @return the value, empty when unset or null
     */
    public Optional<EntitlementValue> value() {
        return value.asOptional();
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
        SnapshotLevel that = (SnapshotLevel) o;
        return Objects.equals(decidingSubscriptionId, that.decidingSubscriptionId)
                && Objects.equals(level, that.level)
                && Objects.equals(origin, that.origin)
                && Objects.equals(path, that.path)
                && Objects.equals(policy, that.policy)
                && Objects.equals(reason, that.reason)
                && Objects.equals(remaining, that.remaining)
                && Objects.equals(resetAt, that.resetAt)
                && Objects.equals(used, that.used)
                && Objects.equals(value, that.value)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                decidingSubscriptionId,
                level,
                origin,
                path,
                policy,
                reason,
                remaining,
                resetAt,
                used,
                value,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SnapshotLevel{"
                + "decidingSubscriptionId="
                + decidingSubscriptionId
                + ", level="
                + level
                + ", origin="
                + origin
                + ", path="
                + path
                + ", policy="
                + policy
                + ", reason="
                + reason
                + ", remaining="
                + remaining
                + ", resetAt="
                + resetAt
                + ", used="
                + used
                + ", value="
                + value
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SnapshotLevel}. */
    public static final class Builder {
        private JsonField<String> decidingSubscriptionId = JsonField.missing();
        private JsonField<String> level = JsonField.missing();
        private JsonField<EntitlementContribution> origin = JsonField.missing();
        private String path;
        private FeaturePolicy policy;
        private JsonField<EntitlementCheckReason> reason = JsonField.missing();
        private JsonField<BigDecimal> remaining = JsonField.missing();
        private JsonField<OffsetDateTime> resetAt = JsonField.missing();
        private JsonField<BigDecimal> used = JsonField.missing();
        private JsonField<EntitlementValue> value = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code deciding_subscription_id} property.
         *
         * @param decidingSubscriptionId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder decidingSubscriptionId(String decidingSubscriptionId) {
            this.decidingSubscriptionId = JsonField.ofNullable(decidingSubscriptionId);
            return this;
        }

        /**
         * The level's resource type code, e.g. <code>site</code>; absent for the customer level.
         *
         * @param level the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder level(String level) {
            this.level = JsonField.ofNullable(level);
            return this;
        }

        /**
         * The row that set the value, with its source's name; absent without a value.
         *
         * @param origin the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder origin(EntitlementContribution origin) {
            this.origin = JsonField.ofNullable(origin);
            return this;
        }

        /**
         * <code>""</code> for the customer, else <code>&lt;type code&gt;=&lt;key value&gt;</code>.
         *
         * @param path the value
         * @return this builder
         */
        public Builder path(String path) {
            this.path = path;
            return this;
        }

        /**
         * The {@code policy} property.
         *
         * @param policy the value
         * @return this builder
         */
        public Builder policy(FeaturePolicy policy) {
            this.policy = policy;
            return this;
        }

        /**
         * <code>RESOURCE_REQUIRED</code> or <code>NOT_SUBSCRIBED</code> when the level needs
         * another resource.
         *
         * @param reason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reason(EntitlementCheckReason reason) {
            this.reason = JsonField.ofNullable(reason);
            return this;
        }

        /**
         * A limit counted from a credit balance: the balance, never below 0.
         *
         * @param remaining the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder remaining(BigDecimal remaining) {
            this.remaining = JsonField.ofNullable(remaining);
            return this;
        }

        /**
         * The {@code reset_at} property.
         *
         * @param resetAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resetAt(OffsetDateTime resetAt) {
            this.resetAt = JsonField.ofNullable(resetAt);
            return this;
        }

        /**
         * The {@code used} property.
         *
         * @param used the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder used(BigDecimal used) {
            this.used = JsonField.ofNullable(used);
            return this;
        }

        /**
         * Absent without a value: see <code>reason</code>; else nothing is imposed, or on the
         * feature's own level, it is not entitled.
         *
         * @param value the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder value(EntitlementValue value) {
            this.value = JsonField.ofNullable(value);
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
         * The {@code SnapshotLevel}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SnapshotLevel build() {
            Utils.checkRequired(path, "path");
            Utils.checkRequired(policy, "policy");
            return new SnapshotLevel(this);
        }
    }

    /**
     * Parse {@code json} as {@code SnapshotLevel}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static SnapshotLevel fromJson(String json) {
        return Utils.parse(json, SnapshotLevel.class);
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
