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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A license to issue to a customer.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateLicense {
    @JsonProperty("customer")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> customer = JsonField.missing();

    @JsonProperty("delivery")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<LicenseDelivery> delivery = JsonField.missing();

    @JsonProperty("ephemeral_hours")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> ephemeralHours = JsonField.missing();

    @JsonProperty("instance_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> instanceId = JsonField.missing();

    @JsonProperty("metadata")
    private Map<String, String> metadata;

    @JsonProperty("subscription")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> subscription = JsonField.missing();

    @JsonProperty("validity_days")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> validityDays = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateLicense() {}

    private CreateLicense(Builder builder) {
        this.customer = builder.customer;
        this.delivery = builder.delivery;
        this.ephemeralHours = builder.ephemeralHours;
        this.instanceId = builder.instanceId;
        this.metadata = Utils.copyMap(builder.metadata);
        this.subscription = builder.subscription;
        this.validityDays = builder.validityDays;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateLicense}.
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
        builder.delivery = delivery;
        builder.ephemeralHours = ephemeralHours;
        builder.instanceId = instanceId;
        builder.metadata = Utils.mutableMap(metadata);
        builder.subscription = subscription;
        builder.validityDays = validityDays;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The customer, by id or external id.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> customer() {
        return customer.asOptional();
    }

    /**
     * <code>online</code> when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<LicenseDelivery> delivery() {
        return delivery.asOptional();
    }

    /**
     * Ephemeral only, and required: each activation's lifetime, 1 to 24 hours.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> ephemeralHours() {
        return ephemeralHours.asOptional();
    }

    /**
     * Offline only: the installation's id as it reports it, up to 255 characters without spaces.
     * The license names it and stays bound to it; without one it is bound to none.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> instanceId() {
        return instanceId.asOptional();
    }

    /**
     * Signed into the license as is, for the licensed software to read: at most 20 entries, keys of
     * 1 to 64 characters among <code>a-z</code>, <code>0-9</code>, <code>_</code>, <code>.</code>
     * and <code>-</code>, values up to 256 characters. Reserved: <code>environment</code> only
     * takes <code>non_production</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, String>> metadata() {
        return Optional.ofNullable(metadata);
    }

    /**
     * One of the customer's subscriptions, by id or external id: the license is renewed while it is
     * paid and carries its plan's entitlements. It must entitle the customer (active or in trial).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> subscription() {
        return subscription.asOptional();
    }

    /**
     * Online: each token's lifetime, 1 to 31 days, 7 by default. Offline: the license's, 1 to 400
     * days, 365 by default. Not for an ephemeral license.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> validityDays() {
        return validityDays.asOptional();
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
        CreateLicense that = (CreateLicense) o;
        return Objects.equals(customer, that.customer)
                && Objects.equals(delivery, that.delivery)
                && Objects.equals(ephemeralHours, that.ephemeralHours)
                && Objects.equals(instanceId, that.instanceId)
                && Objects.equals(metadata, that.metadata)
                && Objects.equals(subscription, that.subscription)
                && Objects.equals(validityDays, that.validityDays)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                customer,
                delivery,
                ephemeralHours,
                instanceId,
                metadata,
                subscription,
                validityDays,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateLicense{"
                + "customer="
                + customer
                + ", delivery="
                + delivery
                + ", ephemeralHours="
                + ephemeralHours
                + ", instanceId="
                + instanceId
                + ", metadata="
                + metadata
                + ", subscription="
                + subscription
                + ", validityDays="
                + validityDays
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateLicense}. */
    public static final class Builder {
        private JsonField<String> customer = JsonField.missing();
        private JsonField<LicenseDelivery> delivery = JsonField.missing();
        private JsonField<Integer> ephemeralHours = JsonField.missing();
        private JsonField<String> instanceId = JsonField.missing();
        private Map<String, String> metadata;
        private JsonField<String> subscription = JsonField.missing();
        private JsonField<Integer> validityDays = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The customer, by id or external id.
         *
         * @param customer the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder customer(String customer) {
            this.customer = JsonField.ofNullable(customer);
            return this;
        }

        /**
         * <code>online</code> when left out.
         *
         * @param delivery the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder delivery(LicenseDelivery delivery) {
            this.delivery = JsonField.ofNullable(delivery);
            return this;
        }

        /**
         * Ephemeral only, and required: each activation's lifetime, 1 to 24 hours.
         *
         * @param ephemeralHours the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ephemeralHours(Integer ephemeralHours) {
            this.ephemeralHours = JsonField.ofNullable(ephemeralHours);
            return this;
        }

        /**
         * Offline only: the installation's id as it reports it, up to 255 characters without
         * spaces. The license names it and stays bound to it; without one it is bound to none.
         *
         * @param instanceId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder instanceId(String instanceId) {
            this.instanceId = JsonField.ofNullable(instanceId);
            return this;
        }

        /**
         * Signed into the license as is, for the licensed software to read: at most 20 entries,
         * keys of 1 to 64 characters among <code>a-z</code>, <code>0-9</code>, <code>_</code>,
         * <code>.</code> and <code>-</code>, values up to 256 characters. Reserved: <code>
         * environment</code> only takes <code>non_production</code>.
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
         * One of the customer's subscriptions, by id or external id: the license is renewed while
         * it is paid and carries its plan's entitlements. It must entitle the customer (active or
         * in trial).
         *
         * @param subscription the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder subscription(String subscription) {
            this.subscription = JsonField.ofNullable(subscription);
            return this;
        }

        /**
         * Online: each token's lifetime, 1 to 31 days, 7 by default. Offline: the license's, 1 to
         * 400 days, 365 by default. Not for an ephemeral license.
         *
         * @param validityDays the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder validityDays(Integer validityDays) {
            this.validityDays = JsonField.ofNullable(validityDays);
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
         * The {@code CreateLicense}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateLicense build() {
            return new CreateLicense(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateLicense}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreateLicense fromJson(String json) {
        return Utils.parse(json, CreateLicense.class);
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
