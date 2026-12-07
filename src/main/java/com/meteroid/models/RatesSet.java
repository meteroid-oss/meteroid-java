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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * What a batch of rates did, and the card as of its day.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RatesSet {
    @JsonProperty("inserted")
    private Long inserted;

    @JsonProperty("rate_card")
    private RateCard rateCard;

    @JsonProperty("removed")
    private Long removed;

    @JsonProperty("replaced")
    private Long replaced;

    @JsonProperty("unchanged")
    private Long unchanged;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RatesSet() {}

    private RatesSet(Builder builder) {
        this.inserted = builder.inserted;
        this.rateCard = builder.rateCard;
        this.removed = builder.removed;
        this.replaced = builder.replaced;
        this.unchanged = builder.unchanged;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RatesSet}.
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
        builder.inserted = inserted;
        builder.rateCard = rateCard;
        builder.removed = removed;
        builder.replaced = replaced;
        builder.unchanged = unchanged;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Rates added.
     *
     * @return the value, never null
     */
    public Long inserted() {
        return Utils.required(inserted, "inserted");
    }

    /**
     * The card as of the batch's day.
     *
     * @return the value, never null
     */
    public RateCard rateCard() {
        return Utils.required(rateCard, "rate_card");
    }

    /**
     * Keys removed.
     *
     * @return the value, never null
     */
    public Long removed() {
        return Utils.required(removed, "removed");
    }

    /**
     * Scheduled rates the batch replaced or withdrew.
     *
     * @return the value, never null
     */
    public Long replaced() {
        return Utils.required(replaced, "replaced");
    }

    /**
     * Rates already in force, or already there: left as they were.
     *
     * @return the value, never null
     */
    public Long unchanged() {
        return Utils.required(unchanged, "unchanged");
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
        RatesSet that = (RatesSet) o;
        return Objects.equals(inserted, that.inserted)
                && Objects.equals(rateCard, that.rateCard)
                && Objects.equals(removed, that.removed)
                && Objects.equals(replaced, that.replaced)
                && Objects.equals(unchanged, that.unchanged)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(inserted, rateCard, removed, replaced, unchanged, additionalProperties);
    }

    @Override
    public String toString() {
        return "RatesSet{"
                + "inserted="
                + inserted
                + ", rateCard="
                + rateCard
                + ", removed="
                + removed
                + ", replaced="
                + replaced
                + ", unchanged="
                + unchanged
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RatesSet}. */
    public static final class Builder {
        private Long inserted;
        private RateCard rateCard;
        private Long removed;
        private Long replaced;
        private Long unchanged;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Rates added.
         *
         * @param inserted the value
         * @return this builder
         */
        public Builder inserted(Long inserted) {
            this.inserted = inserted;
            return this;
        }

        /**
         * The card as of the batch's day.
         *
         * @param rateCard the value
         * @return this builder
         */
        public Builder rateCard(RateCard rateCard) {
            this.rateCard = rateCard;
            return this;
        }

        /**
         * Keys removed.
         *
         * @param removed the value
         * @return this builder
         */
        public Builder removed(Long removed) {
            this.removed = removed;
            return this;
        }

        /**
         * Scheduled rates the batch replaced or withdrew.
         *
         * @param replaced the value
         * @return this builder
         */
        public Builder replaced(Long replaced) {
            this.replaced = replaced;
            return this;
        }

        /**
         * Rates already in force, or already there: left as they were.
         *
         * @param unchanged the value
         * @return this builder
         */
        public Builder unchanged(Long unchanged) {
            this.unchanged = unchanged;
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
         * The {@code RatesSet}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RatesSet build() {
            Utils.checkRequired(inserted, "inserted");
            Utils.checkRequired(rateCard, "rate_card");
            Utils.checkRequired(removed, "removed");
            Utils.checkRequired(replaced, "replaced");
            Utils.checkRequired(unchanged, "unchanged");
            return new RatesSet(this);
        }
    }

    /**
     * Parse {@code json} as {@code RatesSet}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static RatesSet fromJson(String json) {
        return Utils.parse(json, RatesSet.class);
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
