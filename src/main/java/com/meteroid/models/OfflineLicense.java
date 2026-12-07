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
 * A signed license for an air-gapped installation, and the license it was signed from.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OfflineLicense {
    @JsonProperty("license")
    private License license;

    @JsonProperty("offline_license")
    private String offlineLicense;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OfflineLicense() {}

    private OfflineLicense(Builder builder) {
        this.license = builder.license;
        this.offlineLicense = builder.offlineLicense;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OfflineLicense}.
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
        builder.license = license;
        builder.offlineLicense = offlineLicense;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The license it was signed from.
     *
     * @return the value, never null
     */
    public License license() {
        return Utils.required(license, "license");
    }

    /**
     * The signed license (a JWT) to install.
     *
     * @return the value, never null
     */
    public String offlineLicense() {
        return Utils.required(offlineLicense, "offline_license");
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
        OfflineLicense that = (OfflineLicense) o;
        return Objects.equals(license, that.license)
                && Objects.equals(offlineLicense, that.offlineLicense)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(license, offlineLicense, additionalProperties);
    }

    @Override
    public String toString() {
        return "OfflineLicense{"
                + "license="
                + license
                + ", offlineLicense="
                + offlineLicense
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OfflineLicense}. */
    public static final class Builder {
        private License license;
        private String offlineLicense;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The license it was signed from.
         *
         * @param license the value
         * @return this builder
         */
        public Builder license(License license) {
            this.license = license;
            return this;
        }

        /**
         * The signed license (a JWT) to install.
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
         * The {@code OfflineLicense}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OfflineLicense build() {
            Utils.checkRequired(license, "license");
            Utils.checkRequired(offlineLicense, "offline_license");
            return new OfflineLicense(this);
        }
    }

    /**
     * Parse {@code json} as {@code OfflineLicense}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static OfflineLicense fromJson(String json) {
        return Utils.parse(json, OfflineLicense.class);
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
