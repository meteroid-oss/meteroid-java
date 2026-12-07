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
 * A field the request was refused for.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class FieldError {
    @JsonProperty("code")
    private FieldErrorCode code;

    @JsonProperty("message")
    private String message;

    @JsonProperty("path")
    private String path;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FieldError() {}

    private FieldError(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
        this.path = builder.path;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FieldError}.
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
        builder.code = code;
        builder.message = message;
        builder.path = path;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Why the field is refused.
     *
     * @return the value, never null
     */
    public FieldErrorCode code() {
        return Utils.required(code, "code");
    }

    /**
     * What is wrong with it, in English, for a person to read; it may change at any time.
     *
     * @return the value, never null
     */
    public String message() {
        return Utils.required(message, "message");
    }

    /**
     * JSON pointer into the request body (<code>/charges/0/prices/1/model</code>), or the parameter
     * or header name (<code>limit</code>, <code>Idempotency-Key</code>).
     *
     * @return the value, never null
     */
    public String path() {
        return Utils.required(path, "path");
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
        FieldError that = (FieldError) o;
        return Objects.equals(code, that.code)
                && Objects.equals(message, that.message)
                && Objects.equals(path, that.path)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, message, path, additionalProperties);
    }

    @Override
    public String toString() {
        return "FieldError{"
                + "code="
                + code
                + ", message="
                + message
                + ", path="
                + path
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FieldError}. */
    public static final class Builder {
        private FieldErrorCode code;
        private String message;
        private String path;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Why the field is refused.
         *
         * @param code the value
         * @return this builder
         */
        public Builder code(FieldErrorCode code) {
            this.code = code;
            return this;
        }

        /**
         * Why the field is refused.
         *
         * @param code the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder code(String code) {
            return code(FieldErrorCode.of(code));
        }

        /**
         * What is wrong with it, in English, for a person to read; it may change at any time.
         *
         * @param message the value
         * @return this builder
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * JSON pointer into the request body (<code>/charges/0/prices/1/model</code>), or the
         * parameter or header name (<code>limit</code>, <code>Idempotency-Key</code>).
         *
         * @param path the value
         * @return this builder
         */
        public Builder path(String path) {
            this.path = path;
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
         * The {@code FieldError}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FieldError build() {
            Utils.checkRequired(code, "code");
            Utils.checkRequired(message, "message");
            Utils.checkRequired(path, "path");
            return new FieldError(this);
        }
    }

    /**
     * Parse {@code json} as {@code FieldError}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static FieldError fromJson(String json) {
        return Utils.parse(json, FieldError.class);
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
