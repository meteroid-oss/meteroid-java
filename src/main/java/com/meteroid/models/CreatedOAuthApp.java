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
import com.meteroid.internal.Unions;
import com.meteroid.internal.Utils;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * The app created, with its client secret: shown once, never read again (rotate it for another).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreatedOAuthApp {
    @JsonProperty("client_secret")
    private String clientSecret;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreatedOAuthApp() {}

    private CreatedOAuthApp(Builder builder) {
        this.clientSecret = builder.clientSecret;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreatedOAuthApp}.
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
        builder.clientSecret = clientSecret;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The properties of {@link OAuthApp}, which this schema extends.
     *
     * @return the properties of this part
     */
    public OAuthApp oAuthApp() {
        return Unions.convert(additionalProperties, OAuthApp.class);
    }

    /**
     * The OAuth <code>client_secret</code>, a bearer credential: keep it secret.
     *
     * @return the value, never null
     */
    public String clientSecret() {
        return Utils.required(clientSecret, "client_secret");
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        Map<String, JsonNode> unknown = new LinkedHashMap<>(additionalProperties);
        unknown.keySet().retainAll(oAuthApp().additionalProperties().keySet());
        return Collections.unmodifiableMap(unknown);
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
        CreatedOAuthApp that = (CreatedOAuthApp) o;
        return Objects.equals(clientSecret, that.clientSecret)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(clientSecret, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreatedOAuthApp{"
                + "clientSecret="
                + clientSecret
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreatedOAuthApp}. */
    public static final class Builder {
        private String clientSecret;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Sets the properties of {@link OAuthApp}, which this schema extends.
         *
         * @param oAuthApp the properties
         * @return this builder
         */
        public Builder oAuthApp(OAuthApp oAuthApp) {
            additionalProperties.putAll(Utils.properties(oAuthApp));
            return this;
        }

        /**
         * The OAuth <code>client_secret</code>, a bearer credential: keep it secret.
         *
         * @param clientSecret the value
         * @return this builder
         */
        public Builder clientSecret(String clientSecret) {
            this.clientSecret = clientSecret;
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
         * The {@code CreatedOAuthApp}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreatedOAuthApp build() {
            Utils.checkRequired(clientSecret, "client_secret");
            return new CreatedOAuthApp(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreatedOAuthApp}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreatedOAuthApp fromJson(String json) {
        return Utils.parse(json, CreatedOAuthApp.class);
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
