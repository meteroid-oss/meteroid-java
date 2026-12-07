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
 * An automatic top-up was turned on or off, or its terms changed.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AutoTopUpConsentChangedEventData {
    @JsonProperty("actor")
    private EventActor actor;

    @JsonProperty("changed_at")
    private OffsetDateTime changedAt;

    @JsonProperty("configuration_revision")
    private String configurationRevision;

    @JsonProperty("consent_attested_at")
    private OffsetDateTime consentAttestedAt;

    @JsonProperty("consent_attested_by")
    private EventActor consentAttestedBy;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("customer")
    private CustomerRef customer;

    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("previous_configuration_revision")
    private String previousConfigurationRevision;

    @JsonProperty("wallet")
    private Wallet wallet;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AutoTopUpConsentChangedEventData() {}

    private AutoTopUpConsentChangedEventData(Builder builder) {
        this.actor = builder.actor;
        this.changedAt = builder.changedAt;
        this.configurationRevision = builder.configurationRevision;
        this.consentAttestedAt = builder.consentAttestedAt;
        this.consentAttestedBy = builder.consentAttestedBy;
        this.currency = builder.currency;
        this.customer = builder.customer;
        this.enabled = builder.enabled;
        this.previousConfigurationRevision = builder.previousConfigurationRevision;
        this.wallet = builder.wallet;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AutoTopUpConsentChangedEventData}.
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
        builder.actor = actor;
        builder.changedAt = changedAt;
        builder.configurationRevision = configurationRevision;
        builder.consentAttestedAt = consentAttestedAt;
        builder.consentAttestedBy = consentAttestedBy;
        builder.currency = currency;
        builder.customer = customer;
        builder.enabled = enabled;
        builder.previousConfigurationRevision = previousConfigurationRevision;
        builder.wallet = wallet;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code actor} property.
     *
     * @return the value, never null
     */
    public EventActor actor() {
        return Utils.required(actor, "actor");
    }

    /**
     * The {@code changed_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime changedAt() {
        return Utils.required(changedAt, "changed_at");
    }

    /**
     * The {@code configuration_revision} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> configurationRevision() {
        return Optional.ofNullable(configurationRevision);
    }

    /**
     * The {@code consent_attested_at} property.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> consentAttestedAt() {
        return Optional.ofNullable(consentAttestedAt);
    }

    /**
     * The {@code consent_attested_by} property.
     *
     * @return the value, empty when unset
     */
    public Optional<EventActor> consentAttestedBy() {
        return Optional.ofNullable(consentAttestedBy);
    }

    /**
     * The wallet's currency, or its credit unit's code.
     *
     * @return the value, never null
     */
    public String currency() {
        return Utils.required(currency, "currency");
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
     * The {@code enabled} property.
     *
     * @return the value, never null
     */
    public Boolean enabled() {
        return Utils.required(enabled, "enabled");
    }

    /**
     * The {@code previous_configuration_revision} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> previousConfigurationRevision() {
        return Optional.ofNullable(previousConfigurationRevision);
    }

    /**
     * The wallet, with its automatic top-up as changed, as <code>GET
     * /customers/{id}/wallets/{wallet}</code> reads it.
     *
     * @return the value, never null
     */
    public Wallet wallet() {
        return Utils.required(wallet, "wallet");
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
        AutoTopUpConsentChangedEventData that = (AutoTopUpConsentChangedEventData) o;
        return Objects.equals(actor, that.actor)
                && Objects.equals(changedAt, that.changedAt)
                && Objects.equals(configurationRevision, that.configurationRevision)
                && Objects.equals(consentAttestedAt, that.consentAttestedAt)
                && Objects.equals(consentAttestedBy, that.consentAttestedBy)
                && Objects.equals(currency, that.currency)
                && Objects.equals(customer, that.customer)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(previousConfigurationRevision, that.previousConfigurationRevision)
                && Objects.equals(wallet, that.wallet)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                actor,
                changedAt,
                configurationRevision,
                consentAttestedAt,
                consentAttestedBy,
                currency,
                customer,
                enabled,
                previousConfigurationRevision,
                wallet,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AutoTopUpConsentChangedEventData{"
                + "actor="
                + actor
                + ", changedAt="
                + changedAt
                + ", configurationRevision="
                + configurationRevision
                + ", consentAttestedAt="
                + consentAttestedAt
                + ", consentAttestedBy="
                + consentAttestedBy
                + ", currency="
                + currency
                + ", customer="
                + customer
                + ", enabled="
                + enabled
                + ", previousConfigurationRevision="
                + previousConfigurationRevision
                + ", wallet="
                + wallet
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AutoTopUpConsentChangedEventData}. */
    public static final class Builder {
        private EventActor actor;
        private OffsetDateTime changedAt;
        private String configurationRevision;
        private OffsetDateTime consentAttestedAt;
        private EventActor consentAttestedBy;
        private String currency;
        private CustomerRef customer;
        private Boolean enabled;
        private String previousConfigurationRevision;
        private Wallet wallet;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code actor} property.
         *
         * @param actor the value
         * @return this builder
         */
        public Builder actor(EventActor actor) {
            this.actor = actor;
            return this;
        }

        /**
         * The {@code changed_at} property.
         *
         * @param changedAt the value
         * @return this builder
         */
        public Builder changedAt(OffsetDateTime changedAt) {
            this.changedAt = changedAt;
            return this;
        }

        /**
         * The {@code configuration_revision} property.
         *
         * @param configurationRevision the value
         * @return this builder
         */
        public Builder configurationRevision(String configurationRevision) {
            this.configurationRevision = configurationRevision;
            return this;
        }

        /**
         * The {@code consent_attested_at} property.
         *
         * @param consentAttestedAt the value
         * @return this builder
         */
        public Builder consentAttestedAt(OffsetDateTime consentAttestedAt) {
            this.consentAttestedAt = consentAttestedAt;
            return this;
        }

        /**
         * The {@code consent_attested_by} property.
         *
         * @param consentAttestedBy the value
         * @return this builder
         */
        public Builder consentAttestedBy(EventActor consentAttestedBy) {
            this.consentAttestedBy = consentAttestedBy;
            return this;
        }

        /**
         * The wallet's currency, or its credit unit's code.
         *
         * @param currency the value
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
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
         * The {@code enabled} property.
         *
         * @param enabled the value
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * The {@code previous_configuration_revision} property.
         *
         * @param previousConfigurationRevision the value
         * @return this builder
         */
        public Builder previousConfigurationRevision(String previousConfigurationRevision) {
            this.previousConfigurationRevision = previousConfigurationRevision;
            return this;
        }

        /**
         * The wallet, with its automatic top-up as changed, as <code>GET
         * /customers/{id}/wallets/{wallet}</code> reads it.
         *
         * @param wallet the value
         * @return this builder
         */
        public Builder wallet(Wallet wallet) {
            this.wallet = wallet;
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
         * The {@code AutoTopUpConsentChangedEventData}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AutoTopUpConsentChangedEventData build() {
            Utils.checkRequired(actor, "actor");
            Utils.checkRequired(changedAt, "changed_at");
            Utils.checkRequired(currency, "currency");
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(enabled, "enabled");
            Utils.checkRequired(wallet, "wallet");
            return new AutoTopUpConsentChangedEventData(this);
        }
    }

    /**
     * Parse {@code json} as {@code AutoTopUpConsentChangedEventData}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static AutoTopUpConsentChangedEventData fromJson(String json) {
        return Utils.parse(json, AutoTopUpConsentChangedEventData.class);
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
