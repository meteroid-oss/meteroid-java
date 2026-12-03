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
 * What a subscription's own rows grant on a level another subscription decides: "grants 1k; Pro on
 * the customer decides 10k".
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SubscriptionGrant {
    @JsonProperty("deciding_plan_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> decidingPlanName = JsonField.missing();

    @JsonProperty("deciding_resource_path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> decidingResourcePath = JsonField.missing();

    @JsonProperty("deciding_subscription_id")
    private String decidingSubscriptionId;

    @JsonProperty("value")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<EntitlementValue> value = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SubscriptionGrant() {}

    private SubscriptionGrant(Builder builder) {
        this.decidingPlanName = builder.decidingPlanName;
        this.decidingResourcePath = builder.decidingResourcePath;
        this.decidingSubscriptionId = builder.decidingSubscriptionId;
        this.value = builder.value;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SubscriptionGrant}.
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
        builder.decidingPlanName = decidingPlanName;
        builder.decidingResourcePath = decidingResourcePath;
        builder.decidingSubscriptionId = decidingSubscriptionId;
        builder.value = value;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code deciding_plan_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> decidingPlanName() {
        return decidingPlanName.asOptional();
    }

    /**
     * The deciding subscription's resource (<code>site=s1</code>); absent for the customer's own.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> decidingResourcePath() {
        return decidingResourcePath.asOptional();
    }

    /**
     * The {@code deciding_subscription_id} property.
     *
     * @return the value, never null
     */
    public String decidingSubscriptionId() {
        return Utils.required(decidingSubscriptionId, "deciding_subscription_id");
    }

    /**
     * Absent when the subscription includes the feature through its product alone.
     *
     * @return the value, empty when unset or null
     */
    public Optional<EntitlementValue> value() {
        return value.asOptional();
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
        SubscriptionGrant that = (SubscriptionGrant) o;
        return Objects.equals(decidingPlanName, that.decidingPlanName)
                && Objects.equals(decidingResourcePath, that.decidingResourcePath)
                && Objects.equals(decidingSubscriptionId, that.decidingSubscriptionId)
                && Objects.equals(value, that.value)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                decidingPlanName,
                decidingResourcePath,
                decidingSubscriptionId,
                value,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SubscriptionGrant{"
                + "decidingPlanName="
                + decidingPlanName
                + ", decidingResourcePath="
                + decidingResourcePath
                + ", decidingSubscriptionId="
                + decidingSubscriptionId
                + ", value="
                + value
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SubscriptionGrant}. */
    public static final class Builder {
        private JsonField<String> decidingPlanName = JsonField.missing();
        private JsonField<String> decidingResourcePath = JsonField.missing();
        private String decidingSubscriptionId;
        private JsonField<EntitlementValue> value = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code deciding_plan_name} property.
         *
         * @param decidingPlanName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder decidingPlanName(String decidingPlanName) {
            this.decidingPlanName = JsonField.ofNullable(decidingPlanName);
            return this;
        }

        /**
         * The deciding subscription's resource (<code>site=s1</code>); absent for the customer's
         * own.
         *
         * @param decidingResourcePath the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder decidingResourcePath(String decidingResourcePath) {
            this.decidingResourcePath = JsonField.ofNullable(decidingResourcePath);
            return this;
        }

        /**
         * The {@code deciding_subscription_id} property.
         *
         * @param decidingSubscriptionId the value
         * @return this builder
         */
        public Builder decidingSubscriptionId(String decidingSubscriptionId) {
            this.decidingSubscriptionId = decidingSubscriptionId;
            return this;
        }

        /**
         * Absent when the subscription includes the feature through its product alone.
         *
         * @param value the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder value(EntitlementValue value) {
            this.value = JsonField.ofNullable(value);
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
         * The {@code SubscriptionGrant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SubscriptionGrant build() {
            Utils.checkRequired(decidingSubscriptionId, "deciding_subscription_id");
            return new SubscriptionGrant(this);
        }
    }

    /**
     * Parse {@code json} as {@code SubscriptionGrant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static SubscriptionGrant fromJson(String json) {
        return Utils.parse(json, SubscriptionGrant.class);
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
