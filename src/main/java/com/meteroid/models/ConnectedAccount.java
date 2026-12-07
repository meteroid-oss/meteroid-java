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
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * An organization connected to the platform: one it created and onboarded (<code>express</code>),
 * or one that authorized it through OAuth (<code>standard</code>).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ConnectedAccount {
    @JsonProperty("connected_organization")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private String connectedOrganization;

    @JsonProperty("connected_tenant")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private String connectedTenant;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("id")
    private String id;

    @JsonProperty("invitation")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private Invitation invitation;

    @JsonProperty("metadata")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private Map<String, Object> metadata;

    @JsonProperty("onboarding_completed_at")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private OffsetDateTime onboardingCompletedAt;

    @JsonProperty("onboarding_mode")
    private OnboardingMode onboardingMode;

    @JsonProperty("platform_customer")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private CustomerRef platformCustomer;

    @JsonProperty("revoked_at")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private OffsetDateTime revokedAt;

    @JsonProperty("status")
    private ConnectionStatus status;

    @JsonProperty("type")
    private ConnectionType type;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ConnectedAccount() {}

    private ConnectedAccount(Builder builder) {
        this.connectedOrganization = builder.connectedOrganization;
        this.connectedTenant = builder.connectedTenant;
        this.createdAt = builder.createdAt;
        this.id = builder.id;
        this.invitation = builder.invitation;
        this.metadata = Utils.copyMap(builder.metadata);
        this.onboardingCompletedAt = builder.onboardingCompletedAt;
        this.onboardingMode = builder.onboardingMode;
        this.platformCustomer = builder.platformCustomer;
        this.revokedAt = builder.revokedAt;
        this.status = builder.status;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ConnectedAccount}.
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
        builder.connectedOrganization = connectedOrganization;
        builder.connectedTenant = connectedTenant;
        builder.createdAt = createdAt;
        builder.id = id;
        builder.invitation = invitation;
        builder.metadata = Utils.mutableMap(metadata);
        builder.onboardingCompletedAt = onboardingCompletedAt;
        builder.onboardingMode = onboardingMode;
        builder.platformCustomer = platformCustomer;
        builder.revokedAt = revokedAt;
        builder.status = status;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The organization the account is, once onboarded.
     *
     * @return the value, empty when null
     */
    public Optional<String> connectedOrganization() {
        return Optional.ofNullable(connectedOrganization);
    }

    /**
     * An express account's tenant. A standard account's tenant is named per request (<code>
     * x-meteroid-tenant</code>), its first one by default.
     *
     * @return the value, empty when null
     */
    public Optional<String> connectedTenant() {
        return Optional.ofNullable(connectedTenant);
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
     * An express account's invitation; none for a standard account.
     *
     * @return the value, empty when null
     */
    public Optional<Invitation> invitation() {
        return Optional.ofNullable(invitation);
    }

    /**
     * The platform's own JSON object.
     *
     * @return the value, empty when null
     */
    public Optional<Map<String, Object>> metadata() {
        return Optional.ofNullable(metadata);
    }

    /**
     * Null until the account is onboarded.
     *
     * @return the value, empty when null
     */
    public Optional<OffsetDateTime> onboardingCompletedAt() {
        return Optional.ofNullable(onboardingCompletedAt);
    }

    /**
     * <code>express</code>: the platform's API key acts for it, no user signs in; <code>full</code>
     * : its owner also signs in.
     *
     * @return the value, never null
     */
    public OnboardingMode onboardingMode() {
        return Utils.required(onboardingMode, "onboarding_mode");
    }

    /**
     * The customer the platform bills the account as, in the platform's own tenant.
     *
     * @return the value, empty when null
     */
    public Optional<CustomerRef> platformCustomer() {
        return Optional.ofNullable(platformCustomer);
    }

    /**
     * When it was disconnected; none while connected.
     *
     * @return the value, empty when null
     */
    public Optional<OffsetDateTime> revokedAt() {
        return Optional.ofNullable(revokedAt);
    }

    /**
     * <code>pending</code> until onboarded, <code>active</code> while the platform may act for it,
     * <code>revoked</code> once disconnected, <code>suspended</code> while access is suspended.
     *
     * @return the value, never null
     */
    public ConnectionStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * <code>express</code>: created and onboarded by the platform; <code>standard</code>: an
     * organization that authorized the platform through OAuth.
     *
     * @return the value, never null
     */
    public ConnectionType type() {
        return Utils.required(type, "type");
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
        ConnectedAccount that = (ConnectedAccount) o;
        return Objects.equals(connectedOrganization, that.connectedOrganization)
                && Objects.equals(connectedTenant, that.connectedTenant)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(id, that.id)
                && Objects.equals(invitation, that.invitation)
                && Objects.equals(metadata, that.metadata)
                && Objects.equals(onboardingCompletedAt, that.onboardingCompletedAt)
                && Objects.equals(onboardingMode, that.onboardingMode)
                && Objects.equals(platformCustomer, that.platformCustomer)
                && Objects.equals(revokedAt, that.revokedAt)
                && Objects.equals(status, that.status)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                connectedOrganization,
                connectedTenant,
                createdAt,
                id,
                invitation,
                metadata,
                onboardingCompletedAt,
                onboardingMode,
                platformCustomer,
                revokedAt,
                status,
                type,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ConnectedAccount{"
                + "connectedOrganization="
                + connectedOrganization
                + ", connectedTenant="
                + connectedTenant
                + ", createdAt="
                + createdAt
                + ", id="
                + id
                + ", invitation="
                + invitation
                + ", metadata="
                + metadata
                + ", onboardingCompletedAt="
                + onboardingCompletedAt
                + ", onboardingMode="
                + onboardingMode
                + ", platformCustomer="
                + platformCustomer
                + ", revokedAt="
                + revokedAt
                + ", status="
                + status
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ConnectedAccount}. */
    public static final class Builder {
        private String connectedOrganization;
        private String connectedTenant;
        private OffsetDateTime createdAt;
        private String id;
        private Invitation invitation;
        private Map<String, Object> metadata;
        private OffsetDateTime onboardingCompletedAt;
        private OnboardingMode onboardingMode;
        private CustomerRef platformCustomer;
        private OffsetDateTime revokedAt;
        private ConnectionStatus status;
        private ConnectionType type;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The organization the account is, once onboarded.
         *
         * @param connectedOrganization the value
         * @return this builder
         */
        public Builder connectedOrganization(String connectedOrganization) {
            this.connectedOrganization = connectedOrganization;
            return this;
        }

        /**
         * An express account's tenant. A standard account's tenant is named per request (<code>
         * x-meteroid-tenant</code>), its first one by default.
         *
         * @param connectedTenant the value
         * @return this builder
         */
        public Builder connectedTenant(String connectedTenant) {
            this.connectedTenant = connectedTenant;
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
         * An express account's invitation; none for a standard account.
         *
         * @param invitation the value
         * @return this builder
         */
        public Builder invitation(Invitation invitation) {
            this.invitation = invitation;
            return this;
        }

        /**
         * The platform's own JSON object.
         *
         * @param metadata the value
         * @return this builder
         */
        public Builder metadata(Map<String, Object> metadata) {
            this.metadata = Utils.mutableMap(metadata);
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
            if (this.metadata == null) {
                this.metadata = new LinkedHashMap<>();
            }
            this.metadata.put(key, item);
            return this;
        }

        /**
         * Null until the account is onboarded.
         *
         * @param onboardingCompletedAt the value
         * @return this builder
         */
        public Builder onboardingCompletedAt(OffsetDateTime onboardingCompletedAt) {
            this.onboardingCompletedAt = onboardingCompletedAt;
            return this;
        }

        /**
         * <code>express</code>: the platform's API key acts for it, no user signs in; <code>full
         * </code>: its owner also signs in.
         *
         * @param onboardingMode the value
         * @return this builder
         */
        public Builder onboardingMode(OnboardingMode onboardingMode) {
            this.onboardingMode = onboardingMode;
            return this;
        }

        /**
         * <code>express</code>: the platform's API key acts for it, no user signs in; <code>full
         * </code>: its owner also signs in.
         *
         * @param onboardingMode the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder onboardingMode(String onboardingMode) {
            return onboardingMode(OnboardingMode.of(onboardingMode));
        }

        /**
         * The customer the platform bills the account as, in the platform's own tenant.
         *
         * @param platformCustomer the value
         * @return this builder
         */
        public Builder platformCustomer(CustomerRef platformCustomer) {
            this.platformCustomer = platformCustomer;
            return this;
        }

        /**
         * When it was disconnected; none while connected.
         *
         * @param revokedAt the value
         * @return this builder
         */
        public Builder revokedAt(OffsetDateTime revokedAt) {
            this.revokedAt = revokedAt;
            return this;
        }

        /**
         * <code>pending</code> until onboarded, <code>active</code> while the platform may act for
         * it, <code>revoked</code> once disconnected, <code>suspended</code> while access is
         * suspended.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(ConnectionStatus status) {
            this.status = status;
            return this;
        }

        /**
         * <code>pending</code> until onboarded, <code>active</code> while the platform may act for
         * it, <code>revoked</code> once disconnected, <code>suspended</code> while access is
         * suspended.
         *
         * @param status the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder status(String status) {
            return status(ConnectionStatus.of(status));
        }

        /**
         * <code>express</code>: created and onboarded by the platform; <code>standard</code>: an
         * organization that authorized the platform through OAuth.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(ConnectionType type) {
            this.type = type;
            return this;
        }

        /**
         * <code>express</code>: created and onboarded by the platform; <code>standard</code>: an
         * organization that authorized the platform through OAuth.
         *
         * @param type the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder type(String type) {
            return type(ConnectionType.of(type));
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
         * The {@code ConnectedAccount}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ConnectedAccount build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(onboardingMode, "onboarding_mode");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(type, "type");
            return new ConnectedAccount(this);
        }
    }

    /**
     * Parse {@code json} as {@code ConnectedAccount}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static ConnectedAccount fromJson(String json) {
        return Utils.parse(json, ConnectedAccount.class);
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
