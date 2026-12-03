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
public final class RenewalUpcomingEventData {
    @JsonProperty("auto_renew")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> autoRenew = JsonField.missing();

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("customer_id")
    private String customerId;

    @JsonProperty("days_before")
    private Integer daysBefore;

    @JsonProperty("mode")
    private RenewalMode mode;

    @JsonProperty("mrr_cents")
    private Long mrrCents;

    @JsonProperty("notice_days")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> noticeDays = JsonField.missing();

    @JsonProperty("opt_out_deadline")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<LocalDate> optOutDeadline = JsonField.missing();

    @JsonProperty("plan_name")
    private String planName;

    @JsonProperty("renewal_date")
    private LocalDate renewalDate;

    @JsonProperty("renewal_months")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> renewalMonths = JsonField.missing();

    @JsonProperty("source")
    private RenewalSource source;

    @JsonProperty("subscription_id")
    private String subscriptionId;

    @JsonProperty("uplift_percent")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> upliftPercent = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RenewalUpcomingEventData() {}

    private RenewalUpcomingEventData(Builder builder) {
        this.autoRenew = builder.autoRenew;
        this.currency = builder.currency;
        this.customerId = builder.customerId;
        this.daysBefore = builder.daysBefore;
        this.mode = builder.mode;
        this.mrrCents = builder.mrrCents;
        this.noticeDays = builder.noticeDays;
        this.optOutDeadline = builder.optOutDeadline;
        this.planName = builder.planName;
        this.renewalDate = builder.renewalDate;
        this.renewalMonths = builder.renewalMonths;
        this.source = builder.source;
        this.subscriptionId = builder.subscriptionId;
        this.upliftPercent = builder.upliftPercent;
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
        builder.autoRenew = autoRenew;
        builder.currency = currency;
        builder.customerId = customerId;
        builder.daysBefore = daysBefore;
        builder.mode = mode;
        builder.mrrCents = mrrCents;
        builder.noticeDays = noticeDays;
        builder.optOutDeadline = optOutDeadline;
        builder.planName = planName;
        builder.renewalDate = renewalDate;
        builder.renewalMonths = renewalMonths;
        builder.source = source;
        builder.subscriptionId = subscriptionId;
        builder.upliftPercent = upliftPercent;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The term's renewal, for a subscription under a contract term.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> autoRenew() {
        return autoRenew.asOptional();
    }

