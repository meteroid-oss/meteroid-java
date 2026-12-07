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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A merge patch of a wallet's settings: a field left out is unchanged. <code>null</code> clears the
 * thresholds, turns automatic top-up off (removing its terms) and returns the customer to the
 * unit's list price; an <code>auto_top_up</code> object replaces the terms whole.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateWallet {
    @JsonProperty("auto_top_up")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AutoTopUpInput> autoTopUp = JsonField.missing();

    @JsonProperty("low_balance_thresholds")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<Long>> lowBalanceThresholds = JsonField.missing();

    @JsonProperty("unit_price")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BigDecimal> unitPrice = JsonField.missing();

    @JsonProperty("usage_at_zero")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UsageAtZero> usageAtZero = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateWallet() {}

    private UpdateWallet(Builder builder) {
        this.autoTopUp = builder.autoTopUp;
        this.lowBalanceThresholds = builder.lowBalanceThresholds.map(Utils::copyList);
        this.unitPrice = builder.unitPrice;
        this.usageAtZero = builder.usageAtZero;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateWallet}.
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
        builder.autoTopUp = autoTopUp;
        builder.lowBalanceThresholds = lowBalanceThresholds.map(Utils::mutableList);
        builder.unitPrice = unitPrice;
        builder.usageAtZero = usageAtZero;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The terms of its automatic top-up, replaced whole; <code>null</code> turns it off and removes
     * them.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AutoTopUpInput> autoTopUp() {
        return autoTopUp.asOptional();
    }

    /**
     * Ascending, distinct, non-negative, at most 5.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<Long>> lowBalanceThresholds() {
        return lowBalanceThresholds.asOptional();
    }

    /**
     * Credit unit wallets: a decimal string, in major units of the customer's currency.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BigDecimal> unitPrice() {
        return unitPrice.asOptional();
    }

    /**
     * What the customer's usage does once the credit runs out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UsageAtZero> usageAtZero() {
        return usageAtZero.asOptional();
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
        UpdateWallet that = (UpdateWallet) o;
        return Objects.equals(autoTopUp, that.autoTopUp)
                && Objects.equals(lowBalanceThresholds, that.lowBalanceThresholds)
                && Objects.equals(unitPrice, that.unitPrice)
                && Objects.equals(usageAtZero, that.usageAtZero)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                autoTopUp, lowBalanceThresholds, unitPrice, usageAtZero, additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateWallet{"
                + "autoTopUp="
                + autoTopUp
                + ", lowBalanceThresholds="
                + lowBalanceThresholds
                + ", unitPrice="
                + unitPrice
                + ", usageAtZero="
                + usageAtZero
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateWallet}. */
    public static final class Builder {
        private JsonField<AutoTopUpInput> autoTopUp = JsonField.missing();
        private JsonField<List<Long>> lowBalanceThresholds = JsonField.missing();
        private JsonField<BigDecimal> unitPrice = JsonField.missing();
        private JsonField<UsageAtZero> usageAtZero = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The terms of its automatic top-up, replaced whole; <code>null</code> turns it off and
         * removes them.
         *
         * @param autoTopUp the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder autoTopUp(AutoTopUpInput autoTopUp) {
            this.autoTopUp = JsonField.ofNullable(autoTopUp);
            return this;
        }

        /**
         * Ascending, distinct, non-negative, at most 5.
         *
         * @param lowBalanceThresholds the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lowBalanceThresholds(List<Long> lowBalanceThresholds) {
            this.lowBalanceThresholds =
                    JsonField.ofNullable(Utils.mutableList(lowBalanceThresholds));
            return this;
        }

        /**
         * Adds an item to {@code low_balance_thresholds}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLowBalanceThresholdsItem(Long item) {
            List<Long> items = this.lowBalanceThresholds.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.lowBalanceThresholds = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * Credit unit wallets: a decimal string, in major units of the customer's currency.
         *
         * @param unitPrice the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder unitPrice(BigDecimal unitPrice) {
            this.unitPrice = JsonField.ofNullable(unitPrice);
            return this;
        }

        /**
         * What the customer's usage does once the credit runs out.
         *
         * @param usageAtZero the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder usageAtZero(UsageAtZero usageAtZero) {
            this.usageAtZero = JsonField.ofNullable(usageAtZero);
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
         * The {@code UpdateWallet}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateWallet build() {
            return new UpdateWallet(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateWallet}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static UpdateWallet fromJson(String json) {
        return Utils.parse(json, UpdateWallet.class);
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
