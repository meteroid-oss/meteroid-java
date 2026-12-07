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
import java.util.Optional;

/**
 * The trial the subscription starts with: <code>days</code> free, with the features of <code>
 * features_of</code> (a plan, by code or id) when named.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class QuoteTrial {
    @JsonProperty("at_end")
    private QuoteTrialAtEnd atEnd;

    @JsonProperty("days")
    private Integer days;

    @JsonProperty("features_of")
    private String featuresOf;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private QuoteTrial() {}

    private QuoteTrial(Builder builder) {
        this.atEnd = builder.atEnd;
        this.days = builder.days;
        this.featuresOf = builder.featuresOf;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code QuoteTrial}.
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
        builder.atEnd = atEnd;
        builder.days = days;
        builder.featuresOf = featuresOf;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * What its end does; <code>convert</code> when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<QuoteTrialAtEnd> atEnd() {
        return Optional.ofNullable(atEnd);
    }

    /**
     * 1 to 3650.
     *
     * @return the value, never null
     */
    public Integer days() {
        return Utils.required(days, "days");
    }

    /**
     * The {@code features_of} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> featuresOf() {
        return Optional.ofNullable(featuresOf);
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
        QuoteTrial that = (QuoteTrial) o;
        return Objects.equals(atEnd, that.atEnd)
                && Objects.equals(days, that.days)
                && Objects.equals(featuresOf, that.featuresOf)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(atEnd, days, featuresOf, additionalProperties);
    }

    @Override
    public String toString() {
        return "QuoteTrial{"
                + "atEnd="
                + atEnd
                + ", days="
                + days
                + ", featuresOf="
                + featuresOf
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link QuoteTrial}. */
    public static final class Builder {
        private QuoteTrialAtEnd atEnd;
        private Integer days;
        private String featuresOf;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * What its end does; <code>convert</code> when left out.
         *
         * @param atEnd the value
         * @return this builder
         */
        public Builder atEnd(QuoteTrialAtEnd atEnd) {
            this.atEnd = atEnd;
            return this;
        }

        /**
         * 1 to 3650.
         *
         * @param days the value
         * @return this builder
         */
        public Builder days(Integer days) {
            this.days = days;
            return this;
        }

        /**
         * The {@code features_of} property.
         *
         * @param featuresOf the value
         * @return this builder
         */
        public Builder featuresOf(String featuresOf) {
            this.featuresOf = featuresOf;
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
         * The {@code QuoteTrial}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public QuoteTrial build() {
            Utils.checkRequired(days, "days");
            return new QuoteTrial(this);
        }
    }

    /**
     * Parse {@code json} as {@code QuoteTrial}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static QuoteTrial fromJson(String json) {
        return Utils.parse(json, QuoteTrial.class);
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
