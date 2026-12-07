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

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A customer's credit in one currency or credit unit. The customer's own currency is always listed,
 * even empty.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Wallet {
    @JsonProperty("as_of")
    private OffsetDateTime asOf;

    @JsonProperty("auto_top_up")
    private AutoTopUp autoTopUp;

    @JsonProperty("balance")
    private Long balance;

    @JsonProperty("credit_on_account")
    private Long creditOnAccount;

    @JsonProperty("credit_unit")
    private CreditUnitRef creditUnit;

    @JsonProperty("credit_unit_precision")
    private Integer creditUnitPrecision;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("denies_at_zero")
    private Boolean deniesAtZero;

    @JsonProperty("low_balance_thresholds")
    private List<Long> lowBalanceThresholds;

    @JsonProperty("subscription_credit")
    private List<SubscriptionCredit> subscriptionCredit;

    @JsonProperty("unbilled_usage")
    private Long unbilledUsage;

    @JsonProperty("unit_price")
    private UnitPrice unitPrice;

    @JsonProperty("upcoming_credit")
    private Long upcomingCredit;

    @JsonProperty("usage_at_zero")
    private UsageAtZero usageAtZero;

    @JsonProperty("usage_only_credit")
    private Long usageOnlyCredit;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Wallet() {}

    private Wallet(Builder builder) {
        this.asOf = builder.asOf;
        this.autoTopUp = builder.autoTopUp;
        this.balance = builder.balance;
        this.creditOnAccount = builder.creditOnAccount;
        this.creditUnit = builder.creditUnit;
        this.creditUnitPrecision = builder.creditUnitPrecision;
        this.currency = builder.currency;
        this.deniesAtZero = builder.deniesAtZero;
        this.lowBalanceThresholds = Utils.copyList(builder.lowBalanceThresholds);
        this.subscriptionCredit = Utils.copyList(builder.subscriptionCredit);
        this.unbilledUsage = builder.unbilledUsage;
        this.unitPrice = builder.unitPrice;
        this.upcomingCredit = builder.upcomingCredit;
        this.usageAtZero = builder.usageAtZero;
        this.usageOnlyCredit = builder.usageOnlyCredit;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Wallet}.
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
        builder.asOf = asOf;
        builder.autoTopUp = autoTopUp;
        builder.balance = balance;
        builder.creditOnAccount = creditOnAccount;
        builder.creditUnit = creditUnit;
        builder.creditUnitPrecision = creditUnitPrecision;
        builder.currency = currency;
        builder.deniesAtZero = deniesAtZero;
        builder.lowBalanceThresholds = Utils.mutableList(lowBalanceThresholds);
        builder.subscriptionCredit = Utils.mutableList(subscriptionCredit);
        builder.unbilledUsage = unbilledUsage;
        builder.unitPrice = unitPrice;
        builder.upcomingCredit = upcomingCredit;
        builder.usageAtZero = usageAtZero;
        builder.usageOnlyCredit = usageOnlyCredit;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * When <code>balance</code> and <code>unbilled_usage</code> were computed.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> asOf() {
        return Optional.ofNullable(asOf);
    }

    /**
     * Its automatic top-up; absent when none is set.
     *
     * @return the value, empty when unset
     */
    public Optional<AutoTopUp> autoTopUp() {
        return Optional.ofNullable(autoTopUp);
    }

    /**
     * <code>credit_on_account</code> less the part of <code>unbilled_usage</code> credit will pay;
     * never negative. Absent until the customer's usage was priced once.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> balance() {
        return Optional.ofNullable(balance);
    }

    /**
     * Credit granted, in effect, not applied to an invoice nor expired; usage not invoiced yet is
     * not deducted (see <code>balance</code>).
     *
     * @return the value, never null
     */
    public Long creditOnAccount() {
        return Utils.required(creditOnAccount, "credit_on_account");
    }

    /**
     * The credit unit; absent for a currency.
     *
     * @return the value, empty when unset
     */
    public Optional<CreditUnitRef> creditUnit() {
        return Optional.ofNullable(creditUnit);
    }

    /**
     * Decimal places of <code>credit_unit</code>: amounts are integers of 10^-precision credit.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> creditUnitPrecision() {
        return Optional.ofNullable(creditUnitPrecision);
    }

    /**
     * Absent for a credit unit wallet.
     *
     * @return the value, empty when unset
     */
    public Optional<String> currency() {
        return Optional.ofNullable(currency);
    }

    /**
     * Usage is refused once the credit is used up, for one active subscription at least.
     *
     * @return the value, never null
     */
    public Boolean deniesAtZero() {
        return Utils.required(deniesAtZero, "denies_at_zero");
    }

    /**
     * Balances sending <code>wallet.balance_low</code> once crossed downward; ascending, at most 5.
     *
     * @return the value, never null
     */
    public List<Long> lowBalanceThresholds() {
        return Utils.required(lowBalanceThresholds, "low_balance_thresholds");
    }

    /**
     * The part of <code>credit_on_account</code> only one subscription can use, per subscription.
     *
     * @return the value, never null
     */
    public List<SubscriptionCredit> subscriptionCredit() {
        return Utils.required(subscriptionCredit, "subscription_credit");
    }

    /**
     * Usage priced but not invoiced yet, tax included.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> unbilledUsage() {
        return Optional.ofNullable(unbilledUsage);
    }

    /**
     * A credit unit wallet: the customer's agreed price per credit; the list price when absent.
     *
     * @return the value, empty when unset
     */
    public Optional<UnitPrice> unitPrice() {
        return Optional.ofNullable(unitPrice);
    }

    /**
     * Credit granted that takes effect later.
     *
     * @return the value, never null
     */
    public Long upcomingCredit() {
        return Utils.required(upcomingCredit, "upcoming_credit");
    }

    /**
     * What the customer's usage does once the credit runs out, as set for this customer.
     *
     * @return the value, never null
     */
    public UsageAtZero usageAtZero() {
        return Utils.required(usageAtZero, "usage_at_zero");
    }

    /**
     * The part of <code>credit_on_account</code> that pays only usage charges.
     *
     * @return the value, never null
     */
    public Long usageOnlyCredit() {
        return Utils.required(usageOnlyCredit, "usage_only_credit");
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
        Wallet that = (Wallet) o;
        return Objects.equals(asOf, that.asOf)
                && Objects.equals(autoTopUp, that.autoTopUp)
                && Objects.equals(balance, that.balance)
                && Objects.equals(creditOnAccount, that.creditOnAccount)
                && Objects.equals(creditUnit, that.creditUnit)
                && Objects.equals(creditUnitPrecision, that.creditUnitPrecision)
                && Objects.equals(currency, that.currency)
                && Objects.equals(deniesAtZero, that.deniesAtZero)
                && Objects.equals(lowBalanceThresholds, that.lowBalanceThresholds)
                && Objects.equals(subscriptionCredit, that.subscriptionCredit)
                && Objects.equals(unbilledUsage, that.unbilledUsage)
                && Objects.equals(unitPrice, that.unitPrice)
                && Objects.equals(upcomingCredit, that.upcomingCredit)
                && Objects.equals(usageAtZero, that.usageAtZero)
                && Objects.equals(usageOnlyCredit, that.usageOnlyCredit)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                asOf,
                autoTopUp,
                balance,
                creditOnAccount,
                creditUnit,
                creditUnitPrecision,
                currency,
                deniesAtZero,
                lowBalanceThresholds,
                subscriptionCredit,
                unbilledUsage,
                unitPrice,
                upcomingCredit,
                usageAtZero,
                usageOnlyCredit,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "Wallet{"
                + "asOf="
                + asOf
                + ", autoTopUp="
                + autoTopUp
                + ", balance="
                + balance
                + ", creditOnAccount="
                + creditOnAccount
                + ", creditUnit="
                + creditUnit
                + ", creditUnitPrecision="
                + creditUnitPrecision
                + ", currency="
                + currency
                + ", deniesAtZero="
                + deniesAtZero
                + ", lowBalanceThresholds="
                + lowBalanceThresholds
                + ", subscriptionCredit="
                + subscriptionCredit
                + ", unbilledUsage="
                + unbilledUsage
                + ", unitPrice="
                + unitPrice
                + ", upcomingCredit="
                + upcomingCredit
                + ", usageAtZero="
                + usageAtZero
                + ", usageOnlyCredit="
                + usageOnlyCredit
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Wallet}. */
    public static final class Builder {
        private OffsetDateTime asOf;
        private AutoTopUp autoTopUp;
        private Long balance;
        private Long creditOnAccount;
        private CreditUnitRef creditUnit;
        private Integer creditUnitPrecision;
        private String currency;
        private Boolean deniesAtZero;
        private List<Long> lowBalanceThresholds;
        private List<SubscriptionCredit> subscriptionCredit;
        private Long unbilledUsage;
        private UnitPrice unitPrice;
        private Long upcomingCredit;
        private UsageAtZero usageAtZero;
        private Long usageOnlyCredit;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * When <code>balance</code> and <code>unbilled_usage</code> were computed.
         *
         * @param asOf the value
         * @return this builder
         */
        public Builder asOf(OffsetDateTime asOf) {
            this.asOf = asOf;
            return this;
        }

        /**
         * Its automatic top-up; absent when none is set.
         *
         * @param autoTopUp the value
         * @return this builder
         */
        public Builder autoTopUp(AutoTopUp autoTopUp) {
            this.autoTopUp = autoTopUp;
            return this;
        }

        /**
         * <code>credit_on_account</code> less the part of <code>unbilled_usage</code> credit will
         * pay; never negative. Absent until the customer's usage was priced once.
         *
         * @param balance the value
         * @return this builder
         */
        public Builder balance(Long balance) {
            this.balance = balance;
            return this;
        }

        /**
         * Credit granted, in effect, not applied to an invoice nor expired; usage not invoiced yet
         * is not deducted (see <code>balance</code>).
         *
         * @param creditOnAccount the value
         * @return this builder
         */
        public Builder creditOnAccount(Long creditOnAccount) {
            this.creditOnAccount = creditOnAccount;
            return this;
        }

        /**
         * The credit unit; absent for a currency.
         *
         * @param creditUnit the value
         * @return this builder
         */
        public Builder creditUnit(CreditUnitRef creditUnit) {
            this.creditUnit = creditUnit;
            return this;
        }

        /**
         * Decimal places of <code>credit_unit</code>: amounts are integers of 10^-precision credit.
         *
         * @param creditUnitPrecision the value
         * @return this builder
         */
        public Builder creditUnitPrecision(Integer creditUnitPrecision) {
            this.creditUnitPrecision = creditUnitPrecision;
            return this;
        }

        /**
         * Absent for a credit unit wallet.
         *
         * @param currency the value
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * Usage is refused once the credit is used up, for one active subscription at least.
         *
         * @param deniesAtZero the value
         * @return this builder
         */
        public Builder deniesAtZero(Boolean deniesAtZero) {
            this.deniesAtZero = deniesAtZero;
            return this;
        }

        /**
         * Balances sending <code>wallet.balance_low</code> once crossed downward; ascending, at
         * most 5.
         *
         * @param lowBalanceThresholds the value
         * @return this builder
         */
        public Builder lowBalanceThresholds(List<Long> lowBalanceThresholds) {
            this.lowBalanceThresholds = Utils.mutableList(lowBalanceThresholds);
            return this;
        }

        /**
         * Adds an item to {@code low_balance_thresholds}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLowBalanceThresholdsItem(Long item) {
            if (this.lowBalanceThresholds == null) {
                this.lowBalanceThresholds = new ArrayList<>();
            }
            this.lowBalanceThresholds.add(item);
            return this;
        }

        /**
         * The part of <code>credit_on_account</code> only one subscription can use, per
         * subscription.
         *
         * @param subscriptionCredit the value
         * @return this builder
         */
        public Builder subscriptionCredit(List<SubscriptionCredit> subscriptionCredit) {
            this.subscriptionCredit = Utils.mutableList(subscriptionCredit);
            return this;
        }

        /**
         * Adds an item to {@code subscription_credit}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSubscriptionCreditItem(SubscriptionCredit item) {
            if (this.subscriptionCredit == null) {
                this.subscriptionCredit = new ArrayList<>();
            }
            this.subscriptionCredit.add(item);
            return this;
        }

        /**
         * Usage priced but not invoiced yet, tax included.
         *
         * @param unbilledUsage the value
         * @return this builder
         */
        public Builder unbilledUsage(Long unbilledUsage) {
            this.unbilledUsage = unbilledUsage;
            return this;
        }

        /**
         * A credit unit wallet: the customer's agreed price per credit; the list price when absent.
         *
         * @param unitPrice the value
         * @return this builder
         */
        public Builder unitPrice(UnitPrice unitPrice) {
            this.unitPrice = unitPrice;
            return this;
        }

        /**
         * Credit granted that takes effect later.
         *
         * @param upcomingCredit the value
         * @return this builder
         */
        public Builder upcomingCredit(Long upcomingCredit) {
            this.upcomingCredit = upcomingCredit;
            return this;
        }

        /**
         * What the customer's usage does once the credit runs out, as set for this customer.
         *
         * @param usageAtZero the value
         * @return this builder
         */
        public Builder usageAtZero(UsageAtZero usageAtZero) {
            this.usageAtZero = usageAtZero;
            return this;
        }

        /**
         * What the customer's usage does once the credit runs out, as set for this customer.
         *
         * @param usageAtZero the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder usageAtZero(String usageAtZero) {
            return usageAtZero(UsageAtZero.of(usageAtZero));
        }

        /**
         * The part of <code>credit_on_account</code> that pays only usage charges.
         *
         * @param usageOnlyCredit the value
         * @return this builder
         */
        public Builder usageOnlyCredit(Long usageOnlyCredit) {
            this.usageOnlyCredit = usageOnlyCredit;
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
         * The {@code Wallet}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Wallet build() {
            Utils.checkRequired(creditOnAccount, "credit_on_account");
            Utils.checkRequired(deniesAtZero, "denies_at_zero");
            Utils.checkRequired(lowBalanceThresholds, "low_balance_thresholds");
            Utils.checkRequired(subscriptionCredit, "subscription_credit");
            Utils.checkRequired(upcomingCredit, "upcoming_credit");
            Utils.checkRequired(usageAtZero, "usage_at_zero");
            Utils.checkRequired(usageOnlyCredit, "usage_only_credit");
            return new Wallet(this);
        }
    }

    /**
     * Parse {@code json} as {@code Wallet}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static Wallet fromJson(String json) {
        return Utils.parse(json, Wallet.class);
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
