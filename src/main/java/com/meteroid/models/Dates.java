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

/**
 * The subscription's dates. Days are ISO 8601 dates, moments RFC 3339.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Dates {
    @JsonProperty("activated_at")
    private OffsetDateTime activatedAt;

    @JsonProperty("billing_start_date")
    private LocalDate billingStartDate;

    @JsonProperty("end_date")
    private LocalDate endDate;

    @JsonProperty("ended_at")
    private OffsetDateTime endedAt;

    @JsonProperty("start_date")
    private LocalDate startDate;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Dates() {}

    private Dates(Builder builder) {
        this.activatedAt = builder.activatedAt;
        this.billingStartDate = builder.billingStartDate;
        this.endDate = builder.endDate;
        this.endedAt = builder.endedAt;
        this.startDate = builder.startDate;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Dates}.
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
        builder.activatedAt = activatedAt;
        builder.billingStartDate = billingStartDate;
        builder.endDate = endDate;
        builder.endedAt = endedAt;
        builder.startDate = startDate;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * When it was first activated (its start, its checkout or a manual activation); absent before.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> activatedAt() {
        return Optional.ofNullable(activatedAt);
    }

    /**
     * When it is billed from: its start, after a free trial.
     *
     * @return the value, empty when unset
     */
    public Optional<LocalDate> billingStartDate() {
        return Optional.ofNullable(billingStartDate);
    }

    /**
     * When it ends, the <code>end_date</code> it holds; none: until cancelled.
     *
     * @return the value, empty when unset
     */
    public Optional<LocalDate> endDate() {
        return Optional.ofNullable(endDate);
    }

    /**
     * When it ended (cancelled, completed).
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> endedAt() {
        return Optional.ofNullable(endedAt);
    }

    /**
     * When its benefits start, a trial included: the <code>start_date</code> it was created with, a
     * UTC day.
     *
     * @return the value, never null
     */
    public LocalDate startDate() {
        return Utils.required(startDate, "start_date");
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
        Dates that = (Dates) o;
        return Objects.equals(activatedAt, that.activatedAt)
                && Objects.equals(billingStartDate, that.billingStartDate)
                && Objects.equals(endDate, that.endDate)
                && Objects.equals(endedAt, that.endedAt)
                && Objects.equals(startDate, that.startDate)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                activatedAt, billingStartDate, endDate, endedAt, startDate, additionalProperties);
    }

    @Override
    public String toString() {
        return "Dates{"
                + "activatedAt="
                + activatedAt
                + ", billingStartDate="
                + billingStartDate
                + ", endDate="
                + endDate
                + ", endedAt="
                + endedAt
                + ", startDate="
                + startDate
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Dates}. */
    public static final class Builder {
        private OffsetDateTime activatedAt;
        private LocalDate billingStartDate;
        private LocalDate endDate;
        private OffsetDateTime endedAt;
        private LocalDate startDate;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * When it was first activated (its start, its checkout or a manual activation); absent
         * before.
         *
         * @param activatedAt the value
         * @return this builder
         */
        public Builder activatedAt(OffsetDateTime activatedAt) {
            this.activatedAt = activatedAt;
            return this;
        }

        /**
         * When it is billed from: its start, after a free trial.
         *
         * @param billingStartDate the value
         * @return this builder
         */
        public Builder billingStartDate(LocalDate billingStartDate) {
            this.billingStartDate = billingStartDate;
            return this;
        }

        /**
         * When it ends, the <code>end_date</code> it holds; none: until cancelled.
         *
         * @param endDate the value
         * @return this builder
         */
        public Builder endDate(LocalDate endDate) {
            this.endDate = endDate;
            return this;
        }

        /**
         * When it ended (cancelled, completed).
         *
         * @param endedAt the value
         * @return this builder
         */
        public Builder endedAt(OffsetDateTime endedAt) {
            this.endedAt = endedAt;
            return this;
        }

        /**
         * When its benefits start, a trial included: the <code>start_date</code> it was created
         * with, a UTC day.
         *
         * @param startDate the value
         * @return this builder
         */
        public Builder startDate(LocalDate startDate) {
            this.startDate = startDate;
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
         * The {@code Dates}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Dates build() {
            Utils.checkRequired(startDate, "start_date");
            return new Dates(this);
        }
    }

    /**
     * Parse {@code json} as {@code Dates}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static Dates fromJson(String json) {
        return Utils.parse(json, Dates.class);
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
