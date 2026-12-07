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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * An express account to create, pending until its owner onboards.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateConnectedAccount {
    @JsonProperty("country")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> country = JsonField.missing();

    @JsonProperty("email")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> email = JsonField.missing();

    @JsonProperty("metadata")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, Object>> metadata = JsonField.missing();

    @JsonProperty("mode")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OnboardingMode> mode = JsonField.missing();

    @JsonProperty("organization_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> organizationName = JsonField.missing();

    @JsonProperty("redirect_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> redirectUrl = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateConnectedAccount() {}

    private CreateConnectedAccount(Builder builder) {
        this.country = builder.country;
        this.email = builder.email;
        this.metadata = builder.metadata.map(Utils::copyMap);
        this.mode = builder.mode;
        this.organizationName = builder.organizationName;
        this.redirectUrl = builder.redirectUrl;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateConnectedAccount}.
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
        builder.metadata = metadata.map(Utils::mutableMap);
        builder.mode = mode;
        builder.organizationName = organizationName;
        builder.redirectUrl = redirectUrl;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The organization's country, ISO 3166-1 alpha-2.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> country() {
        return country.asOptional();
    }

    /**
     * Who is invited to onboard; a platform has one pending account per email.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> email() {
        return email.asOptional();
    }

    /**
     * A JSON object of the platform's own, read back on the account.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, Object>> metadata() {
        return metadata.asOptional();
    }

    /**
     * <code>express</code> (the platform's API key acts for it) when left out, or <code>full</code>
     * (its owner also signs in).
     *
     * @return the value, empty when unset or null
     */
    public Optional<OnboardingMode> mode() {
        return mode.asOptional();
    }

    /**
     * The organization onboarding creates.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> organizationName() {
        return organizationName.asOptional();
    }

    /**
     * Where the onboarding page links back to: an absolute http(s) URL.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> redirectUrl() {
        return redirectUrl.asOptional();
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
        CreateConnectedAccount that = (CreateConnectedAccount) o;
        return Objects.equals(country, that.country)
                && Objects.equals(email, that.email)
                && Objects.equals(metadata, that.metadata)
                && Objects.equals(mode, that.mode)
                && Objects.equals(organizationName, that.organizationName)
                && Objects.equals(redirectUrl, that.redirectUrl)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                country,
                email,
                metadata,
                mode,
                organizationName,
                redirectUrl,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateConnectedAccount{"
                + "country="
                + country
                + ", email="
                + email
                + ", metadata="
                + metadata
                + ", mode="
                + mode
                + ", organizationName="
                + organizationName
                + ", redirectUrl="
                + redirectUrl
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateConnectedAccount}. */
    public static final class Builder {
        private JsonField<String> country = JsonField.missing();
        private JsonField<String> email = JsonField.missing();
        private JsonField<Map<String, Object>> metadata = JsonField.missing();
        private JsonField<OnboardingMode> mode = JsonField.missing();
        private JsonField<String> organizationName = JsonField.missing();
        private JsonField<String> redirectUrl = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The organization's country, ISO 3166-1 alpha-2.
         *
         * @param country the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder country(String country) {
            this.country = JsonField.ofNullable(country);
            return this;
        }

        /**
         * Who is invited to onboard; a platform has one pending account per email.
         *
         * @param email the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder email(String email) {
            this.email = JsonField.ofNullable(email);
            return this;
        }

        /**
         * A JSON object of the platform's own, read back on the account.
         *
         * @param metadata the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder metadata(Map<String, Object> metadata) {
            this.metadata = JsonField.ofNullable(Utils.mutableMap(metadata));
            return this;
        }

        /**
         * Puts an entry in {@code metadata}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putMetadataItem(String key, Object item) {
            Map<String, Object> items = this.metadata.orNull();
            if (items == null) {
                items = new LinkedHashMap<>();
                this.metadata = JsonField.ofNullable(items);
            }
            items.put(key, item);
            return this;
        }

        /**
         * <code>express</code> (the platform's API key acts for it) when left out, or <code>full
         * </code> (its owner also signs in).
         *
         * @param mode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder mode(OnboardingMode mode) {
            this.mode = JsonField.ofNullable(mode);
            return this;
        }

        /**
         * The organization onboarding creates.
         *
         * @param organizationName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder organizationName(String organizationName) {
            this.organizationName = JsonField.ofNullable(organizationName);
            return this;
        }

        /**
         * Where the onboarding page links back to: an absolute http(s) URL.
         *
         * @param redirectUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder redirectUrl(String redirectUrl) {
            this.redirectUrl = JsonField.ofNullable(redirectUrl);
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
         * The {@code CreateConnectedAccount}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateConnectedAccount build() {
            return new CreateConnectedAccount(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateConnectedAccount}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreateConnectedAccount fromJson(String json) {
        return Utils.parse(json, CreateConnectedAccount.class);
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
