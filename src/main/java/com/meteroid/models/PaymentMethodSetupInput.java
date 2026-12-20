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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PaymentMethodSetupInput {
    @JsonProperty("return_url")
    private String returnUrl;

    @JsonProperty("type")
    private PaymentMethodSetupType type;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PaymentMethodSetupInput() {}

    private PaymentMethodSetupInput(Builder builder) {
        this.returnUrl = builder.returnUrl;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PaymentMethodSetupInput}.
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
        builder.returnUrl = returnUrl;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Your page the customer comes back to, with <code>
     * meteroid_status=succeeded|processing|failed|canceled</code>. A hint for your UI: confirm with
     * the payment methods' list or a webhook.
     *
     * @return the value, never null
     */
    public String returnUrl() {
        return Utils.required(returnUrl, "return_url");
    }

    /**
     * The {@code type} property.
     *
     * @return the value, never null
     */
    public PaymentMethodSetupType type() {
        return Utils.required(type, "type");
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
        PaymentMethodSetupInput that = (PaymentMethodSetupInput) o;
        return Objects.equals(returnUrl, that.returnUrl)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(returnUrl, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "PaymentMethodSetupInput{"
                + "returnUrl="
                + returnUrl
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PaymentMethodSetupInput}. */
    public static final class Builder {
        private String returnUrl;
        private PaymentMethodSetupType type;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Your page the customer comes back to, with <code>
         * meteroid_status=succeeded|processing|failed|canceled</code>. A hint for your UI: confirm
         * with the payment methods' list or a webhook.
         *
         * @param returnUrl the value
         * @return this builder
         */
        public Builder returnUrl(String returnUrl) {
            this.returnUrl = returnUrl;
            return this;
        }

        /**
         * The {@code type} property.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(PaymentMethodSetupType type) {
            this.type = type;
            return this;
        }

        /**
         * The {@code type} property.
         *
         * @param type the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder type(String type) {
            return type(PaymentMethodSetupType.of(type));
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
         * The {@code PaymentMethodSetupInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PaymentMethodSetupInput build() {
            Utils.checkRequired(returnUrl, "return_url");
            Utils.checkRequired(type, "type");
            return new PaymentMethodSetupInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code PaymentMethodSetupInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static PaymentMethodSetupInput fromJson(String json) {
        return Utils.parse(json, PaymentMethodSetupInput.class);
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
