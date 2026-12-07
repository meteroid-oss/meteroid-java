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
 * Alerts on the usage charges of a customer's current billing periods in one currency, at
 * percentages of an amount. Meteroid never stops usage nor charges anything for a limit.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SpendLimit {
    @JsonProperty("action")
    private SpendLimitAction action;

    @JsonProperty("amount")
    private Long amount;

    @JsonProperty("archived")
    private Boolean archived;

    @JsonProperty("archived_at")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private OffsetDateTime archivedAt;

    @JsonProperty("as_of")
    private OffsetDateTime asOf;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("id")
    private String id;

    @JsonProperty("notify_customer")
    private Boolean notifyCustomer;

    @JsonProperty("resets_at")
    private LocalDate resetsAt;

    @JsonProperty("set_by")
    private SpendLimitSetBy setBy;

    @JsonProperty("spend")
    private Long spend;

    @JsonProperty("status")
    private SpendLimitStatus status;

    @JsonProperty("threshold_percents")
    private List<String> thresholdPercents;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    @JsonProperty("version")
    private Integer version;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SpendLimit() {}

    private SpendLimit(Builder builder) {
        this.action = builder.action;
        this.amount = builder.amount;
        this.archived = builder.archived;
        this.archivedAt = builder.archivedAt;
        this.asOf = builder.asOf;
        this.createdAt = builder.createdAt;
        this.currency = builder.currency;
        this.id = builder.id;
        this.notifyCustomer = builder.notifyCustomer;
        this.resetsAt = builder.resetsAt;
        this.setBy = builder.setBy;
        this.spend = builder.spend;
        this.status = builder.status;
        this.thresholdPercents = Utils.copyList(builder.thresholdPercents);
        this.updatedAt = builder.updatedAt;
        this.version = builder.version;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SpendLimit}.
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
        builder.archived = archived;
        builder.archivedAt = archivedAt;
        builder.asOf = asOf;
        builder.createdAt = createdAt;
        builder.currency = currency;
        builder.id = id;
        builder.notifyCustomer = notifyCustomer;
        builder.resetsAt = resetsAt;
        builder.setBy = setBy;
        builder.spend = spend;
        builder.status = status;
        builder.thresholdPercents = Utils.mutableList(thresholdPercents);
        builder.updatedAt = updatedAt;
        builder.version = version;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code action} property.
     *
     * @return the value, never null
     */
    public SpendLimitAction action() {
        return Utils.required(action, "action");
    }

    /**
     * In minor units of the currency.
     *
     * @return the value, never null
     */
    public Long amount() {
        return Utils.required(amount, "amount");
    }

    /**
     * Archived: it no longer alerts.
     *
     * @return the value, never null
     */
    public Boolean archived() {
        return Utils.required(archived, "archived");
    }

    /**
     * When it was archived; none on a live limit.
     *
     * @return the value, empty when null
     */
    public Optional<OffsetDateTime> archivedAt() {
        return Optional.ofNullable(archivedAt);
    }

    /**
     * When <code>spend</code> was last measured.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> asOf() {
        return Optional.ofNullable(asOf);
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * ISO 4217.
     *
     * @return the value, never null
     */
    public String currency() {
        return Utils.required(currency, "currency");
    }

    /**
     * The limit's id.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * Whether the customer receives its alerts by email.
     *
     * @return the value, never null
     */
    public Boolean notifyCustomer() {
        return Utils.required(notifyCustomer, "notify_customer");
    }

    /**
     * When the earliest of those periods ends, resetting part or all of the spend.
     *
     * @return the value, empty when unset
     */
    public Optional<LocalDate> resetsAt() {
        return Optional.ofNullable(resetsAt);
    }

    /**
     * The {@code set_by} property.
     *
     * @return the value, never null
     */
    public SpendLimitSetBy setBy() {
        return Utils.required(setBy, "set_by");
    }

    /**
     * Usage charges of the current billing periods of the customer's subscriptions in the currency,
     * usage not invoiced yet included, in minor units. Absent until first measured.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> spend() {
        return Optional.ofNullable(spend);
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public SpendLimitStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * Whole percents of the amount at which an alert is sent, ascending (<code>["50", "80"]</code>
     * ); reaching the amount always sends one.
     *
     * @return the value, never null
     */
    public List<String> thresholdPercents() {
        return Utils.required(thresholdPercents, "threshold_percents");
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
    }

    /**
     * Send it back as <code>expected_version</code> to change the limit.
     *
     * @return the value, never null
     */
    public Integer version() {
        return Utils.required(version, "version");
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
        SpendLimit that = (SpendLimit) o;
        return Objects.equals(action, that.action)
                && Objects.equals(amount, that.amount)
                && Objects.equals(archived, that.archived)
                && Objects.equals(archivedAt, that.archivedAt)
                && Objects.equals(asOf, that.asOf)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(currency, that.currency)
                && Objects.equals(id, that.id)
                && Objects.equals(notifyCustomer, that.notifyCustomer)
                && Objects.equals(resetsAt, that.resetsAt)
                && Objects.equals(setBy, that.setBy)
                && Objects.equals(spend, that.spend)
                && Objects.equals(status, that.status)
                && Objects.equals(thresholdPercents, that.thresholdPercents)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(version, that.version)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                action,
                amount,
                archived,
                archivedAt,
                asOf,
                createdAt,
                currency,
                id,
                notifyCustomer,
                resetsAt,
                setBy,
                spend,
                status,
                thresholdPercents,
                updatedAt,
                version,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SpendLimit{"
                + "action="
                + action
                + ", amount="
                + amount
                + ", archived="
                + archived
                + ", archivedAt="
                + archivedAt
                + ", asOf="
                + asOf
                + ", createdAt="
                + createdAt
                + ", currency="
                + currency
                + ", id="
                + id
                + ", notifyCustomer="
                + notifyCustomer
                + ", resetsAt="
                + resetsAt
                + ", setBy="
                + setBy
                + ", spend="
                + spend
                + ", status="
                + status
                + ", thresholdPercents="
                + thresholdPercents
                + ", updatedAt="
                + updatedAt
                + ", version="
                + version
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SpendLimit}. */
    public static final class Builder {
        private SpendLimitAction action;
        private Long amount;
        private Boolean archived;
        private OffsetDateTime archivedAt;
        private OffsetDateTime asOf;
        private OffsetDateTime createdAt;
        private String currency;
        private String id;
        private Boolean notifyCustomer;
        private LocalDate resetsAt;
        private SpendLimitSetBy setBy;
        private Long spend;
        private SpendLimitStatus status;
        private List<String> thresholdPercents;
        private OffsetDateTime updatedAt;
        private Integer version;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code action} property.
         *
         * @param action the value
         * @return this builder
         */
        public Builder action(SpendLimitAction action) {
            this.action = action;
            return this;
        }

        /**
         * The {@code action} property.
         *
         * @param action the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder action(String action) {
            return action(SpendLimitAction.of(action));
        }

        /**
         * In minor units of the currency.
         *
         * @param amount the value
         * @return this builder
         */
        public Builder amount(Long amount) {
            this.amount = amount;
            return this;
        }

        /**
         * Archived: it no longer alerts.
         *
         * @param archived the value
         * @return this builder
         */
        public Builder archived(Boolean archived) {
            this.archived = archived;
            return this;
        }

        /**
         * When it was archived; none on a live limit.
         *
         * @param archivedAt the value
         * @return this builder
         */
        public Builder archivedAt(OffsetDateTime archivedAt) {
            this.archivedAt = archivedAt;
            return this;
        }

        /**
         * When <code>spend</code> was last measured.
         *
         * @param asOf the value
         * @return this builder
         */
        public Builder asOf(OffsetDateTime asOf) {
            this.asOf = asOf;
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * ISO 4217.
         *
         * @param currency the value
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * The limit's id.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * Whether the customer receives its alerts by email.
         *
         * @param notifyCustomer the value
         * @return this builder
         */
        public Builder notifyCustomer(Boolean notifyCustomer) {
            this.notifyCustomer = notifyCustomer;
            return this;
        }

        /**
         * When the earliest of those periods ends, resetting part or all of the spend.
         *
         * @param resetsAt the value
         * @return this builder
         */
        public Builder resetsAt(LocalDate resetsAt) {
            this.resetsAt = resetsAt;
            return this;
        }

        /**
         * The {@code set_by} property.
         *
         * @param setBy the value
         * @return this builder
         */
        public Builder setBy(SpendLimitSetBy setBy) {
            this.setBy = setBy;
            return this;
        }

        /**
         * The {@code set_by} property.
         *
         * @param setBy the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder setBy(String setBy) {
            return setBy(SpendLimitSetBy.of(setBy));
        }

        /**
         * Usage charges of the current billing periods of the customer's subscriptions in the
         * currency, usage not invoiced yet included, in minor units. Absent until first measured.
         *
         * @param spend the value
         * @return this builder
         */
        public Builder spend(Long spend) {
            this.spend = spend;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(SpendLimitStatus status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder status(String status) {
            return status(SpendLimitStatus.of(status));
        }

        /**
         * Whole percents of the amount at which an alert is sent, ascending (<code>["50", "80"]
         * </code>); reaching the amount always sends one.
         *
         * @param thresholdPercents the value
         * @return this builder
         */
        public Builder thresholdPercents(List<String> thresholdPercents) {
            this.thresholdPercents = Utils.mutableList(thresholdPercents);
            return this;
        }

        /**
         * Adds an item to {@code threshold_percents}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addThresholdPercentsItem(String item) {
            if (this.thresholdPercents == null) {
                this.thresholdPercents = new ArrayList<>();
            }
            this.thresholdPercents.add(item);
            return this;
        }

        /**
         * The {@code updated_at} property.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        /**
         * Send it back as <code>expected_version</code> to change the limit.
         *
         * @param version the value
         * @return this builder
         */
        public Builder version(Integer version) {
            this.version = version;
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
         * The {@code SpendLimit}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SpendLimit build() {
            Utils.checkRequired(action, "action");
            Utils.checkRequired(amount, "amount");
            Utils.checkRequired(archived, "archived");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(currency, "currency");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(notifyCustomer, "notify_customer");
            Utils.checkRequired(setBy, "set_by");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(thresholdPercents, "threshold_percents");
            Utils.checkRequired(updatedAt, "updated_at");
            Utils.checkRequired(version, "version");
            return new SpendLimit(this);
        }
    }

    /**
     * Parse {@code json} as {@code SpendLimit}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static SpendLimit fromJson(String json) {
        return Utils.parse(json, SpendLimit.class);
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
