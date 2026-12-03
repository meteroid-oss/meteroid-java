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

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AlertTriggeredEventData {
    @JsonProperty("alert_id")
    private String alertId;

    @JsonProperty("customer_ids")
    private List<String> customerIds;

    @JsonProperty("kind")
    private String kind;

    @JsonProperty("metric_key")
    private String metricKey;

    @JsonProperty("name")
    private String name;

    @JsonProperty("severity")
    private String severity;

    @JsonProperty("summary")
    private String summary;

    @JsonProperty("triggered_at")
    private OffsetDateTime triggeredAt;

    @JsonProperty("value")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> value = JsonField.missing();

    @JsonProperty("window_date")
    private LocalDate windowDate;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AlertTriggeredEventData() {}

    private AlertTriggeredEventData(Builder builder) {
        this.alertId = builder.alertId;
        this.customerIds = Utils.copyList(builder.customerIds);
        this.kind = builder.kind;
        this.metricKey = builder.metricKey;
        this.name = builder.name;
        this.severity = builder.severity;
        this.summary = builder.summary;
        this.triggeredAt = builder.triggeredAt;
        this.value = builder.value;
        this.windowDate = builder.windowDate;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AlertTriggeredEventData}.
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
        builder.alertId = alertId;
        builder.customerIds = Utils.mutableList(customerIds);
        builder.kind = kind;
        builder.metricKey = metricKey;
        builder.name = name;
        builder.severity = severity;
        builder.summary = summary;
        builder.triggeredAt = triggeredAt;
        builder.value = value;
        builder.windowDate = windowDate;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code alert_id} property.
     *
     * @return the value, never null
     */
    public String alertId() {
        return Utils.required(alertId, "alert_id");
    }

    /**
     * The customers a signal flagged, at most 100.
     *
     * @return the value, never null
     */
    public List<String> customerIds() {
        return Utils.required(customerIds, "customer_ids");
    }

    /**
     * <code>monitor</code> (a metric crossing its condition) or <code>signal</code> (customers
     * entering a segment).
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code metric_key} property.
     *
     * @return the value, never null
     */
    public String metricKey() {
        return Utils.required(metricKey, "metric_key");
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * <code>INFO</code>, <code>WARNING</code> or <code>CRITICAL</code>.
     *
     * @return the value, never null
     */
    public String severity() {
        return Utils.required(severity, "severity");
    }

    /**
     * The {@code summary} property.
     *
     * @return the value, never null
     */
    public String summary() {
        return Utils.required(summary, "summary");
    }

    /**
     * The {@code triggered_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime triggeredAt() {
        return Utils.required(triggeredAt, "triggered_at");
    }

    /**
     * The monitor's value; absent for a signal.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Double> value() {
        return value.asOptional();
    }

    /**
     * The {@code window_date} property.
     *
     * @return the value, never null
     */
    public LocalDate windowDate() {
        return Utils.required(windowDate, "window_date");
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
        AlertTriggeredEventData that = (AlertTriggeredEventData) o;
        return Objects.equals(alertId, that.alertId)
                && Objects.equals(customerIds, that.customerIds)
                && Objects.equals(kind, that.kind)
                && Objects.equals(metricKey, that.metricKey)
                && Objects.equals(name, that.name)
                && Objects.equals(severity, that.severity)
                && Objects.equals(summary, that.summary)
                && Objects.equals(triggeredAt, that.triggeredAt)
                && Objects.equals(value, that.value)
                && Objects.equals(windowDate, that.windowDate)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                alertId,
                customerIds,
                kind,
                metricKey,
                name,
                severity,
                summary,
                triggeredAt,
                value,
                windowDate,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AlertTriggeredEventData{"
                + "alertId="
                + alertId
                + ", customerIds="
                + customerIds
                + ", kind="
                + kind
                + ", metricKey="
                + metricKey
                + ", name="
                + name
                + ", severity="
                + severity
                + ", summary="
                + summary
                + ", triggeredAt="
                + triggeredAt
                + ", value="
                + value
                + ", windowDate="
                + windowDate
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AlertTriggeredEventData}. */
    public static final class Builder {
        private String alertId;
        private List<String> customerIds;
        private String kind;
        private String metricKey;
        private String name;
        private String severity;
        private String summary;
        private OffsetDateTime triggeredAt;
        private JsonField<Double> value = JsonField.missing();
        private LocalDate windowDate;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code alert_id} property.
         *
         * @param alertId the value
         * @return this builder
         */
        public Builder alertId(String alertId) {
            this.alertId = alertId;
            return this;
        }

        /**
         * The customers a signal flagged, at most 100.
         *
         * @param customerIds the value
         * @return this builder
         */
        public Builder customerIds(List<String> customerIds) {
            this.customerIds = Utils.mutableList(customerIds);
            return this;
        }

        /**
         * Adds an item to {@code customer_ids}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCustomerIdsItem(String item) {
            if (this.customerIds == null) {
                this.customerIds = new ArrayList<>();
            }
            this.customerIds.add(item);
            return this;
        }

        /**
         * <code>monitor</code> (a metric crossing its condition) or <code>signal</code> (customers
         * entering a segment).
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code metric_key} property.
         *
         * @param metricKey the value
         * @return this builder
         */
        public Builder metricKey(String metricKey) {
            this.metricKey = metricKey;
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <code>INFO</code>, <code>WARNING</code> or <code>CRITICAL</code>.
         *
         * @param severity the value
         * @return this builder
         */
        public Builder severity(String severity) {
            this.severity = severity;
            return this;
        }

        /**
         * The {@code summary} property.
         *
         * @param summary the value
         * @return this builder
         */
        public Builder summary(String summary) {
            this.summary = summary;
            return this;
        }

        /**
         * The {@code triggered_at} property.
         *
         * @param triggeredAt the value
         * @return this builder
         */
        public Builder triggeredAt(OffsetDateTime triggeredAt) {
            this.triggeredAt = triggeredAt;
            return this;
        }

        /**
         * The monitor's value; absent for a signal.
         *
         * @param value the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder value(Double value) {
            this.value = JsonField.ofNullable(value);
            return this;
        }

        /**
         * The {@code window_date} property.
         *
         * @param windowDate the value
         * @return this builder
         */
        public Builder windowDate(LocalDate windowDate) {
            this.windowDate = windowDate;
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
         * The {@code AlertTriggeredEventData}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AlertTriggeredEventData build() {
            Utils.checkRequired(alertId, "alert_id");
            Utils.checkRequired(customerIds, "customer_ids");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(metricKey, "metric_key");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(severity, "severity");
            Utils.checkRequired(summary, "summary");
            Utils.checkRequired(triggeredAt, "triggered_at");
            Utils.checkRequired(windowDate, "window_date");
            return new AlertTriggeredEventData(this);
        }
    }

    /**
     * Parse {@code json} as {@code AlertTriggeredEventData}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static AlertTriggeredEventData fromJson(String json) {
        return Utils.parse(json, AlertTriggeredEventData.class);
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
