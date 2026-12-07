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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * What the subscription bills once its trial ends: its recurring fees per cadence, before coupons,
 * usage and tax.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AfterTrial {
    @JsonProperty("currency")
    private String currency;

    @JsonProperty("recurring")
    private List<RecurringAmount> recurring;

    @JsonProperty("start_date")
    private LocalDate startDate;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AfterTrial() {}

    private AfterTrial(Builder builder) {
        this.currency = builder.currency;
        this.recurring = Utils.copyList(builder.recurring);
        this.startDate = builder.startDate;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AfterTrial}.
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
        builder.currency = currency;
        builder.recurring = Utils.mutableList(recurring);
        builder.startDate = startDate;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * ISO 4217.
     *
     * @return the value, never null
     */
    public String currency() {
        return Utils.required(currency, "currency");
    }

    /**
     * One per cadence, the subscription's own first; empty when only usage is billed.
     *
     * @return the value, never null
     */
    public List<RecurringAmount> recurring() {
        return Utils.required(recurring, "recurring");
    }

    /**
     * The trial's end, when billing starts.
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
        AfterTrial that = (AfterTrial) o;
        return Objects.equals(currency, that.currency)
                && Objects.equals(recurring, that.recurring)
                && Objects.equals(startDate, that.startDate)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(currency, recurring, startDate, additionalProperties);
    }

    @Override
    public String toString() {
        return "AfterTrial{"
                + "currency="
                + currency
                + ", recurring="
                + recurring
                + ", startDate="
                + startDate
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AfterTrial}. */
    public static final class Builder {
        private String currency;
        private List<RecurringAmount> recurring;
        private LocalDate startDate;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * ISO 4217.
         *
         * @param currency the value
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * One per cadence, the subscription's own first; empty when only usage is billed.
         *
         * @param recurring the value
         * @return this builder
         */
        public Builder recurring(List<RecurringAmount> recurring) {
            this.recurring = Utils.mutableList(recurring);
            return this;
        }

        /**
         * Adds an item to {@code recurring}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRecurringItem(RecurringAmount item) {
            if (this.recurring == null) {
                this.recurring = new ArrayList<>();
            }
            this.recurring.add(item);
            return this;
        }

        /**
         * The trial's end, when billing starts.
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
         * The {@code AfterTrial}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AfterTrial build() {
            Utils.checkRequired(currency, "currency");
            Utils.checkRequired(recurring, "recurring");
            Utils.checkRequired(startDate, "start_date");
            return new AfterTrial(this);
        }
    }

    /**
     * Parse {@code json} as {@code AfterTrial}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static AfterTrial fromJson(String json) {
        return Utils.parse(json, AfterTrial.class);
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
