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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A merge patch of the amount, the thresholds, the action or <code>notify_customer</code>; the
 * currency and <code>set_by</code> are fixed at creation. No field can be removed (<code>null
 * </code>).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateSpendLimit {
    @JsonProperty("action")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SpendLimitAction> action = JsonField.missing();

    @JsonProperty("amount")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> amount = JsonField.missing();

    @JsonProperty("expected_version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> expectedVersion = JsonField.missing();

    @JsonProperty("notify_customer")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> notifyCustomer = JsonField.missing();

    @JsonProperty("threshold_percents")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> thresholdPercents = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateSpendLimit() {}

    private UpdateSpendLimit(Builder builder) {
        this.action = builder.action;
        this.amount = builder.amount;
        this.expectedVersion = builder.expectedVersion;
        this.notifyCustomer = builder.notifyCustomer;
        this.thresholdPercents = builder.thresholdPercents.map(Utils::copyList);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateSpendLimit}.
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
        builder.action = action;
        builder.amount = amount;
        builder.expectedVersion = expectedVersion;
        builder.notifyCustomer = notifyCustomer;
        builder.thresholdPercents = thresholdPercents.map(Utils::mutableList);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code action} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<SpendLimitAction> action() {
        return action.asOptional();
    }

    /**
     * In minor units of the limit's currency.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> amount() {
        return amount.asOptional();
    }

    /**
     * Required: the <code>version</code> you read. A limit changed since (by the customer, from the
     * portal) is refused with 409.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> expectedVersion() {
        return expectedVersion.asOptional();
    }

    /**
     * The {@code notify_customer} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> notifyCustomer() {
        return notifyCustomer.asOptional();
    }

    /**
     * Whole percents of the amount (1 to 1000, at most 10), replacing the list.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> thresholdPercents() {
        return thresholdPercents.asOptional();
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
        UpdateSpendLimit that = (UpdateSpendLimit) o;
        return Objects.equals(action, that.action)
                && Objects.equals(amount, that.amount)
                && Objects.equals(expectedVersion, that.expectedVersion)
                && Objects.equals(notifyCustomer, that.notifyCustomer)
                && Objects.equals(thresholdPercents, that.thresholdPercents)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                action,
                amount,
                expectedVersion,
                notifyCustomer,
                thresholdPercents,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateSpendLimit{"
                + "action="
                + action
                + ", amount="
                + amount
                + ", expectedVersion="
                + expectedVersion
                + ", notifyCustomer="
                + notifyCustomer
                + ", thresholdPercents="
                + thresholdPercents
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateSpendLimit}. */
    public static final class Builder {
        private JsonField<SpendLimitAction> action = JsonField.missing();
        private JsonField<Long> amount = JsonField.missing();
        private JsonField<Integer> expectedVersion = JsonField.missing();
        private JsonField<Boolean> notifyCustomer = JsonField.missing();
        private JsonField<List<String>> thresholdPercents = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code action} property.
         *
         * @param action the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder action(SpendLimitAction action) {
            this.action = JsonField.ofNullable(action);
            return this;
        }

        /**
         * In minor units of the limit's currency.
         *
         * @param amount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder amount(Long amount) {
            this.amount = JsonField.ofNullable(amount);
            return this;
        }

        /**
         * Required: the <code>version</code> you read. A limit changed since (by the customer, from
         * the portal) is refused with 409.
         *
         * @param expectedVersion the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expectedVersion(Integer expectedVersion) {
            this.expectedVersion = JsonField.ofNullable(expectedVersion);
            return this;
        }

        /**
         * The {@code notify_customer} property.
         *
         * @param notifyCustomer the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder notifyCustomer(Boolean notifyCustomer) {
            this.notifyCustomer = JsonField.ofNullable(notifyCustomer);
            return this;
        }

        /**
         * Whole percents of the amount (1 to 1000, at most 10), replacing the list.
         *
         * @param thresholdPercents the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder thresholdPercents(List<String> thresholdPercents) {
            this.thresholdPercents = JsonField.ofNullable(Utils.mutableList(thresholdPercents));
            return this;
        }

        /**
         * Adds an item to {@code threshold_percents}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addThresholdPercentsItem(String item) {
            List<String> items = this.thresholdPercents.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.thresholdPercents = JsonField.ofNullable(items);
            }
            items.add(item);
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
         * The {@code UpdateSpendLimit}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateSpendLimit build() {
            return new UpdateSpendLimit(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateSpendLimit}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static UpdateSpendLimit fromJson(String json) {
        return Utils.parse(json, UpdateSpendLimit.class);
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
