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
 * A subscription as lists read it: what the subscription itself holds. A single read adds its
 * charges, levels, quantities, add-ons, coupons, schedule, cancellation, minimum and portal (<code>
 * Subscription</code>).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SubscriptionSummary {
    @JsonProperty("activation")
    private Activation activation;

    @JsonProperty("billing_day_anchor")
    private Integer billingDayAnchor;

    @JsonProperty("cadence")
    private Cadence cadence;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("currency_provisional")
    private Boolean currencyProvisional;

    @JsonProperty("current_period")
    private CurrentPeriod currentPeriod;

    @JsonProperty("custom_properties")
    private Map<String, Object> customProperties;

    @JsonProperty("customer")
    private CustomerRef customer;

    @JsonProperty("dates")
    private Dates dates;

    @JsonProperty("external_id")
    private String externalId;

    @JsonProperty("grants")
    private List<SubscriptionGrant> grants;

    @JsonProperty("id")
    private String id;

    @JsonProperty("invoicing")
    private Invoicing invoicing;

    @JsonProperty("mrr")
    private Money mrr;

    @JsonProperty("payment_methods")
    private PaymentMethods paymentMethods;

    @JsonProperty("plan")
    private PlanRef plan;

    @JsonProperty("resource")
    private ResourceRef resource;

    @JsonProperty("status")
    private SubscriptionStatus status;

    @JsonProperty("tax_inclusive")
    private Boolean taxInclusive;

    @JsonProperty("trial")
    private SubscriptionTrial trial;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SubscriptionSummary() {}

    private SubscriptionSummary(Builder builder) {
        this.activation = builder.activation;
        this.billingDayAnchor = builder.billingDayAnchor;
        this.cadence = builder.cadence;
        this.createdAt = builder.createdAt;
        this.currency = builder.currency;
        this.currencyProvisional = builder.currencyProvisional;
        this.currentPeriod = builder.currentPeriod;
        this.customProperties = Utils.copyMap(builder.customProperties);
        this.customer = builder.customer;
        this.dates = builder.dates;
        this.externalId = builder.externalId;
        this.grants = Utils.copyList(builder.grants);
        this.id = builder.id;
        this.invoicing = builder.invoicing;
        this.mrr = builder.mrr;
        this.paymentMethods = builder.paymentMethods;
        this.plan = builder.plan;
        this.resource = builder.resource;
        this.status = builder.status;
        this.taxInclusive = builder.taxInclusive;
        this.trial = builder.trial;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SubscriptionSummary}.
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
        builder.activation = activation;
        builder.billingDayAnchor = billingDayAnchor;
        builder.cadence = cadence;
        builder.createdAt = createdAt;
        builder.currency = currency;
        builder.currencyProvisional = currencyProvisional;
        builder.currentPeriod = currentPeriod;
        builder.customProperties = Utils.mutableMap(customProperties);
        builder.customer = customer;
        builder.dates = dates;
        builder.externalId = externalId;
        builder.grants = Utils.mutableList(grants);
        builder.id = id;
        builder.invoicing = invoicing;
        builder.mrr = mrr;
        builder.paymentMethods = paymentMethods;
        builder.plan = plan;
        builder.resource = resource;
        builder.status = status;
        builder.taxInclusive = taxInclusive;
        builder.trial = trial;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * What starts it.
     *
     * @return the value, never null
     */
    public Activation activation() {
        return Utils.required(activation, "activation");
    }

    /**
     * The day of the month its periods start on, 1 to 31 (a shorter month starts its period on its
     * last day).
     *
     * @return the value, never null
     */
    public Integer billingDayAnchor() {
        return Utils.required(billingDayAnchor, "billing_day_anchor");
    }

    /**
     * How often it renews.
     *
     * @return the value, never null
     */
    public Cadence cadence() {
        return Utils.required(cadence, "cadence");
    }

    /**
     * When it was created.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * What it is billed in (ISO 4217). A subscription billing nothing follows its customer's
     * currency until it bills (<code>currency_provisional</code>).
     *
     * @return the value, never null
     */
    public String currency() {
        return Utils.required(currency, "currency");
    }

    /**
     * Its currency follows its customer's: it bills nothing yet, and the first money it bills fixes
     * it (ADR-0028).
     *
     * @return the value, never null
     */
    public Boolean currencyProvisional() {
        return Utils.required(currencyProvisional, "currency_provisional");
    }

    /**
     * The billing period it is in.
     *
     * @return the value, never null
     */
    public CurrentPeriod currentPeriod() {
        return Utils.required(currentPeriod, "current_period");
    }

    /**
     * Values of the tenant's subscription properties, by key.
     *
     * @return the value, never null
     */
    public Map<String, Object> customProperties() {
        return Utils.required(customProperties, "custom_properties");
    }

    /**
     * The customer billed.
     *
     * @return the value, never null
     */
    public CustomerRef customer() {
        return Utils.required(customer, "customer");
    }

    /**
     * Its start, end, billing start, activation and ending.
     *
     * @return the value, never null
     */
    public Dates dates() {
        return Utils.required(dates, "dates");
    }

    /**
     * The integrator's own id, unique per tenant; paths take it in place of the id.
     *
     * @return the value, empty when unset
     */
    public Optional<String> externalId() {
        return Optional.ofNullable(externalId);
    }

    /**
     * What the offers applied to it give: each grant with its window, where it came from and what
     * it wrote.
     *
     * @return the value, never null
     */
    public List<SubscriptionGrant> grants() {
        return Utils.required(grants, "grants");
    }

    /**
     * The subscription's id, <code>sub_…</code>.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * How it is invoiced.
     *
     * @return the value, never null
     */
    public Invoicing invoicing() {
        return Utils.required(invoicing, "invoicing");
    }

    /**
     * Monthly recurring revenue, tax excluded.
     *
     * @return the value, never null
     */
    public Money mrr() {
        return Utils.required(mrr, "mrr");
    }

    /**
     * How its invoices are paid; absent: as its invoicing entity offers.
     *
     * @return the value, empty when unset
     */
    public Optional<PaymentMethods> paymentMethods() {
        return Optional.ofNullable(paymentMethods);
    }

    /**
     * The plan, with the version and option it is on.
     *
     * @return the value, never null
     */
    public PlanRef plan() {
        return Utils.required(plan, "plan");
    }

    /**
     * The stored resource it is for (a workspace, a project), fixed once active: it bills the
     * metrics attributed to that resource's type, for the events carrying its key value. Absent:
     * the whole customer.
     *
     * @return the value, empty when unset
     */
    public Optional<ResourceRef> resource() {
        return Optional.ofNullable(resource);
    }

    /**
     * Where it is in its life.
     *
     * @return the value, never null
     */
    public SubscriptionStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * Its prices are quoted tax included (its plan version's, when it was created).
     *
     * @return the value, never null
     */
    public Boolean taxInclusive() {
        return Utils.required(taxInclusive, "tax_inclusive");
    }

    /**
     * Its trial; absent when it has none.
     *
     * @return the value, empty when unset
     */
    public Optional<SubscriptionTrial> trial() {
        return Optional.ofNullable(trial);
    }

    /**
     * When it, or anything read of it, last changed.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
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
        SubscriptionSummary that = (SubscriptionSummary) o;
        return Objects.equals(activation, that.activation)
                && Objects.equals(billingDayAnchor, that.billingDayAnchor)
                && Objects.equals(cadence, that.cadence)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(currency, that.currency)
                && Objects.equals(currencyProvisional, that.currencyProvisional)
                && Objects.equals(currentPeriod, that.currentPeriod)
                && Objects.equals(customProperties, that.customProperties)
                && Objects.equals(customer, that.customer)
                && Objects.equals(dates, that.dates)
                && Objects.equals(externalId, that.externalId)
                && Objects.equals(grants, that.grants)
                && Objects.equals(id, that.id)
                && Objects.equals(invoicing, that.invoicing)
                && Objects.equals(mrr, that.mrr)
                && Objects.equals(paymentMethods, that.paymentMethods)
                && Objects.equals(plan, that.plan)
                && Objects.equals(resource, that.resource)
                && Objects.equals(status, that.status)
                && Objects.equals(taxInclusive, that.taxInclusive)
                && Objects.equals(trial, that.trial)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                activation,
                billingDayAnchor,
                cadence,
                createdAt,
                currency,
                currencyProvisional,
                currentPeriod,
                customProperties,
                customer,
                dates,
                externalId,
                grants,
                id,
                invoicing,
                mrr,
                paymentMethods,
                plan,
                resource,
                status,
                taxInclusive,
                trial,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SubscriptionSummary{"
                + "activation="
                + activation
                + ", billingDayAnchor="
                + billingDayAnchor
                + ", cadence="
                + cadence
                + ", createdAt="
                + createdAt
                + ", currency="
                + currency
                + ", currencyProvisional="
                + currencyProvisional
                + ", currentPeriod="
                + currentPeriod
                + ", customProperties="
                + customProperties
                + ", customer="
                + customer
                + ", dates="
                + dates
                + ", externalId="
                + externalId
                + ", grants="
                + grants
                + ", id="
                + id
                + ", invoicing="
                + invoicing
                + ", mrr="
                + mrr
                + ", paymentMethods="
                + paymentMethods
                + ", plan="
                + plan
                + ", resource="
                + resource
                + ", status="
                + status
                + ", taxInclusive="
                + taxInclusive
                + ", trial="
                + trial
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SubscriptionSummary}. */
    public static final class Builder {
        private Activation activation;
        private Integer billingDayAnchor;
        private Cadence cadence;
        private OffsetDateTime createdAt;
        private String currency;
        private Boolean currencyProvisional;
        private CurrentPeriod currentPeriod;
        private Map<String, Object> customProperties;
        private CustomerRef customer;
        private Dates dates;
        private String externalId;
        private List<SubscriptionGrant> grants;
        private String id;
        private Invoicing invoicing;
        private Money mrr;
        private PaymentMethods paymentMethods;
        private PlanRef plan;
        private ResourceRef resource;
        private SubscriptionStatus status;
        private Boolean taxInclusive;
        private SubscriptionTrial trial;
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * What starts it.
         *
         * @param activation the value
         * @return this builder
         */
        public Builder activation(Activation activation) {
            this.activation = activation;
            return this;
        }

        /**
         * What starts it.
         *
         * @param activation the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder activation(String activation) {
            return activation(Activation.of(activation));
        }

        /**
         * The day of the month its periods start on, 1 to 31 (a shorter month starts its period on
         * its last day).
         *
         * @param billingDayAnchor the value
         * @return this builder
         */
        public Builder billingDayAnchor(Integer billingDayAnchor) {
            this.billingDayAnchor = billingDayAnchor;
            return this;
        }

        /**
         * How often it renews.
         *
         * @param cadence the value
         * @return this builder
         */
        public Builder cadence(Cadence cadence) {
            this.cadence = cadence;
            return this;
        }

        /**
         * How often it renews.
         *
         * @param cadence the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder cadence(String cadence) {
            return cadence(Cadence.of(cadence));
        }

        /**
         * When it was created.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * What it is billed in (ISO 4217). A subscription billing nothing follows its customer's
         * currency until it bills (<code>currency_provisional</code>).
         *
         * @param currency the value
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * Its currency follows its customer's: it bills nothing yet, and the first money it bills
         * fixes it (ADR-0028).
         *
         * @param currencyProvisional the value
         * @return this builder
         */
        public Builder currencyProvisional(Boolean currencyProvisional) {
            this.currencyProvisional = currencyProvisional;
            return this;
        }

        /**
         * The billing period it is in.
         *
         * @param currentPeriod the value
         * @return this builder
         */
        public Builder currentPeriod(CurrentPeriod currentPeriod) {
            this.currentPeriod = currentPeriod;
            return this;
        }

        /**
         * Values of the tenant's subscription properties, by key.
         *
         * @param customProperties the value
         * @return this builder
         */
        public Builder customProperties(Map<String, Object> customProperties) {
            this.customProperties = Utils.mutableMap(customProperties);
            return this;
        }

        /**
         * Puts an entry in {@code custom_properties}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putCustomPropertiesItem(String key, Object item) {
            if (this.customProperties == null) {
                this.customProperties = new LinkedHashMap<>();
            }
            this.customProperties.put(key, item);
            return this;
        }

        /**
         * The customer billed.
         *
         * @param customer the value
         * @return this builder
         */
        public Builder customer(CustomerRef customer) {
            this.customer = customer;
            return this;
        }

        /**
         * Its start, end, billing start, activation and ending.
         *
         * @param dates the value
         * @return this builder
         */
        public Builder dates(Dates dates) {
            this.dates = dates;
            return this;
        }

        /**
         * The integrator's own id, unique per tenant; paths take it in place of the id.
         *
         * @param externalId the value
         * @return this builder
         */
        public Builder externalId(String externalId) {
            this.externalId = externalId;
            return this;
        }

        /**
         * What the offers applied to it give: each grant with its window, where it came from and
         * what it wrote.
         *
         * @param grants the value
         * @return this builder
         */
        public Builder grants(List<SubscriptionGrant> grants) {
            this.grants = Utils.mutableList(grants);
            return this;
        }

        /**
         * Adds an item to {@code grants}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addGrantsItem(SubscriptionGrant item) {
            if (this.grants == null) {
                this.grants = new ArrayList<>();
            }
            this.grants.add(item);
            return this;
        }

        /**
         * The subscription's id, <code>sub_…</code>.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * How it is invoiced.
         *
         * @param invoicing the value
         * @return this builder
         */
        public Builder invoicing(Invoicing invoicing) {
            this.invoicing = invoicing;
            return this;
        }

        /**
         * Monthly recurring revenue, tax excluded.
         *
         * @param mrr the value
         * @return this builder
         */
        public Builder mrr(Money mrr) {
            this.mrr = mrr;
            return this;
        }

        /**
         * How its invoices are paid; absent: as its invoicing entity offers.
         *
         * @param paymentMethods the value
         * @return this builder
         */
        public Builder paymentMethods(PaymentMethods paymentMethods) {
            this.paymentMethods = paymentMethods;
            return this;
        }

        /**
         * The plan, with the version and option it is on.
         *
         * @param plan the value
         * @return this builder
         */
        public Builder plan(PlanRef plan) {
            this.plan = plan;
            return this;
        }

        /**
         * The stored resource it is for (a workspace, a project), fixed once active: it bills the
         * metrics attributed to that resource's type, for the events carrying its key value.
         * Absent: the whole customer.
         *
         * @param resource the value
         * @return this builder
         */
        public Builder resource(ResourceRef resource) {
            this.resource = resource;
            return this;
        }

        /**
         * Where it is in its life.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(SubscriptionStatus status) {
            this.status = status;
            return this;
        }

        /**
         * Where it is in its life.
         *
         * @param status the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder status(String status) {
            return status(SubscriptionStatus.of(status));
        }

        /**
         * Its prices are quoted tax included (its plan version's, when it was created).
         *
         * @param taxInclusive the value
         * @return this builder
         */
        public Builder taxInclusive(Boolean taxInclusive) {
            this.taxInclusive = taxInclusive;
            return this;
        }

        /**
         * Its trial; absent when it has none.
         *
         * @param trial the value
         * @return this builder
         */
        public Builder trial(SubscriptionTrial trial) {
            this.trial = trial;
            return this;
        }

        /**
         * When it, or anything read of it, last changed.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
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
         * The {@code SubscriptionSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SubscriptionSummary build() {
            Utils.checkRequired(activation, "activation");
            Utils.checkRequired(billingDayAnchor, "billing_day_anchor");
            Utils.checkRequired(cadence, "cadence");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(currency, "currency");
            Utils.checkRequired(currencyProvisional, "currency_provisional");
            Utils.checkRequired(currentPeriod, "current_period");
            Utils.checkRequired(customProperties, "custom_properties");
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(dates, "dates");
            Utils.checkRequired(grants, "grants");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(invoicing, "invoicing");
            Utils.checkRequired(mrr, "mrr");
            Utils.checkRequired(plan, "plan");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(taxInclusive, "tax_inclusive");
            Utils.checkRequired(updatedAt, "updated_at");
            return new SubscriptionSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code SubscriptionSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static SubscriptionSummary fromJson(String json) {
        return Utils.parse(json, SubscriptionSummary.class);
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
