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
 * A feature's usage reached a percentage of its limit (<code>entitlement.usage_threshold_reached
 * </code>), or the limit itself (<code>entitlement.limit_reached</code>).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EntitlementAlertEventData {
    @JsonProperty("as_of")
    private OffsetDateTime asOf;

    @JsonProperty("customer")
    private CustomerRef customer;

    @JsonProperty("exact")
    private Boolean exact;

    @JsonProperty("feature")
    private FeatureRef feature;

    @JsonProperty("level")
    private LevelKind level;

    @JsonProperty("limit")
    private BigDecimal limit;

    @JsonProperty("metric_code")
    private String metricCode;

    @JsonProperty("period")
    private AlertPeriod period;

    @JsonProperty("resource")
    private LevelResource resource;

    @JsonProperty("subscription")
    private SubscriptionRef subscription;

    @JsonProperty("threshold_percent")
    private BigDecimal thresholdPercent;

    @JsonProperty("used")
    private BigDecimal used;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EntitlementAlertEventData() {}

    private EntitlementAlertEventData(Builder builder) {
        this.asOf = builder.asOf;
        this.customer = builder.customer;
        this.exact = builder.exact;
        this.feature = builder.feature;
        this.level = builder.level;
        this.limit = builder.limit;
        this.metricCode = builder.metricCode;
        this.period = builder.period;
        this.resource = builder.resource;
        this.subscription = builder.subscription;
        this.thresholdPercent = builder.thresholdPercent;
        this.used = builder.used;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EntitlementAlertEventData}.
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
        builder.asOf = asOf;
        builder.customer = customer;
        builder.exact = exact;
        builder.feature = feature;
        builder.level = level;
        builder.limit = limit;
        builder.metricCode = metricCode;
        builder.period = period;
        builder.resource = resource;
        builder.subscription = subscription;
        builder.thresholdPercent = thresholdPercent;
        builder.used = used;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code as_of} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime asOf() {
        return Utils.required(asOf, "as_of");
    }

    /**
     * The {@code customer} property.
     *
     * @return the value, never null
     */
    public CustomerRef customer() {
        return Utils.required(customer, "customer");
    }

    /**
     * Always false: usage is aggregated asynchronously.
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
    public FeatureRef feature() {
        return Utils.required(feature, "feature");
    }

    /**
     * Where the threshold was crossed: across the customer, or for one of its resources (<code>
     * resource</code>). Absent on an alert recorded before resources.
     *
     * @return the value, empty when unset
     */
    public Optional<LevelKind> level() {
        return Optional.ofNullable(level);
    }

    /**
     * The {@code limit} property.
     *
     * @return the value, never null
     */
    public BigDecimal limit() {
        return Utils.required(limit, "limit");
    }

    /**
     * The metric counting the usage; absent for a limit your app counts.
     *
     * @return the value, empty when unset
     */
    public Optional<String> metricCode() {
        return Optional.ofNullable(metricCode);
    }

    /**
     * The {@code period} property.
     *
     * @return the value, never null
     */
    public AlertPeriod period() {
        return Utils.required(period, "period");
    }

    /**
     * With <code>level: resource_type</code>: the resource whose limit the usage crossed.
     *
     * @return the value, empty when unset
     */
    public Optional<LevelResource> resource() {
        return Optional.ofNullable(resource);
    }

    /**
     * The {@code subscription} property.
     *
     * @return the value, empty when unset
     */
    public Optional<SubscriptionRef> subscription() {
        return Optional.ofNullable(subscription);
    }

    /**
     * The percent of the limit crossed, <code>"100"</code> the limit itself. Rely on it rather than
     * on the order of arrival.
     *
     * @return the value, never null
     */
    public BigDecimal thresholdPercent() {
        return Utils.required(thresholdPercent, "threshold_percent");
    }

    /**
     * The {@code used} property.
     *
     * @return the value, never null
     */
    public BigDecimal used() {
        return Utils.required(used, "used");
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
        EntitlementAlertEventData that = (EntitlementAlertEventData) o;
        return Objects.equals(asOf, that.asOf)
                && Objects.equals(customer, that.customer)
                && Objects.equals(exact, that.exact)
                && Objects.equals(feature, that.feature)
                && Objects.equals(level, that.level)
                && Objects.equals(limit, that.limit)
                && Objects.equals(metricCode, that.metricCode)
                && Objects.equals(period, that.period)
                && Objects.equals(resource, that.resource)
                && Objects.equals(subscription, that.subscription)
                && Objects.equals(thresholdPercent, that.thresholdPercent)
                && Objects.equals(used, that.used)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                asOf,
                customer,
                exact,
                feature,
                level,
                limit,
                metricCode,
                period,
                resource,
                subscription,
                thresholdPercent,
                used,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "EntitlementAlertEventData{"
                + "asOf="
                + asOf
                + ", customer="
                + customer
                + ", exact="
                + exact
                + ", feature="
                + feature
                + ", level="
                + level
                + ", limit="
                + limit
                + ", metricCode="
                + metricCode
                + ", period="
                + period
                + ", resource="
                + resource
                + ", subscription="
                + subscription
                + ", thresholdPercent="
                + thresholdPercent
                + ", used="
                + used
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EntitlementAlertEventData}. */
    public static final class Builder {
        private OffsetDateTime asOf;
        private CustomerRef customer;
        private Boolean exact;
        private FeatureRef feature;
        private LevelKind level;
        private BigDecimal limit;
        private String metricCode;
        private AlertPeriod period;
        private LevelResource resource;
        private SubscriptionRef subscription;
        private BigDecimal thresholdPercent;
        private BigDecimal used;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code as_of} property.
         *
         * @param asOf the value
         * @return this builder
         */
        public Builder asOf(OffsetDateTime asOf) {
            this.asOf = asOf;
            return this;
        }

        /**
         * The {@code customer} property.
         *
         * @param customer the value
         * @return this builder
         */
        public Builder customer(CustomerRef customer) {
            this.customer = customer;
            return this;
        }

        /**
         * Always false: usage is aggregated asynchronously.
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
        public Builder feature(FeatureRef feature) {
            this.feature = feature;
            return this;
        }

        /**
         * Where the threshold was crossed: across the customer, or for one of its resources (<code>
         * resource</code>). Absent on an alert recorded before resources.
         *
         * @param level the value
         * @return this builder
         */
        public Builder level(LevelKind level) {
            this.level = level;
            return this;
        }

        /**
         * Where the threshold was crossed: across the customer, or for one of its resources (<code>
         * resource</code>). Absent on an alert recorded before resources.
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
         * The metric counting the usage; absent for a limit your app counts.
         *
         * @param metricCode the value
         * @return this builder
         */
        public Builder metricCode(String metricCode) {
            this.metricCode = metricCode;
            return this;
        }

        /**
         * The {@code period} property.
         *
         * @param period the value
         * @return this builder
         */
        public Builder period(AlertPeriod period) {
            this.period = period;
            return this;
        }

        /**
         * With <code>level: resource_type</code>: the resource whose limit the usage crossed.
         *
         * @param resource the value
         * @return this builder
         */
        public Builder resource(LevelResource resource) {
            this.resource = resource;
            return this;
        }

        /**
         * The {@code subscription} property.
         *
         * @param subscription the value
         * @return this builder
         */
        public Builder subscription(SubscriptionRef subscription) {
            this.subscription = subscription;
            return this;
        }

        /**
         * The percent of the limit crossed, <code>"100"</code> the limit itself. Rely on it rather
         * than on the order of arrival.
         *
         * @param thresholdPercent the value
         * @return this builder
         */
        public Builder thresholdPercent(BigDecimal thresholdPercent) {
            this.thresholdPercent = thresholdPercent;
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
         * The {@code EntitlementAlertEventData}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EntitlementAlertEventData build() {
            Utils.checkRequired(asOf, "as_of");
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(exact, "exact");
            Utils.checkRequired(feature, "feature");
            Utils.checkRequired(limit, "limit");
            Utils.checkRequired(period, "period");
            Utils.checkRequired(thresholdPercent, "threshold_percent");
            Utils.checkRequired(used, "used");
            return new EntitlementAlertEventData(this);
        }
    }

    /**
     * Parse {@code json} as {@code EntitlementAlertEventData}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static EntitlementAlertEventData fromJson(String json) {
        return Utils.parse(json, EntitlementAlertEventData.class);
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
