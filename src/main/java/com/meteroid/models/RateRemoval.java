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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A key to remove from the batch's day: its usage is then rated by the other keys it matches, or is
 * unmatched. Its rates scheduled after that day are withdrawn.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RateRemoval {
    @JsonProperty("currency")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> currency = JsonField.missing();

    @JsonProperty("key")
    private List<String> key;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RateRemoval() {}

    private RateRemoval(Builder builder) {
        this.currency = builder.currency;
        this.key = Utils.copyList(builder.key);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RateRemoval}.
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
        builder.key = Utils.mutableList(key);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The currency it is removed in, on a money card; left out on a credit unit card.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> currency() {
        return currency.asOptional();
    }

    /**
     * The key as its rates were set.
     *
     * @return the value, never null
     */
    public List<String> key() {
        return Utils.required(key, "key");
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
        RateRemoval that = (RateRemoval) o;
        return Objects.equals(currency, that.currency)
                && Objects.equals(key, that.key)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(currency, key, additionalProperties);
    }

    @Override
    public String toString() {
        return "RateRemoval{"
                + "currency="
                + currency
                + ", key="
                + key
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RateRemoval}. */
    public static final class Builder {
        private JsonField<String> currency = JsonField.missing();
        private List<String> key;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The currency it is removed in, on a money card; left out on a credit unit card.
         *
         * @param currency the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = JsonField.ofNullable(currency);
            return this;
        }

        /**
         * The key as its rates were set.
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
         * The {@code RateRemoval}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RateRemoval build() {
            Utils.checkRequired(key, "key");
            return new RateRemoval(this);
        }
    }

    /**
     * Parse {@code json} as {@code RateRemoval}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static RateRemoval fromJson(String json) {
        return Utils.parse(json, RateRemoval.class);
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
