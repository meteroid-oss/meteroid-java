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

import java.math.BigDecimal;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A limit counted by your app: its value and the count reported.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AppCountedEffectiveEntitlementValue {
    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("limit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BigDecimal> limit = JsonField.missing();

    @JsonProperty("type")
    private String type = "APP_COUNTED";

    @JsonProperty("used")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BigDecimal> used = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AppCountedEffectiveEntitlementValue() {}

    private AppCountedEffectiveEntitlementValue(Builder builder) {
        this.enabled = builder.enabled;
        this.limit = builder.limit;
        this.type = builder.type;
        this.used = builder.used;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AppCountedEffectiveEntitlementValue}.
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
        builder.enabled = enabled;
        builder.limit = limit;
        builder.type = type;
        builder.used = used;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code enabled} property.
     *
     * @return the value, never null
     */
    public Boolean enabled() {
        return Utils.required(enabled, "enabled");
    }

    /**
     * The {@code limit} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BigDecimal> limit() {
        return limit.asOptional();
    }

    /**
     * The {@code type} property.
     *
     * @return the value, never null
     */
    public String type() {
        return Utils.required(type, "type");
    }

    /**
     * The {@code used} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BigDecimal> used() {
        return used.asOptional();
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
        AppCountedEffectiveEntitlementValue that = (AppCountedEffectiveEntitlementValue) o;
        return Objects.equals(enabled, that.enabled)
                && Objects.equals(limit, that.limit)
                && Objects.equals(type, that.type)
                && Objects.equals(used, that.used)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(enabled, limit, type, used, additionalProperties);
    }

    @Override
    public String toString() {
        return "AppCountedEffectiveEntitlementValue{"
                + "enabled="
                + enabled
                + ", limit="
                + limit
                + ", type="
                + type
                + ", used="
                + used
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AppCountedEffectiveEntitlementValue}. */
    public static final class Builder {
        private Boolean enabled;
        private JsonField<BigDecimal> limit = JsonField.missing();
        private String type = "APP_COUNTED";
        private JsonField<BigDecimal> used = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code enabled} property.
         *
         * @param enabled the value
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * The {@code limit} property.
         *
         * @param limit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder limit(BigDecimal limit) {
            this.limit = JsonField.ofNullable(limit);
            return this;
        }

        /**
         * The {@code type} property.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        /**
         * The {@code used} property.
         *
         * @param used the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder used(BigDecimal used) {
            this.used = JsonField.ofNullable(used);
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
         * The {@code AppCountedEffectiveEntitlementValue}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AppCountedEffectiveEntitlementValue build() {
            Utils.checkRequired(enabled, "enabled");
            Utils.checkRequired(type, "type");
            return new AppCountedEffectiveEntitlementValue(this);
        }
    }

    /**
     * Parse {@code json} as {@code AppCountedEffectiveEntitlementValue}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static AppCountedEffectiveEntitlementValue fromJson(String json) {
        return Utils.parse(json, AppCountedEffectiveEntitlementValue.class);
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
