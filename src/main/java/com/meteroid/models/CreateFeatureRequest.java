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
public final class CreateFeatureRequest {
    @JsonProperty("customer")
    private String customer;

    @JsonProperty("items")
    private List<CreateFeatureRequestItem> items;

    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("requested_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> requestedBy = JsonField.missing();

    @JsonProperty("resource")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ResourceName> resource = JsonField.missing();

    @JsonProperty("subscription")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> subscription = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateFeatureRequest() {}

    private CreateFeatureRequest(Builder builder) {
        this.customer = builder.customer;
        this.items = Utils.copyList(builder.items);
        this.message = builder.message;
        this.requestedBy = builder.requestedBy;
        this.resource = builder.resource;
        this.subscription = builder.subscription;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateFeatureRequest}.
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
        builder.items = Utils.mutableList(items);
        builder.message = message;
        builder.requestedBy = requestedBy;
        builder.resource = resource;
        builder.subscription = subscription;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The customer, by id or external id.
     *
     * @return the value, never null
     */
    public String customer() {
        return Utils.required(customer, "customer");
    }

    /**
     * 1 to 20 things asked for, each once.
     *
     * @return the value, never null
     */
    public List<CreateFeatureRequestItem> items() {
        return Utils.required(items, "items");
    }

    /**
     * The {@code message} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> message() {
        return message.asOptional();
    }

    /**
     * Who asked (an email or a name).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> requestedBy() {
        return requestedBy.asOptional();
    }

    /**
     * One of the customer's stored resources the request is about.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ResourceName> resource() {
        return resource.asOptional();
    }

    /**
     * One of the customer's subscriptions the request is about, by id or external id.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> subscription() {
        return subscription.asOptional();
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
        CreateFeatureRequest that = (CreateFeatureRequest) o;
        return Objects.equals(customer, that.customer)
                && Objects.equals(items, that.items)
                && Objects.equals(message, that.message)
                && Objects.equals(requestedBy, that.requestedBy)
                && Objects.equals(resource, that.resource)
                && Objects.equals(subscription, that.subscription)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                customer,
                items,
                message,
                requestedBy,
                resource,
                subscription,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateFeatureRequest{"
                + "customer="
                + customer
                + ", items="
                + items
                + ", message="
                + message
                + ", requestedBy="
                + requestedBy
                + ", resource="
                + resource
                + ", subscription="
                + subscription
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateFeatureRequest}. */
    public static final class Builder {
        private String customer;
        private List<CreateFeatureRequestItem> items;
        private JsonField<String> message = JsonField.missing();
        private JsonField<String> requestedBy = JsonField.missing();
        private JsonField<ResourceName> resource = JsonField.missing();
        private JsonField<String> subscription = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The customer, by id or external id.
         *
         * @param customer the value
         * @return this builder
         */
        public Builder customer(String customer) {
            this.customer = customer;
            return this;
        }

        /**
         * 1 to 20 things asked for, each once.
         *
         * @param items the value
         * @return this builder
         */
        public Builder items(List<CreateFeatureRequestItem> items) {
            this.items = Utils.mutableList(items);
            return this;
        }

        /**
         * Adds an item to {@code items}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addItemsItem(CreateFeatureRequestItem item) {
            if (this.items == null) {
                this.items = new ArrayList<>();
            }
            this.items.add(item);
            return this;
        }

        /**
         * The {@code message} property.
         *
         * @param message the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder message(String message) {
            this.message = JsonField.ofNullable(message);
            return this;
        }

        /**
         * Who asked (an email or a name).
         *
         * @param requestedBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder requestedBy(String requestedBy) {
            this.requestedBy = JsonField.ofNullable(requestedBy);
            return this;
        }

        /**
         * One of the customer's stored resources the request is about.
         *
         * @param resource the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resource(ResourceName resource) {
            this.resource = JsonField.ofNullable(resource);
            return this;
        }

        /**
         * One of the customer's subscriptions the request is about, by id or external id.
         *
         * @param subscription the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder subscription(String subscription) {
            this.subscription = JsonField.ofNullable(subscription);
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
         * The {@code CreateFeatureRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateFeatureRequest build() {
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(items, "items");
            return new CreateFeatureRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateFeatureRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreateFeatureRequest fromJson(String json) {
        return Utils.parse(json, CreateFeatureRequest.class);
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
