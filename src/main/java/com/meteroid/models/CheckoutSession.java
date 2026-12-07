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
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A hosted checkout: the customer pays on <code>url</code>, which creates (or changes) the
 * subscription. The quantities, levels and charges asked are the page's and the subscription's, not
 * read back here; a list item carries no <code>url</code> (read it on the session).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CheckoutSession {
    @JsonProperty("add_ons")
    private List<CheckoutAddOn> addOns;

    @JsonProperty("after_trial")
    private AfterTrial afterTrial;

    @JsonProperty("billing_day_anchor")
    private Integer billingDayAnchor;

    @JsonProperty("cancel_url")
    private String cancelUrl;

    @JsonProperty("completed_at")
    private OffsetDateTime completedAt;

    @JsonProperty("coupons")
    private List<CouponRef> coupons;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("customer")
    private CustomerRef customer;

    @JsonProperty("end_date")
    private LocalDate endDate;

    @JsonProperty("expires_at")
    private OffsetDateTime expiresAt;

    @JsonProperty("id")
    private String id;

    @JsonProperty("invoicing")
    private CheckoutInvoicing invoicing;

    @JsonProperty("metadata")
    private Map<String, Object> metadata;

    @JsonProperty("metrics_not_attributed")
    private List<String> metricsNotAttributed;

    @JsonProperty("offer")
    private SubscriptionOfferInput offer;

    @JsonProperty("plan")
    private PlanRef plan;

    @JsonProperty("resource")
    private ResourceRef resource;

    @JsonProperty("start_date")
    private LocalDate startDate;

    @JsonProperty("status")
    private CheckoutStatus status;

    @JsonProperty("subscription")
    private SubscriptionRef subscription;

    @JsonProperty("success_url")
    private String successUrl;

    @JsonProperty("trial")
    private SubscriptionTrialInput trial;

    @JsonProperty("type")
    private CheckoutKind type;

    @JsonProperty("url")
    private String url;

    @JsonProperty("warnings")
    private List<String> warnings;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CheckoutSession() {}

    private CheckoutSession(Builder builder) {
        this.addOns = Utils.copyList(builder.addOns);
        this.afterTrial = builder.afterTrial;
        this.billingDayAnchor = builder.billingDayAnchor;
        this.cancelUrl = builder.cancelUrl;
        this.completedAt = builder.completedAt;
        this.coupons = Utils.copyList(builder.coupons);
        this.createdAt = builder.createdAt;
        this.customer = builder.customer;
        this.endDate = builder.endDate;
        this.expiresAt = builder.expiresAt;
        this.id = builder.id;
        this.invoicing = builder.invoicing;
        this.metadata = Utils.copyMap(builder.metadata);
        this.metricsNotAttributed = Utils.copyList(builder.metricsNotAttributed);
        this.offer = builder.offer;
        this.plan = builder.plan;
        this.resource = builder.resource;
        this.startDate = builder.startDate;
        this.status = builder.status;
        this.subscription = builder.subscription;
        this.successUrl = builder.successUrl;
        this.trial = builder.trial;
        this.type = builder.type;
        this.url = builder.url;
        this.warnings = Utils.copyList(builder.warnings);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CheckoutSession}.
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
        builder.addOns = Utils.mutableList(addOns);
        builder.afterTrial = afterTrial;
        builder.billingDayAnchor = billingDayAnchor;
        builder.cancelUrl = cancelUrl;
        builder.completedAt = completedAt;
        builder.coupons = Utils.mutableList(coupons);
        builder.createdAt = createdAt;
        builder.customer = customer;
        builder.endDate = endDate;
        builder.expiresAt = expiresAt;
        builder.id = id;
        builder.invoicing = invoicing;
        builder.metadata = Utils.mutableMap(metadata);
        builder.metricsNotAttributed = Utils.mutableList(metricsNotAttributed);
        builder.offer = offer;
        builder.plan = plan;
        builder.resource = resource;
        builder.startDate = startDate;
        builder.status = status;
        builder.subscription = subscription;
        builder.successUrl = successUrl;
        builder.trial = trial;
        builder.type = type;
        builder.url = url;
        builder.warnings = Utils.mutableList(warnings);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The add-ons bought with it.
     *
     * @return the value, never null
     */
    public List<CheckoutAddOn> addOns() {
        return Utils.required(addOns, "add_ons");
    }

    /**
     * What the subscription bills each period once its trial ends; read on a single session with a
     * trial.
     *
     * @return the value, empty when unset
     */
    public Optional<AfterTrial> afterTrial() {
        return Optional.ofNullable(afterTrial);
    }

    /**
     * The day of the month periods start on; the start date's when absent.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> billingDayAnchor() {
        return Optional.ofNullable(billingDayAnchor);
    }

    /**
     * Where the customer may leave to without paying.
     *
     * @return the value, empty when unset
     */
    public Optional<String> cancelUrl() {
        return Optional.ofNullable(cancelUrl);
    }

    /**
     * When it was paid.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> completedAt() {
        return Optional.ofNullable(completedAt);
    }

    /**
     * A coupon deleted since the session was created is left out.
     *
     * @return the value, never null
     */
    public List<CouponRef> coupons() {
        return Utils.required(coupons, "coupons");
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
     * The customer checking out.
     *
     * @return the value, never null
     */
    public CustomerRef customer() {
        return Utils.required(customer, "customer");
    }

    /**
     * The day the subscription stops renewing; it renews until cancelled when absent.
     *
     * @return the value, empty when unset
     */
    public Optional<LocalDate> endDate() {
        return Optional.ofNullable(endDate);
    }

    /**
     * Absent: it never expires.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> expiresAt() {
        return Optional.ofNullable(expiresAt);
    }

    /**
     * The session's id.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The invoicing terms of the subscription it creates.
     *
     * @return the value, never null
     */
    public CheckoutInvoicing invoicing() {
        return Utils.required(invoicing, "invoicing");
    }

    /**
     * The integrator's own key-value data, as sent.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, Object>> metadata() {
        return Optional.ofNullable(metadata);
    }

    /**
     * With <code>metric_not_attributed</code>: the codes of the metrics it prices that are not
     * attributed to its resource's type, so its subscription would bill none of their usage.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> metricsNotAttributed() {
        return Optional.ofNullable(metricsNotAttributed);
    }

    /**
     * What the subscription it creates is given beside its plan, as asked; absent when left out
     * (the plan's start offer, nothing when the customer already had it).
     *
     * @return the value, empty when unset
     */
    public Optional<SubscriptionOfferInput> offer() {
        return Optional.ofNullable(offer);
    }

    /**
     * The plan bought, with its version and option.
     *
     * @return the value, never null
     */
    public PlanRef plan() {
        return Utils.required(plan, "plan");
    }

    /**
     * The resource the subscription is for; none: the whole customer.
     *
     * @return the value, empty when unset
     */
    public Optional<ResourceRef> resource() {
        return Optional.ofNullable(resource);
    }

    /**
     * When billing starts; the day it is paid when absent.
     *
     * @return the value, empty when unset
     */
    public Optional<LocalDate> startDate() {
        return Optional.ofNullable(startDate);
    }

    /**
     * Where it stands.
     *
     * @return the value, never null
     */
    public CheckoutStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * The subscription created (or changed) by the checkout.
     *
     * @return the value, empty when unset
     */
    public Optional<SubscriptionRef> subscription() {
        return Optional.ofNullable(subscription);
    }

    /**
     * Where the customer is sent once paid, <code>checkout_session_id</code> appended.
     *
     * @return the value, empty when unset
     */
    public Optional<String> successUrl() {
        return Optional.ofNullable(successUrl);
    }

    /**
     * The trial the subscription it creates asks for, as sent, its plans by code; absent when left
     * out (the chosen offer's).
     *
     * @return the value, empty when unset
     */
    public Optional<SubscriptionTrialInput> trial() {
        return Optional.ofNullable(trial);
    }

    /**
     * What it buys.
     *
     * @return the value, never null
     */
    public CheckoutKind type() {
        return Utils.required(type, "type");
    }

    /**
     * The hosted page, while the customer can pay.
     *
     * @return the value, empty when unset
     */
    public Optional<String> url() {
        return Optional.ofNullable(url);
    }

    /**
     * On creation, what its subscription would be accepted with: <code>plan_sold_for_mismatch
     * </code> (the plan is sold for another target), <code>metric_not_attributed</code> (its
     * resource would never bill some metrics it prices).
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> warnings() {
        return Optional.ofNullable(warnings);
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
        CheckoutSession that = (CheckoutSession) o;
        return Objects.equals(addOns, that.addOns)
                && Objects.equals(afterTrial, that.afterTrial)
                && Objects.equals(billingDayAnchor, that.billingDayAnchor)
                && Objects.equals(cancelUrl, that.cancelUrl)
                && Objects.equals(completedAt, that.completedAt)
                && Objects.equals(coupons, that.coupons)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(customer, that.customer)
                && Objects.equals(endDate, that.endDate)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(id, that.id)
                && Objects.equals(invoicing, that.invoicing)
                && Objects.equals(metadata, that.metadata)
                && Objects.equals(metricsNotAttributed, that.metricsNotAttributed)
                && Objects.equals(offer, that.offer)
                && Objects.equals(plan, that.plan)
                && Objects.equals(resource, that.resource)
                && Objects.equals(startDate, that.startDate)
                && Objects.equals(status, that.status)
                && Objects.equals(subscription, that.subscription)
                && Objects.equals(successUrl, that.successUrl)
                && Objects.equals(trial, that.trial)
                && Objects.equals(type, that.type)
                && Objects.equals(url, that.url)
                && Objects.equals(warnings, that.warnings)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                addOns,
                afterTrial,
                billingDayAnchor,
                cancelUrl,
                completedAt,
                coupons,
                createdAt,
                customer,
                endDate,
                expiresAt,
                id,
                invoicing,
                metadata,
                metricsNotAttributed,
                offer,
                plan,
                resource,
                startDate,
                status,
                subscription,
                successUrl,
                trial,
                type,
                url,
                warnings,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CheckoutSession{"
                + "addOns="
                + addOns
                + ", afterTrial="
                + afterTrial
                + ", billingDayAnchor="
                + billingDayAnchor
                + ", cancelUrl="
                + cancelUrl
                + ", completedAt="
                + completedAt
                + ", coupons="
                + coupons
                + ", createdAt="
                + createdAt
                + ", customer="
                + customer
                + ", endDate="
                + endDate
                + ", expiresAt="
                + expiresAt
                + ", id="
                + id
                + ", invoicing="
                + invoicing
                + ", metadata="
                + metadata
                + ", metricsNotAttributed="
                + metricsNotAttributed
                + ", offer="
                + offer
                + ", plan="
                + plan
                + ", resource="
                + resource
                + ", startDate="
                + startDate
                + ", status="
                + status
                + ", subscription="
                + subscription
                + ", successUrl="
                + successUrl
                + ", trial="
                + trial
                + ", type="
                + type
                + ", url="
                + url
                + ", warnings="
                + warnings
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CheckoutSession}. */
    public static final class Builder {
        private List<CheckoutAddOn> addOns;
        private AfterTrial afterTrial;
        private Integer billingDayAnchor;
        private String cancelUrl;
        private OffsetDateTime completedAt;
        private List<CouponRef> coupons;
        private OffsetDateTime createdAt;
        private CustomerRef customer;
        private LocalDate endDate;
        private OffsetDateTime expiresAt;
        private String id;
        private CheckoutInvoicing invoicing;
        private Map<String, Object> metadata;
        private List<String> metricsNotAttributed;
        private SubscriptionOfferInput offer;
        private PlanRef plan;
        private ResourceRef resource;
        private LocalDate startDate;
        private CheckoutStatus status;
        private SubscriptionRef subscription;
        private String successUrl;
        private SubscriptionTrialInput trial;
        private CheckoutKind type;
        private String url;
        private List<String> warnings;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The add-ons bought with it.
         *
         * @param addOns the value
         * @return this builder
         */
        public Builder addOns(List<CheckoutAddOn> addOns) {
            this.addOns = Utils.mutableList(addOns);
            return this;
        }

        /**
         * Adds an item to {@code add_ons}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAddOnsItem(CheckoutAddOn item) {
            if (this.addOns == null) {
                this.addOns = new ArrayList<>();
            }
            this.addOns.add(item);
            return this;
        }

        /**
         * What the subscription bills each period once its trial ends; read on a single session
         * with a trial.
         *
         * @param afterTrial the value
         * @return this builder
         */
        public Builder afterTrial(AfterTrial afterTrial) {
            this.afterTrial = afterTrial;
            return this;
        }

        /**
         * The day of the month periods start on; the start date's when absent.
         *
         * @param billingDayAnchor the value
         * @return this builder
         */
        public Builder billingDayAnchor(Integer billingDayAnchor) {
            this.billingDayAnchor = billingDayAnchor;
            return this;
        }

        /**
         * Where the customer may leave to without paying.
         *
         * @param cancelUrl the value
         * @return this builder
         */
        public Builder cancelUrl(String cancelUrl) {
            this.cancelUrl = cancelUrl;
            return this;
        }

        /**
         * When it was paid.
         *
         * @param completedAt the value
         * @return this builder
         */
        public Builder completedAt(OffsetDateTime completedAt) {
            this.completedAt = completedAt;
            return this;
        }

        /**
         * A coupon deleted since the session was created is left out.
         *
         * @param coupons the value
         * @return this builder
         */
        public Builder coupons(List<CouponRef> coupons) {
            this.coupons = Utils.mutableList(coupons);
            return this;
        }

        /**
         * Adds an item to {@code coupons}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCouponsItem(CouponRef item) {
            if (this.coupons == null) {
                this.coupons = new ArrayList<>();
            }
            this.coupons.add(item);
            return this;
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
         * The customer checking out.
         *
         * @param customer the value
         * @return this builder
         */
        public Builder customer(CustomerRef customer) {
            this.customer = customer;
            return this;
        }

        /**
         * The day the subscription stops renewing; it renews until cancelled when absent.
         *
         * @param endDate the value
         * @return this builder
         */
        public Builder endDate(LocalDate endDate) {
            this.endDate = endDate;
            return this;
        }

        /**
         * Absent: it never expires.
         *
         * @param expiresAt the value
         * @return this builder
         */
        public Builder expiresAt(OffsetDateTime expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }

        /**
         * The session's id.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The invoicing terms of the subscription it creates.
         *
         * @param invoicing the value
         * @return this builder
         */
        public Builder invoicing(CheckoutInvoicing invoicing) {
            this.invoicing = invoicing;
            return this;
        }

        /**
         * The integrator's own key-value data, as sent.
         *
         * @param metadata the value
         * @return this builder
         */
        public Builder metadata(Map<String, Object> metadata) {
            this.metadata = Utils.mutableMap(metadata);
            return this;
        }

        /**
         * Puts an entry in {@code metadata}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putMetadataItem(String key, Object item) {
            if (this.metadata == null) {
                this.metadata = new LinkedHashMap<>();
            }
            this.metadata.put(key, item);
            return this;
        }

        /**
         * With <code>metric_not_attributed</code>: the codes of the metrics it prices that are not
         * attributed to its resource's type, so its subscription would bill none of their usage.
         *
         * @param metricsNotAttributed the value
         * @return this builder
         */
        public Builder metricsNotAttributed(List<String> metricsNotAttributed) {
            this.metricsNotAttributed = Utils.mutableList(metricsNotAttributed);
            return this;
        }

        /**
         * Adds an item to {@code metrics_not_attributed}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addMetricsNotAttributedItem(String item) {
            if (this.metricsNotAttributed == null) {
                this.metricsNotAttributed = new ArrayList<>();
            }
            this.metricsNotAttributed.add(item);
            return this;
        }

        /**
         * What the subscription it creates is given beside its plan, as asked; absent when left out
         * (the plan's start offer, nothing when the customer already had it).
         *
         * @param offer the value
         * @return this builder
         */
        public Builder offer(SubscriptionOfferInput offer) {
            this.offer = offer;
            return this;
        }

        /**
         * The plan bought, with its version and option.
         *
         * @param plan the value
         * @return this builder
         */
        public Builder plan(PlanRef plan) {
            this.plan = plan;
            return this;
        }

        /**
         * The resource the subscription is for; none: the whole customer.
         *
         * @param resource the value
         * @return this builder
         */
        public Builder resource(ResourceRef resource) {
            this.resource = resource;
            return this;
        }

        /**
         * When billing starts; the day it is paid when absent.
         *
         * @param startDate the value
         * @return this builder
         */
        public Builder startDate(LocalDate startDate) {
            this.startDate = startDate;
            return this;
        }

        /**
         * Where it stands.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(CheckoutStatus status) {
            this.status = status;
            return this;
        }

        /**
         * Where it stands.
         *
         * @param status the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder status(String status) {
            return status(CheckoutStatus.of(status));
        }

        /**
         * The subscription created (or changed) by the checkout.
         *
         * @param subscription the value
         * @return this builder
         */
        public Builder subscription(SubscriptionRef subscription) {
            this.subscription = subscription;
            return this;
        }

        /**
         * Where the customer is sent once paid, <code>checkout_session_id</code> appended.
         *
         * @param successUrl the value
         * @return this builder
         */
        public Builder successUrl(String successUrl) {
            this.successUrl = successUrl;
            return this;
        }

        /**
         * The trial the subscription it creates asks for, as sent, its plans by code; absent when
         * left out (the chosen offer's).
         *
         * @param trial the value
         * @return this builder
         */
        public Builder trial(SubscriptionTrialInput trial) {
            this.trial = trial;
            return this;
        }

        /**
         * What it buys.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(CheckoutKind type) {
            this.type = type;
            return this;
        }

        /**
         * What it buys.
         *
         * @param type the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder type(String type) {
            return type(CheckoutKind.of(type));
        }

        /**
         * The hosted page, while the customer can pay.
         *
         * @param url the value
         * @return this builder
         */
        public Builder url(String url) {
            this.url = url;
            return this;
        }

        /**
         * On creation, what its subscription would be accepted with: <code>plan_sold_for_mismatch
         * </code> (the plan is sold for another target), <code>metric_not_attributed</code> (its
         * resource would never bill some metrics it prices).
         *
         * @param warnings the value
         * @return this builder
         */
        public Builder warnings(List<String> warnings) {
            this.warnings = Utils.mutableList(warnings);
            return this;
        }

        /**
         * Adds an item to {@code warnings}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addWarningsItem(String item) {
            if (this.warnings == null) {
                this.warnings = new ArrayList<>();
            }
            this.warnings.add(item);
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
         * The {@code CheckoutSession}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CheckoutSession build() {
            Utils.checkRequired(addOns, "add_ons");
            Utils.checkRequired(coupons, "coupons");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(invoicing, "invoicing");
            Utils.checkRequired(plan, "plan");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(type, "type");
            return new CheckoutSession(this);
        }
    }

    /**
     * Parse {@code json} as {@code CheckoutSession}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CheckoutSession fromJson(String json) {
        return Utils.parse(json, CheckoutSession.class);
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
