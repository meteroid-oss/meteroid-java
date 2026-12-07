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
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A subscription reached a notice checkpoint before it renews, its term ends or it cancels (<code>
 * subscription.renewal_upcoming</code>, R-157).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RenewalUpcomingEventData {
    @JsonProperty("customer")
    private CustomerRef customer;

    @JsonProperty("days_before")
    private Integer daysBefore;

    @JsonProperty("mode")
    private RenewalMode mode;

    @JsonProperty("mrr")
    private Money mrr;

    @JsonProperty("notified_at")
    private OffsetDateTime notifiedAt;

    @JsonProperty("opt_out_deadline")
    private LocalDate optOutDeadline;

    @JsonProperty("renewal_date")
    private LocalDate renewalDate;

    @JsonProperty("source")
    private RenewalSource source;

    @JsonProperty("subscription")
    private Subscription subscription;

    @JsonProperty("term")
    private RenewalTerm term;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RenewalUpcomingEventData() {}

    private RenewalUpcomingEventData(Builder builder) {
        this.customer = builder.customer;
        this.daysBefore = builder.daysBefore;
        this.mode = builder.mode;
        this.mrr = builder.mrr;
        this.notifiedAt = builder.notifiedAt;
        this.optOutDeadline = builder.optOutDeadline;
        this.renewalDate = builder.renewalDate;
        this.source = builder.source;
        this.subscription = builder.subscription;
        this.term = builder.term;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RenewalUpcomingEventData}.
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
        builder.customer = customer;
        builder.daysBefore = daysBefore;
        builder.mode = mode;
        builder.mrr = mrr;
        builder.notifiedAt = notifiedAt;
        builder.optOutDeadline = optOutDeadline;
        builder.renewalDate = renewalDate;
        builder.source = source;
        builder.subscription = subscription;
        builder.term = term;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code customer} property.
     *
     * @return the value, never null
     */
    public CustomerRef customer() {
        return Utils.required(customer, "customer");
    }

    /**
     * The checkpoint reached: how many days before the opt-out deadline, else the date.
     *
     * @return the value, never null
     */
    public Integer daysBefore() {
        return Utils.required(daysBefore, "days_before");
    }

    /**
     * The {@code mode} property.
     *
     * @return the value, never null
     */
    public RenewalMode mode() {
        return Utils.required(mode, "mode");
    }

    /**
     * The subscription's monthly recurring revenue when the notice was made, tax excluded.
     *
     * @return the value, never null
     */
    public Money mrr() {
        return Utils.required(mrr, "mrr");
    }

    /**
     * The {@code notified_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime notifiedAt() {
        return Utils.required(notifiedAt, "notified_at");
    }

    /**
     * The last day the renewal can be opted out of, for a term renewing with notice.
     *
     * @return the value, empty when unset
     */
    public Optional<LocalDate> optOutDeadline() {
        return Optional.ofNullable(optOutDeadline);
    }

    /**
     * The day the subscription renews, ends or cancels.
     *
     * @return the value, never null
     */
    public LocalDate renewalDate() {
        return Utils.required(renewalDate, "renewal_date");
    }

    /**
     * The {@code source} property.
     *
     * @return the value, never null
     */
    public RenewalSource source() {
        return Utils.required(source, "source");
    }

    /**
     * The subscription, as <code>GET /subscriptions/{id}</code> reads it.
     *
     * @return the value, never null
     */
    public Subscription subscription() {
        return Utils.required(subscription, "subscription");
    }

    /**
     * The contract term, for a subscription under one.
     *
     * @return the value, empty when unset
     */
    public Optional<RenewalTerm> term() {
        return Optional.ofNullable(term);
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
        RenewalUpcomingEventData that = (RenewalUpcomingEventData) o;
        return Objects.equals(customer, that.customer)
                && Objects.equals(daysBefore, that.daysBefore)
                && Objects.equals(mode, that.mode)
                && Objects.equals(mrr, that.mrr)
                && Objects.equals(notifiedAt, that.notifiedAt)
                && Objects.equals(optOutDeadline, that.optOutDeadline)
                && Objects.equals(renewalDate, that.renewalDate)
                && Objects.equals(source, that.source)
                && Objects.equals(subscription, that.subscription)
                && Objects.equals(term, that.term)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                customer,
                daysBefore,
                mode,
                mrr,
                notifiedAt,
                optOutDeadline,
                renewalDate,
                source,
                subscription,
                term,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RenewalUpcomingEventData{"
                + "customer="
                + customer
                + ", daysBefore="
                + daysBefore
                + ", mode="
                + mode
                + ", mrr="
                + mrr
                + ", notifiedAt="
                + notifiedAt
                + ", optOutDeadline="
                + optOutDeadline
                + ", renewalDate="
                + renewalDate
                + ", source="
                + source
                + ", subscription="
                + subscription
                + ", term="
                + term
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RenewalUpcomingEventData}. */
    public static final class Builder {
        private CustomerRef customer;
        private Integer daysBefore;
        private RenewalMode mode;
        private Money mrr;
        private OffsetDateTime notifiedAt;
        private LocalDate optOutDeadline;
        private LocalDate renewalDate;
        private RenewalSource source;
        private Subscription subscription;
        private RenewalTerm term;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code customer} property.
         *
         * @param customer the value
         * @return this builder
         */
        public Builder customer(CustomerRef customer) {
            this.customer = customer;
            return this;
        }

        /**
         * The checkpoint reached: how many days before the opt-out deadline, else the date.
         *
         * @param daysBefore the value
         * @return this builder
         */
        public Builder daysBefore(Integer daysBefore) {
            this.daysBefore = daysBefore;
            return this;
        }

        /**
         * The {@code mode} property.
         *
         * @param mode the value
         * @return this builder
         */
        public Builder mode(RenewalMode mode) {
            this.mode = mode;
            return this;
        }

        /**
         * The {@code mode} property.
         *
         * @param mode the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder mode(String mode) {
            return mode(RenewalMode.of(mode));
        }

        /**
         * The subscription's monthly recurring revenue when the notice was made, tax excluded.
         *
         * @param mrr the value
         * @return this builder
         */
        public Builder mrr(Money mrr) {
            this.mrr = mrr;
            return this;
        }

        /**
         * The {@code notified_at} property.
         *
         * @param notifiedAt the value
         * @return this builder
         */
        public Builder notifiedAt(OffsetDateTime notifiedAt) {
            this.notifiedAt = notifiedAt;
            return this;
        }

        /**
         * The last day the renewal can be opted out of, for a term renewing with notice.
         *
         * @param optOutDeadline the value
         * @return this builder
         */
        public Builder optOutDeadline(LocalDate optOutDeadline) {
            this.optOutDeadline = optOutDeadline;
            return this;
        }

        /**
         * The day the subscription renews, ends or cancels.
         *
         * @param renewalDate the value
         * @return this builder
         */
        public Builder renewalDate(LocalDate renewalDate) {
            this.renewalDate = renewalDate;
            return this;
        }

        /**
         * The {@code source} property.
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(RenewalSource source) {
            this.source = source;
            return this;
        }

        /**
         * The {@code source} property.
         *
         * @param source the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder source(String source) {
            return source(RenewalSource.of(source));
        }

        /**
         * The subscription, as <code>GET /subscriptions/{id}</code> reads it.
         *
         * @param subscription the value
         * @return this builder
         */
        public Builder subscription(Subscription subscription) {
            this.subscription = subscription;
            return this;
        }

        /**
         * The contract term, for a subscription under one.
         *
         * @param term the value
         * @return this builder
         */
        public Builder term(RenewalTerm term) {
            this.term = term;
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
         * The {@code RenewalUpcomingEventData}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RenewalUpcomingEventData build() {
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(daysBefore, "days_before");
            Utils.checkRequired(mode, "mode");
            Utils.checkRequired(mrr, "mrr");
            Utils.checkRequired(notifiedAt, "notified_at");
            Utils.checkRequired(renewalDate, "renewal_date");
            Utils.checkRequired(source, "source");
            Utils.checkRequired(subscription, "subscription");
            return new RenewalUpcomingEventData(this);
        }
    }

    /**
     * Parse {@code json} as {@code RenewalUpcomingEventData}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static RenewalUpcomingEventData fromJson(String json) {
        return Utils.parse(json, RenewalUpcomingEventData.class);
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
