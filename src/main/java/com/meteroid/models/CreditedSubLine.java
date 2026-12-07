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

import java.math.BigDecimal;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * A sub-line of an invoice line credited: how many of its units.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreditedSubLine {
    @JsonProperty("quantity")
    private BigDecimal quantity;

    @JsonProperty("sub_line")
    private String subLine;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreditedSubLine() {}

    private CreditedSubLine(Builder builder) {
        this.quantity = builder.quantity;
        this.subLine = builder.subLine;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreditedSubLine}.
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
        builder.quantity = quantity;
        builder.subLine = subLine;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Units of the sub-line credited, positive, as a decimal string.
     *
     * @return the value, never null
     */
    public BigDecimal quantity() {
        return Utils.required(quantity, "quantity");
    }

    /**
     * The sub-line, by its <code>id</code> (<code>lines[].sub_lines[].id</code> of the invoice).
     *
     * @return the value, never null
     */
    public String subLine() {
        return Utils.required(subLine, "sub_line");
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
        CreditedSubLine that = (CreditedSubLine) o;
        return Objects.equals(quantity, that.quantity)
                && Objects.equals(subLine, that.subLine)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(quantity, subLine, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreditedSubLine{"
                + "quantity="
                + quantity
                + ", subLine="
                + subLine
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreditedSubLine}. */
    public static final class Builder {
        private BigDecimal quantity;
        private String subLine;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Units of the sub-line credited, positive, as a decimal string.
         *
         * @param quantity the value
         * @return this builder
         */
        public Builder quantity(BigDecimal quantity) {
            this.quantity = quantity;
            return this;
        }

        /**
         * The sub-line, by its <code>id</code> (<code>lines[].sub_lines[].id</code> of the
         * invoice).
         *
         * @param subLine the value
         * @return this builder
         */
        public Builder subLine(String subLine) {
            this.subLine = subLine;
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
         * The {@code CreditedSubLine}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreditedSubLine build() {
            Utils.checkRequired(quantity, "quantity");
            Utils.checkRequired(subLine, "sub_line");
            return new CreditedSubLine(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreditedSubLine}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreditedSubLine fromJson(String json) {
        return Utils.parse(json, CreditedSubLine.class);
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
