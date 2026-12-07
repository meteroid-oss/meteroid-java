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

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * What a quote's offer gives its subscription.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class QuoteOfferGrants {
    @JsonProperty("frozen_at")
    private OffsetDateTime frozenAt;

    @JsonProperty("grants")
    private List<OfferGrant> grants;

    @JsonProperty("offer")
    private OfferRef offer;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private QuoteOfferGrants() {}

    private QuoteOfferGrants(Builder builder) {
        this.frozenAt = builder.frozenAt;
        this.grants = Utils.copyList(builder.grants);
        this.offer = builder.offer;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code QuoteOfferGrants}.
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
        builder.frozenAt = frozenAt;
        builder.grants = Utils.mutableList(grants);
        builder.offer = offer;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * When they were frozen, as the quote was sent; absent on a draft, which reads the offer as it
     * stands.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> frozenAt() {
        return Optional.ofNullable(frozenAt);
    }

    /**
     * Its grants, in the quote's currency.
     *
     * @return the value, never null
     */
    public List<OfferGrant> grants() {
        return Utils.required(grants, "grants");
    }

    /**
     * The offer given; absent when the plan has no start offer.
     *
     * @return the value, empty when unset
     */
    public Optional<OfferRef> offer() {
        return Optional.ofNullable(offer);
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
        QuoteOfferGrants that = (QuoteOfferGrants) o;
        return Objects.equals(frozenAt, that.frozenAt)
                && Objects.equals(grants, that.grants)
                && Objects.equals(offer, that.offer)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(frozenAt, grants, offer, additionalProperties);
    }

    @Override
    public String toString() {
        return "QuoteOfferGrants{"
                + "frozenAt="
                + frozenAt
                + ", grants="
                + grants
                + ", offer="
                + offer
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link QuoteOfferGrants}. */
    public static final class Builder {
        private OffsetDateTime frozenAt;
        private List<OfferGrant> grants;
        private OfferRef offer;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * When they were frozen, as the quote was sent; absent on a draft, which reads the offer as
         * it stands.
         *
         * @param frozenAt the value
         * @return this builder
         */
        public Builder frozenAt(OffsetDateTime frozenAt) {
            this.frozenAt = frozenAt;
            return this;
        }

        /**
         * Its grants, in the quote's currency.
         *
         * @param grants the value
         * @return this builder
         */
        public Builder grants(List<OfferGrant> grants) {
            this.grants = Utils.mutableList(grants);
            return this;
        }

        /**
         * Adds an item to {@code grants}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addGrantsItem(OfferGrant item) {
            if (this.grants == null) {
                this.grants = new ArrayList<>();
            }
            this.grants.add(item);
            return this;
        }

        /**
         * The offer given; absent when the plan has no start offer.
         *
         * @param offer the value
         * @return this builder
         */
        public Builder offer(OfferRef offer) {
            this.offer = offer;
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
         * The {@code QuoteOfferGrants}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public QuoteOfferGrants build() {
            Utils.checkRequired(grants, "grants");
            return new QuoteOfferGrants(this);
        }
    }

    /**
     * Parse {@code json} as {@code QuoteOfferGrants}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static QuoteOfferGrants fromJson(String json) {
        return Utils.parse(json, QuoteOfferGrants.class);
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
