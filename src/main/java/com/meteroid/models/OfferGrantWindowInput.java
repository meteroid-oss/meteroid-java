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
 * When a grant applies, as written. A discount counts from <code>billing_start</code>, for <code>
 * months</code> or <code>forever</code>; credit from either, for <code>days</code>, <code>months
 * </code> or <code>forever</code>; an entitlement from either, for any duration; an add-on from
 * <code>start</code>, <code>until_billing_starts</code> or for <code>months</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OfferGrantWindowInput {
    @JsonProperty("duration")
    private DurationInput duration;

    @JsonProperty("from")
    private OfferGrantFrom from;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OfferGrantWindowInput() {}

    private OfferGrantWindowInput(Builder builder) {
        this.duration = builder.duration;
        this.from = builder.from;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OfferGrantWindowInput}.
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
        builder.duration = duration;
        builder.from = from;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code duration} property.
     *
     * @return the value, never null
     */
    public DurationInput duration() {
        return Utils.required(duration, "duration");
    }

    /**
     * The {@code from} property.
     *
     * @return the value, never null
     */
    public OfferGrantFrom from() {
        return Utils.required(from, "from");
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
        OfferGrantWindowInput that = (OfferGrantWindowInput) o;
        return Objects.equals(duration, that.duration)
                && Objects.equals(from, that.from)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(duration, from, additionalProperties);
    }

    @Override
    public String toString() {
        return "OfferGrantWindowInput{"
                + "duration="
                + duration
                + ", from="
                + from
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OfferGrantWindowInput}. */
    public static final class Builder {
        private DurationInput duration;
        private OfferGrantFrom from;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code duration} property.
         *
         * @param duration the value
         * @return this builder
         */
        public Builder duration(DurationInput duration) {
            this.duration = duration;
            return this;
        }

        /**
         * The {@code from} property.
         *
         * @param from the value
         * @return this builder
         */
        public Builder from(OfferGrantFrom from) {
            this.from = from;
            return this;
        }

        /**
         * The {@code from} property.
         *
         * @param from the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder from(String from) {
            return from(OfferGrantFrom.of(from));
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
         * The {@code OfferGrantWindowInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OfferGrantWindowInput build() {
            Utils.checkRequired(duration, "duration");
            Utils.checkRequired(from, "from");
            return new OfferGrantWindowInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code OfferGrantWindowInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static OfferGrantWindowInput fromJson(String json) {
        return Utils.parse(json, OfferGrantWindowInput.class);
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
