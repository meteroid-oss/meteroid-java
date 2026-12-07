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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DuplicateQuote {
    @JsonProperty("customer")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> customer = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DuplicateQuote() {}

    private DuplicateQuote(Builder builder) {
        this.customer = builder.customer;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DuplicateQuote}.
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
        builder.customer = customer;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The new draft's customer (its id or its external id); the quote's when left out. Another
     * customer's draft has no recipients.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> customer() {
        return customer.asOptional();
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
        DuplicateQuote that = (DuplicateQuote) o;
        return Objects.equals(customer, that.customer)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(customer, additionalProperties);
    }

    @Override
    public String toString() {
        return "DuplicateQuote{"
                + "customer="
                + customer
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DuplicateQuote}. */
    public static final class Builder {
        private JsonField<String> customer = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The new draft's customer (its id or its external id); the quote's when left out. Another
         * customer's draft has no recipients.
         *
         * @param customer the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder customer(String customer) {
            this.customer = JsonField.ofNullable(customer);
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
         * The {@code DuplicateQuote}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DuplicateQuote build() {
            return new DuplicateQuote(this);
        }
    }

    /**
     * Parse {@code json} as {@code DuplicateQuote}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static DuplicateQuote fromJson(String json) {
        return Utils.parse(json, DuplicateQuote.class);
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
