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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * An omitted field keeps its stored value; <code>null</code> clears it. Owner, feature, level and
 * resource stay: delete the row and create another to change them.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateEntitlementRequest {
    @JsonProperty("condition")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, List<String>>> condition = JsonField.missing();

    @JsonProperty("effect")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<EntitlementEffect> effect = JsonField.missing();

    @JsonProperty("policy_override")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<FeaturePolicy> policyOverride = JsonField.missing();

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reason = JsonField.missing();

    @JsonProperty("valid_from")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> validFrom = JsonField.missing();

    @JsonProperty("valid_until")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> validUntil = JsonField.missing();

    @JsonProperty("value")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<EntitlementValue> value = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateEntitlementRequest() {}

    private UpdateEntitlementRequest(Builder builder) {
        this.condition = builder.condition.map(Utils::copyMap);
        this.effect = builder.effect;
        this.policyOverride = builder.policyOverride;
        this.reason = builder.reason;
        this.validFrom = builder.validFrom;
        this.validUntil = builder.validUntil;
        this.value = builder.value;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateEntitlementRequest}.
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
        builder.condition = condition.map(Utils::mutableMap);
        builder.effect = effect;
        builder.policyOverride = policyOverride;
        builder.reason = reason;
        builder.validFrom = validFrom;
        builder.validUntil = validUntil;
        builder.value = value;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code condition} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, List<String>>> condition() {
        return condition.asOptional();
    }

    /**
     * The {@code effect} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<EntitlementEffect> effect() {
        return effect.asOptional();
    }

    /**
     * The {@code policy_override} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<FeaturePolicy> policyOverride() {
        return policyOverride.asOptional();
    }

    /**
     * The {@code reason} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reason() {
        return reason.asOptional();
    }

    /**
     * The {@code valid_from} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> validFrom() {
        return validFrom.asOptional();
    }

    /**
     * The {@code valid_until} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> validUntil() {
        return validUntil.asOptional();
    }

    /**
     * Must match the feature's kind.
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
        UpdateEntitlementRequest that = (UpdateEntitlementRequest) o;
        return Objects.equals(condition, that.condition)
                && Objects.equals(effect, that.effect)
                && Objects.equals(policyOverride, that.policyOverride)
                && Objects.equals(reason, that.reason)
                && Objects.equals(validFrom, that.validFrom)
                && Objects.equals(validUntil, that.validUntil)
                && Objects.equals(value, that.value)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                condition,
                effect,
                policyOverride,
                reason,
                validFrom,
                validUntil,
                value,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateEntitlementRequest{"
                + "condition="
                + condition
                + ", effect="
                + effect
                + ", policyOverride="
                + policyOverride
                + ", reason="
                + reason
                + ", validFrom="
                + validFrom
                + ", validUntil="
                + validUntil
                + ", value="
                + value
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateEntitlementRequest}. */
    public static final class Builder {
        private JsonField<Map<String, List<String>>> condition = JsonField.missing();
        private JsonField<EntitlementEffect> effect = JsonField.missing();
        private JsonField<FeaturePolicy> policyOverride = JsonField.missing();
        private JsonField<String> reason = JsonField.missing();
        private JsonField<OffsetDateTime> validFrom = JsonField.missing();
        private JsonField<OffsetDateTime> validUntil = JsonField.missing();
        private JsonField<EntitlementValue> value = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code condition} property.
         *
         * @param condition the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder condition(Map<String, List<String>> condition) {
            this.condition = JsonField.ofNullable(Utils.mutableMap(condition));
            return this;
        }

        /**
         * Puts an entry in {@code condition}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putConditionItem(String key, List<String> item) {
            Map<String, List<String>> items = this.condition.orNull();
            if (items == null) {
                items = new LinkedHashMap<>();
                this.condition = JsonField.ofNullable(items);
            }
            items.put(key, item);
            return this;
        }

        /**
         * The {@code effect} property.
         *
         * @param effect the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder effect(EntitlementEffect effect) {
            this.effect = JsonField.ofNullable(effect);
            return this;
        }

        /**
         * The {@code policy_override} property.
         *
         * @param policyOverride the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder policyOverride(FeaturePolicy policyOverride) {
            this.policyOverride = JsonField.ofNullable(policyOverride);
            return this;
        }

        /**
         * The {@code reason} property.
         *
         * @param reason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = JsonField.ofNullable(reason);
            return this;
        }

        /**
         * The {@code valid_from} property.
         *
         * @param validFrom the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder validFrom(OffsetDateTime validFrom) {
            this.validFrom = JsonField.ofNullable(validFrom);
            return this;
        }

        /**
         * The {@code valid_until} property.
         *
         * @param validUntil the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder validUntil(OffsetDateTime validUntil) {
            this.validUntil = JsonField.ofNullable(validUntil);
            return this;
        }

        /**
         * Must match the feature's kind.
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
         * The {@code UpdateEntitlementRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateEntitlementRequest build() {
            return new UpdateEntitlementRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateEntitlementRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static UpdateEntitlementRequest fromJson(String json) {
        return Utils.parse(json, UpdateEntitlementRequest.class);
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
