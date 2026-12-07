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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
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
public final class FeatureRequest {
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("customer")
    private CustomerRef customer;

    @JsonProperty("customer_message")
    private String customerMessage;

    @JsonProperty("customer_notified_at")
    private OffsetDateTime customerNotifiedAt;

    @JsonProperty("id")
    private String id;

    @JsonProperty("items")
    private List<FeatureRequestItem> items;

    @JsonProperty("message")
    private String message;

    @JsonProperty("requested_by")
    private String requestedBy;

    @JsonProperty("resolution_note")
    private String resolutionNote;

    @JsonProperty("resolved_at")
    private OffsetDateTime resolvedAt;

    @JsonProperty("resource")
    private ResourceRef resource;

    @JsonProperty("source")
    private FeatureRequestSource source;

    @JsonProperty("status")
    private FeatureRequestStatus status;

    @JsonProperty("subscription")
    private SubscriptionRef subscription;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FeatureRequest() {}

    private FeatureRequest(Builder builder) {
        this.createdAt = builder.createdAt;
        this.customer = builder.customer;
        this.customerMessage = builder.customerMessage;
        this.customerNotifiedAt = builder.customerNotifiedAt;
        this.id = builder.id;
        this.items = Utils.copyList(builder.items);
        this.message = builder.message;
        this.requestedBy = builder.requestedBy;
        this.resolutionNote = builder.resolutionNote;
        this.resolvedAt = builder.resolvedAt;
        this.resource = builder.resource;
        this.source = builder.source;
        this.status = builder.status;
        this.subscription = builder.subscription;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FeatureRequest}.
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
        builder.createdAt = createdAt;
        builder.customer = customer;
        builder.customerMessage = customerMessage;
        builder.customerNotifiedAt = customerNotifiedAt;
        builder.id = id;
        builder.items = Utils.mutableList(items);
        builder.message = message;
        builder.requestedBy = requestedBy;
        builder.resolutionNote = resolutionNote;
        builder.resolvedAt = resolvedAt;
        builder.resource = resource;
        builder.source = source;
        builder.status = status;
        builder.subscription = subscription;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * What the customer was emailed on resolving it, if anything.
     *
     * @return the value, empty when unset
     */
    public Optional<String> customerMessage() {
        return Optional.ofNullable(customerMessage);
    }

    /**
     * The {@code customer_notified_at} property.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> customerNotifiedAt() {
        return Optional.ofNullable(customerNotifiedAt);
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
     * The {@code items} property.
     *
     * @return the value, never null
     */
    public List<FeatureRequestItem> items() {
        return Utils.required(items, "items");
    }

    /**
     * The {@code message} property.
     *
     * @return the value, never null
     */
    public String message() {
        return Utils.required(message, "message");
    }

    /**
     * Who asked, as the requester wrote it (an email or a name).
     *
     * @return the value, empty when unset
     */
    public Optional<String> requestedBy() {
        return Optional.ofNullable(requestedBy);
    }

    /**
     * The operator's internal note on resolving it.
     *
     * @return the value, empty when unset
     */
    public Optional<String> resolutionNote() {
        return Optional.ofNullable(resolutionNote);
    }

    /**
     * The {@code resolved_at} property.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> resolvedAt() {
        return Optional.ofNullable(resolvedAt);
    }

    /**
     * The {@code resource} property.
     *
     * @return the value, empty when unset
     */
    public Optional<ResourceRef> resource() {
        return Optional.ofNullable(resource);
    }

