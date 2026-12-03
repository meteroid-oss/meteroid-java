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

import java.math.BigDecimal;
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
public final class RecurringFee {
    @JsonProperty("billing_type")
    private BillingTypeEnum billingType;

    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UsagePricingModel> model = JsonField.missing();

    @JsonProperty("quantity")
    private Integer quantity;

    @JsonProperty("rate")
    private BigDecimal rate;

    @JsonProperty("type")
    private String type = "RECURRING";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RecurringFee() {}

    private RecurringFee(Builder builder) {
        this.billingType = builder.billingType;
        this.model = builder.model;
        this.quantity = builder.quantity;
        this.rate = builder.rate;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RecurringFee}.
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
        builder.billingType = billingType;
        builder.model = model;
        builder.quantity = quantity;
        builder.rate = rate;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code billing_type} property.
     *
     * @return the value, never null
     */
    public BillingTypeEnum billingType() {
        return Utils.required(billingType, "billing_type");
    }

    /**
     * Tiered, volume or package pricing of the quantity; <code>rate</code> per unit when absent.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UsagePricingModel> model() {
        return model.asOptional();
    }

    /**
     * The {@code quantity} property.
     *
     * @return the value, never null
     */
    public Integer quantity() {
        return Utils.required(quantity, "quantity");
    }

    /**
     * The {@code rate} property.
     *
     * @return the value, never null
     */
    public BigDecimal rate() {
        return Utils.required(rate, "rate");
    }

    /**
     * The {@code type} property.
     *
     * @return the value, never null
     */
    public String type() {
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
        RecurringFee that = (RecurringFee) o;
        return Objects.equals(billingType, that.billingType)
                && Objects.equals(model, that.model)
                && Objects.equals(quantity, that.quantity)
                && Objects.equals(rate, that.rate)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(billingType, model, quantity, rate, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "RecurringFee{"
                + "billingType="
                + billingType
                + ", model="
                + model
                + ", quantity="
                + quantity
                + ", rate="
                + rate
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RecurringFee}. */
    public static final class Builder {
        private BillingTypeEnum billingType;
        private JsonField<UsagePricingModel> model = JsonField.missing();
        private Integer quantity;
        private BigDecimal rate;
        private String type = "RECURRING";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code billing_type} property.
         *
         * @param billingType the value
         * @return this builder
         */
        public Builder billingType(BillingTypeEnum billingType) {
            this.billingType = billingType;
            return this;
        }

        /**
         * Tiered, volume or package pricing of the quantity; <code>rate</code> per unit when
         * absent.
         *
         * @param model the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder model(UsagePricingModel model) {
            this.model = JsonField.ofNullable(model);
            return this;
        }

        /**
         * The {@code quantity} property.
         *
         * @param quantity the value
         * @return this builder
         */
        public Builder quantity(Integer quantity) {
            this.quantity = quantity;
            return this;
        }

        /**
         * The {@code rate} property.
         *
         * @param rate the value
         * @return this builder
         */
        public Builder rate(BigDecimal rate) {
            this.rate = rate;
            return this;
        }

        /**
         * The {@code type} property.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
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
         * The {@code RecurringFee}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RecurringFee build() {
            Utils.checkRequired(billingType, "billing_type");
            Utils.checkRequired(quantity, "quantity");
            Utils.checkRequired(rate, "rate");
            Utils.checkRequired(type, "type");
            return new RecurringFee(this);
        }
    }

    /**
     * Parse {@code json} as {@code RecurringFee}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static RecurringFee fromJson(String json) {
        return Utils.parse(json, RecurringFee.class);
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
