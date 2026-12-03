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

import java.time.LocalDate;
import java.time.OffsetDateTime;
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
public final class SpendLimitAlertEventData {
    @JsonProperty("action")
    private WebhookOutSpendLimitAction action;

    @JsonProperty("amount")
    private Long amount;

    @JsonProperty("as_of")
    private OffsetDateTime asOf;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("customer_alias")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> customerAlias = JsonField.missing();

    @JsonProperty("customer_id")
    private String customerId;

    @JsonProperty("exact")
    private Boolean exact;

    @JsonProperty("resets_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<LocalDate> resetsAt = JsonField.missing();

    @JsonProperty("set_by")
    private WebhookOutSpendLimitSetBy setBy;

    @JsonProperty("spend_limit_id")
    private String spendLimitId;

    @JsonProperty("threshold_pct")
    private Integer thresholdPct;

    @JsonProperty("used")
    private Long used;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SpendLimitAlertEventData() {}

    private SpendLimitAlertEventData(Builder builder) {
        this.action = builder.action;
        this.amount = builder.amount;
        this.asOf = builder.asOf;
        this.currency = builder.currency;
        this.customerAlias = builder.customerAlias;
        this.customerId = builder.customerId;
        this.exact = builder.exact;
        this.resetsAt = builder.resetsAt;
        this.setBy = builder.setBy;
        this.spendLimitId = builder.spendLimitId;
        this.thresholdPct = builder.thresholdPct;
        this.used = builder.used;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SpendLimitAlertEventData}.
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
        builder.asOf = asOf;
        builder.currency = currency;
        builder.customerAlias = customerAlias;
        builder.customerId = customerId;
        builder.exact = exact;
        builder.resetsAt = resetsAt;
        builder.setBy = setBy;
        builder.spendLimitId = spendLimitId;
        builder.thresholdPct = thresholdPct;
        builder.used = used;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code action} property.
     *
     * @return the value, never null
     */
    public WebhookOutSpendLimitAction action() {
        return Utils.required(action, "action");
    }

    /**
     * The limit, in minor units of its currency.
     *
     * @return the value, never null
     */
    public Long amount() {
        return Utils.required(amount, "amount");
    }

    /**
     * The {@code as_of} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime asOf() {
        return Utils.required(asOf, "as_of");
    }

    /**
     * ISO 4217 code of the limit's currency.
     *
     * @return the value, never null
     */
    public String currency() {
        return Utils.required(currency, "currency");
    }

    /**
     * The {@code customer_alias} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> customerAlias() {
        return customerAlias.asOptional();
    }

    /**
     * The {@code customer_id} property.
     *
     * @return the value, never null
     */
    public String customerId() {
        return Utils.required(customerId, "customer_id");
    }

    /**
     * Always false: spend is computed from usage aggregated asynchronously.
     *
     * @return the value, never null
     */
    public Boolean exact() {
        return Utils.required(exact, "exact");
    }

    /**
     * When the earliest current billing period ends, resetting part or all of the spend.
     *
     * @return the value, empty when unset or null
     */
    public Optional<LocalDate> resetsAt() {
        return resetsAt.asOptional();
    }

    /**
     * The {@code set_by} property.
     *
     * @return the value, never null
     */
    public WebhookOutSpendLimitSetBy setBy() {
        return Utils.required(setBy, "set_by");
    }

    /**
     * The {@code spend_limit_id} property.
     *
     * @return the value, never null
     */
    public String spendLimitId() {
        return Utils.required(spendLimitId, "spend_limit_id");
    }

    /**
     * Percentage of the limit the notification is for; 100 is the limit itself, and on <code>
     * spend_limit.cleared</code> the limit the spend fell back under.
     *
     * @return the value, never null
     */
    public Integer thresholdPct() {
        return Utils.required(thresholdPct, "threshold_pct");
    }

