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
 * The instance serving the API.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class MeInstance {
    @JsonProperty("edition")
    private Edition edition;

    @JsonProperty("license")
    private MeLicense license;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private MeInstance() {}

    private MeInstance(Builder builder) {
        this.edition = builder.edition;
        this.license = builder.license;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code MeInstance}.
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
        builder.edition = edition;
        builder.license = license;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code edition} property.
     *
     * @return the value, never null
     */
    public Edition edition() {
        return Utils.required(edition, "edition");
    }

    /**
     * A self-hosted Enterprise instance's license; absent in the other editions.
     *
     * @return the value, empty when unset
     */
    public Optional<MeLicense> license() {
        return Optional.ofNullable(license);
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
        MeInstance that = (MeInstance) o;
        return Objects.equals(edition, that.edition)
                && Objects.equals(license, that.license)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(edition, license, additionalProperties);
    }

    @Override
    public String toString() {
        return "MeInstance{"
                + "edition="
                + edition
                + ", license="
                + license
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link MeInstance}. */
    public static final class Builder {
        private Edition edition;
        private MeLicense license;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code edition} property.
         *
         * @param edition the value
         * @return this builder
         */
        public Builder edition(Edition edition) {
            this.edition = edition;
            return this;
        }

        /**
         * The {@code edition} property.
         *
         * @param edition the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder edition(String edition) {
            return edition(Edition.of(edition));
        }

        /**
         * A self-hosted Enterprise instance's license; absent in the other editions.
         *
         * @param license the value
         * @return this builder
         */
        public Builder license(MeLicense license) {
            this.license = license;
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
         * The {@code MeInstance}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public MeInstance build() {
            Utils.checkRequired(edition, "edition");
            return new MeInstance(this);
        }
    }

    /**
     * Parse {@code json} as {@code MeInstance}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static MeInstance fromJson(String json) {
        return Utils.parse(json, MeInstance.class);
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
