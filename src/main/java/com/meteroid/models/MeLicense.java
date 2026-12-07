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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * The instance's license as the process that answered holds it: a license stored by another process
 * reaches every process within seconds, so a test harness polls it here.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class MeLicense {
    @JsonProperty("condition")
    private LicenseCondition condition;

    @JsonProperty("entitlements")
    private List<String> entitlements;

    @JsonProperty("ephemeral")
    private Boolean ephemeral;

    @JsonProperty("expires_at")
    private OffsetDateTime expiresAt;

    @JsonProperty("grants_all")
    private Boolean grantsAll;

    @JsonProperty("id")
    private String id;

    @JsonProperty("non_production")
    private Boolean nonProduction;

    @JsonProperty("suspended_by_production_tenant")
    private Boolean suspendedByProductionTenant;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private MeLicense() {}

    private MeLicense(Builder builder) {
        this.condition = builder.condition;
        this.entitlements = Utils.copyList(builder.entitlements);
        this.ephemeral = builder.ephemeral;
        this.expiresAt = builder.expiresAt;
        this.grantsAll = builder.grantsAll;
        this.id = builder.id;
        this.nonProduction = builder.nonProduction;
        this.suspendedByProductionTenant = builder.suspendedByProductionTenant;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code MeLicense}.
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
        builder.condition = condition;
        builder.entitlements = Utils.mutableList(entitlements);
        builder.ephemeral = ephemeral;
        builder.expiresAt = expiresAt;
        builder.grantsAll = grantsAll;
        builder.id = id;
        builder.nonProduction = nonProduction;
        builder.suspendedByProductionTenant = suspendedByProductionTenant;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code condition} property.
     *
     * @return the value, never null
     */
    public LicenseCondition condition() {
        return Utils.required(condition, "condition");
    }

    /**
     * The codes of the features it enables.
     *
     * @return the value, never null
     */
    public List<String> entitlements() {
        return Utils.required(entitlements, "entitlements");
    }

    /**
     * Signed for one activation of a reusable code, for a few hours, never renewed.
     *
     * @return the value, never null
     */
    public Boolean ephemeral() {
        return Utils.required(ephemeral, "ephemeral");
    }

    /**
     * The {@code expires_at} property.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> expiresAt() {
        return Optional.ofNullable(expiresAt);
    }

    /**
     * Signed before entitlements: it grants every feature, listed or not.
     *
     * @return the value, never null
     */
    public Boolean grantsAll() {
        return Utils.required(grantsAll, "grants_all");
    }

    /**
     * The license's id, while licensed.
     *
     * @return the value, empty when unset
     */
    public Optional<String> id() {
        return Optional.ofNullable(id);
    }

    /**
     * For dev and staging use only: no Production tenant.
     *
     * @return the value, never null
     */
    public Boolean nonProduction() {
        return Utils.required(nonProduction, "non_production");
    }

    /**
     * A non-production license grants nothing while a Production tenant exists.
     *
     * @return the value, never null
     */
    public Boolean suspendedByProductionTenant() {
        return Utils.required(suspendedByProductionTenant, "suspended_by_production_tenant");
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
        MeLicense that = (MeLicense) o;
        return Objects.equals(condition, that.condition)
                && Objects.equals(entitlements, that.entitlements)
                && Objects.equals(ephemeral, that.ephemeral)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(grantsAll, that.grantsAll)
                && Objects.equals(id, that.id)
                && Objects.equals(nonProduction, that.nonProduction)
                && Objects.equals(suspendedByProductionTenant, that.suspendedByProductionTenant)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                condition,
                entitlements,
                ephemeral,
                expiresAt,
                grantsAll,
                id,
                nonProduction,
                suspendedByProductionTenant,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "MeLicense{"
                + "condition="
                + condition
                + ", entitlements="
                + entitlements
                + ", ephemeral="
                + ephemeral
                + ", expiresAt="
                + expiresAt
                + ", grantsAll="
                + grantsAll
                + ", id="
                + id
                + ", nonProduction="
                + nonProduction
                + ", suspendedByProductionTenant="
                + suspendedByProductionTenant
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link MeLicense}. */
    public static final class Builder {
        private LicenseCondition condition;
        private List<String> entitlements;
        private Boolean ephemeral;
        private OffsetDateTime expiresAt;
        private Boolean grantsAll;
        private String id;
        private Boolean nonProduction;
        private Boolean suspendedByProductionTenant;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code condition} property.
         *
         * @param condition the value
         * @return this builder
         */
        public Builder condition(LicenseCondition condition) {
            this.condition = condition;
            return this;
        }

        /**
         * The {@code condition} property.
         *
         * @param condition the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder condition(String condition) {
            return condition(LicenseCondition.of(condition));
        }

        /**
         * The codes of the features it enables.
         *
         * @param entitlements the value
         * @return this builder
         */
        public Builder entitlements(List<String> entitlements) {
            this.entitlements = Utils.mutableList(entitlements);
            return this;
        }

        /**
         * Adds an item to {@code entitlements}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEntitlementsItem(String item) {
            if (this.entitlements == null) {
                this.entitlements = new ArrayList<>();
            }
            this.entitlements.add(item);
            return this;
        }

        /**
         * Signed for one activation of a reusable code, for a few hours, never renewed.
         *
         * @param ephemeral the value
         * @return this builder
         */
        public Builder ephemeral(Boolean ephemeral) {
            this.ephemeral = ephemeral;
            return this;
        }

        /**
         * The {@code expires_at} property.
         *
         * @param expiresAt the value
         * @return this builder
         */
        public Builder expiresAt(OffsetDateTime expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }

        /**
         * Signed before entitlements: it grants every feature, listed or not.
         *
         * @param grantsAll the value
         * @return this builder
         */
        public Builder grantsAll(Boolean grantsAll) {
            this.grantsAll = grantsAll;
            return this;
        }

        /**
         * The license's id, while licensed.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * For dev and staging use only: no Production tenant.
         *
         * @param nonProduction the value
         * @return this builder
         */
        public Builder nonProduction(Boolean nonProduction) {
            this.nonProduction = nonProduction;
            return this;
        }

        /**
         * A non-production license grants nothing while a Production tenant exists.
         *
         * @param suspendedByProductionTenant the value
         * @return this builder
         */
        public Builder suspendedByProductionTenant(Boolean suspendedByProductionTenant) {
            this.suspendedByProductionTenant = suspendedByProductionTenant;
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
         * The {@code MeLicense}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public MeLicense build() {
            Utils.checkRequired(condition, "condition");
            Utils.checkRequired(entitlements, "entitlements");
            Utils.checkRequired(ephemeral, "ephemeral");
            Utils.checkRequired(grantsAll, "grants_all");
            Utils.checkRequired(nonProduction, "non_production");
            Utils.checkRequired(suspendedByProductionTenant, "suspended_by_production_tenant");
            return new MeLicense(this);
        }
    }

    /**
     * Parse {@code json} as {@code MeLicense}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static MeLicense fromJson(String json) {
        return Utils.parse(json, MeLicense.class);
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
