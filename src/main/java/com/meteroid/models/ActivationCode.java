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
 * A license's activation code, a credential: the installation activates the license with it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ActivationCode {
    @JsonProperty("activation_code")
    private String activationCode;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ActivationCode() {}

    private ActivationCode(Builder builder) {
        this.activationCode = builder.activationCode;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ActivationCode}.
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
        builder.activationCode = activationCode;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Online: the one-time code the customer enters in their installation. Ephemeral: the reusable
     * code.
     *
     * @return the value, never null
     */
    public String activationCode() {
        return Utils.required(activationCode, "activation_code");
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
        ActivationCode that = (ActivationCode) o;
        return Objects.equals(activationCode, that.activationCode)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(activationCode, additionalProperties);
    }

    @Override
    public String toString() {
        return "ActivationCode{"
                + "activationCode="
                + activationCode
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ActivationCode}. */
    public static final class Builder {
        private String activationCode;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Online: the one-time code the customer enters in their installation. Ephemeral: the
         * reusable code.
         *
         * @param activationCode the value
         * @return this builder
         */
        public Builder activationCode(String activationCode) {
            this.activationCode = activationCode;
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
         * The {@code ActivationCode}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ActivationCode build() {
            Utils.checkRequired(activationCode, "activation_code");
            return new ActivationCode(this);
        }
    }

    /**
     * Parse {@code json} as {@code ActivationCode}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static ActivationCode fromJson(String json) {
        return Utils.parse(json, ActivationCode.class);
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
