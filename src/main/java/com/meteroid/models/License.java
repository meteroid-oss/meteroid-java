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
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A license issued to a customer, tied to one of its subscriptions or not.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class License {
    @JsonProperty("auto_issued")
    private Boolean autoIssued;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("customer")
    private CustomerRef customer;

    @JsonProperty("delivery")
    private LicenseDelivery delivery;

    @JsonProperty("ephemeral_hours")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private Integer ephemeralHours;

    @JsonProperty("has_activation_code")
    private Boolean hasActivationCode;

    @JsonProperty("id")
    private String id;

    @JsonProperty("instance_id")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private String instanceId;

    @JsonProperty("last_refreshed_at")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private OffsetDateTime lastRefreshedAt;

    @JsonProperty("metadata")
    private Map<String, String> metadata;

    @JsonProperty("revoked_at")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private OffsetDateTime revokedAt;

    @JsonProperty("revoked_immediately")
    private Boolean revokedImmediately;

    @JsonProperty("status")
    private LicenseStatus status;

    @JsonProperty("subscription")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private SubscriptionRef subscription;

    @JsonProperty("validity_days")
    private Integer validityDays;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private License() {}

    private License(Builder builder) {
        this.autoIssued = builder.autoIssued;
        this.createdAt = builder.createdAt;
        this.customer = builder.customer;
        this.delivery = builder.delivery;
        this.ephemeralHours = builder.ephemeralHours;
        this.hasActivationCode = builder.hasActivationCode;
        this.id = builder.id;
        this.instanceId = builder.instanceId;
        this.lastRefreshedAt = builder.lastRefreshedAt;
        this.metadata = Utils.copyMap(builder.metadata);
        this.revokedAt = builder.revokedAt;
        this.revokedImmediately = builder.revokedImmediately;
        this.status = builder.status;
        this.subscription = builder.subscription;
        this.validityDays = builder.validityDays;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code License}.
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
        builder.autoIssued = autoIssued;
        builder.createdAt = createdAt;
        builder.customer = customer;
        builder.delivery = delivery;
        builder.ephemeralHours = ephemeralHours;
        builder.hasActivationCode = hasActivationCode;
        builder.id = id;
        builder.instanceId = instanceId;
        builder.lastRefreshedAt = lastRefreshedAt;
        builder.metadata = Utils.mutableMap(metadata);
        builder.revokedAt = revokedAt;
        builder.revokedImmediately = revokedImmediately;
        builder.status = status;
        builder.subscription = subscription;
        builder.validityDays = validityDays;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Issued automatically for a subscription to a plan that issues licenses.
     *
     * @return the value, never null
     */
    public Boolean autoIssued() {
        return Utils.required(autoIssued, "auto_issued");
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
     * The {@code customer} property.
     *
     * @return the value, never null
     */
    public CustomerRef customer() {
        return Utils.required(customer, "customer");
    }

    /**
     * How it reaches its installation.
     *
     * @return the value, never null
     */
    public LicenseDelivery delivery() {
        return Utils.required(delivery, "delivery");
    }

    /**
     * Ephemeral: the lifetime of the license each activation gets.
     *
     * @return the value, empty when null
     */
    public Optional<Integer> ephemeralHours() {
        return Optional.ofNullable(ephemeralHours);
    }

    /**
     * Whether the activation code can still be read: until activation or revocation (an ephemeral
     * license's, until revoked).
     *
     * @return the value, never null
     */
    public Boolean hasActivationCode() {
        return Utils.required(hasActivationCode, "has_activation_code");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The installation the license is bound to, once activated or when signed for one.
     *
     * @return the value, empty when null
     */
    public Optional<String> instanceId() {
        return Optional.ofNullable(instanceId);
    }

    /**
     * When the installation last refreshed it; none before.
     *
     * @return the value, empty when null
     */
    public Optional<OffsetDateTime> lastRefreshedAt() {
        return Optional.ofNullable(lastRefreshedAt);
    }

    /**
     * Signed into the license as is.
     *
     * @return the value, never null
     */
    public Map<String, String> metadata() {
        return Utils.required(metadata, "metadata");
    }

    /**
     * Null while not revoked.
     *
     * @return the value, empty when null
     */
    public Optional<OffsetDateTime> revokedAt() {
        return Optional.ofNullable(revokedAt);
    }

    /**
     * Revoked to stop at once: the installation drops its license on its next refresh instead of
     * keeping it until it expires.
     *
     * @return the value, never null
     */
    public Boolean revokedImmediately() {
        return Utils.required(revokedImmediately, "revoked_immediately");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public LicenseStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * The subscription it is renewed with and carries the plan's entitlements of; none for a
     * license issued to the customer alone.
     *
     * @return the value, empty when null
     */
    public Optional<SubscriptionRef> subscription() {
        return Optional.ofNullable(subscription);
    }

    /**
     * Online: the lifetime of each token the installation refreshes. Offline: the lifetime it was
     * signed with.
     *
     * @return the value, never null
     */
    public Integer validityDays() {
        return Utils.required(validityDays, "validity_days");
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
        License that = (License) o;
        return Objects.equals(autoIssued, that.autoIssued)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(customer, that.customer)
                && Objects.equals(delivery, that.delivery)
                && Objects.equals(ephemeralHours, that.ephemeralHours)
                && Objects.equals(hasActivationCode, that.hasActivationCode)
                && Objects.equals(id, that.id)
                && Objects.equals(instanceId, that.instanceId)
                && Objects.equals(lastRefreshedAt, that.lastRefreshedAt)
                && Objects.equals(metadata, that.metadata)
                && Objects.equals(revokedAt, that.revokedAt)
                && Objects.equals(revokedImmediately, that.revokedImmediately)
                && Objects.equals(status, that.status)
                && Objects.equals(subscription, that.subscription)
                && Objects.equals(validityDays, that.validityDays)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                autoIssued,
                createdAt,
                customer,
                delivery,
                ephemeralHours,
                hasActivationCode,
                id,
                instanceId,
                lastRefreshedAt,
                metadata,
                revokedAt,
                revokedImmediately,
                status,
                subscription,
                validityDays,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "License{"
                + "autoIssued="
                + autoIssued
                + ", createdAt="
                + createdAt
                + ", customer="
                + customer
                + ", delivery="
                + delivery
                + ", ephemeralHours="
                + ephemeralHours
                + ", hasActivationCode="
                + hasActivationCode
                + ", id="
                + id
                + ", instanceId="
                + instanceId
                + ", lastRefreshedAt="
                + lastRefreshedAt
                + ", metadata="
                + metadata
                + ", revokedAt="
                + revokedAt
                + ", revokedImmediately="
                + revokedImmediately
                + ", status="
                + status
                + ", subscription="
                + subscription
                + ", validityDays="
                + validityDays
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link License}. */
    public static final class Builder {
        private Boolean autoIssued;
        private OffsetDateTime createdAt;
        private CustomerRef customer;
        private LicenseDelivery delivery;
        private Integer ephemeralHours;
        private Boolean hasActivationCode;
        private String id;
        private String instanceId;
        private OffsetDateTime lastRefreshedAt;
        private Map<String, String> metadata;
        private OffsetDateTime revokedAt;
        private Boolean revokedImmediately;
        private LicenseStatus status;
        private SubscriptionRef subscription;
        private Integer validityDays;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Issued automatically for a subscription to a plan that issues licenses.
         *
         * @param autoIssued the value
         * @return this builder
         */
        public Builder autoIssued(Boolean autoIssued) {
            this.autoIssued = autoIssued;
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
         * How it reaches its installation.
         *
         * @param delivery the value
         * @return this builder
         */
        public Builder delivery(LicenseDelivery delivery) {
            this.delivery = delivery;
            return this;
        }

        /**
         * How it reaches its installation.
         *
         * @param delivery the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder delivery(String delivery) {
            return delivery(LicenseDelivery.of(delivery));
        }

        /**
         * Ephemeral: the lifetime of the license each activation gets.
         *
         * @param ephemeralHours the value
         * @return this builder
         */
        public Builder ephemeralHours(Integer ephemeralHours) {
            this.ephemeralHours = ephemeralHours;
            return this;
        }

        /**
         * Whether the activation code can still be read: until activation or revocation (an
         * ephemeral license's, until revoked).
         *
         * @param hasActivationCode the value
         * @return this builder
         */
        public Builder hasActivationCode(Boolean hasActivationCode) {
            this.hasActivationCode = hasActivationCode;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The installation the license is bound to, once activated or when signed for one.
         *
         * @param instanceId the value
         * @return this builder
         */
        public Builder instanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }

        /**
         * When the installation last refreshed it; none before.
         *
         * @param lastRefreshedAt the value
         * @return this builder
         */
        public Builder lastRefreshedAt(OffsetDateTime lastRefreshedAt) {
            this.lastRefreshedAt = lastRefreshedAt;
            return this;
        }

        /**
         * Signed into the license as is.
         *
         * @param metadata the value
         * @return this builder
         */
        public Builder metadata(Map<String, String> metadata) {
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
        public Builder putMetadataItem(String key, String item) {
            if (this.metadata == null) {
                this.metadata = new LinkedHashMap<>();
            }
            this.metadata.put(key, item);
            return this;
        }

        /**
         * Null while not revoked.
         *
         * @param revokedAt the value
         * @return this builder
         */
        public Builder revokedAt(OffsetDateTime revokedAt) {
            this.revokedAt = revokedAt;
            return this;
        }

        /**
         * Revoked to stop at once: the installation drops its license on its next refresh instead
         * of keeping it until it expires.
         *
         * @param revokedImmediately the value
         * @return this builder
         */
        public Builder revokedImmediately(Boolean revokedImmediately) {
            this.revokedImmediately = revokedImmediately;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(LicenseStatus status) {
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
            return status(LicenseStatus.of(status));
        }

        /**
         * The subscription it is renewed with and carries the plan's entitlements of; none for a
         * license issued to the customer alone.
         *
         * @param subscription the value
         * @return this builder
         */
        public Builder subscription(SubscriptionRef subscription) {
            this.subscription = subscription;
            return this;
        }

        /**
         * Online: the lifetime of each token the installation refreshes. Offline: the lifetime it
         * was signed with.
         *
         * @param validityDays the value
         * @return this builder
         */
        public Builder validityDays(Integer validityDays) {
            this.validityDays = validityDays;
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
         * The {@code License}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public License build() {
            Utils.checkRequired(autoIssued, "auto_issued");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(delivery, "delivery");
            Utils.checkRequired(hasActivationCode, "has_activation_code");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(metadata, "metadata");
            Utils.checkRequired(revokedImmediately, "revoked_immediately");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(validityDays, "validity_days");
            return new License(this);
        }
    }

    /**
     * Parse {@code json} as {@code License}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static License fromJson(String json) {
        return Utils.parse(json, License.class);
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
