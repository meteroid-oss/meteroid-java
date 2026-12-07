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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Where the customer goes back to from the checkout selling a plan change.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ChangeCheckoutInput {
    @JsonProperty("cancel_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> cancelUrl = JsonField.missing();

    @JsonProperty("success_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> successUrl = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ChangeCheckoutInput() {}

    private ChangeCheckoutInput(Builder builder) {
        this.cancelUrl = builder.cancelUrl;
        this.successUrl = builder.successUrl;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ChangeCheckoutInput}.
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
        builder.cancelUrl = cancelUrl;
        builder.successUrl = successUrl;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * On leaving without paying (http or https).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> cancelUrl() {
        return cancelUrl.asOptional();
    }

    /**
     * After paying (http or https).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> successUrl() {
        return successUrl.asOptional();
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
        ChangeCheckoutInput that = (ChangeCheckoutInput) o;
        return Objects.equals(cancelUrl, that.cancelUrl)
                && Objects.equals(successUrl, that.successUrl)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cancelUrl, successUrl, additionalProperties);
    }

    @Override
    public String toString() {
        return "ChangeCheckoutInput{"
                + "cancelUrl="
                + cancelUrl
                + ", successUrl="
                + successUrl
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ChangeCheckoutInput}. */
    public static final class Builder {
        private JsonField<String> cancelUrl = JsonField.missing();
        private JsonField<String> successUrl = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * On leaving without paying (http or https).
         *
         * @param cancelUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cancelUrl(String cancelUrl) {
            this.cancelUrl = JsonField.ofNullable(cancelUrl);
            return this;
        }

        /**
         * After paying (http or https).
         *
         * @param successUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder successUrl(String successUrl) {
            this.successUrl = JsonField.ofNullable(successUrl);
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
         * The {@code ChangeCheckoutInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ChangeCheckoutInput build() {
            return new ChangeCheckoutInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code ChangeCheckoutInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static ChangeCheckoutInput fromJson(String json) {
        return Utils.parse(json, ChangeCheckoutInput.class);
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