    /**
     * The {@code currency} property.
     *
     * @return the value, never null
     */
    public String currency() {
        return Utils.required(currency, "currency");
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
     * The {@code mrr_cents} property.
     *
     * @return the value, never null
     */
    public Long mrrCents() {
        return Utils.required(mrrCents, "mrr_cents");
    }

    /**
     * The {@code notice_days} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> noticeDays() {
        return noticeDays.asOptional();
    }

    /**
     * The last day the renewal can be opted out of, for a term renewing with notice.
     *
     * @return the value, empty when unset or null
     */
    public Optional<LocalDate> optOutDeadline() {
        return optOutDeadline.asOptional();
    }

    /**
     * The {@code plan_name} property.
     *
     * @return the value, never null
     */
    public String planName() {
        return Utils.required(planName, "plan_name");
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
     * The {@code renewal_months} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> renewalMonths() {
        return renewalMonths.asOptional();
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
     * The {@code subscription_id} property.
     *
     * @return the value, never null
     */
    public String subscriptionId() {
        return Utils.required(subscriptionId, "subscription_id");
    }

    /**
     * Percent added at the renewal to each fee priced by one amount, as a decimal string.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> upliftPercent() {
        return upliftPercent.asOptional();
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
        return Objects.equals(autoRenew, that.autoRenew)
                && Objects.equals(currency, that.currency)
                && Objects.equals(customerId, that.customerId)
                && Objects.equals(daysBefore, that.daysBefore)
                && Objects.equals(mode, that.mode)
                && Objects.equals(mrrCents, that.mrrCents)
                && Objects.equals(noticeDays, that.noticeDays)
                && Objects.equals(optOutDeadline, that.optOutDeadline)
                && Objects.equals(planName, that.planName)
                && Objects.equals(renewalDate, that.renewalDate)
                && Objects.equals(renewalMonths, that.renewalMonths)
                && Objects.equals(source, that.source)
                && Objects.equals(subscriptionId, that.subscriptionId)
                && Objects.equals(upliftPercent, that.upliftPercent)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                autoRenew,
                currency,
                customerId,
                daysBefore,
                mode,
                mrrCents,
                noticeDays,
                optOutDeadline,
                planName,
                renewalDate,
                renewalMonths,
                source,
                subscriptionId,
                upliftPercent,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RenewalUpcomingEventData{"
                + "autoRenew="
                + autoRenew
                + ", currency="
                + currency
                + ", customerId="
                + customerId
                + ", daysBefore="
                + daysBefore
                + ", mode="
                + mode
                + ", mrrCents="
                + mrrCents
                + ", noticeDays="
                + noticeDays
                + ", optOutDeadline="
                + optOutDeadline
                + ", planName="
                + planName
                + ", renewalDate="
                + renewalDate
                + ", renewalMonths="
                + renewalMonths
                + ", source="
                + source
                + ", subscriptionId="
                + subscriptionId
                + ", upliftPercent="
                + upliftPercent
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RenewalUpcomingEventData}. */
    public static final class Builder {
        private JsonField<Boolean> autoRenew = JsonField.missing();
        private String currency;
        private String customerId;
        private Integer daysBefore;
        private RenewalMode mode;
        private Long mrrCents;
        private JsonField<Integer> noticeDays = JsonField.missing();
        private JsonField<LocalDate> optOutDeadline = JsonField.missing();
        private String planName;
        private LocalDate renewalDate;
        private JsonField<Integer> renewalMonths = JsonField.missing();
        private RenewalSource source;
        private String subscriptionId;
        private JsonField<String> upliftPercent = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The term's renewal, for a subscription under a contract term.
         *
         * @param autoRenew the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder autoRenew(Boolean autoRenew) {
            this.autoRenew = JsonField.ofNullable(autoRenew);
            return this;
        }

        /**
         * The {@code currency} property.
         *
         * @param currency the value
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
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
         * The {@code mrr_cents} property.
         *
         * @param mrrCents the value
         * @return this builder
         */
        public Builder mrrCents(Long mrrCents) {
            this.mrrCents = mrrCents;
            return this;
        }

        /**
         * The {@code notice_days} property.
         *
         * @param noticeDays the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder noticeDays(Integer noticeDays) {
            this.noticeDays = JsonField.ofNullable(noticeDays);
            return this;
        }

        /**
         * The last day the renewal can be opted out of, for a term renewing with notice.
         *
         * @param optOutDeadline the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder optOutDeadline(LocalDate optOutDeadline) {
            this.optOutDeadline = JsonField.ofNullable(optOutDeadline);
            return this;
        }

        /**
         * The {@code plan_name} property.
         *
         * @param planName the value
         * @return this builder
         */
        public Builder planName(String planName) {
            this.planName = planName;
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
         * The {@code renewal_months} property.
         *
         * @param renewalMonths the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder renewalMonths(Integer renewalMonths) {
            this.renewalMonths = JsonField.ofNullable(renewalMonths);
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
         * The {@code subscription_id} property.
         *
         * @param subscriptionId the value
         * @return this builder
         */
        public Builder subscriptionId(String subscriptionId) {
            this.subscriptionId = subscriptionId;
            return this;
        }

        /**
         * Percent added at the renewal to each fee priced by one amount, as a decimal string.
         *
         * @param upliftPercent the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder upliftPercent(String upliftPercent) {
            this.upliftPercent = JsonField.ofNullable(upliftPercent);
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
            Utils.checkRequired(currency, "currency");
            Utils.checkRequired(customerId, "customer_id");
            Utils.checkRequired(daysBefore, "days_before");
            Utils.checkRequired(mode, "mode");
            Utils.checkRequired(mrrCents, "mrr_cents");
            Utils.checkRequired(planName, "plan_name");
            Utils.checkRequired(renewalDate, "renewal_date");
            Utils.checkRequired(source, "source");
            Utils.checkRequired(subscriptionId, "subscription_id");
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
