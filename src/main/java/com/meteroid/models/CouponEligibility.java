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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Who may redeem it: every condition set must hold.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CouponEligibility {
    @JsonProperty("countries")
    private List<String> countries;

    @JsonProperty("properties")
    private List<CouponPropertyMatch> properties;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CouponEligibility() {}

    private CouponEligibility(Builder builder) {
        this.countries = Utils.copyList(builder.countries);
        this.properties = Utils.copyList(builder.properties);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CouponEligibility}.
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
        builder.countries = Utils.mutableList(countries);
        builder.properties = Utils.mutableList(properties);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * ISO 3166-1 alpha-2 of the customer's billing address; empty: any country.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> countries() {
        return Optional.ofNullable(countries);
    }

    /**
     * Custom property values the customer holds, each condition holding; empty: any.
     *
     * @return the value, empty when unset
     */
    public Optional<List<CouponPropertyMatch>> properties() {
        return Optional.ofNullable(properties);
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
        CouponEligibility that = (CouponEligibility) o;
        return Objects.equals(countries, that.countries)
                && Objects.equals(properties, that.properties)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(countries, properties, additionalProperties);
    }

    @Override
    public String toString() {
        return "CouponEligibility{"
                + "countries="
                + countries
                + ", properties="
                + properties
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CouponEligibility}. */
    public static final class Builder {
        private List<String> countries;
        private List<CouponPropertyMatch> properties;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * ISO 3166-1 alpha-2 of the customer's billing address; empty: any country.
         *
         * @param countries the value
         * @return this builder
         */
        public Builder countries(List<String> countries) {
            this.countries = Utils.mutableList(countries);
            return this;
        }

        /**
         * Adds an item to {@code countries}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCountriesItem(String item) {
            if (this.countries == null) {
                this.countries = new ArrayList<>();
            }
            this.countries.add(item);
            return this;
        }

        /**
         * Custom property values the customer holds, each condition holding; empty: any.
         *
         * @param properties the value
         * @return this builder
         */
        public Builder properties(List<CouponPropertyMatch> properties) {
            this.properties = Utils.mutableList(properties);
            return this;
        }

        /**
         * Adds an item to {@code properties}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPropertiesItem(CouponPropertyMatch item) {
            if (this.properties == null) {
                this.properties = new ArrayList<>();
            }
            this.properties.add(item);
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
         * The {@code CouponEligibility}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CouponEligibility build() {
            return new CouponEligibility(this);
        }
    }

    /**
     * Parse {@code json} as {@code CouponEligibility}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CouponEligibility fromJson(String json) {
        return Utils.parse(json, CouponEligibility.class);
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
