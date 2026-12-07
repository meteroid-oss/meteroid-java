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

/**
 * An OAuth application of the platform: what an organization authorizes on the consent screen, and
 * the client that exchanges its codes for tokens at <code>/api/v2/oauth/token</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OAuthApp {
    @JsonProperty("active")
    private Boolean active;

    @JsonProperty("client_id")
    private String clientId;

    @JsonProperty("client_secret_hint")
    private String clientSecretHint;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("id")
    private String id;

    @JsonProperty("name")
    private String name;

    @JsonProperty("redirect_uris")
    private List<String> redirectUris;

    @JsonProperty("scopes")
    private List<String> scopes;

    @JsonProperty("updated_at")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OAuthApp() {}

    private OAuthApp(Builder builder) {
        this.active = builder.active;
        this.clientId = builder.clientId;
        this.clientSecretHint = builder.clientSecretHint;
        this.createdAt = builder.createdAt;
        this.id = builder.id;
        this.name = builder.name;
        this.redirectUris = Utils.copyList(builder.redirectUris);
        this.scopes = Utils.copyList(builder.scopes);
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OAuthApp}.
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
        builder.active = active;
        builder.clientId = clientId;
        builder.clientSecretHint = clientSecretHint;
        builder.createdAt = createdAt;
        builder.id = id;
        builder.name = name;
        builder.redirectUris = Utils.mutableList(redirectUris);
        builder.scopes = Utils.mutableList(scopes);
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * An inactive app cannot be authorized.
     *
     * @return the value, never null
     */
    public Boolean active() {
        return Utils.required(active, "active");
    }

    /**
     * The OAuth <code>client_id</code> the app's client authenticates with.
     *
     * @return the value, never null
     */
    public String clientId() {
        return Utils.required(clientId, "client_id");
    }

    /**
     * The secret's last characters, to tell which one a client holds.
     *
     * @return the value, never null
     */
    public String clientSecretHint() {
        return Utils.required(clientSecretHint, "client_secret_hint");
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
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * Where the authorization endpoint may send the code back, matched exactly.
     *
     * @return the value, never null
     */
    public List<String> redirectUris() {
        return Utils.required(redirectUris, "redirect_uris");
    }

    /**
     * The scopes the app may be granted (<code>connect:full</code>, <code>billing:read</code>…),
     * OAuth's own names.
     *
     * @return the value, never null
     */
    public List<String> scopes() {
        return Utils.required(scopes, "scopes");
    }

    /**
     * Null: never changed since its creation.
     *
     * @return the value, empty when null
     */
    public Optional<OffsetDateTime> updatedAt() {
        return Optional.ofNullable(updatedAt);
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
        OAuthApp that = (OAuthApp) o;
        return Objects.equals(active, that.active)
                && Objects.equals(clientId, that.clientId)
                && Objects.equals(clientSecretHint, that.clientSecretHint)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(redirectUris, that.redirectUris)
                && Objects.equals(scopes, that.scopes)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                active,
                clientId,
                clientSecretHint,
                createdAt,
                id,
                name,
                redirectUris,
                scopes,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "OAuthApp{"
                + "active="
                + active
                + ", clientId="
                + clientId
                + ", clientSecretHint="
                + clientSecretHint
                + ", createdAt="
                + createdAt
                + ", id="
                + id
                + ", name="
                + name
                + ", redirectUris="
                + redirectUris
                + ", scopes="
                + scopes
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OAuthApp}. */
    public static final class Builder {
        private Boolean active;
        private String clientId;
        private String clientSecretHint;
        private OffsetDateTime createdAt;
        private String id;
        private String name;
        private List<String> redirectUris;
        private List<String> scopes;
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * An inactive app cannot be authorized.
         *
         * @param active the value
         * @return this builder
         */
        public Builder active(Boolean active) {
            this.active = active;
            return this;
        }

        /**
         * The OAuth <code>client_id</code> the app's client authenticates with.
         *
         * @param clientId the value
         * @return this builder
         */
        public Builder clientId(String clientId) {
            this.clientId = clientId;
            return this;
        }

        /**
         * The secret's last characters, to tell which one a client holds.
         *
         * @param clientSecretHint the value
         * @return this builder
         */
        public Builder clientSecretHint(String clientSecretHint) {
            this.clientSecretHint = clientSecretHint;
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
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Where the authorization endpoint may send the code back, matched exactly.
         *
         * @param redirectUris the value
         * @return this builder
         */
        public Builder redirectUris(List<String> redirectUris) {
            this.redirectUris = Utils.mutableList(redirectUris);
            return this;
        }

        /**
         * Adds an item to {@code redirect_uris}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRedirectUrisItem(String item) {
            if (this.redirectUris == null) {
                this.redirectUris = new ArrayList<>();
            }
            this.redirectUris.add(item);
            return this;
        }

        /**
         * The scopes the app may be granted (<code>connect:full</code>, <code>billing:read</code>
         * …), OAuth's own names.
         *
         * @param scopes the value
         * @return this builder
         */
        public Builder scopes(List<String> scopes) {
            this.scopes = Utils.mutableList(scopes);
            return this;
        }

        /**
         * Adds an item to {@code scopes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addScopesItem(String item) {
            if (this.scopes == null) {
                this.scopes = new ArrayList<>();
            }
            this.scopes.add(item);
            return this;
        }

        /**
         * Null: never changed since its creation.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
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
         * The {@code OAuthApp}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OAuthApp build() {
            Utils.checkRequired(active, "active");
            Utils.checkRequired(clientId, "client_id");
            Utils.checkRequired(clientSecretHint, "client_secret_hint");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(redirectUris, "redirect_uris");
            Utils.checkRequired(scopes, "scopes");
            return new OAuthApp(this);
        }
    }

    /**
     * Parse {@code json} as {@code OAuthApp}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static OAuthApp fromJson(String json) {
        return Utils.parse(json, OAuthApp.class);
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