    /**
     * Usage charges of the current billing periods, in minor units, including usage not invoiced
     * yet.
     *
     * @return the value, never null
     */
    public Long used() {
        return Utils.required(used, "used");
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
        SpendLimitAlertEventData that = (SpendLimitAlertEventData) o;
        return Objects.equals(action, that.action)
                && Objects.equals(amount, that.amount)
                && Objects.equals(asOf, that.asOf)
                && Objects.equals(currency, that.currency)
                && Objects.equals(customerAlias, that.customerAlias)
                && Objects.equals(customerId, that.customerId)
                && Objects.equals(exact, that.exact)
                && Objects.equals(resetsAt, that.resetsAt)
                && Objects.equals(setBy, that.setBy)
                && Objects.equals(spendLimitId, that.spendLimitId)
                && Objects.equals(thresholdPct, that.thresholdPct)
                && Objects.equals(used, that.used)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                action,
                amount,
                asOf,
                currency,
                customerAlias,
                customerId,
                exact,
                resetsAt,
                setBy,
                spendLimitId,
                thresholdPct,
                used,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SpendLimitAlertEventData{"
                + "action="
                + action
                + ", amount="
                + amount
                + ", asOf="
                + asOf
                + ", currency="
                + currency
                + ", customerAlias="
                + customerAlias
                + ", customerId="
                + customerId
                + ", exact="
                + exact
                + ", resetsAt="
                + resetsAt
                + ", setBy="
                + setBy
                + ", spendLimitId="
                + spendLimitId
                + ", thresholdPct="
                + thresholdPct
                + ", used="
                + used
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SpendLimitAlertEventData}. */
    public static final class Builder {
        private WebhookOutSpendLimitAction action;
        private Long amount;
        private OffsetDateTime asOf;
        private String currency;
        private JsonField<String> customerAlias = JsonField.missing();
        private String customerId;
        private Boolean exact;
        private JsonField<LocalDate> resetsAt = JsonField.missing();
        private WebhookOutSpendLimitSetBy setBy;
        private String spendLimitId;
        private Integer thresholdPct;
        private Long used;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code action} property.
         *
         * @param action the value
         * @return this builder
         */
        public Builder action(WebhookOutSpendLimitAction action) {
            this.action = action;
            return this;
        }

        /**
         * The limit, in minor units of its currency.
         *
         * @param amount the value
         * @return this builder
         */
        public Builder amount(Long amount) {
            this.amount = amount;
            return this;
        }

        /**
         * The {@code as_of} property.
         *
         * @param asOf the value
         * @return this builder
         */
        public Builder asOf(OffsetDateTime asOf) {
            this.asOf = asOf;
            return this;
        }

        /**
         * ISO 4217 code of the limit's currency.
         *
         * @param currency the value
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * The {@code customer_alias} property.
         *
         * @param customerAlias the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder customerAlias(String customerAlias) {
            this.customerAlias = JsonField.ofNullable(customerAlias);
            return this;
        }

        /**
         * The {@code customer_id} property.
         *
         * @param customerId the value
         * @return this builder
         */
        public Builder customerId(String customerId) {
            this.customerId = customerId;
            return this;
        }

        /**
         * Always false: spend is computed from usage aggregated asynchronously.
         *
         * @param exact the value
         * @return this builder
         */
        public Builder exact(Boolean exact) {
            this.exact = exact;
            return this;
        }

        /**
         * When the earliest current billing period ends, resetting part or all of the spend.
         *
         * @param resetsAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resetsAt(LocalDate resetsAt) {
            this.resetsAt = JsonField.ofNullable(resetsAt);
            return this;
        }

        /**
         * The {@code set_by} property.
         *
         * @param setBy the value
         * @return this builder
         */
        public Builder setBy(WebhookOutSpendLimitSetBy setBy) {
            this.setBy = setBy;
            return this;
        }

        /**
         * The {@code spend_limit_id} property.
         *
         * @param spendLimitId the value
         * @return this builder
         */
        public Builder spendLimitId(String spendLimitId) {
            this.spendLimitId = spendLimitId;
            return this;
        }

        /**
         * Percentage of the limit the notification is for; 100 is the limit itself, and on <code>
         * spend_limit.cleared</code> the limit the spend fell back under.
         *
         * @param thresholdPct the value
         * @return this builder
         */
        public Builder thresholdPct(Integer thresholdPct) {
            this.thresholdPct = thresholdPct;
            return this;
        }

        /**
         * Usage charges of the current billing periods, in minor units, including usage not
         * invoiced yet.
         *
         * @param used the value
         * @return this builder
         */
        public Builder used(Long used) {
            this.used = used;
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
         * The {@code SpendLimitAlertEventData}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SpendLimitAlertEventData build() {
            Utils.checkRequired(action, "action");
            Utils.checkRequired(amount, "amount");
            Utils.checkRequired(asOf, "as_of");
            Utils.checkRequired(currency, "currency");
            Utils.checkRequired(customerId, "customer_id");
            Utils.checkRequired(exact, "exact");
            Utils.checkRequired(setBy, "set_by");
            Utils.checkRequired(spendLimitId, "spend_limit_id");
            Utils.checkRequired(thresholdPct, "threshold_pct");
            Utils.checkRequired(used, "used");
            return new SpendLimitAlertEventData(this);
        }
    }

    /**
     * Parse {@code json} as {@code SpendLimitAlertEventData}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static SpendLimitAlertEventData fromJson(String json) {
        return Utils.parse(json, SpendLimitAlertEventData.class);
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
