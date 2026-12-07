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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * A quote sent, with the signing link of each signer emailed.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SentQuote {
    @JsonProperty("quote")
    private Quote quote;

    @JsonProperty("signing_links")
    private List<SigningLink> signingLinks;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SentQuote() {}

    private SentQuote(Builder builder) {
        this.quote = builder.quote;
        this.signingLinks = Utils.copyList(builder.signingLinks);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SentQuote}.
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
        builder.quote = quote;
        builder.signingLinks = Utils.mutableList(signingLinks);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code quote} property.
     *
     * @return the value, never null
     */
    public Quote quote() {
        return Utils.required(quote, "quote");
    }

    /**
     * The {@code signing_links} property.
     *
     * @return the value, never null
     */
    public List<SigningLink> signingLinks() {
        return Utils.required(signingLinks, "signing_links");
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
        SentQuote that = (SentQuote) o;
        return Objects.equals(quote, that.quote)
                && Objects.equals(signingLinks, that.signingLinks)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(quote, signingLinks, additionalProperties);
    }

    @Override
    public String toString() {
        return "SentQuote{"
                + "quote="
                + quote
                + ", signingLinks="
                + signingLinks
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SentQuote}. */
    public static final class Builder {
        private Quote quote;
        private List<SigningLink> signingLinks;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code quote} property.
         *
         * @param quote the value
         * @return this builder
         */
        public Builder quote(Quote quote) {
            this.quote = quote;
            return this;
        }

        /**
         * The {@code signing_links} property.
         *
         * @param signingLinks the value
         * @return this builder
         */
        public Builder signingLinks(List<SigningLink> signingLinks) {
            this.signingLinks = Utils.mutableList(signingLinks);
            return this;
        }

        /**
         * Adds an item to {@code signing_links}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSigningLinksItem(SigningLink item) {
            if (this.signingLinks == null) {
                this.signingLinks = new ArrayList<>();
            }
            this.signingLinks.add(item);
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
         * The {@code SentQuote}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SentQuote build() {
            Utils.checkRequired(quote, "quote");
            Utils.checkRequired(signingLinks, "signing_links");
            return new SentQuote(this);
        }
    }

    /**
     * Parse {@code json} as {@code SentQuote}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static SentQuote fromJson(String json) {
        return Utils.parse(json, SentQuote.class);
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
