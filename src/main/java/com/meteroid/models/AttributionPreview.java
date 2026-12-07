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

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Where the last 7 days of the metric's usage would go, summed over up to 20 customers with
 * subscriptions for a resource (<code>sampled</code> when there are more): what each side's
 * subscriptions bill, each reading the metric's aggregation over its own events.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AttributionPreview {
    @JsonProperty("additive")
    private Boolean additive;

    @JsonProperty("customer_subscriptions")
    private BigDecimal customerSubscriptions;

    @JsonProperty("draft_invoices")
    private Integer draftInvoices;

    @JsonProperty("from")
    private OffsetDateTime from;

    @JsonProperty("not_billed")
    private BigDecimal notBilled;

    @JsonProperty("resource_subscriptions")
    private BigDecimal resourceSubscriptions;

    @JsonProperty("sampled")
    private Boolean sampled;

    @JsonProperty("sampled_customers")
    private Integer sampledCustomers;

    @JsonProperty("until")
    private OffsetDateTime until;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AttributionPreview() {}

    private AttributionPreview(Builder builder) {
        this.additive = builder.additive;
        this.customerSubscriptions = builder.customerSubscriptions;
        this.draftInvoices = builder.draftInvoices;
        this.from = builder.from;
        this.notBilled = builder.notBilled;
        this.resourceSubscriptions = builder.resourceSubscriptions;
        this.sampled = builder.sampled;
        this.sampledCustomers = builder.sampledCustomers;
        this.until = builder.until;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AttributionPreview}.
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
        builder.additive = additive;
        builder.customerSubscriptions = customerSubscriptions;
        builder.draftInvoices = draftInvoices;
        builder.from = from;
        builder.notBilled = notBilled;
        builder.resourceSubscriptions = resourceSubscriptions;
        builder.sampled = sampled;
        builder.sampledCustomers = sampledCustomers;
        builder.until = until;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The three quantities add up to the usage (a sum or count metric) and split it in shares.
     * False for latest, max, min, mean and distinct count: each is what its subscriptions bill, and
     * they don't add up to the usage.
     *
     * @return the value, never null
     */
    public Boolean additive() {
        return Utils.required(additive, "additive");
    }

    /**
     * Billed by the customer's own subscriptions.
     *
     * @return the value, never null
     */
    public BigDecimal customerSubscriptions() {
        return Utils.required(customerSubscriptions, "customer_subscriptions");
    }

    /**
     * The draft invoices the change recomputes.
     *
     * @return the value, never null
     */
    public Integer draftInvoices() {
        return Utils.required(draftInvoices, "draft_invoices");
    }

    /**
     * The {@code from} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime from() {
        return Utils.required(from, "from");
    }

    /**
     * Billed by no subscription.
     *
     * @return the value, never null
     */
    public BigDecimal notBilled() {
        return Utils.required(notBilled, "not_billed");
    }

    /**
     * Billed by subscriptions for a resource.
     *
     * @return the value, never null
     */
    public BigDecimal resourceSubscriptions() {
        return Utils.required(resourceSubscriptions, "resource_subscriptions");
    }

    /**
     * The {@code sampled} property.
     *
     * @return the value, never null
     */
    public Boolean sampled() {
        return Utils.required(sampled, "sampled");
    }

    /**
     * The {@code sampled_customers} property.
     *
     * @return the value, never null
     */
    public Integer sampledCustomers() {
        return Utils.required(sampledCustomers, "sampled_customers");
    }

    /**
     * The {@code until} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime until() {
        return Utils.required(until, "until");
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
        AttributionPreview that = (AttributionPreview) o;
        return Objects.equals(additive, that.additive)
                && Objects.equals(customerSubscriptions, that.customerSubscriptions)
                && Objects.equals(draftInvoices, that.draftInvoices)
                && Objects.equals(from, that.from)
                && Objects.equals(notBilled, that.notBilled)
                && Objects.equals(resourceSubscriptions, that.resourceSubscriptions)
                && Objects.equals(sampled, that.sampled)
                && Objects.equals(sampledCustomers, that.sampledCustomers)
                && Objects.equals(until, that.until)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                additive,
                customerSubscriptions,
                draftInvoices,
                from,
                notBilled,
                resourceSubscriptions,
                sampled,
                sampledCustomers,
                until,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AttributionPreview{"
                + "additive="
                + additive
                + ", customerSubscriptions="
                + customerSubscriptions
                + ", draftInvoices="
                + draftInvoices
                + ", from="
                + from
                + ", notBilled="
                + notBilled
                + ", resourceSubscriptions="
                + resourceSubscriptions
                + ", sampled="
                + sampled
                + ", sampledCustomers="
                + sampledCustomers
                + ", until="
                + until
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AttributionPreview}. */
    public static final class Builder {
        private Boolean additive;
        private BigDecimal customerSubscriptions;
        private Integer draftInvoices;
        private OffsetDateTime from;
        private BigDecimal notBilled;
        private BigDecimal resourceSubscriptions;
        private Boolean sampled;
        private Integer sampledCustomers;
        private OffsetDateTime until;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The three quantities add up to the usage (a sum or count metric) and split it in shares.
         * False for latest, max, min, mean and distinct count: each is what its subscriptions bill,
         * and they don't add up to the usage.
         *
         * @param additive the value
         * @return this builder
         */
        public Builder additive(Boolean additive) {
            this.additive = additive;
            return this;
        }

        /**
         * Billed by the customer's own subscriptions.
         *
         * @param customerSubscriptions the value
         * @return this builder
         */
        public Builder customerSubscriptions(BigDecimal customerSubscriptions) {
            this.customerSubscriptions = customerSubscriptions;
            return this;
        }

        /**
         * The draft invoices the change recomputes.
         *
         * @param draftInvoices the value
         * @return this builder
         */
        public Builder draftInvoices(Integer draftInvoices) {
            this.draftInvoices = draftInvoices;
            return this;
        }

        /**
         * The {@code from} property.
         *
         * @param from the value
         * @return this builder
         */
        public Builder from(OffsetDateTime from) {
            this.from = from;
            return this;
        }

        /**
         * Billed by no subscription.
         *
         * @param notBilled the value
         * @return this builder
         */
        public Builder notBilled(BigDecimal notBilled) {
            this.notBilled = notBilled;
            return this;
        }

        /**
         * Billed by subscriptions for a resource.
         *
         * @param resourceSubscriptions the value
         * @return this builder
         */
        public Builder resourceSubscriptions(BigDecimal resourceSubscriptions) {
            this.resourceSubscriptions = resourceSubscriptions;
            return this;
        }

        /**
         * The {@code sampled} property.
         *
         * @param sampled the value
         * @return this builder
         */
        public Builder sampled(Boolean sampled) {
            this.sampled = sampled;
            return this;
        }

        /**
         * The {@code sampled_customers} property.
         *
         * @param sampledCustomers the value
         * @return this builder
         */
        public Builder sampledCustomers(Integer sampledCustomers) {
            this.sampledCustomers = sampledCustomers;
            return this;
        }

        /**
         * The {@code until} property.
         *
         * @param until the value
         * @return this builder
         */
        public Builder until(OffsetDateTime until) {
            this.until = until;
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
         * The {@code AttributionPreview}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AttributionPreview build() {
            Utils.checkRequired(additive, "additive");
            Utils.checkRequired(customerSubscriptions, "customer_subscriptions");
            Utils.checkRequired(draftInvoices, "draft_invoices");
            Utils.checkRequired(from, "from");
            Utils.checkRequired(notBilled, "not_billed");
            Utils.checkRequired(resourceSubscriptions, "resource_subscriptions");
            Utils.checkRequired(sampled, "sampled");
            Utils.checkRequired(sampledCustomers, "sampled_customers");
            Utils.checkRequired(until, "until");
            return new AttributionPreview(this);
        }
    }

    /**
     * Parse {@code json} as {@code AttributionPreview}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static AttributionPreview fromJson(String json) {
        return Utils.parse(json, AttributionPreview.class);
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
