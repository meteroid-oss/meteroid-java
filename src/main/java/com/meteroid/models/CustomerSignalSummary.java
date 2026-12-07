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

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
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
public final class CustomerSignalSummary {
    @JsonProperty("category")
    private String category;

    @JsonProperty("code")
    private String code;

    @JsonProperty("evidence")
    private Map<String, Object> evidence;

    @JsonProperty("fired_at")
    private OffsetDateTime firedAt;

    @JsonProperty("id")
    private String id;

    @JsonProperty("impact")
    private Long impact;

    @JsonProperty("impact_currency")
    private String impactCurrency;

    @JsonProperty("name")
    private String name;

    @JsonProperty("occurred_at")
    private OffsetDateTime occurredAt;

    @JsonProperty("peak_severity")
    private String peakSeverity;

    @JsonProperty("severity")
    private String severity;

    @JsonProperty("window_date")
    private LocalDate windowDate;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CustomerSignalSummary() {}

    private CustomerSignalSummary(Builder builder) {
        this.category = builder.category;
        this.code = builder.code;
        this.evidence = Utils.copyMap(builder.evidence);
        this.firedAt = builder.firedAt;
        this.id = builder.id;
        this.impact = builder.impact;
        this.impactCurrency = builder.impactCurrency;
        this.name = builder.name;
        this.occurredAt = builder.occurredAt;
        this.peakSeverity = builder.peakSeverity;
        this.severity = builder.severity;
        this.windowDate = builder.windowDate;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CustomerSignalSummary}.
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
        builder.evidence = Utils.mutableMap(evidence);
        builder.firedAt = firedAt;
        builder.id = id;
        builder.impact = impact;
        builder.impactCurrency = impactCurrency;
        builder.name = name;
        builder.occurredAt = occurredAt;
        builder.peakSeverity = peakSeverity;
        builder.severity = severity;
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
     * What it measured, by signal.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, Object>> evidence() {
        return Optional.ofNullable(evidence);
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
     * One per customer and window, raised then resolved.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The revenue at stake, signed, in <code>impact_currency</code>'s minor units.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> impact() {
        return Optional.ofNullable(impact);
    }

    /**
     * The {@code impact_currency} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> impactCurrency() {
        return Optional.ofNullable(impactCurrency);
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
     * The highest severity it reached.
     *
     * @return the value, empty when unset
     */
    public Optional<String> peakSeverity() {
        return Optional.ofNullable(peakSeverity);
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
        CustomerSignalSummary that = (CustomerSignalSummary) o;
        return Objects.equals(category, that.category)
                && Objects.equals(code, that.code)
                && Objects.equals(evidence, that.evidence)
                && Objects.equals(firedAt, that.firedAt)
                && Objects.equals(id, that.id)
                && Objects.equals(impact, that.impact)
                && Objects.equals(impactCurrency, that.impactCurrency)
                && Objects.equals(name, that.name)
                && Objects.equals(occurredAt, that.occurredAt)
                && Objects.equals(peakSeverity, that.peakSeverity)
                && Objects.equals(severity, that.severity)
                && Objects.equals(windowDate, that.windowDate)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                category,
                code,
                evidence,
                firedAt,
                id,
                impact,
                impactCurrency,
                name,
                occurredAt,
                peakSeverity,
                severity,
                windowDate,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CustomerSignalSummary{"
                + "category="
                + category
                + ", code="
                + code
                + ", evidence="
                + evidence
                + ", firedAt="
                + firedAt
                + ", id="
                + id
                + ", impact="
                + impact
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
                + ", windowDate="
                + windowDate
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CustomerSignalSummary}. */
    public static final class Builder {
        private String category;
        private String code;
        private Map<String, Object> evidence;
        private OffsetDateTime firedAt;
        private String id;
        private Long impact;
        private String impactCurrency;
        private String name;
        private OffsetDateTime occurredAt;
        private String peakSeverity;
        private String severity;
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
         * What it measured, by signal.
         *
         * @param evidence the value
         * @return this builder
         */
        public Builder evidence(Map<String, Object> evidence) {
            this.evidence = Utils.mutableMap(evidence);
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
            if (this.evidence == null) {
                this.evidence = new LinkedHashMap<>();
            }
            this.evidence.put(key, item);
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
         * One per customer and window, raised then resolved.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The revenue at stake, signed, in <code>impact_currency</code>'s minor units.
         *
         * @param impact the value
         * @return this builder
         */
        public Builder impact(Long impact) {
            this.impact = impact;
            return this;
        }

        /**
         * The {@code impact_currency} property.
         *
         * @param impactCurrency the value
         * @return this builder
         */
        public Builder impactCurrency(String impactCurrency) {
            this.impactCurrency = impactCurrency;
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
         * The highest severity it reached.
         *
         * @param peakSeverity the value
         * @return this builder
         */
        public Builder peakSeverity(String peakSeverity) {
            this.peakSeverity = peakSeverity;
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
         * The {@code CustomerSignalSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CustomerSignalSummary build() {
            Utils.checkRequired(category, "category");
            Utils.checkRequired(code, "code");
            Utils.checkRequired(firedAt, "fired_at");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(occurredAt, "occurred_at");
            Utils.checkRequired(severity, "severity");
            Utils.checkRequired(windowDate, "window_date");
            return new CustomerSignalSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code CustomerSignalSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CustomerSignalSummary fromJson(String json) {
        return Utils.parse(json, CustomerSignalSummary.class);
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
