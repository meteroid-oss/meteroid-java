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
 * One customer on its way to its first payment.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AdoptionAccount {
    @JsonProperty("activated_at")
    private String activatedAt;

    @JsonProperty("arr")
    private Money arr;

    @JsonProperty("campaign")
    private String campaign;

    @JsonProperty("created_at")
    private String createdAt;

    @JsonProperty("customer")
    private String customer;

    @JsonProperty("days_stuck")
    private Integer daysStuck;

    @JsonProperty("external_id")
    private String externalId;

    @JsonProperty("first_paid_at")
    private String firstPaidAt;

    @JsonProperty("motion")
    private String motion;

    @JsonProperty("mrr")
    private Money mrr;

    @JsonProperty("name")
    private String name;

    @JsonProperty("next_step")
    private String nextStep;

    @JsonProperty("owner")
    private NamedRef owner;

    @JsonProperty("partner")
    private String partner;

    @JsonProperty("plan")
    private NamedRef plan;

    @JsonProperty("source")
    private String source;

    @JsonProperty("stage")
    private String stage;

    @JsonProperty("stall_reason")
    private String stallReason;

    @JsonProperty("status")
    private String status;

    @JsonProperty("unpaid")
    private Money unpaid;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AdoptionAccount() {}

    private AdoptionAccount(Builder builder) {
        this.activatedAt = builder.activatedAt;
        this.arr = builder.arr;
        this.campaign = builder.campaign;
        this.createdAt = builder.createdAt;
        this.customer = builder.customer;
        this.daysStuck = builder.daysStuck;
        this.externalId = builder.externalId;
        this.firstPaidAt = builder.firstPaidAt;
        this.motion = builder.motion;
        this.mrr = builder.mrr;
        this.name = builder.name;
        this.nextStep = builder.nextStep;
        this.owner = builder.owner;
        this.partner = builder.partner;
        this.plan = builder.plan;
        this.source = builder.source;
        this.stage = builder.stage;
        this.stallReason = builder.stallReason;
        this.status = builder.status;
        this.unpaid = builder.unpaid;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AdoptionAccount}.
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
        builder.activatedAt = activatedAt;
        builder.arr = arr;
        builder.campaign = campaign;
        builder.createdAt = createdAt;
        builder.customer = customer;
        builder.daysStuck = daysStuck;
        builder.externalId = externalId;
        builder.firstPaidAt = firstPaidAt;
        builder.motion = motion;
        builder.mrr = mrr;
        builder.name = name;
        builder.nextStep = nextStep;
        builder.owner = owner;
        builder.partner = partner;
        builder.plan = plan;
        builder.source = source;
        builder.stage = stage;
        builder.stallReason = stallReason;
        builder.status = status;
        builder.unpaid = unpaid;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code activated_at} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> activatedAt() {
        return Optional.ofNullable(activatedAt);
    }

    /**
     * 12 × MRR in the reporting currency; absent without an exchange rate.
     *
     * @return the value, empty when unset
     */
    public Optional<Money> arr() {
        return Optional.ofNullable(arr);
    }

    /**
     * The {@code campaign} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> campaign() {
        return Optional.ofNullable(campaign);
    }

    /**
     * When the customer was created: the start of its activation.
     *
     * @return the value, never null
     */
    public String createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The {@code customer} property.
     *
     * @return the value, never null
     */
    public String customer() {
        return Utils.required(customer, "customer");
    }

    /**
     * Since the stall, else since the last step.
     *
     * @return the value, never null
     */
    public Integer daysStuck() {
        return Utils.required(daysStuck, "days_stuck");
    }

    /**
     * The {@code external_id} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> externalId() {
        return Optional.ofNullable(externalId);
    }

    /**
     * The {@code first_paid_at} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> firstPaidAt() {
        return Optional.ofNullable(firstPaidAt);
    }

    /**
     * <code>self_serve</code>, <code>sales</code> or <code>partner</code>; when none is recorded,
     * inferred from a partner, then a quote or a creation in the dashboard, then a creation by a
     * checkout; else <code>unknown</code>.
     *
     * @return the value, never null
     */
    public String motion() {
        return Utils.required(motion, "motion");
    }

    /**
     * Contracted MRR of its live subscriptions, in its own currency.
     *
     * @return the value, never null
     */
    public Money mrr() {
        return Utils.required(mrr, "mrr");
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code next_step} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> nextStep() {
        return Optional.ofNullable(nextStep);
    }

    /**
     * The {@code owner} property.
     *
     * @return the value, empty when unset
     */
    public Optional<NamedRef> owner() {
        return Optional.ofNullable(owner);
    }

    /**
     * The {@code partner} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> partner() {
        return Optional.ofNullable(partner);
    }

    /**
     * The plan of its current subscription.
     *
     * @return the value, empty when unset
     */
    public Optional<NamedRef> plan() {
        return Optional.ofNullable(plan);
    }

    /**
     * The {@code source} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> source() {
        return Optional.ofNullable(source);
    }

    /**
     * The {@code stage} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> stage() {
        return Optional.ofNullable(stage);
    }

    /**
     * The {@code stall_reason} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> stallReason() {
        return Optional.ofNullable(stallReason);
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public String status() {
        return Utils.required(status, "status");
    }

    /**
     * Finalized invoices not yet paid, in its own currency.
     *
     * @return the value, never null
     */
    public Money unpaid() {
        return Utils.required(unpaid, "unpaid");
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
        AdoptionAccount that = (AdoptionAccount) o;
        return Objects.equals(activatedAt, that.activatedAt)
                && Objects.equals(arr, that.arr)
                && Objects.equals(campaign, that.campaign)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(customer, that.customer)
                && Objects.equals(daysStuck, that.daysStuck)
                && Objects.equals(externalId, that.externalId)
                && Objects.equals(firstPaidAt, that.firstPaidAt)
                && Objects.equals(motion, that.motion)
                && Objects.equals(mrr, that.mrr)
                && Objects.equals(name, that.name)
                && Objects.equals(nextStep, that.nextStep)
                && Objects.equals(owner, that.owner)
                && Objects.equals(partner, that.partner)
                && Objects.equals(plan, that.plan)
                && Objects.equals(source, that.source)
                && Objects.equals(stage, that.stage)
                && Objects.equals(stallReason, that.stallReason)
                && Objects.equals(status, that.status)
                && Objects.equals(unpaid, that.unpaid)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                activatedAt,
                arr,
                campaign,
                createdAt,
                customer,
                daysStuck,
                externalId,
                firstPaidAt,
                motion,
                mrr,
                name,
                nextStep,
                owner,
                partner,
                plan,
                source,
                stage,
                stallReason,
                status,
                unpaid,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AdoptionAccount{"
                + "activatedAt="
                + activatedAt
                + ", arr="
                + arr
                + ", campaign="
                + campaign
                + ", createdAt="
                + createdAt
                + ", customer="
                + customer
                + ", daysStuck="
                + daysStuck
                + ", externalId="
                + externalId
                + ", firstPaidAt="
                + firstPaidAt
                + ", motion="
                + motion
                + ", mrr="
                + mrr
                + ", name="
                + name
                + ", nextStep="
                + nextStep
                + ", owner="
                + owner
                + ", partner="
                + partner
                + ", plan="
                + plan
                + ", source="
                + source
                + ", stage="
                + stage
                + ", stallReason="
                + stallReason
                + ", status="
                + status
                + ", unpaid="
                + unpaid
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AdoptionAccount}. */
    public static final class Builder {
        private String activatedAt;
        private Money arr;
        private String campaign;
        private String createdAt;
        private String customer;
        private Integer daysStuck;
        private String externalId;
        private String firstPaidAt;
        private String motion;
        private Money mrr;
        private String name;
        private String nextStep;
        private NamedRef owner;
        private String partner;
        private NamedRef plan;
        private String source;
        private String stage;
        private String stallReason;
        private String status;
        private Money unpaid;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code activated_at} property.
         *
         * @param activatedAt the value
         * @return this builder
         */
        public Builder activatedAt(String activatedAt) {
            this.activatedAt = activatedAt;
            return this;
        }

        /**
         * 12 × MRR in the reporting currency; absent without an exchange rate.
         *
         * @param arr the value
         * @return this builder
         */
        public Builder arr(Money arr) {
            this.arr = arr;
            return this;
        }

        /**
         * The {@code campaign} property.
         *
         * @param campaign the value
         * @return this builder
         */
        public Builder campaign(String campaign) {
            this.campaign = campaign;
            return this;
        }

        /**
         * When the customer was created: the start of its activation.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The {@code customer} property.
         *
         * @param customer the value
         * @return this builder
         */
        public Builder customer(String customer) {
            this.customer = customer;
            return this;
        }

        /**
         * Since the stall, else since the last step.
         *
         * @param daysStuck the value
         * @return this builder
         */
        public Builder daysStuck(Integer daysStuck) {
            this.daysStuck = daysStuck;
            return this;
        }

        /**
         * The {@code external_id} property.
         *
         * @param externalId the value
         * @return this builder
         */
        public Builder externalId(String externalId) {
            this.externalId = externalId;
            return this;
        }

        /**
         * The {@code first_paid_at} property.
         *
         * @param firstPaidAt the value
         * @return this builder
         */
        public Builder firstPaidAt(String firstPaidAt) {
            this.firstPaidAt = firstPaidAt;
            return this;
        }

        /**
         * <code>self_serve</code>, <code>sales</code> or <code>partner</code>; when none is
         * recorded, inferred from a partner, then a quote or a creation in the dashboard, then a
         * creation by a checkout; else <code>unknown</code>.
         *
         * @param motion the value
         * @return this builder
         */
        public Builder motion(String motion) {
            this.motion = motion;
            return this;
        }

        /**
         * Contracted MRR of its live subscriptions, in its own currency.
         *
         * @param mrr the value
         * @return this builder
         */
        public Builder mrr(Money mrr) {
            this.mrr = mrr;
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code next_step} property.
         *
         * @param nextStep the value
         * @return this builder
         */
        public Builder nextStep(String nextStep) {
            this.nextStep = nextStep;
            return this;
        }

        /**
         * The {@code owner} property.
         *
         * @param owner the value
         * @return this builder
         */
        public Builder owner(NamedRef owner) {
            this.owner = owner;
            return this;
        }

        /**
         * The {@code partner} property.
         *
         * @param partner the value
         * @return this builder
         */
        public Builder partner(String partner) {
            this.partner = partner;
            return this;
        }

        /**
         * The plan of its current subscription.
         *
         * @param plan the value
         * @return this builder
         */
        public Builder plan(NamedRef plan) {
            this.plan = plan;
            return this;
        }

        /**
         * The {@code source} property.
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(String source) {
            this.source = source;
            return this;
        }

        /**
         * The {@code stage} property.
         *
         * @param stage the value
         * @return this builder
         */
        public Builder stage(String stage) {
            this.stage = stage;
            return this;
        }

        /**
         * The {@code stall_reason} property.
         *
         * @param stallReason the value
         * @return this builder
         */
        public Builder stallReason(String stallReason) {
            this.stallReason = stallReason;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * Finalized invoices not yet paid, in its own currency.
         *
         * @param unpaid the value
         * @return this builder
         */
        public Builder unpaid(Money unpaid) {
            this.unpaid = unpaid;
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
         * The {@code AdoptionAccount}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AdoptionAccount build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(daysStuck, "days_stuck");
            Utils.checkRequired(motion, "motion");
            Utils.checkRequired(mrr, "mrr");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(unpaid, "unpaid");
            return new AdoptionAccount(this);
        }
    }

    /**
     * Parse {@code json} as {@code AdoptionAccount}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static AdoptionAccount fromJson(String json) {
        return Utils.parse(json, AdoptionAccount.class);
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
