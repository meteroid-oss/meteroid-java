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
import java.util.Optional;

/**
 * The license issued, with what delivers it: its activation code (online, ephemeral) or the signed
 * license (offline).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class IssuedLicenseResponse {
    @JsonProperty("activation_code")
    private String activationCode;

    @JsonProperty("offline_license")
    private String offlineLicense;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private IssuedLicenseResponse() {}

    private IssuedLicenseResponse(Builder builder) {
        this.activationCode = builder.activationCode;
        this.offlineLicense = builder.offlineLicense;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code IssuedLicenseResponse}.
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
        builder.activationCode = activationCode;
        builder.offlineLicense = offlineLicense;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The properties of {@link License}, which this schema extends.
     *
     * @return the properties of this part
     */
    public License license() {
        return Unions.convert(additionalProperties, License.class);
    }

    /**
     * Online: the one-time code the customer enters in their installation. Ephemeral: the reusable
     * code, e.g. a CI secret.
     *
     * @return the value, empty when unset
     */
    public Optional<String> activationCode() {
        return Optional.ofNullable(activationCode);
    }

    /**
     * Offline: the signed license (a JWT) to install.
     *
     * @return the value, empty when unset
     */
    public Optional<String> offlineLicense() {
        return Optional.ofNullable(offlineLicense);
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        Map<String, JsonNode> unknown = new LinkedHashMap<>(additionalProperties);
        unknown.keySet().retainAll(license().additionalProperties().keySet());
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
        IssuedLicenseResponse that = (IssuedLicenseResponse) o;
        return Objects.equals(activationCode, that.activationCode)
                && Objects.equals(offlineLicense, that.offlineLicense)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(activationCode, offlineLicense, additionalProperties);
    }

    @Override
    public String toString() {
        return "IssuedLicenseResponse{"
                + "activationCode="
                + activationCode
                + ", offlineLicense="
                + offlineLicense
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link IssuedLicenseResponse}. */
    public static final class Builder {
        private String activationCode;
        private String offlineLicense;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Sets the properties of {@link License}, which this schema extends.
         *
         * @param license the properties
         * @return this builder
         */
        public Builder license(License license) {
            additionalProperties.putAll(Utils.properties(license));
            return this;
        }

        /**
         * Online: the one-time code the customer enters in their installation. Ephemeral: the
         * reusable code, e.g. a CI secret.
         *
         * @param activationCode the value
         * @return this builder
         */
        public Builder activationCode(String activationCode) {
            this.activationCode = activationCode;
            return this;
        }

        /**
         * Offline: the signed license (a JWT) to install.
         *
         * @param offlineLicense the value
         * @return this builder
         */
        public Builder offlineLicense(String offlineLicense) {
            this.offlineLicense = offlineLicense;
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
         * The {@code IssuedLicenseResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public IssuedLicenseResponse build() {
            return new IssuedLicenseResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code IssuedLicenseResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static IssuedLicenseResponse fromJson(String json) {
        return Utils.parse(json, IssuedLicenseResponse.class);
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
