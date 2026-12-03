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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Whether a customer may consume more of a feature now. Every level on the path must allow.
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

    @JsonProperty("exact")
    private Boolean exact;

    @JsonProperty("feature")
    private EntitlementCheckFeature feature;

    @JsonProperty("has_access")
    private Boolean hasAccess;

    @JsonProperty("hint")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> hint = JsonField.missing();

    @JsonProperty("in_overage")
    private Boolean inOverage;

    @JsonProperty("lag_ms")
    private Long lagMs;

    @JsonProperty("levels")
    private List<EntitlementLevelState> levels;

    @JsonProperty("limit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BigDecimal> limit = JsonField.missing();

    @JsonProperty("limits")
    private List<EntitlementCheckLimit> limits;

    @JsonProperty("near_limit")
    private Boolean nearLimit;

    @JsonProperty("period")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<EntitlementCheckPeriod> period = JsonField.missing();

    @JsonProperty("reason")
    private EntitlementCheckReason reason;

    @JsonProperty("reason_type")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<EntitlementCheckReasonType> reasonType = JsonField.missing();

    @JsonProperty("remaining")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BigDecimal> remaining = JsonField.missing();

    @JsonProperty("retry_after_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> retryAfterMs = JsonField.missing();

    @JsonProperty("usage_source")
    private UsageSource usageSource;

    @JsonProperty("used")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BigDecimal> used = JsonField.missing();

    @JsonProperty("value")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ConfigValue> value = JsonField.missing();

    @JsonProperty("warnings")
    private List<String> warnings;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EntitlementCheck() {}

    private EntitlementCheck(Builder builder) {
        this.allowed = builder.allowed;
        this.asOf = builder.asOf;
        this.attributesIgnored = Utils.copyList(builder.attributesIgnored);
        this.exact = builder.exact;
        this.feature = builder.feature;
        this.hasAccess = builder.hasAccess;
        this.hint = builder.hint;
        this.inOverage = builder.inOverage;
        this.lagMs = builder.lagMs;
        this.levels = Utils.copyList(builder.levels);
        this.limit = builder.limit;
        this.limits = Utils.copyList(builder.limits);
        this.nearLimit = builder.nearLimit;
        this.period = builder.period;
        this.reason = builder.reason;
        this.reasonType = builder.reasonType;
        this.remaining = builder.remaining;
        this.retryAfterMs = builder.retryAfterMs;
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
        builder.exact = exact;
        builder.feature = feature;
        builder.hasAccess = hasAccess;
        builder.hint = hint;
        builder.inOverage = inOverage;
        builder.lagMs = lagMs;
        builder.levels = Utils.mutableList(levels);
        builder.limit = limit;
        builder.limits = Utils.mutableList(limits);
        builder.nearLimit = nearLimit;
        builder.period = period;
        builder.reason = reason;
        builder.reasonType = reasonType;
        builder.remaining = remaining;
        builder.retryAfterMs = retryAfterMs;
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
     * When the answer was given; while usage cannot be read, when the usage that answered was last
     * counted.
     *
     * @return the value, never null
     */
    public OffsetDateTime asOf() {
        return Utils.required(asOf, "as_of");
    }

    /**
     * The {@code attributes_ignored} property.
     *
     * @return the value, never null
     */
    public List<String> attributesIgnored() {
        return Utils.required(attributesIgnored, "attributes_ignored");
    }

    /**
     * True when the usage was read when checking.
     *
     * @return the value, never null
     */
    public Boolean exact() {
        return Utils.required(exact, "exact");
    }

    /**
     * The {@code feature} property.
     *
     * @return the value, never null
     */
    public EntitlementCheckFeature feature() {
        return Utils.required(feature, "feature");
    }

    /**
     * Same as <code>allowed</code>.
     *
     * @return the value, never null
     */
    public Boolean hasAccess() {
        return Utils.required(hasAccess, "has_access");
    }

    /**
     * <code>resource_omitted</code>: customer subscriptions answered while resource ones include
     * the feature.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> hint() {
        return hint.asOptional();
    }

    /**
     * A limit that allows overage is exceeded by the request: access is granted, and billed.
     *
     * @return the value, never null
     */
    public Boolean inOverage() {
        return Utils.required(inOverage, "in_overage");
    }

    /**
     * Deprecated: always 0.
     *
     * @return the value, never null
     */
    public Long lagMs() {
        return Utils.required(lagMs, "lag_ms");
    }

    /**
     * The {@code levels} property.
     *
     * @return the value, never null
     */
    public List<EntitlementLevelState> levels() {
        return Utils.required(levels, "levels");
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
     * Deprecated: always empty. Customer-specific limits are entitlement overrides, reported in
     * <code>used</code>, <code>limit</code> and <code>remaining</code>.
     *
     * @return the value, never null
     */
    public List<EntitlementCheckLimit> limits() {
        return Utils.required(limits, "limits");
    }

    /**
     * True when a level is within 5% of its hard limit or past it (used against the limit). While
     * true, check before every request and do not cache an answer that grants access.
     *
     * @return the value, never null
     */
    public Boolean nearLimit() {
        return Utils.required(nearLimit, "near_limit");
    }

    /**
     * The current period of the limit's usage; absent for a limit counted by your app.
     *
     * @return the value, empty when unset or null
     */
    public Optional<EntitlementCheckPeriod> period() {
        return period.asOptional();
    }

    /**
     * The {@code reason} property.
     *
     * @return the value, never null
     */
    public EntitlementCheckReason reason() {
        return Utils.required(reason, "reason");
    }

    /**
     * The {@code reason_type} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<EntitlementCheckReasonType> reasonType() {
        return reasonType.asOptional();
    }

    /**
     * Units left before the limit, grace excluded; for a limit counted from a credit balance, the
     * balance (<code>requested</code> is in credits).
     *
     * @return the value, empty when unset or null
     */
    public Optional<BigDecimal> remaining() {
        return remaining.asOptional();
    }

    /**
     * When to check again, in milliseconds.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> retryAfterMs() {
        return retryAfterMs.asOptional();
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
     * <code>used</code>, <code>limit</code>, <code>remaining</code> and <code>period</code> report
     * the level that denies, else the feature's own. Absent without a limit.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BigDecimal> used() {
        return used.asOptional();
    }

    /**
     * The value of a <code>VALUE</code> feature.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ConfigValue> value() {
        return value.asOptional();
    }

    /**
     * The {@code warnings} property.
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
                && Objects.equals(exact, that.exact)
                && Objects.equals(feature, that.feature)
                && Objects.equals(hasAccess, that.hasAccess)
                && Objects.equals(hint, that.hint)
                && Objects.equals(inOverage, that.inOverage)
                && Objects.equals(lagMs, that.lagMs)
                && Objects.equals(levels, that.levels)
                && Objects.equals(limit, that.limit)
                && Objects.equals(limits, that.limits)
                && Objects.equals(nearLimit, that.nearLimit)
                && Objects.equals(period, that.period)
                && Objects.equals(reason, that.reason)
                && Objects.equals(reasonType, that.reasonType)
                && Objects.equals(remaining, that.remaining)
                && Objects.equals(retryAfterMs, that.retryAfterMs)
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
                exact,
                feature,
                hasAccess,
                hint,
                inOverage,
                lagMs,
                levels,
                limit,
                limits,
                nearLimit,
                period,
                reason,
                reasonType,
                remaining,
                retryAfterMs,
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
                + ", exact="
                + exact
                + ", feature="
                + feature
                + ", hasAccess="
                + hasAccess
                + ", hint="
                + hint
                + ", inOverage="
                + inOverage
                + ", lagMs="
                + lagMs
                + ", levels="
                + levels
                + ", limit="
                + limit
                + ", limits="
                + limits
                + ", nearLimit="
                + nearLimit
                + ", period="
                + period
                + ", reason="
                + reason
                + ", reasonType="
                + reasonType
                + ", remaining="
                + remaining
                + ", retryAfterMs="
                + retryAfterMs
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
        private Boolean exact;
        private EntitlementCheckFeature feature;
        private Boolean hasAccess;
        private JsonField<String> hint = JsonField.missing();
        private Boolean inOverage;
        private Long lagMs;
        private List<EntitlementLevelState> levels;
        private JsonField<BigDecimal> limit = JsonField.missing();
        private List<EntitlementCheckLimit> limits;
        private Boolean nearLimit;
        private JsonField<EntitlementCheckPeriod> period = JsonField.missing();
        private EntitlementCheckReason reason;
        private JsonField<EntitlementCheckReasonType> reasonType = JsonField.missing();
        private JsonField<BigDecimal> remaining = JsonField.missing();
        private JsonField<Long> retryAfterMs = JsonField.missing();
        private UsageSource usageSource;
        private JsonField<BigDecimal> used = JsonField.missing();
        private JsonField<ConfigValue> value = JsonField.missing();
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
         * When the answer was given; while usage cannot be read, when the usage that answered was
         * last counted.
         *
         * @param asOf the value
         * @return this builder
         */
        public Builder asOf(OffsetDateTime asOf) {
            this.asOf = asOf;
            return this;
        }

        /**
         * The {@code attributes_ignored} property.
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
         * True when the usage was read when checking.
         *
         * @param exact the value
         * @return this builder
         */
        public Builder exact(Boolean exact) {
            this.exact = exact;
            return this;
        }

        /**
         * The {@code feature} property.
         *
         * @param feature the value
         * @return this builder
         */
        public Builder feature(EntitlementCheckFeature feature) {
            this.feature = feature;
            return this;
        }

        /**
         * Same as <code>allowed</code>.
         *
         * @param hasAccess the value
         * @return this builder
         */
        public Builder hasAccess(Boolean hasAccess) {
            this.hasAccess = hasAccess;
            return this;
        }

        /**
         * <code>resource_omitted</code>: customer subscriptions answered while resource ones
         * include the feature.
         *
         * @param hint the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder hint(String hint) {
            this.hint = JsonField.ofNullable(hint);
            return this;
        }

        /**
         * A limit that allows overage is exceeded by the request: access is granted, and billed.
         *
         * @param inOverage the value
         * @return this builder
         */
        public Builder inOverage(Boolean inOverage) {
            this.inOverage = inOverage;
            return this;
        }

        /**
         * Deprecated: always 0.
         *
         * @param lagMs the value
         * @return this builder
         */
        public Builder lagMs(Long lagMs) {
            this.lagMs = lagMs;
            return this;
        }

        /**
         * The {@code levels} property.
         *
         * @param levels the value
         * @return this builder
         */
        public Builder levels(List<EntitlementLevelState> levels) {
            this.levels = Utils.mutableList(levels);
            return this;
        }

        /**
         * Adds an item to {@code levels}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLevelsItem(EntitlementLevelState item) {
            if (this.levels == null) {
                this.levels = new ArrayList<>();
            }
            this.levels.add(item);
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
         * Deprecated: always empty. Customer-specific limits are entitlement overrides, reported in
         * <code>used</code>, <code>limit</code> and <code>remaining</code>.
         *
         * @param limits the value
         * @return this builder
         */
        public Builder limits(List<EntitlementCheckLimit> limits) {
            this.limits = Utils.mutableList(limits);
            return this;
        }

        /**
         * Adds an item to {@code limits}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLimitsItem(EntitlementCheckLimit item) {
            if (this.limits == null) {
                this.limits = new ArrayList<>();
            }
            this.limits.add(item);
            return this;
        }

        /**
         * True when a level is within 5% of its hard limit or past it (used against the limit).
         * While true, check before every request and do not cache an answer that grants access.
         *
         * @param nearLimit the value
         * @return this builder
         */
        public Builder nearLimit(Boolean nearLimit) {
            this.nearLimit = nearLimit;
            return this;
        }

        /**
         * The current period of the limit's usage; absent for a limit counted by your app.
         *
         * @param period the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder period(EntitlementCheckPeriod period) {
            this.period = JsonField.ofNullable(period);
            return this;
        }

        /**
         * The {@code reason} property.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(EntitlementCheckReason reason) {
            this.reason = reason;
            return this;
        }

        /**
         * The {@code reason_type} property.
         *
         * @param reasonType the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reasonType(EntitlementCheckReasonType reasonType) {
            this.reasonType = JsonField.ofNullable(reasonType);
            return this;
        }

        /**
         * Units left before the limit, grace excluded; for a limit counted from a credit balance,
         * the balance (<code>requested</code> is in credits).
         *
         * @param remaining the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder remaining(BigDecimal remaining) {
            this.remaining = JsonField.ofNullable(remaining);
            return this;
        }

        /**
         * When to check again, in milliseconds.
         *
         * @param retryAfterMs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder retryAfterMs(Long retryAfterMs) {
            this.retryAfterMs = JsonField.ofNullable(retryAfterMs);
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
         * <code>used</code>, <code>limit</code>, <code>remaining</code> and <code>period</code>
         * report the level that denies, else the feature's own. Absent without a limit.
         *
         * @param used the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder used(BigDecimal used) {
            this.used = JsonField.ofNullable(used);
            return this;
        }

        /**
         * The value of a <code>VALUE</code> feature.
         *
         * @param value the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder value(ConfigValue value) {
            this.value = JsonField.ofNullable(value);
            return this;
        }

        /**
         * The {@code warnings} property.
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
            Utils.checkRequired(exact, "exact");
            Utils.checkRequired(feature, "feature");
            Utils.checkRequired(hasAccess, "has_access");
            Utils.checkRequired(inOverage, "in_overage");
            Utils.checkRequired(lagMs, "lag_ms");
            Utils.checkRequired(levels, "levels");
            Utils.checkRequired(limits, "limits");
            Utils.checkRequired(nearLimit, "near_limit");
            Utils.checkRequired(reason, "reason");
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
