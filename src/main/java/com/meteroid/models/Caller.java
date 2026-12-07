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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Who the calling credentials are.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Caller {
    @JsonProperty("instance")
    private MeInstance instance;

    @JsonProperty("key")
    private MeKey key;

    @JsonProperty("organization")
    private MeOrganization organization;

    @JsonProperty("tenant")
    private MeTenant tenant;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Caller() {}

    private Caller(Builder builder) {
        this.instance = builder.instance;
        this.key = builder.key;
        this.organization = builder.organization;
        this.tenant = builder.tenant;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Caller}.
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
        builder.instance = instance;
        builder.key = key;
        builder.organization = organization;
        builder.tenant = tenant;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code instance} property.
     *
     * @return the value, never null
     */
    public MeInstance instance() {
        return Utils.required(instance, "instance");
    }

    /**
     * The {@code key} property.
     *
     * @return the value, never null
     */
    public MeKey key() {
        return Utils.required(key, "key");
    }

    /**
     * The {@code organization} property.
     *
     * @return the value, never null
     */
    public MeOrganization organization() {
        return Utils.required(organization, "organization");
    }

    /**
     * The {@code tenant} property.
     *
     * @return the value, never null
     */
    public MeTenant tenant() {
        return Utils.required(tenant, "tenant");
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
        Caller that = (Caller) o;
        return Objects.equals(instance, that.instance)
                && Objects.equals(key, that.key)
                && Objects.equals(organization, that.organization)
                && Objects.equals(tenant, that.tenant)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(instance, key, organization, tenant, additionalProperties);
    }

    @Override
    public String toString() {
        return "Caller{"
                + "instance="
                + instance
                + ", key="
                + key
                + ", organization="
                + organization
                + ", tenant="
                + tenant
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Caller}. */
    public static final class Builder {
        private MeInstance instance;
        private MeKey key;
        private MeOrganization organization;
        private MeTenant tenant;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code instance} property.
         *
         * @param instance the value
         * @return this builder
         */
        public Builder instance(MeInstance instance) {
            this.instance = instance;
            return this;
        }

        /**
         * The {@code key} property.
         *
         * @param key the value
         * @return this builder
         */
        public Builder key(MeKey key) {
            this.key = key;
            return this;
        }

        /**
         * The {@code organization} property.
         *
         * @param organization the value
         * @return this builder
         */
        public Builder organization(MeOrganization organization) {
            this.organization = organization;
            return this;
        }

        /**
         * The {@code tenant} property.
         *
         * @param tenant the value
         * @return this builder
         */
        public Builder tenant(MeTenant tenant) {
            this.tenant = tenant;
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
         * The {@code Caller}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Caller build() {
            Utils.checkRequired(instance, "instance");
            Utils.checkRequired(key, "key");
            Utils.checkRequired(organization, "organization");
            Utils.checkRequired(tenant, "tenant");
            return new Caller(this);
        }
    }

    /**
     * Parse {@code json} as {@code Caller}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static Caller fromJson(String json) {
        return Utils.parse(json, Caller.class);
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
