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

import java.time.LocalDate;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * An amount the subscription's contract bills once, on <code>date</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ContractCharge {
    @JsonProperty("amount")
    private Money amount;

    @JsonProperty("date")
    private LocalDate date;

    @JsonProperty("name")
    private String name;

    @JsonProperty("type")
    private ContractChargeType type;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ContractCharge() {}

    private ContractCharge(Builder builder) {
        this.amount = builder.amount;
        this.date = builder.date;
        this.name = builder.name;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ContractCharge}.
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
        builder.amount = amount;
        builder.date = date;
        builder.name = name;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code amount} property.
     *
     * @return the value, never null
     */
    public Money amount() {
        return Utils.required(amount, "amount");
    }

    /**
     * The day it is billed: an early-termination fee on the subscription's last day.
     *
     * @return the value, never null
     */
    public LocalDate date() {
        return Utils.required(date, "date");
    }

    /**
     * Its name on the invoice.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code type} property.
     *
     * @return the value, never null
     */
    public ContractChargeType type() {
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
        ContractCharge that = (ContractCharge) o;
        return Objects.equals(amount, that.amount)
                && Objects.equals(date, that.date)
                && Objects.equals(name, that.name)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount, date, name, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "ContractCharge{"
                + "amount="
                + amount
                + ", date="
                + date
                + ", name="
                + name
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ContractCharge}. */
    public static final class Builder {
        private Money amount;
        private LocalDate date;
        private String name;
        private ContractChargeType type;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code amount} property.
         *
         * @param amount the value
         * @return this builder
         */
        public Builder amount(Money amount) {
            this.amount = amount;
            return this;
        }

        /**
         * The day it is billed: an early-termination fee on the subscription's last day.
         *
         * @param date the value
         * @return this builder
         */
        public Builder date(LocalDate date) {
            this.date = date;
            return this;
        }

        /**
         * Its name on the invoice.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code type} property.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(ContractChargeType type) {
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
            return type(ContractChargeType.of(type));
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
         * The {@code ContractCharge}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ContractCharge build() {
            Utils.checkRequired(amount, "amount");
            Utils.checkRequired(date, "date");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(type, "type");
            return new ContractCharge(this);
        }
    }

    /**
     * Parse {@code json} as {@code ContractCharge}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static ContractCharge fromJson(String json) {
        return Utils.parse(json, ContractCharge.class);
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
