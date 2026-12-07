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
import java.util.Optional;

/**
 * The invoicing terms of the subscription the checkout creates.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CheckoutInvoicing {
    @JsonProperty("auto_finalize")
    private Boolean autoFinalize;

    @JsonProperty("charge_automatically")
    private Boolean chargeAutomatically;

    @JsonProperty("memo")
    private String memo;

    @JsonProperty("net_terms")
    private Integer netTerms;

    @JsonProperty("purchase_order")
    private String purchaseOrder;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CheckoutInvoicing() {}

    private CheckoutInvoicing(Builder builder) {
        this.autoFinalize = builder.autoFinalize;
        this.chargeAutomatically = builder.chargeAutomatically;
        this.memo = builder.memo;
        this.netTerms = builder.netTerms;
        this.purchaseOrder = builder.purchaseOrder;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CheckoutInvoicing}.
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
        builder.autoFinalize = autoFinalize;
        builder.chargeAutomatically = chargeAutomatically;
        builder.memo = memo;
        builder.netTerms = netTerms;
        builder.purchaseOrder = purchaseOrder;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Invoices are finalized and sent without a review.
     *
     * @return the value, never null
     */
    public Boolean autoFinalize() {
        return Utils.required(autoFinalize, "auto_finalize");
    }

    /**
     * Invoices are charged to the customer's payment method.
     *
     * @return the value, never null
     */
    public Boolean chargeAutomatically() {
        return Utils.required(chargeAutomatically, "charge_automatically");
    }

    /**
     * Printed on every invoice.
     *
     * @return the value, empty when unset
     */
    public Optional<String> memo() {
        return Optional.ofNullable(memo);
    }

    /**
     * The plan's when absent.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> netTerms() {
        return Optional.ofNullable(netTerms);
    }

    /**
     * The customer's purchase order number, printed on every invoice.
     *
     * @return the value, empty when unset
     */
    public Optional<String> purchaseOrder() {
        return Optional.ofNullable(purchaseOrder);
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
        CheckoutInvoicing that = (CheckoutInvoicing) o;
        return Objects.equals(autoFinalize, that.autoFinalize)
                && Objects.equals(chargeAutomatically, that.chargeAutomatically)
                && Objects.equals(memo, that.memo)
                && Objects.equals(netTerms, that.netTerms)
                && Objects.equals(purchaseOrder, that.purchaseOrder)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                autoFinalize,
                chargeAutomatically,
                memo,
                netTerms,
                purchaseOrder,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CheckoutInvoicing{"
                + "autoFinalize="
                + autoFinalize
                + ", chargeAutomatically="
                + chargeAutomatically
                + ", memo="
                + memo
                + ", netTerms="
                + netTerms
                + ", purchaseOrder="
                + purchaseOrder
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CheckoutInvoicing}. */
    public static final class Builder {
        private Boolean autoFinalize;
        private Boolean chargeAutomatically;
        private String memo;
        private Integer netTerms;
        private String purchaseOrder;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Invoices are finalized and sent without a review.
         *
         * @param autoFinalize the value
         * @return this builder
         */
        public Builder autoFinalize(Boolean autoFinalize) {
            this.autoFinalize = autoFinalize;
            return this;
        }

        /**
         * Invoices are charged to the customer's payment method.
         *
         * @param chargeAutomatically the value
         * @return this builder
         */
        public Builder chargeAutomatically(Boolean chargeAutomatically) {
            this.chargeAutomatically = chargeAutomatically;
            return this;
        }

        /**
         * Printed on every invoice.
         *
         * @param memo the value
         * @return this builder
         */
        public Builder memo(String memo) {
            this.memo = memo;
            return this;
        }

        /**
         * The plan's when absent.
         *
         * @param netTerms the value
         * @return this builder
         */
        public Builder netTerms(Integer netTerms) {
            this.netTerms = netTerms;
            return this;
        }

        /**
         * The customer's purchase order number, printed on every invoice.
         *
         * @param purchaseOrder the value
         * @return this builder
         */
        public Builder purchaseOrder(String purchaseOrder) {
            this.purchaseOrder = purchaseOrder;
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
         * The {@code CheckoutInvoicing}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CheckoutInvoicing build() {
            Utils.checkRequired(autoFinalize, "auto_finalize");
            Utils.checkRequired(chargeAutomatically, "charge_automatically");
            return new CheckoutInvoicing(this);
        }
    }

    /**
     * Parse {@code json} as {@code CheckoutInvoicing}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CheckoutInvoicing fromJson(String json) {
        return Utils.parse(json, CheckoutInvoicing.class);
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
