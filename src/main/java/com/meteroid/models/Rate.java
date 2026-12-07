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
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A key's rate in a currency from a day on.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Rate {
    @JsonProperty("currency")
    private String currency;

    @JsonProperty("effective_from")
    private LocalDate effectiveFrom;

    @JsonProperty("key")
    private List<String> key;

    @JsonProperty("label")
    private String label;

    @JsonProperty("rate")
    private BigDecimal rate;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Rate() {}

    private Rate(Builder builder) {
        this.currency = builder.currency;
        this.effectiveFrom = builder.effectiveFrom;
        this.key = Utils.copyList(builder.key);
        this.label = builder.label;
        this.rate = builder.rate;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Rate}.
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
        builder.effectiveFrom = effectiveFrom;
        builder.key = Utils.mutableList(key);
        builder.label = label;
        builder.rate = rate;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Absent on a credit unit card.
     *
     * @return the value, empty when unset
     */
    public Optional<String> currency() {
        return Optional.ofNullable(currency);
    }

    /**
     * The day it is in force from.
     *
     * @return the value, never null
     */
    public LocalDate effectiveFrom() {
        return Utils.required(effectiveFrom, "effective_from");
    }

    /**
     * A pattern per dimension: a value, a prefix ending in <code>*</code>, or <code>*</code>.
     *
     * @return the value, never null
     */
    public List<String> key() {
        return Utils.required(key, "key");
    }

    /**
     * A free-text name of the key.
     *
     * @return the value, empty when unset
     */
    public Optional<String> label() {
        return Optional.ofNullable(label);
    }

    /**
     * Absent on a scheduled removal of the key.
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> rate() {
        return Optional.ofNullable(rate);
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
        Rate that = (Rate) o;
        return Objects.equals(currency, that.currency)
                && Objects.equals(effectiveFrom, that.effectiveFrom)
                && Objects.equals(key, that.key)
                && Objects.equals(label, that.label)
                && Objects.equals(rate, that.rate)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(currency, effectiveFrom, key, label, rate, additionalProperties);
    }

    @Override
    public String toString() {
        return "Rate{"
                + "currency="
                + currency
                + ", effectiveFrom="
                + effectiveFrom
                + ", key="
                + key
                + ", label="
                + label
                + ", rate="
                + rate
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Rate}. */
    public static final class Builder {
        private String currency;
        private LocalDate effectiveFrom;
        private List<String> key;
        private String label;
        private BigDecimal rate;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Absent on a credit unit card.
         *
         * @param currency the value
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * The day it is in force from.
         *
         * @param effectiveFrom the value
         * @return this builder
         */
        public Builder effectiveFrom(LocalDate effectiveFrom) {
            this.effectiveFrom = effectiveFrom;
            return this;
        }

        /**
         * A pattern per dimension: a value, a prefix ending in <code>*</code>, or <code>*</code>.
         *
         * @param key the value
         * @return this builder
         */
        public Builder key(List<String> key) {
            this.key = Utils.mutableList(key);
            return this;
        }

        /**
         * Adds an item to {@code key}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addKeyItem(String item) {
            if (this.key == null) {
                this.key = new ArrayList<>();
            }
            this.key.add(item);
            return this;
        }

        /**
         * A free-text name of the key.
         *
         * @param label the value
         * @return this builder
         */
        public Builder label(String label) {
            this.label = label;
            return this;
        }

        /**
         * Absent on a scheduled removal of the key.
         *
         * @param rate the value
         * @return this builder
         */
        public Builder rate(BigDecimal rate) {
            this.rate = rate;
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
         * The {@code Rate}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Rate build() {
            Utils.checkRequired(effectiveFrom, "effective_from");
            Utils.checkRequired(key, "key");
            return new Rate(this);
        }
    }

    /**
     * Parse {@code json} as {@code Rate}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static Rate fromJson(String json) {
        return Utils.parse(json, Rate.class);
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