    /**
     * The {@code source} property.
     *
     * @return the value, never null
     */
    public FeatureRequestSource source() {
        return Utils.required(source, "source");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public FeatureRequestStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * The {@code subscription} property.
     *
     * @return the value, empty when unset
     */
    public Optional<SubscriptionRef> subscription() {
        return Optional.ofNullable(subscription);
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
        FeatureRequest that = (FeatureRequest) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(customer, that.customer)
                && Objects.equals(customerMessage, that.customerMessage)
                && Objects.equals(customerNotifiedAt, that.customerNotifiedAt)
                && Objects.equals(id, that.id)
                && Objects.equals(items, that.items)
                && Objects.equals(message, that.message)
                && Objects.equals(requestedBy, that.requestedBy)
                && Objects.equals(resolutionNote, that.resolutionNote)
                && Objects.equals(resolvedAt, that.resolvedAt)
                && Objects.equals(resource, that.resource)
                && Objects.equals(source, that.source)
                && Objects.equals(status, that.status)
                && Objects.equals(subscription, that.subscription)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                createdAt,
                customer,
                customerMessage,
                customerNotifiedAt,
                id,
                items,
                message,
                requestedBy,
                resolutionNote,
                resolvedAt,
                resource,
                source,
                status,
                subscription,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "FeatureRequest{"
                + "createdAt="
                + createdAt
                + ", customer="
                + customer
                + ", customerMessage="
                + customerMessage
                + ", customerNotifiedAt="
                + customerNotifiedAt
                + ", id="
                + id
                + ", items="
                + items
                + ", message="
                + message
                + ", requestedBy="
                + requestedBy
                + ", resolutionNote="
                + resolutionNote
                + ", resolvedAt="
                + resolvedAt
                + ", resource="
                + resource
                + ", source="
                + source
                + ", status="
                + status
                + ", subscription="
                + subscription
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FeatureRequest}. */
    public static final class Builder {
        private OffsetDateTime createdAt;
        private CustomerRef customer;
        private String customerMessage;
        private OffsetDateTime customerNotifiedAt;
        private String id;
        private List<FeatureRequestItem> items;
        private String message;
        private String requestedBy;
        private String resolutionNote;
        private OffsetDateTime resolvedAt;
        private ResourceRef resource;
        private FeatureRequestSource source;
        private FeatureRequestStatus status;
        private SubscriptionRef subscription;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * What the customer was emailed on resolving it, if anything.
         *
         * @param customerMessage the value
         * @return this builder
         */
        public Builder customerMessage(String customerMessage) {
            this.customerMessage = customerMessage;
            return this;
        }

        /**
         * The {@code customer_notified_at} property.
         *
         * @param customerNotifiedAt the value
         * @return this builder
         */
        public Builder customerNotifiedAt(OffsetDateTime customerNotifiedAt) {
            this.customerNotifiedAt = customerNotifiedAt;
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
         * The {@code items} property.
         *
         * @param items the value
         * @return this builder
         */
        public Builder items(List<FeatureRequestItem> items) {
            this.items = Utils.mutableList(items);
            return this;
        }

        /**
         * Adds an item to {@code items}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addItemsItem(FeatureRequestItem item) {
            if (this.items == null) {
                this.items = new ArrayList<>();
            }
            this.items.add(item);
            return this;
        }

        /**
         * The {@code message} property.
         *
         * @param message the value
         * @return this builder
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * Who asked, as the requester wrote it (an email or a name).
         *
         * @param requestedBy the value
         * @return this builder
         */
        public Builder requestedBy(String requestedBy) {
            this.requestedBy = requestedBy;
            return this;
        }

        /**
         * The operator's internal note on resolving it.
         *
         * @param resolutionNote the value
         * @return this builder
         */
        public Builder resolutionNote(String resolutionNote) {
            this.resolutionNote = resolutionNote;
            return this;
        }

        /**
         * The {@code resolved_at} property.
         *
         * @param resolvedAt the value
         * @return this builder
         */
        public Builder resolvedAt(OffsetDateTime resolvedAt) {
            this.resolvedAt = resolvedAt;
            return this;
        }

        /**
         * The {@code resource} property.
         *
         * @param resource the value
         * @return this builder
         */
        public Builder resource(ResourceRef resource) {
            this.resource = resource;
            return this;
        }

        /**
         * The {@code source} property.
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(FeatureRequestSource source) {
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
            return source(FeatureRequestSource.of(source));
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(FeatureRequestStatus status) {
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
            return status(FeatureRequestStatus.of(status));
        }

        /**
         * The {@code subscription} property.
         *
         * @param subscription the value
         * @return this builder
         */
        public Builder subscription(SubscriptionRef subscription) {
            this.subscription = subscription;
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
         * The {@code FeatureRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FeatureRequest build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(items, "items");
            Utils.checkRequired(message, "message");
            Utils.checkRequired(source, "source");
            Utils.checkRequired(status, "status");
            return new FeatureRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code FeatureRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static FeatureRequest fromJson(String json) {
        return Utils.parse(json, FeatureRequest.class);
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
