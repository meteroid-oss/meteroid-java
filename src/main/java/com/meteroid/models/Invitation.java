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
import java.util.Optional;

/**
 * Who was invited to onboard an express account, as the platform created it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Invitation {
    @JsonProperty("country")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private String country;

    @JsonProperty("email")
    private String email;

    @JsonProperty("organization_name")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private String organizationName;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Invitation() {}

    private Invitation(Builder builder) {
        this.country = builder.country;
        this.email = builder.email;
        this.organizationName = builder.organizationName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Invitation}.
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
        builder.country = country;
        builder.email = email;
        builder.organizationName = organizationName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The organization's country, ISO 3166-1 alpha-2.
     *
     * @return the value, empty when null
     */
    public Optional<String> country() {
        return Optional.ofNullable(country);
    }

    /**
     * Who is invited to onboard.
     *
     * @return the value, never null
     */
    public String email() {
        return Utils.required(email, "email");
    }

    /**
     * The organization onboarding creates.
     *
     * @return the value, empty when null
     */
    public Optional<String> organizationName() {
        return Optional.ofNullable(organizationName);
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
        Invitation that = (Invitation) o;
        return Objects.equals(country, that.country)
                && Objects.equals(email, that.email)
                && Objects.equals(organizationName, that.organizationName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(country, email, organizationName, additionalProperties);
    }

    @Override
    public String toString() {
        return "Invitation{"
                + "country="
                + country
                + ", email="
                + email
                + ", organizationName="
                + organizationName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Invitation}. */
    public static final class Builder {
        private String country;
        private String email;
        private String organizationName;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The organization's country, ISO 3166-1 alpha-2.
         *
         * @param country the value
         * @return this builder
         */
        public Builder country(String country) {
            this.country = country;
            return this;
        }

        /**
         * Who is invited to onboard.
         *
         * @param email the value
         * @return this builder
         */
        public Builder email(String email) {
            this.email = email;
            return this;
        }

        /**
         * The organization onboarding creates.
         *
         * @param organizationName the value
         * @return this builder
         */
        public Builder organizationName(String organizationName) {
            this.organizationName = organizationName;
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
         * The {@code Invitation}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Invitation build() {
            Utils.checkRequired(email, "email");
            return new Invitation(this);
        }
    }

    /**
     * Parse {@code json} as {@code Invitation}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static Invitation fromJson(String json) {
        return Utils.parse(json, Invitation.class);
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
