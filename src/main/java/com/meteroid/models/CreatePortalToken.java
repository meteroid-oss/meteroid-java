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

/**
 * The token asked for; the body may be left out (a day, every scope).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreatePortalToken {
    @JsonProperty("attributes")
    private Map<String, String> attributes;

    @JsonProperty("expires_in")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> expiresIn = JsonField.missing();

    @JsonProperty("resource")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ResourceName> resource = JsonField.missing();

    @JsonProperty("return_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> returnUrl = JsonField.missing();

    @JsonProperty("scopes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<PortalScope>> scopes = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreatePortalToken() {}

    private CreatePortalToken(Builder builder) {
        this.attributes = Utils.copyMap(builder.attributes);
        this.expiresIn = builder.expiresIn;
        this.resource = builder.resource;
        this.returnUrl = builder.returnUrl;
        this.scopes = builder.scopes.map(Utils::copyList);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreatePortalToken}.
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
        builder.attributes = Utils.mutableMap(attributes);
        builder.expiresIn = expiresIn;
        builder.resource = resource;
        builder.returnUrl = returnUrl;
        builder.scopes = scopes.map(Utils::mutableList);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The attributes it may assert, <code>{"site.environment": "staging"}</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, String>> attributes() {
        return Optional.ofNullable(attributes);
    }

    /**
     * Lifetime in seconds, 60 to 2592000 (30 days); a day by default.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> expiresIn() {
        return expiresIn.asOptional();
    }

    /**
     * The one resource a browser holding the token may check and read the entitlements of (<code>
     * {"id": …}</code> or <code>{"type": …, "key": …}</code>); without it, the customer only.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ResourceName> resource() {
        return resource.asOptional();
    }

    /**
     * Your page to send the customer back to after a payment provider's own page (adding a card or
     * a mandate, paying an invoice), with <code>
     * meteroid_status=succeeded|processing|failed|canceled</code>. A hint for your UI: confirm
     * through the API or a webhook. Without it, the customer stays on the portal. An embedded
     * portal ignores it: its tab closes and the embed reports the outcome.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> returnUrl() {
        return returnUrl.asOptional();
    }

    /**
     * Every scope by default; <code>["read"]</code> for a token that only reads, e.g. to gate
     * features in a browser.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<PortalScope>> scopes() {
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
        CreatePortalToken that = (CreatePortalToken) o;
        return Objects.equals(attributes, that.attributes)
                && Objects.equals(expiresIn, that.expiresIn)
                && Objects.equals(resource, that.resource)
                && Objects.equals(returnUrl, that.returnUrl)
                && Objects.equals(scopes, that.scopes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                attributes, expiresIn, resource, returnUrl, scopes, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreatePortalToken{"
                + "attributes="
                + attributes
                + ", expiresIn="
                + expiresIn
                + ", resource="
                + resource
                + ", returnUrl="
                + returnUrl
                + ", scopes="
                + scopes
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreatePortalToken}. */
    public static final class Builder {
        private Map<String, String> attributes;
        private JsonField<Integer> expiresIn = JsonField.missing();
        private JsonField<ResourceName> resource = JsonField.missing();
        private JsonField<String> returnUrl = JsonField.missing();
        private JsonField<List<PortalScope>> scopes = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The attributes it may assert, <code>{"site.environment": "staging"}</code>.
         *
         * @param attributes the value
         * @return this builder
         */
        public Builder attributes(Map<String, String> attributes) {
            this.attributes = Utils.mutableMap(attributes);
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
            if (this.attributes == null) {
                this.attributes = new LinkedHashMap<>();
            }
            this.attributes.put(key, item);
            return this;
        }

        /**
         * Lifetime in seconds, 60 to 2592000 (30 days); a day by default.
         *
         * @param expiresIn the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expiresIn(Integer expiresIn) {
            this.expiresIn = JsonField.ofNullable(expiresIn);
            return this;
        }

        /**
         * The one resource a browser holding the token may check and read the entitlements of (
         * <code>{"id": …}</code> or <code>{"type": …, "key": …}</code>); without it, the customer
         * only.
         *
         * @param resource the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resource(ResourceName resource) {
            this.resource = JsonField.ofNullable(resource);
            return this;
        }

        /**
         * Your page to send the customer back to after a payment provider's own page (adding a card
         * or a mandate, paying an invoice), with <code>
         * meteroid_status=succeeded|processing|failed|canceled</code>. A hint for your UI: confirm
         * through the API or a webhook. Without it, the customer stays on the portal. An embedded
         * portal ignores it: its tab closes and the embed reports the outcome.
         *
         * @param returnUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder returnUrl(String returnUrl) {
            this.returnUrl = JsonField.ofNullable(returnUrl);
            return this;
        }

        /**
         * Every scope by default; <code>["read"]</code> for a token that only reads, e.g. to gate
         * features in a browser.
         *
         * @param scopes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scopes(List<PortalScope> scopes) {
            this.scopes = JsonField.ofNullable(Utils.mutableList(scopes));
            return this;
        }

        /**
         * Adds an item to {@code scopes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addScopesItem(PortalScope item) {
            List<PortalScope> items = this.scopes.orNull();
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
         * The {@code CreatePortalToken}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreatePortalToken build() {
            return new CreatePortalToken(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreatePortalToken}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreatePortalToken fromJson(String json) {
        return Utils.parse(json, CreatePortalToken.class);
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
