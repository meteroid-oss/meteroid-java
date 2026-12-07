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
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Why converting the accepted quote into its subscription failed, until it converts.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ConversionError {
    @JsonProperty("failed_at")
    private OffsetDateTime failedAt;

    @JsonProperty("message")
    private String message;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ConversionError() {}

    private ConversionError(Builder builder) {
        this.failedAt = builder.failedAt;
        this.message = builder.message;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ConversionError}.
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
        builder.failedAt = failedAt;
        builder.message = message;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code failed_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime failedAt() {
        return Utils.required(failedAt, "failed_at");
    }

    /**
     * The {@code message} property.
     *
     * @return the value, never null
     */
    public String message() {
        return Utils.required(message, "message");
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
        ConversionError that = (ConversionError) o;
        return Objects.equals(failedAt, that.failedAt)
                && Objects.equals(message, that.message)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(failedAt, message, additionalProperties);
    }

    @Override
    public String toString() {
        return "ConversionError{"
                + "failedAt="
                + failedAt
                + ", message="
                + message
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ConversionError}. */
    public static final class Builder {
        private OffsetDateTime failedAt;
        private String message;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code failed_at} property.
         *
         * @param failedAt the value
         * @return this builder
         */
        public Builder failedAt(OffsetDateTime failedAt) {
            this.failedAt = failedAt;
            return this;
        }

        /**
         * The {@code message} property.
         *
         * @param message the value
         * @return this builder
         */
        public Builder message(String message) {
            this.message = message;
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
         * The {@code ConversionError}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ConversionError build() {
            Utils.checkRequired(failedAt, "failed_at");
            Utils.checkRequired(message, "message");
            return new ConversionError(this);
        }
    }

    /**
     * Parse {@code json} as {@code ConversionError}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static ConversionError fromJson(String json) {
        return Utils.parse(json, ConversionError.class);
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
