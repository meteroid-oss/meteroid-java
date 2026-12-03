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
public final class CustomerPortalTokenRequest {
    @JsonProperty("attributes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, String>> attributes = JsonField.missing();

    @JsonProperty("expires_in_seconds")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> expiresInSeconds = JsonField.missing();

    @JsonProperty("resources")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, String>> resources = JsonField.missing();

    @JsonProperty("scopes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<CustomerPortalScope>> scopes = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CustomerPortalTokenRequest() {}

    private CustomerPortalTokenRequest(Builder builder) {
        this.attributes = builder.attributes.map(Utils::copyMap);
        this.expiresInSeconds = builder.expiresInSeconds;
        this.resources = builder.resources.map(Utils::copyMap);
        this.scopes = builder.scopes.map(Utils::copyList);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CustomerPortalTokenRequest}.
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
        builder.attributes = attributes.map(Utils::mutableMap);
        builder.expiresInSeconds = expiresInSeconds;
        builder.resources = resources.map(Utils::mutableMap);
        builder.scopes = scopes.map(Utils::mutableList);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Attributes of that resource the token asserts, e.g. <code>{"site.environment": "staging"}
     * </code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, String>> attributes() {
        return attributes.asOptional();
    }

    /**
     * Token lifetime in seconds. Defaults to 86400 (24 hours). Must be between 60 and 2592000 (30
     * days).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> expiresInSeconds() {
        return expiresInSeconds.asOptional();
    }

    /**
     * The one resource the token's entitlement checks are for, by one of its type's keys, e.g.
     * <code>{"site_id": "s1"}</code>. The client API refuses any other; without it, the customer
     * only.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, String>> resources() {
        return resources.asOptional();
    }

    /**
     * Scopes granted to the token. Defaults to <code>["read", "manage"]</code>. Use <code>["read"]
     * </code> for tokens that only read billing state, e.g. to gate features in a browser.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<CustomerPortalScope>> scopes() {
        return scopes.asOptional();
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
        CustomerPortalTokenRequest that = (CustomerPortalTokenRequest) o;
        return Objects.equals(attributes, that.attributes)
                && Objects.equals(expiresInSeconds, that.expiresInSeconds)
                && Objects.equals(resources, that.resources)
                && Objects.equals(scopes, that.scopes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(attributes, expiresInSeconds, resources, scopes, additionalProperties);
    }

    @Override
    public String toString() {
        return "CustomerPortalTokenRequest{"
                + "attributes="
                + attributes
                + ", expiresInSeconds="
                + expiresInSeconds
                + ", resources="
                + resources
                + ", scopes="
                + scopes
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CustomerPortalTokenRequest}. */
    public static final class Builder {
        private JsonField<Map<String, String>> attributes = JsonField.missing();
        private JsonField<Integer> expiresInSeconds = JsonField.missing();
        private JsonField<Map<String, String>> resources = JsonField.missing();
        private JsonField<List<CustomerPortalScope>> scopes = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Attributes of that resource the token asserts, e.g. <code>{"site.environment": "staging"}
         * </code>.
         *
         * @param attributes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder attributes(Map<String, String> attributes) {
            this.attributes = JsonField.ofNullable(Utils.mutableMap(attributes));
            return this;
        }

        /**
         * Puts an entry in {@code attributes}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putAttributesItem(String key, String item) {
            Map<String, String> items = this.attributes.orNull();
            if (items == null) {
                items = new LinkedHashMap<>();
                this.attributes = JsonField.ofNullable(items);
            }
            items.put(key, item);
            return this;
        }

        /**
         * Token lifetime in seconds. Defaults to 86400 (24 hours). Must be between 60 and 2592000
         * (30 days).
         *
         * @param expiresInSeconds the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expiresInSeconds(Integer expiresInSeconds) {
            this.expiresInSeconds = JsonField.ofNullable(expiresInSeconds);
            return this;
        }

        /**
         * The one resource the token's entitlement checks are for, by one of its type's keys, e.g.
         * <code>{"site_id": "s1"}</code>. The client API refuses any other; without it, the
         * customer only.
         *
         * @param resources the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resources(Map<String, String> resources) {
            this.resources = JsonField.ofNullable(Utils.mutableMap(resources));
            return this;
        }

        /**
         * Puts an entry in {@code resources}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putResourcesItem(String key, String item) {
            Map<String, String> items = this.resources.orNull();
            if (items == null) {
                items = new LinkedHashMap<>();
                this.resources = JsonField.ofNullable(items);
            }
            items.put(key, item);
            return this;
        }

        /**
         * Scopes granted to the token. Defaults to <code>["read", "manage"]</code>. Use <code>
         * ["read"]</code> for tokens that only read billing state, e.g. to gate features in a
         * browser.
         *
         * @param scopes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scopes(List<CustomerPortalScope> scopes) {
            this.scopes = JsonField.ofNullable(Utils.mutableList(scopes));
            return this;
        }

        /**
         * Adds an item to {@code scopes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addScopesItem(CustomerPortalScope item) {
            List<CustomerPortalScope> items = this.scopes.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.scopes = JsonField.ofNullable(items);
            }
            items.add(item);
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
         * The {@code CustomerPortalTokenRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CustomerPortalTokenRequest build() {
            return new CustomerPortalTokenRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CustomerPortalTokenRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CustomerPortalTokenRequest fromJson(String json) {
        return Utils.parse(json, CustomerPortalTokenRequest.class);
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
