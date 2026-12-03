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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A customer took the cancel flow's contact offer: the subscription is kept, your team is to reach
 * out.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RetentionContactRequestEventData {
    @JsonProperty("comment")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> comment = JsonField.missing();

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("customer_id")
    private String customerId;

    @JsonProperty("mrr_cents")
    private Long mrrCents;

    @JsonProperty("offer_title")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> offerTitle = JsonField.missing();

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reason = JsonField.missing();

    @JsonProperty("requested_at")
    private OffsetDateTime requestedAt;

    @JsonProperty("session_id")
    private String sessionId;

    @JsonProperty("subscription_id")
    private String subscriptionId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RetentionContactRequestEventData() {}

    private RetentionContactRequestEventData(Builder builder) {
        this.comment = builder.comment;
        this.currency = builder.currency;
        this.customerId = builder.customerId;
        this.mrrCents = builder.mrrCents;
        this.offerTitle = builder.offerTitle;
        this.reason = builder.reason;
        this.requestedAt = builder.requestedAt;
        this.sessionId = builder.sessionId;
        this.subscriptionId = builder.subscriptionId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RetentionContactRequestEventData}.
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
        builder.comment = comment;
        builder.currency = currency;
        builder.customerId = customerId;
        builder.mrrCents = mrrCents;
        builder.offerTitle = offerTitle;
        builder.reason = reason;
        builder.requestedAt = requestedAt;
        builder.sessionId = sessionId;
        builder.subscriptionId = subscriptionId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code comment} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> comment() {
        return comment.asOptional();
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
     * The subscription's MRR when the contact was requested, in minor units of <code>currency
     * </code>.
     *
     * @return the value, never null
     */
    public Long mrrCents() {
        return Utils.required(mrrCents, "mrr_cents");
    }

    /**
     * The contact offer's title, as the customer was shown it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> offerTitle() {
        return offerTitle.asOptional();
    }

    /**
     * The reason the customer picked.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reason() {
        return reason.asOptional();
    }

    /**
     * The {@code requested_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime requestedAt() {
        return Utils.required(requestedAt, "requested_at");
    }

    /**
     * The {@code session_id} property.
     *
     * @return the value, never null
     */
    public String sessionId() {
        return Utils.required(sessionId, "session_id");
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
        RetentionContactRequestEventData that = (RetentionContactRequestEventData) o;
        return Objects.equals(comment, that.comment)
                && Objects.equals(currency, that.currency)
                && Objects.equals(customerId, that.customerId)
                && Objects.equals(mrrCents, that.mrrCents)
                && Objects.equals(offerTitle, that.offerTitle)
                && Objects.equals(reason, that.reason)
                && Objects.equals(requestedAt, that.requestedAt)
                && Objects.equals(sessionId, that.sessionId)
                && Objects.equals(subscriptionId, that.subscriptionId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                comment,
                currency,
                customerId,
                mrrCents,
                offerTitle,
                reason,
                requestedAt,
                sessionId,
                subscriptionId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RetentionContactRequestEventData{"
                + "comment="
                + comment
                + ", currency="
                + currency
                + ", customerId="
                + customerId
                + ", mrrCents="
                + mrrCents
                + ", offerTitle="
                + offerTitle
                + ", reason="
                + reason
                + ", requestedAt="
                + requestedAt
                + ", sessionId="
                + sessionId
                + ", subscriptionId="
                + subscriptionId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RetentionContactRequestEventData}. */
    public static final class Builder {
        private JsonField<String> comment = JsonField.missing();
        private String currency;
        private String customerId;
        private Long mrrCents;
        private JsonField<String> offerTitle = JsonField.missing();
        private JsonField<String> reason = JsonField.missing();
        private OffsetDateTime requestedAt;
        private String sessionId;
        private String subscriptionId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code comment} property.
         *
         * @param comment the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder comment(String comment) {
            this.comment = JsonField.ofNullable(comment);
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
         * The subscription's MRR when the contact was requested, in minor units of <code>currency
         * </code>.
         *
         * @param mrrCents the value
         * @return this builder
         */
        public Builder mrrCents(Long mrrCents) {
            this.mrrCents = mrrCents;
            return this;
        }

        /**
         * The contact offer's title, as the customer was shown it.
         *
         * @param offerTitle the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder offerTitle(String offerTitle) {
            this.offerTitle = JsonField.ofNullable(offerTitle);
            return this;
        }

        /**
         * The reason the customer picked.
         *
         * @param reason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = JsonField.ofNullable(reason);
            return this;
        }

        /**
         * The {@code requested_at} property.
         *
         * @param requestedAt the value
         * @return this builder
         */
        public Builder requestedAt(OffsetDateTime requestedAt) {
            this.requestedAt = requestedAt;
            return this;
        }

        /**
         * The {@code session_id} property.
         *
         * @param sessionId the value
         * @return this builder
         */
        public Builder sessionId(String sessionId) {
            this.sessionId = sessionId;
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
         * The {@code RetentionContactRequestEventData}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RetentionContactRequestEventData build() {
            Utils.checkRequired(currency, "currency");
            Utils.checkRequired(customerId, "customer_id");
            Utils.checkRequired(mrrCents, "mrr_cents");
            Utils.checkRequired(requestedAt, "requested_at");
            Utils.checkRequired(sessionId, "session_id");
            Utils.checkRequired(subscriptionId, "subscription_id");
            return new RetentionContactRequestEventData(this);
        }
    }

    /**
     * Parse {@code json} as {@code RetentionContactRequestEventData}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static RetentionContactRequestEventData fromJson(String json) {
        return Utils.parse(json, RetentionContactRequestEventData.class);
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
