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

/**
 * A subscription's trial ends soon.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TrialEndingEventData {
    @JsonProperty("billing_starts_on")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<LocalDate> billingStartsOn = JsonField.missing();

    @JsonProperty("customer_id")
    private String customerId;

    @JsonProperty("free")
    private Boolean free;

    @JsonProperty("has_payment_method")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> hasPaymentMethod = JsonField.missing();

    @JsonProperty("subscription_id")
    private String subscriptionId;

    @JsonProperty("trial_end")
    private LocalDate trialEnd;

    @JsonProperty("trial_offer_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> trialOfferId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TrialEndingEventData() {}

    private TrialEndingEventData(Builder builder) {
        this.billingStartsOn = builder.billingStartsOn;
        this.customerId = builder.customerId;
        this.free = builder.free;
        this.hasPaymentMethod = builder.hasPaymentMethod;
        this.subscriptionId = builder.subscriptionId;
        this.trialEnd = builder.trialEnd;
        this.trialOfferId = builder.trialOfferId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TrialEndingEventData}.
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
        builder.billingStartsOn = billingStartsOn;
        builder.customerId = customerId;
        builder.free = free;
        builder.hasPaymentMethod = hasPaymentMethod;
        builder.subscriptionId = subscriptionId;
        builder.trialEnd = trialEnd;
        builder.trialOfferId = trialOfferId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * When billing starts, the trial converting at its end; absent when its end cancels the
     * subscription or waits for a decision.
     *
     * @return the value, empty when unset or null
     */
    public Optional<LocalDate> billingStartsOn() {
        return billingStartsOn.asOptional();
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
     * Whether the trial billed nothing: always for a trial started now.
     *
     * @return the value, never null
     */
    public Boolean free() {
        return Utils.required(free, "free");
    }

    /**
     * Whether the subscription has a payment method it is charged or invoiced with.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> hasPaymentMethod() {
        return hasPaymentMethod.asOptional();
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
     * The trial's end, exclusive.
     *
     * @return the value, never null
     */
    public LocalDate trialEnd() {
        return Utils.required(trialEnd, "trial_end");
    }

    /**
     * The trial offer it was redeemed from.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> trialOfferId() {
        return trialOfferId.asOptional();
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
        TrialEndingEventData that = (TrialEndingEventData) o;
        return Objects.equals(billingStartsOn, that.billingStartsOn)
                && Objects.equals(customerId, that.customerId)
                && Objects.equals(free, that.free)
                && Objects.equals(hasPaymentMethod, that.hasPaymentMethod)
                && Objects.equals(subscriptionId, that.subscriptionId)
                && Objects.equals(trialEnd, that.trialEnd)
                && Objects.equals(trialOfferId, that.trialOfferId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                billingStartsOn,
                customerId,
                free,
                hasPaymentMethod,
                subscriptionId,
                trialEnd,
                trialOfferId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "TrialEndingEventData{"
                + "billingStartsOn="
                + billingStartsOn
                + ", customerId="
                + customerId
                + ", free="
                + free
                + ", hasPaymentMethod="
                + hasPaymentMethod
                + ", subscriptionId="
                + subscriptionId
                + ", trialEnd="
                + trialEnd
                + ", trialOfferId="
                + trialOfferId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TrialEndingEventData}. */
    public static final class Builder {
        private JsonField<LocalDate> billingStartsOn = JsonField.missing();
        private String customerId;
        private Boolean free;
        private JsonField<Boolean> hasPaymentMethod = JsonField.missing();
        private String subscriptionId;
        private LocalDate trialEnd;
        private JsonField<String> trialOfferId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * When billing starts, the trial converting at its end; absent when its end cancels the
         * subscription or waits for a decision.
         *
         * @param billingStartsOn the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder billingStartsOn(LocalDate billingStartsOn) {
            this.billingStartsOn = JsonField.ofNullable(billingStartsOn);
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
         * Whether the trial billed nothing: always for a trial started now.
         *
         * @param free the value
         * @return this builder
         */
        public Builder free(Boolean free) {
            this.free = free;
            return this;
        }

        /**
         * Whether the subscription has a payment method it is charged or invoiced with.
         *
         * @param hasPaymentMethod the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder hasPaymentMethod(Boolean hasPaymentMethod) {
            this.hasPaymentMethod = JsonField.ofNullable(hasPaymentMethod);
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
         * The trial's end, exclusive.
         *
         * @param trialEnd the value
         * @return this builder
         */
        public Builder trialEnd(LocalDate trialEnd) {
            this.trialEnd = trialEnd;
            return this;
        }

        /**
         * The trial offer it was redeemed from.
         *
         * @param trialOfferId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder trialOfferId(String trialOfferId) {
            this.trialOfferId = JsonField.ofNullable(trialOfferId);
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
         * The {@code TrialEndingEventData}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TrialEndingEventData build() {
            Utils.checkRequired(customerId, "customer_id");
            Utils.checkRequired(free, "free");
            Utils.checkRequired(subscriptionId, "subscription_id");
            Utils.checkRequired(trialEnd, "trial_end");
            return new TrialEndingEventData(this);
        }
    }

    /**
     * Parse {@code json} as {@code TrialEndingEventData}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static TrialEndingEventData fromJson(String json) {
        return Utils.parse(json, TrialEndingEventData.class);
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
