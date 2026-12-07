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
 * How the subscription is invoiced.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class InvoicingInput {
    @JsonProperty("auto_finalize")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> autoFinalize = JsonField.missing();

    @JsonProperty("charge_automatically")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> chargeAutomatically = JsonField.missing();

    @JsonProperty("memo")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> memo = JsonField.missing();

    @JsonProperty("net_terms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> netTerms = JsonField.missing();

    @JsonProperty("purchase_order")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> purchaseOrder = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InvoicingInput() {}

    private InvoicingInput(Builder builder) {
        this.autoFinalize = builder.autoFinalize;
        this.chargeAutomatically = builder.chargeAutomatically;
        this.memo = builder.memo;
        this.netTerms = builder.netTerms;
        this.purchaseOrder = builder.purchaseOrder;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InvoicingInput}.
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
     * Invoices are finalized and sent without a review; true when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> autoFinalize() {
        return autoFinalize.asOptional();
    }

    /**
     * Invoices are charged to the customer's payment method; true when left out: the invoicing
     * entity then needs a payment provider.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> chargeAutomatically() {
        return chargeAutomatically.asOptional();
    }

    /**
     * Printed on every invoice.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> memo() {
        return memo.asOptional();
    }

    /**
     * Days an invoice is due after it is issued, 0 to 365; the plan's when left out (due on receipt
     * when it sells credit).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> netTerms() {
        return netTerms.asOptional();
    }

    /**
     * The customer's purchase order number, printed on every invoice.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> purchaseOrder() {
        return purchaseOrder.asOptional();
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
        InvoicingInput that = (InvoicingInput) o;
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
        return "InvoicingInput{"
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

    /** Builds {@link InvoicingInput}. */
    public static final class Builder {
        private JsonField<Boolean> autoFinalize = JsonField.missing();
        private JsonField<Boolean> chargeAutomatically = JsonField.missing();
        private JsonField<String> memo = JsonField.missing();
        private JsonField<Integer> netTerms = JsonField.missing();
        private JsonField<String> purchaseOrder = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Invoices are finalized and sent without a review; true when left out.
         *
         * @param autoFinalize the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder autoFinalize(Boolean autoFinalize) {
            this.autoFinalize = JsonField.ofNullable(autoFinalize);
            return this;
        }

        /**
         * Invoices are charged to the customer's payment method; true when left out: the invoicing
         * entity then needs a payment provider.
         *
         * @param chargeAutomatically the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder chargeAutomatically(Boolean chargeAutomatically) {
            this.chargeAutomatically = JsonField.ofNullable(chargeAutomatically);
            return this;
        }

        /**
         * Printed on every invoice.
         *
         * @param memo the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder memo(String memo) {
            this.memo = JsonField.ofNullable(memo);
            return this;
        }

        /**
         * Days an invoice is due after it is issued, 0 to 365; the plan's when left out (due on
         * receipt when it sells credit).
         *
         * @param netTerms the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder netTerms(Integer netTerms) {
            this.netTerms = JsonField.ofNullable(netTerms);
            return this;
        }

        /**
         * The customer's purchase order number, printed on every invoice.
         *
         * @param purchaseOrder the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder purchaseOrder(String purchaseOrder) {
            this.purchaseOrder = JsonField.ofNullable(purchaseOrder);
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
         * The {@code InvoicingInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InvoicingInput build() {
            return new InvoicingInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code InvoicingInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static InvoicingInput fromJson(String json) {
        return Utils.parse(json, InvoicingInput.class);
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
