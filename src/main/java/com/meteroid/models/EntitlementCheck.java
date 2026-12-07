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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Whether the customer may use <code>requested</code> more of a feature now: every level must
 * allow.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EntitlementCheck {
    @JsonProperty("allowed")
    private Boolean allowed;

    @JsonProperty("as_of")
    private OffsetDateTime asOf;

    @JsonProperty("attributes_ignored")
    private List<String> attributesIgnored;

    @JsonProperty("feature")
    private FeatureRef feature;

    @JsonProperty("hint")
    private CheckHint hint;

    @JsonProperty("in_overage")
    private Boolean inOverage;

    @JsonProperty("levels")
    private List<CheckLevel> levels;

    @JsonProperty("limit")
    private BigDecimal limit;

    @JsonProperty("near_limit")
    private Boolean nearLimit;

    @JsonProperty("reason")
    private CheckReason reason;

    @JsonProperty("reason_type")
    private CheckReasonType reasonType;

    @JsonProperty("remaining")
    private BigDecimal remaining;

    @JsonProperty("retry_at")
    private OffsetDateTime retryAt;

    @JsonProperty("spend_limits_reached")
    private List<SpendLimitReached> spendLimitsReached;

    @JsonProperty("usage_source")
    private UsageSource usageSource;

    @JsonProperty("used")
    private BigDecimal used;

    @JsonProperty("value")
    private EntitlementValue value;

    @JsonProperty("warnings")
    private List<String> warnings;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EntitlementCheck() {}

    private EntitlementCheck(Builder builder) {
        this.allowed = builder.allowed;
        this.asOf = builder.asOf;
        this.attributesIgnored = Utils.copyList(builder.attributesIgnored);
        this.feature = builder.feature;
        this.hint = builder.hint;
        this.inOverage = builder.inOverage;
        this.levels = Utils.copyList(builder.levels);
        this.limit = builder.limit;
        this.nearLimit = builder.nearLimit;
        this.reason = builder.reason;
        this.reasonType = builder.reasonType;
        this.remaining = builder.remaining;
        this.retryAt = builder.retryAt;
        this.spendLimitsReached = Utils.copyList(builder.spendLimitsReached);
        this.usageSource = builder.usageSource;
        this.used = builder.used;
        this.value = builder.value;
        this.warnings = Utils.copyList(builder.warnings);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EntitlementCheck}.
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
        builder.asOf = asOf;
        builder.attributesIgnored = Utils.mutableList(attributesIgnored);
        builder.feature = feature;
        builder.hint = hint;
        builder.inOverage = inOverage;
        builder.levels = Utils.mutableList(levels);
        builder.limit = limit;
        builder.nearLimit = nearLimit;
        builder.reason = reason;
        builder.reasonType = reasonType;
        builder.remaining = remaining;
        builder.retryAt = retryAt;
        builder.spendLimitsReached = Utils.mutableList(spendLimitsReached);
        builder.usageSource = usageSource;
        builder.used = used;
        builder.value = value;
        builder.warnings = Utils.mutableList(warnings);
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
     * When the usage the answer uses was counted: now, or, while usage cannot be read, the last
     * live count (<code>usage_source: live</code>).
     *
     * @return the value, never null
     */
    public OffsetDateTime asOf() {
        return Utils.required(asOf, "as_of");
    }

    /**
     * Attributes the request asserted that the stored resource holds other values of: the stored
     * ones were used.
     *
     * @return the value, never null
     */
    public List<String> attributesIgnored() {
        return Utils.required(attributesIgnored, "attributes_ignored");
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
     * The {@code hint} property.
     *
     * @return the value, empty when unset
     */
    public Optional<CheckHint> hint() {
        return Optional.ofNullable(hint);
    }

    /**
     * The request goes past a limit that allows usage past it and bills it: allowed, and billed.
     *
     * @return the value, never null
     */
    public Boolean inOverage() {
        return Utils.required(inOverage, "in_overage");
    }

    /**
     * The primary level first.
     *
     * @return the value, never null
     */
    public List<CheckLevel> levels() {
        return Utils.required(levels, "levels");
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
     * A level is within 5% of a limit that refuses, or past it: check before every use, and do not
     * cache an answer that allows.
     *
     * @return the value, never null
     */
    public Boolean nearLimit() {
        return Utils.required(nearLimit, "near_limit");
    }

    /**
     * Absent when allowed.
     *
     * @return the value, empty when unset
     */
    public Optional<CheckReason> reason() {
        return Optional.ofNullable(reason);
    }

    /**
     * The {@code reason_type} property.
     *
     * @return the value, empty when unset
     */
    public Optional<CheckReasonType> reasonType() {
        return Optional.ofNullable(reasonType);
    }

    /**
     * Left before the limit, not counting its grace; on a limit counted from credits, the balance
     * <code>requested</code> (in credits) is weighed against.
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> remaining() {
        return Optional.ofNullable(remaining);
    }

    /**
     * When a refusal may lift: the latest reset among the refusing levels when each is a limit that
     * resets, or 30 seconds ahead when usage could not be read.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> retryAt() {
        return Optional.ofNullable(retryAt);
    }

    /**
     * The customer's spend limits whose usage charges reached their amount. They never make the
     * check refuse: stopping usage at a limit whose <code>action</code> is <code>stop</code> is up
     * to you.
     *
     * @return the value, empty when unset
     */
    public Optional<List<SpendLimitReached>> spendLimitsReached() {
        return Optional.ofNullable(spendLimitsReached);
    }

    /**
     * The {@code usage_source} property.
     *
     * @return the value, never null
     */
    public UsageSource usageSource() {
        return Utils.required(usageSource, "usage_source");
    }

    /**
     * <code>used</code>, <code>limit</code> and <code>remaining</code> are the refusing level's,
     * else the primary level's; absent without a limit.
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> used() {
        return Optional.ofNullable(used);
    }

    /**
     * The primary level's value, capped by the other levels.
     *
     * @return the value, empty when unset
     */
    public Optional<EntitlementValue> value() {
        return Optional.ofNullable(value);
    }

    /**
     * <code>usage_unavailable</code>: a level's usage could not be read, its <code>used</code> is
     * absent.
     *
     * @return the value, never null
     */
    public List<String> warnings() {
        return Utils.required(warnings, "warnings");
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
        EntitlementCheck that = (EntitlementCheck) o;
        return Objects.equals(allowed, that.allowed)
                && Objects.equals(asOf, that.asOf)
                && Objects.equals(attributesIgnored, that.attributesIgnored)
                && Objects.equals(feature, that.feature)
                && Objects.equals(hint, that.hint)
                && Objects.equals(inOverage, that.inOverage)
                && Objects.equals(levels, that.levels)
                && Objects.equals(limit, that.limit)
                && Objects.equals(nearLimit, that.nearLimit)
                && Objects.equals(reason, that.reason)
                && Objects.equals(reasonType, that.reasonType)
                && Objects.equals(remaining, that.remaining)
                && Objects.equals(retryAt, that.retryAt)
                && Objects.equals(spendLimitsReached, that.spendLimitsReached)
                && Objects.equals(usageSource, that.usageSource)
                && Objects.equals(used, that.used)
                && Objects.equals(value, that.value)
                && Objects.equals(warnings, that.warnings)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                allowed,
                asOf,
                attributesIgnored,
                feature,
                hint,
                inOverage,
                levels,
                limit,
                nearLimit,
                reason,
                reasonType,
                remaining,
                retryAt,
                spendLimitsReached,
                usageSource,
                used,
                value,
                warnings,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "EntitlementCheck{"
                + "allowed="
                + allowed
                + ", asOf="
                + asOf
                + ", attributesIgnored="
                + attributesIgnored
                + ", feature="
                + feature
                + ", hint="
                + hint
                + ", inOverage="
                + inOverage
                + ", levels="
                + levels
                + ", limit="
                + limit
                + ", nearLimit="
                + nearLimit
                + ", reason="
                + reason
                + ", reasonType="
                + reasonType
                + ", remaining="
                + remaining
                + ", retryAt="
                + retryAt
                + ", spendLimitsReached="
                + spendLimitsReached
                + ", usageSource="
                + usageSource
                + ", used="
                + used
                + ", value="
                + value
                + ", warnings="
                + warnings
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EntitlementCheck}. */
    public static final class Builder {
        private Boolean allowed;
        private OffsetDateTime asOf;
        private List<String> attributesIgnored;
        private FeatureRef feature;
        private CheckHint hint;
        private Boolean inOverage;
        private List<CheckLevel> levels;
        private BigDecimal limit;
        private Boolean nearLimit;
        private CheckReason reason;
        private CheckReasonType reasonType;
        private BigDecimal remaining;
        private OffsetDateTime retryAt;
        private List<SpendLimitReached> spendLimitsReached;
        private UsageSource usageSource;
        private BigDecimal used;
        private EntitlementValue value;
        private List<String> warnings;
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
         * When the usage the answer uses was counted: now, or, while usage cannot be read, the last
         * live count (<code>usage_source: live</code>).
         *
         * @param asOf the value
         * @return this builder
         */
        public Builder asOf(OffsetDateTime asOf) {
            this.asOf = asOf;
            return this;
        }

        /**
         * Attributes the request asserted that the stored resource holds other values of: the
         * stored ones were used.
         *
         * @param attributesIgnored the value
         * @return this builder
         */
        public Builder attributesIgnored(List<String> attributesIgnored) {
            this.attributesIgnored = Utils.mutableList(attributesIgnored);
            return this;
        }

        /**
         * Adds an item to {@code attributes_ignored}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAttributesIgnoredItem(String item) {
            if (this.attributesIgnored == null) {
                this.attributesIgnored = new ArrayList<>();
            }
            this.attributesIgnored.add(item);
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
         * The {@code hint} property.
         *
         * @param hint the value
         * @return this builder
         */
        public Builder hint(CheckHint hint) {
            this.hint = hint;
            return this;
        }

        /**
         * The {@code hint} property.
         *
         * @param hint the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder hint(String hint) {
            return hint(CheckHint.of(hint));
        }

        /**
         * The request goes past a limit that allows usage past it and bills it: allowed, and
         * billed.
         *
         * @param inOverage the value
         * @return this builder
         */
        public Builder inOverage(Boolean inOverage) {
            this.inOverage = inOverage;
            return this;
        }

        /**
         * The primary level first.
         *
         * @param levels the value
         * @return this builder
         */
        public Builder levels(List<CheckLevel> levels) {
            this.levels = Utils.mutableList(levels);
            return this;
        }

        /**
         * Adds an item to {@code levels}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLevelsItem(CheckLevel item) {
            if (this.levels == null) {
                this.levels = new ArrayList<>();
            }
            this.levels.add(item);
            return this;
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
         * A level is within 5% of a limit that refuses, or past it: check before every use, and do
         * not cache an answer that allows.
         *
         * @param nearLimit the value
         * @return this builder
         */
        public Builder nearLimit(Boolean nearLimit) {
            this.nearLimit = nearLimit;
            return this;
        }

        /**
         * Absent when allowed.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(CheckReason reason) {
            this.reason = reason;
            return this;
        }

        /**
         * Absent when allowed.
         *
         * @param reason the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder reason(String reason) {
            return reason(CheckReason.of(reason));
        }

        /**
         * The {@code reason_type} property.
         *
         * @param reasonType the value
         * @return this builder
         */
        public Builder reasonType(CheckReasonType reasonType) {
            this.reasonType = reasonType;
            return this;
        }

        /**
         * The {@code reason_type} property.
         *
         * @param reasonType the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder reasonType(String reasonType) {
            return reasonType(CheckReasonType.of(reasonType));
        }

        /**
         * Left before the limit, not counting its grace; on a limit counted from credits, the
         * balance <code>requested</code> (in credits) is weighed against.
         *
         * @param remaining the value
         * @return this builder
         */
        public Builder remaining(BigDecimal remaining) {
            this.remaining = remaining;
            return this;
        }

        /**
         * When a refusal may lift: the latest reset among the refusing levels when each is a limit
         * that resets, or 30 seconds ahead when usage could not be read.
         *
         * @param retryAt the value
         * @return this builder
         */
        public Builder retryAt(OffsetDateTime retryAt) {
            this.retryAt = retryAt;
            return this;
        }

        /**
         * The customer's spend limits whose usage charges reached their amount. They never make the
         * check refuse: stopping usage at a limit whose <code>action</code> is <code>stop</code> is
         * up to you.
         *
         * @param spendLimitsReached the value
         * @return this builder
         */
        public Builder spendLimitsReached(List<SpendLimitReached> spendLimitsReached) {
            this.spendLimitsReached = Utils.mutableList(spendLimitsReached);
            return this;
        }

        /**
         * Adds an item to {@code spend_limits_reached}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSpendLimitsReachedItem(SpendLimitReached item) {
            if (this.spendLimitsReached == null) {
                this.spendLimitsReached = new ArrayList<>();
            }
            this.spendLimitsReached.add(item);
            return this;
        }

        /**
         * The {@code usage_source} property.
         *
         * @param usageSource the value
         * @return this builder
         */
        public Builder usageSource(UsageSource usageSource) {
            this.usageSource = usageSource;
            return this;
        }

        /**
         * The {@code usage_source} property.
         *
         * @param usageSource the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder usageSource(String usageSource) {
            return usageSource(UsageSource.of(usageSource));
        }

        /**
         * <code>used</code>, <code>limit</code> and <code>remaining</code> are the refusing
         * level's, else the primary level's; absent without a limit.
         *
         * @param used the value
         * @return this builder
         */
        public Builder used(BigDecimal used) {
            this.used = used;
            return this;
        }

        /**
         * The primary level's value, capped by the other levels.
         *
         * @param value the value
         * @return this builder
         */
        public Builder value(EntitlementValue value) {
            this.value = value;
            return this;
        }

        /**
         * <code>usage_unavailable</code>: a level's usage could not be read, its <code>used</code>
         * is absent.
         *
         * @param warnings the value
         * @return this builder
         */
        public Builder warnings(List<String> warnings) {
            this.warnings = Utils.mutableList(warnings);
            return this;
        }

        /**
         * Adds an item to {@code warnings}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addWarningsItem(String item) {
            if (this.warnings == null) {
                this.warnings = new ArrayList<>();
            }
            this.warnings.add(item);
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
         * The {@code EntitlementCheck}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EntitlementCheck build() {
            Utils.checkRequired(allowed, "allowed");
            Utils.checkRequired(asOf, "as_of");
            Utils.checkRequired(attributesIgnored, "attributes_ignored");
            Utils.checkRequired(feature, "feature");
            Utils.checkRequired(inOverage, "in_overage");
            Utils.checkRequired(levels, "levels");
            Utils.checkRequired(nearLimit, "near_limit");
            Utils.checkRequired(usageSource, "usage_source");
            Utils.checkRequired(warnings, "warnings");
            return new EntitlementCheck(this);
        }
    }

    /**
     * Parse {@code json} as {@code EntitlementCheck}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static EntitlementCheck fromJson(String json) {
        return Utils.parse(json, EntitlementCheck.class);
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
