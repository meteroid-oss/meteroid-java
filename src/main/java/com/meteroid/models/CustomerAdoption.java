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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Where the customer stands.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CustomerAdoption {
    @JsonProperty("activated_at")
    private String activatedAt;

    @JsonProperty("activated_step")
    private String activatedStep;

    @JsonProperty("computed_at")
    private String computedAt;

    @JsonProperty("definition_version")
    private Integer definitionVersion;

    @JsonProperty("first_paid_at")
    private String firstPaidAt;

    @JsonProperty("milestones")
    private List<AdoptionMilestone> milestones;

    @JsonProperty("next_step")
    private String nextStep;

    @JsonProperty("stage")
    private String stage;

    @JsonProperty("stall_reason")
    private String stallReason;

    @JsonProperty("stalled_since")
    private String stalledSince;

    @JsonProperty("status")
    private String status;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CustomerAdoption() {}

    private CustomerAdoption(Builder builder) {
        this.activatedAt = builder.activatedAt;
        this.activatedStep = builder.activatedStep;
        this.computedAt = builder.computedAt;
        this.definitionVersion = builder.definitionVersion;
        this.firstPaidAt = builder.firstPaidAt;
        this.milestones = Utils.copyList(builder.milestones);
        this.nextStep = builder.nextStep;
        this.stage = builder.stage;
        this.stallReason = builder.stallReason;
        this.stalledSince = builder.stalledSince;
        this.status = builder.status;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CustomerAdoption}.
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
        builder.activatedAt = activatedAt;
        builder.activatedStep = activatedStep;
        builder.computedAt = computedAt;
        builder.definitionVersion = definitionVersion;
        builder.firstPaidAt = firstPaidAt;
        builder.milestones = Utils.mutableList(milestones);
        builder.nextStep = nextStep;
        builder.stage = stage;
        builder.stallReason = stallReason;
        builder.stalledSince = stalledSince;
        builder.status = status;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code activated_at} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> activatedAt() {
        return Optional.ofNullable(activatedAt);
    }

    /**
     * The step your definition calls Activated.
     *
     * @return the value, never null
     */
    public String activatedStep() {
        return Utils.required(activatedStep, "activated_step");
    }

    /**
     * When the states were last computed; absent before the first pass.
     *
     * @return the value, empty when unset
     */
    public Optional<String> computedAt() {
        return Optional.ofNullable(computedAt);
    }

    /**
     * The definition the state was computed under; 0 is the default one.
     *
     * @return the value, never null
     */
    public Integer definitionVersion() {
        return Utils.required(definitionVersion, "definition_version");
    }

    /**
     * The {@code first_paid_at} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> firstPaidAt() {
        return Optional.ofNullable(firstPaidAt);
    }

    /**
     * The {@code milestones} property.
     *
     * @return the value, never null
     */
    public List<AdoptionMilestone> milestones() {
        return Utils.required(milestones, "milestones");
    }

    /**
     * The step the customer has not reached.
     *
     * @return the value, empty when unset
     */
    public Optional<String> nextStep() {
        return Optional.ofNullable(nextStep);
    }

    /**
     * The last step reached.
     *
     * @return the value, empty when unset
     */
    public Optional<String> stage() {
        return Optional.ofNullable(stage);
    }

    /**
     * <code>payment_failed</code>, <code>invoice_overdue</code>, <code>checkout_abandoned</code>,
     * <code>signed_not_billing</code>, <code>quote_idle</code>, <code>no_usage</code> or <code>
     * no_progress</code>, when stalled.
     *
     * @return the value, empty when unset
     */
    public Optional<String> stallReason() {
        return Optional.ofNullable(stallReason);
    }

    /**
     * The {@code stalled_since} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> stalledSince() {
        return Optional.ofNullable(stalledSince);
    }

    /**
     * <code>in_progress</code>, <code>stalled</code> or <code>completed</code>; absent until it is
     * first computed (hourly).
     *
     * @return the value, empty when unset
     */
    public Optional<String> status() {
        return Optional.ofNullable(status);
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
        CustomerAdoption that = (CustomerAdoption) o;
        return Objects.equals(activatedAt, that.activatedAt)
                && Objects.equals(activatedStep, that.activatedStep)
                && Objects.equals(computedAt, that.computedAt)
                && Objects.equals(definitionVersion, that.definitionVersion)
                && Objects.equals(firstPaidAt, that.firstPaidAt)
                && Objects.equals(milestones, that.milestones)
                && Objects.equals(nextStep, that.nextStep)
                && Objects.equals(stage, that.stage)
                && Objects.equals(stallReason, that.stallReason)
                && Objects.equals(stalledSince, that.stalledSince)
                && Objects.equals(status, that.status)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                activatedAt,
                activatedStep,
                computedAt,
                definitionVersion,
                firstPaidAt,
                milestones,
                nextStep,
                stage,
                stallReason,
                stalledSince,
                status,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CustomerAdoption{"
                + "activatedAt="
                + activatedAt
                + ", activatedStep="
                + activatedStep
                + ", computedAt="
                + computedAt
                + ", definitionVersion="
                + definitionVersion
                + ", firstPaidAt="
                + firstPaidAt
                + ", milestones="
                + milestones
                + ", nextStep="
                + nextStep
                + ", stage="
                + stage
                + ", stallReason="
                + stallReason
                + ", stalledSince="
                + stalledSince
                + ", status="
                + status
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CustomerAdoption}. */
    public static final class Builder {
        private String activatedAt;
        private String activatedStep;
        private String computedAt;
        private Integer definitionVersion;
        private String firstPaidAt;
        private List<AdoptionMilestone> milestones;
        private String nextStep;
        private String stage;
        private String stallReason;
        private String stalledSince;
        private String status;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code activated_at} property.
         *
         * @param activatedAt the value
         * @return this builder
         */
        public Builder activatedAt(String activatedAt) {
            this.activatedAt = activatedAt;
            return this;
        }

        /**
         * The step your definition calls Activated.
         *
         * @param activatedStep the value
         * @return this builder
         */
        public Builder activatedStep(String activatedStep) {
            this.activatedStep = activatedStep;
            return this;
        }

        /**
         * When the states were last computed; absent before the first pass.
         *
         * @param computedAt the value
         * @return this builder
         */
        public Builder computedAt(String computedAt) {
            this.computedAt = computedAt;
            return this;
        }

        /**
         * The definition the state was computed under; 0 is the default one.
         *
         * @param definitionVersion the value
         * @return this builder
         */
        public Builder definitionVersion(Integer definitionVersion) {
            this.definitionVersion = definitionVersion;
            return this;
        }

        /**
         * The {@code first_paid_at} property.
         *
         * @param firstPaidAt the value
         * @return this builder
         */
        public Builder firstPaidAt(String firstPaidAt) {
            this.firstPaidAt = firstPaidAt;
            return this;
        }

        /**
         * The {@code milestones} property.
         *
         * @param milestones the value
         * @return this builder
         */
        public Builder milestones(List<AdoptionMilestone> milestones) {
            this.milestones = Utils.mutableList(milestones);
            return this;
        }

        /**
         * Adds an item to {@code milestones}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addMilestonesItem(AdoptionMilestone item) {
            if (this.milestones == null) {
                this.milestones = new ArrayList<>();
            }
            this.milestones.add(item);
            return this;
        }

        /**
         * The step the customer has not reached.
         *
         * @param nextStep the value
         * @return this builder
         */
        public Builder nextStep(String nextStep) {
            this.nextStep = nextStep;
            return this;
        }

        /**
         * The last step reached.
         *
         * @param stage the value
         * @return this builder
         */
        public Builder stage(String stage) {
            this.stage = stage;
            return this;
        }

        /**
         * <code>payment_failed</code>, <code>invoice_overdue</code>, <code>checkout_abandoned
         * </code>, <code>signed_not_billing</code>, <code>quote_idle</code>, <code>no_usage</code>
         * or <code>no_progress</code>, when stalled.
         *
         * @param stallReason the value
         * @return this builder
         */
        public Builder stallReason(String stallReason) {
            this.stallReason = stallReason;
            return this;
        }

        /**
         * The {@code stalled_since} property.
         *
         * @param stalledSince the value
         * @return this builder
         */
        public Builder stalledSince(String stalledSince) {
            this.stalledSince = stalledSince;
            return this;
        }

        /**
         * <code>in_progress</code>, <code>stalled</code> or <code>completed</code>; absent until it
         * is first computed (hourly).
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(String status) {
            this.status = status;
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
         * The {@code CustomerAdoption}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CustomerAdoption build() {
            Utils.checkRequired(activatedStep, "activated_step");
            Utils.checkRequired(definitionVersion, "definition_version");
            Utils.checkRequired(milestones, "milestones");
            return new CustomerAdoption(this);
        }
    }

    /**
     * Parse {@code json} as {@code CustomerAdoption}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CustomerAdoption fromJson(String json) {
        return Utils.parse(json, CustomerAdoption.class);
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
