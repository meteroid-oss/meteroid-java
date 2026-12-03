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
 * A feature at one level of the path: the customer, or the resource the request names.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EntitlementLevelState {
    @JsonProperty("allowed")
    private Boolean allowed;

    @JsonProperty("deciding_subscription_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> decidingSubscriptionId = JsonField.missing();

    @JsonProperty("explain")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<LevelExplain> explain = JsonField.missing();

    @JsonProperty("in_overage")
    private Boolean inOverage;

    @JsonProperty("level")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> level = JsonField.missing();

    @JsonProperty("limit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BigDecimal> limit = JsonField.missing();

    @JsonProperty("near_limit")
    private Boolean nearLimit;

    @JsonProperty("path")
    private String path;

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

    private EntitlementLevelState() {}

    private EntitlementLevelState(Builder builder) {
        this.allowed = builder.allowed;
        this.decidingSubscriptionId = builder.decidingSubscriptionId;
        this.explain = builder.explain;
        this.inOverage = builder.inOverage;
        this.level = builder.level;
        this.limit = builder.limit;
        this.nearLimit = builder.nearLimit;
        this.path = builder.path;
        this.reason = builder.reason;
        this.remaining = builder.remaining;
        this.resetAt = builder.resetAt;
        this.used = builder.used;
        this.value = builder.value;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EntitlementLevelState}.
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
        builder.decidingSubscriptionId = decidingSubscriptionId;
        builder.explain = explain;
        builder.inOverage = inOverage;
        builder.level = level;
        builder.limit = limit;
        builder.nearLimit = nearLimit;
        builder.path = path;
        builder.reason = reason;
        builder.remaining = remaining;
        builder.resetAt = resetAt;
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
     * The {@code deciding_subscription_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> decidingSubscriptionId() {
        return decidingSubscriptionId.asOptional();
    }

    /**
     * The {@code explain} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<LevelExplain> explain() {
        return explain.asOptional();
    }

    /**
     * Past the limit of a level that allows and bills.
     *
     * @return the value, never null
     */
    public Boolean inOverage() {
        return Utils.required(inOverage, "in_overage");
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
     * The {@code limit} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BigDecimal> limit() {
        return limit.asOptional();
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
     * <code>""</code> for the customer, else <code>&lt;type code&gt;=&lt;key value&gt;</code>.
     *
     * @return the value, never null
     */
    public String path() {
        return Utils.required(path, "path");
    }

    /**
     * The {@code reason} property.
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
     * The {@code value} property.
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
        EntitlementLevelState that = (EntitlementLevelState) o;
        return Objects.equals(allowed, that.allowed)
                && Objects.equals(decidingSubscriptionId, that.decidingSubscriptionId)
                && Objects.equals(explain, that.explain)
                && Objects.equals(inOverage, that.inOverage)
                && Objects.equals(level, that.level)
                && Objects.equals(limit, that.limit)
                && Objects.equals(nearLimit, that.nearLimit)
                && Objects.equals(path, that.path)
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
                allowed,
                decidingSubscriptionId,
                explain,
                inOverage,
                level,
                limit,
                nearLimit,
                path,
                reason,
                remaining,
                resetAt,
                used,
                value,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "EntitlementLevelState{"
                + "allowed="
                + allowed
                + ", decidingSubscriptionId="
                + decidingSubscriptionId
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
                + ", path="
                + path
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

    /** Builds {@link EntitlementLevelState}. */
    public static final class Builder {
        private Boolean allowed;
        private JsonField<String> decidingSubscriptionId = JsonField.missing();
        private JsonField<LevelExplain> explain = JsonField.missing();
        private Boolean inOverage;
        private JsonField<String> level = JsonField.missing();
        private JsonField<BigDecimal> limit = JsonField.missing();
        private Boolean nearLimit;
        private String path;
        private JsonField<EntitlementCheckReason> reason = JsonField.missing();
        private JsonField<BigDecimal> remaining = JsonField.missing();
        private JsonField<OffsetDateTime> resetAt = JsonField.missing();
        private JsonField<BigDecimal> used = JsonField.missing();
        private JsonField<EntitlementValue> value = JsonField.missing();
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
         * The {@code explain} property.
         *
         * @param explain the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder explain(LevelExplain explain) {
            this.explain = JsonField.ofNullable(explain);
            return this;
        }

        /**
         * Past the limit of a level that allows and bills.
         *
         * @param inOverage the value
         * @return this builder
         */
        public Builder inOverage(Boolean inOverage) {
            this.inOverage = inOverage;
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
         * The {@code limit} property.
         *
         * @param limit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder limit(BigDecimal limit) {
            this.limit = JsonField.ofNullable(limit);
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
         * The {@code reason} property.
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
         * The {@code value} property.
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
         * The {@code EntitlementLevelState}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EntitlementLevelState build() {
            Utils.checkRequired(allowed, "allowed");
            Utils.checkRequired(inOverage, "in_overage");
            Utils.checkRequired(nearLimit, "near_limit");
            Utils.checkRequired(path, "path");
            return new EntitlementLevelState(this);
        }
    }

    /**
     * Parse {@code json} as {@code EntitlementLevelState}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static EntitlementLevelState fromJson(String json) {
        return Utils.parse(json, EntitlementLevelState.class);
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
