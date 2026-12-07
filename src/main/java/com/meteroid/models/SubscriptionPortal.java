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
 * How the customer portal treats the subscription: its own portal policy, if any, and the actions
 * it sets over the policy it follows.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SubscriptionPortal {
    @JsonProperty("access")
    private PortalActions access;

    @JsonProperty("actions")
    private PortalActions actions;

    @JsonProperty("policy_id")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private String policyId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SubscriptionPortal() {}

    private SubscriptionPortal(Builder builder) {
        this.access = builder.access;
        this.actions = builder.actions;
        this.policyId = builder.policyId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SubscriptionPortal}.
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
        builder.access = access;
        builder.actions = actions;
        builder.policyId = policyId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * What the customer may do in the portal, every action: its policy with <code>actions</code>
     * over it. Answered by the single read (<code>GET /subscriptions/{id_or_external_id}</code>)
     * only.
     *
     * @return the value, empty when unset
     */
    public Optional<PortalActions> access() {
        return Optional.ofNullable(access);
    }

    /**
     * The actions it sets over the policy; the others are as the policy sets them.
     *
     * @return the value, never null
     */
    public PortalActions actions() {
        return Utils.required(actions, "actions");
    }

    /**
     * Its own portal policy, <code>ppol_…</code>; null when it follows its plan's default.
     *
     * @return the value, empty when null
     */
    public Optional<String> policyId() {
        return Optional.ofNullable(policyId);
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
        SubscriptionPortal that = (SubscriptionPortal) o;
        return Objects.equals(access, that.access)
                && Objects.equals(actions, that.actions)
                && Objects.equals(policyId, that.policyId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(access, actions, policyId, additionalProperties);
    }

    @Override
    public String toString() {
        return "SubscriptionPortal{"
                + "access="
                + access
                + ", actions="
                + actions
                + ", policyId="
                + policyId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SubscriptionPortal}. */
    public static final class Builder {
        private PortalActions access;
        private PortalActions actions;
        private String policyId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * What the customer may do in the portal, every action: its policy with <code>actions
         * </code> over it. Answered by the single read (<code>
         * GET /subscriptions/{id_or_external_id}</code>) only.
         *
         * @param access the value
         * @return this builder
         */
        public Builder access(PortalActions access) {
            this.access = access;
            return this;
        }

        /**
         * The actions it sets over the policy; the others are as the policy sets them.
         *
         * @param actions the value
         * @return this builder
         */
        public Builder actions(PortalActions actions) {
            this.actions = actions;
            return this;
        }

        /**
         * Its own portal policy, <code>ppol_…</code>; null when it follows its plan's default.
         *
         * @param policyId the value
         * @return this builder
         */
        public Builder policyId(String policyId) {
            this.policyId = policyId;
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
         * The {@code SubscriptionPortal}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SubscriptionPortal build() {
            Utils.checkRequired(actions, "actions");
            return new SubscriptionPortal(this);
        }
    }

    /**
     * Parse {@code json} as {@code SubscriptionPortal}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static SubscriptionPortal fromJson(String json) {
        return Utils.parse(json, SubscriptionPortal.class);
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
