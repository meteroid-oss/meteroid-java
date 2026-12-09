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
 * The refund a <code>type: refund</code> note makes as it is issued.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RefundInput {
    @JsonProperty("method")
    private RefundMethod method;

    @JsonProperty("payment")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> payment = JsonField.missing();

    @JsonProperty("reference")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reference = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RefundInput() {}

    private RefundInput(Builder builder) {
        this.method = builder.method;
        this.payment = builder.payment;
        this.reference = builder.reference;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RefundInput}.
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
        builder.method = method;
        builder.payment = payment;
        builder.reference = reference;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code method} property.
     *
     * @return the value, never null
     */
    public RefundMethod method() {
        return Utils.required(method, "method");
    }

    /**
     * The invoice's payment refunded (<code>pay_…</code>, from the invoice's <code>payments</code>
     * ); by default its only settled payment the method can refund. Required when it has several.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> payment() {
        return payment.asOptional();
    }

    /**
     * For <code>external</code>: the transfer's reference.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reference() {
        return reference.asOptional();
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
        RefundInput that = (RefundInput) o;
        return Objects.equals(method, that.method)
                && Objects.equals(payment, that.payment)
                && Objects.equals(reference, that.reference)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(method, payment, reference, additionalProperties);
    }

    @Override
    public String toString() {
        return "RefundInput{"
                + "method="
                + method
                + ", payment="
                + payment
                + ", reference="
                + reference
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RefundInput}. */
    public static final class Builder {
        private RefundMethod method;
        private JsonField<String> payment = JsonField.missing();
        private JsonField<String> reference = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code method} property.
         *
         * @param method the value
         * @return this builder
         */
        public Builder method(RefundMethod method) {
            this.method = method;
            return this;
        }

        /**
         * The invoice's payment refunded (<code>pay_…</code>, from the invoice's <code>payments
         * </code>); by default its only settled payment the method can refund. Required when it has
         * several.
         *
         * @param payment the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder payment(String payment) {
            this.payment = JsonField.ofNullable(payment);
            return this;
        }

        /**
         * For <code>external</code>: the transfer's reference.
         *
         * @param reference the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reference(String reference) {
            this.reference = JsonField.ofNullable(reference);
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
         * The {@code RefundInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RefundInput build() {
            Utils.checkRequired(method, "method");
            return new RefundInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code RefundInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static RefundInput fromJson(String json) {
        return Utils.parse(json, RefundInput.class);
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
