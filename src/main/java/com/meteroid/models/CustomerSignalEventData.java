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
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A customer's built-in signal raised, escalated or resolved.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CustomerSignalEventData {
    @JsonProperty("category")
    private String category;

    @JsonProperty("code")
    private String code;

    @JsonProperty("customer_id")
    private String customerId;

    @JsonProperty("customer_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> customerName = JsonField.missing();

    @JsonProperty("evidence")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, Object>> evidence = JsonField.missing();

    @JsonProperty("fired_at")
    private OffsetDateTime firedAt;

    @JsonProperty("impact_cents")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> impactCents = JsonField.missing();

    @JsonProperty("impact_currency")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> impactCurrency = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("occurred_at")
    private OffsetDateTime occurredAt;

    @JsonProperty("peak_severity")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> peakSeverity = JsonField.missing();

    @JsonProperty("severity")
    private String severity;

    @JsonProperty("signal_id")
    private String signalId;

    @JsonProperty("window_date")
    private LocalDate windowDate;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CustomerSignalEventData() {}

    private CustomerSignalEventData(Builder builder) {
        this.category = builder.category;
        this.code = builder.code;
        this.customerId = builder.customerId;
        this.customerName = builder.customerName;
        this.evidence = builder.evidence.map(Utils::copyMap);
        this.firedAt = builder.firedAt;
        this.impactCents = builder.impactCents;
        this.impactCurrency = builder.impactCurrency;
        this.name = builder.name;
        this.occurredAt = builder.occurredAt;
        this.peakSeverity = builder.peakSeverity;
        this.severity = builder.severity;
        this.signalId = builder.signalId;
        this.windowDate = builder.windowDate;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CustomerSignalEventData}.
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
        builder.category = category;
        builder.code = code;
        builder.customerId = customerId;
        builder.customerName = customerName;
        builder.evidence = evidence.map(Utils::mutableMap);
        builder.firedAt = firedAt;
        builder.impactCents = impactCents;
        builder.impactCurrency = impactCurrency;
        builder.name = name;
        builder.occurredAt = occurredAt;
        builder.peakSeverity = peakSeverity;
        builder.severity = severity;
        builder.signalId = signalId;
        builder.windowDate = windowDate;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * expansion, risk, contracts or billing.
     *
     * @return the value, never null
     */
    public String category() {
        return Utils.required(category, "category");
    }

    /**
     * The built-in signal, e.g. <code>payment_failing</code> or <code>usage_collapse</code>.
     *
     * @return the value, never null
     */
    public String code() {
        return Utils.required(code, "code");
    }

    /**
     * The {@code customer_id} property.
     *
     * @return the value, never null
     */
    public String customerId() {
        return Utils.required(customerId, "customer_id");
    }

    /**
     * The {@code customer_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> customerName() {
        return customerName.asOptional();
    }

    /**
     * What the signal measured, by signal.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, Object>> evidence() {
        return evidence.asOptional();
    }

    /**
     * The {@code fired_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime firedAt() {
        return Utils.required(firedAt, "fired_at");
    }

    /**
     * The revenue at stake, signed, in <code>impact_currency</code>'s minor units.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> impactCents() {
        return impactCents.asOptional();
    }

    /**
     * The {@code impact_currency} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> impactCurrency() {
        return impactCurrency.asOptional();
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
     * When it was raised, escalated or resolved.
     *
     * @return the value, never null
     */
    public OffsetDateTime occurredAt() {
        return Utils.required(occurredAt, "occurred_at");
    }

    /**
     * The highest severity the signal reached.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> peakSeverity() {
        return peakSeverity.asOptional();
    }

    /**
     * info, warning or critical.
     *
     * @return the value, never null
     */
    public String severity() {
        return Utils.required(severity, "severity");
    }

    /**
     * The signal: one per customer and window, raised then resolved.
     *
     * @return the value, never null
     */
    public String signalId() {
        return Utils.required(signalId, "signal_id");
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
        CustomerSignalEventData that = (CustomerSignalEventData) o;
        return Objects.equals(category, that.category)
                && Objects.equals(code, that.code)
                && Objects.equals(customerId, that.customerId)
                && Objects.equals(customerName, that.customerName)
                && Objects.equals(evidence, that.evidence)
                && Objects.equals(firedAt, that.firedAt)
                && Objects.equals(impactCents, that.impactCents)
                && Objects.equals(impactCurrency, that.impactCurrency)
                && Objects.equals(name, that.name)
                && Objects.equals(occurredAt, that.occurredAt)
                && Objects.equals(peakSeverity, that.peakSeverity)
                && Objects.equals(severity, that.severity)
                && Objects.equals(signalId, that.signalId)
                && Objects.equals(windowDate, that.windowDate)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                category,
                code,
                customerId,
                customerName,
                evidence,
                firedAt,
                impactCents,
                impactCurrency,
                name,
                occurredAt,
                peakSeverity,
                severity,
                signalId,
                windowDate,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CustomerSignalEventData{"
                + "category="
                + category
                + ", code="
                + code
                + ", customerId="
                + customerId
                + ", customerName="
                + customerName
                + ", evidence="
                + evidence
                + ", firedAt="
                + firedAt
                + ", impactCents="
                + impactCents
                + ", impactCurrency="
                + impactCurrency
                + ", name="
                + name
                + ", occurredAt="
                + occurredAt
                + ", peakSeverity="
                + peakSeverity
                + ", severity="
                + severity
                + ", signalId="
                + signalId
                + ", windowDate="
                + windowDate
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CustomerSignalEventData}. */
    public static final class Builder {
        private String category;
        private String code;
        private String customerId;
        private JsonField<String> customerName = JsonField.missing();
        private JsonField<Map<String, Object>> evidence = JsonField.missing();
        private OffsetDateTime firedAt;
        private JsonField<Long> impactCents = JsonField.missing();
        private JsonField<String> impactCurrency = JsonField.missing();
        private String name;
        private OffsetDateTime occurredAt;
        private JsonField<String> peakSeverity = JsonField.missing();
        private String severity;
        private String signalId;
        private LocalDate windowDate;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * expansion, risk, contracts or billing.
         *
         * @param category the value
         * @return this builder
         */
        public Builder category(String category) {
            this.category = category;
            return this;
        }

        /**
         * The built-in signal, e.g. <code>payment_failing</code> or <code>usage_collapse</code>.
         *
         * @param code the value
         * @return this builder
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * The {@code customer_id} property.
         *
         * @param customerId the value
         * @return this builder
         */
        public Builder customerId(String customerId) {
            this.customerId = customerId;
            return this;
        }

        /**
         * The {@code customer_name} property.
         *
         * @param customerName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder customerName(String customerName) {
            this.customerName = JsonField.ofNullable(customerName);
            return this;
        }

        /**
         * What the signal measured, by signal.
         *
         * @param evidence the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder evidence(Map<String, Object> evidence) {
            this.evidence = JsonField.ofNullable(Utils.mutableMap(evidence));
            return this;
        }

        /**
         * Puts an entry in {@code evidence}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putEvidenceItem(String key, Object item) {
            Map<String, Object> items = this.evidence.orNull();
            if (items == null) {
                items = new LinkedHashMap<>();
                this.evidence = JsonField.ofNullable(items);
            }
            items.put(key, item);
            return this;
        }

        /**
         * The {@code fired_at} property.
         *
         * @param firedAt the value
         * @return this builder
         */
        public Builder firedAt(OffsetDateTime firedAt) {
            this.firedAt = firedAt;
            return this;
        }

        /**
         * The revenue at stake, signed, in <code>impact_currency</code>'s minor units.
         *
         * @param impactCents the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder impactCents(Long impactCents) {
            this.impactCents = JsonField.ofNullable(impactCents);
            return this;
        }

        /**
         * The {@code impact_currency} property.
         *
         * @param impactCurrency the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder impactCurrency(String impactCurrency) {
            this.impactCurrency = JsonField.ofNullable(impactCurrency);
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
         * When it was raised, escalated or resolved.
         *
         * @param occurredAt the value
         * @return this builder
         */
        public Builder occurredAt(OffsetDateTime occurredAt) {
            this.occurredAt = occurredAt;
            return this;
        }

        /**
         * The highest severity the signal reached.
         *
         * @param peakSeverity the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder peakSeverity(String peakSeverity) {
            this.peakSeverity = JsonField.ofNullable(peakSeverity);
            return this;
        }

        /**
         * info, warning or critical.
         *
         * @param severity the value
         * @return this builder
         */
        public Builder severity(String severity) {
            this.severity = severity;
            return this;
        }

        /**
         * The signal: one per customer and window, raised then resolved.
         *
         * @param signalId the value
         * @return this builder
         */
        public Builder signalId(String signalId) {
            this.signalId = signalId;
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
         * The {@code CustomerSignalEventData}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CustomerSignalEventData build() {
            Utils.checkRequired(category, "category");
            Utils.checkRequired(code, "code");
            Utils.checkRequired(customerId, "customer_id");
            Utils.checkRequired(firedAt, "fired_at");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(occurredAt, "occurred_at");
            Utils.checkRequired(severity, "severity");
            Utils.checkRequired(signalId, "signal_id");
            Utils.checkRequired(windowDate, "window_date");
            return new CustomerSignalEventData(this);
        }
    }

    /**
     * Parse {@code json} as {@code CustomerSignalEventData}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CustomerSignalEventData fromJson(String json) {
        return Utils.parse(json, CustomerSignalEventData.class);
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
