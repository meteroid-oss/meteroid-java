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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A key's rate in a currency as a batch changed it, from the batch's day.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RateChange {
    @JsonProperty("currency")
    private String currency;

    @JsonProperty("from")
    private BigDecimal from;

    @JsonProperty("key")
    private List<String> key;

    @JsonProperty("to")
    private BigDecimal to;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RateChange() {}

    private RateChange(Builder builder) {
        this.currency = builder.currency;
        this.from = builder.from;
        this.key = Utils.copyList(builder.key);
        this.to = builder.to;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RateChange}.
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
        builder.from = from;
        builder.key = Utils.mutableList(key);
        builder.to = to;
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
     * The rate the day before; none when the key had none.
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> from() {
        return Optional.ofNullable(from);
    }

    /**
     * A pattern per dimension, in the card's order.
     *
     * @return the value, never null
     */
    public List<String> key() {
        return Utils.required(key, "key");
    }

    /**
     * Absent: the key is removed from the day.
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> to() {
        return Optional.ofNullable(to);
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
        RateChange that = (RateChange) o;
        return Objects.equals(currency, that.currency)
                && Objects.equals(from, that.from)
                && Objects.equals(key, that.key)
                && Objects.equals(to, that.to)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(currency, from, key, to, additionalProperties);
    }

    @Override
    public String toString() {
        return "RateChange{"
                + "currency="
                + currency
                + ", from="
                + from
                + ", key="
                + key
                + ", to="
                + to
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RateChange}. */
    public static final class Builder {
        private String currency;
        private BigDecimal from;
        private List<String> key;
        private BigDecimal to;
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
         * The rate the day before; none when the key had none.
         *
         * @param from the value
         * @return this builder
         */
        public Builder from(BigDecimal from) {
            this.from = from;
            return this;
        }

        /**
         * A pattern per dimension, in the card's order.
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
         * Absent: the key is removed from the day.
         *
         * @param to the value
         * @return this builder
         */
        public Builder to(BigDecimal to) {
            this.to = to;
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
         * The {@code RateChange}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RateChange build() {
            Utils.checkRequired(key, "key");
            return new RateChange(this);
        }
    }

    /**
     * Parse {@code json} as {@code RateChange}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static RateChange fromJson(String json) {
        return Utils.parse(json, RateChange.class);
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
