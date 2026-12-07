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

import java.time.LocalDate;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A change waiting for its date.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ScheduledChange {
    @JsonProperty("amendment")
    private AmendmentSummary amendment;

    @JsonProperty("effective_date")
    private LocalDate effectiveDate;

    @JsonProperty("id")
    private String id;

    @JsonProperty("initiated_by_customer")
    private Boolean initiatedByCustomer;

    @JsonProperty("plan")
    private PlanRef plan;

    @JsonProperty("reason")
    private String reason;

    @JsonProperty("type")
    private ScheduledChangeType type;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ScheduledChange() {}

    private ScheduledChange(Builder builder) {
        this.amendment = builder.amendment;
        this.effectiveDate = builder.effectiveDate;
        this.id = builder.id;
        this.initiatedByCustomer = builder.initiatedByCustomer;
        this.plan = builder.plan;
        this.reason = builder.reason;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ScheduledChange}.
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
        builder.amendment = amendment;
        builder.effectiveDate = effectiveDate;
        builder.id = id;
        builder.initiatedByCustomer = initiatedByCustomer;
        builder.plan = plan;
        builder.reason = reason;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * What an amendment adds and removes.
     *
     * @return the value, empty when unset
     */
    public Optional<AmendmentSummary> amendment() {
        return Optional.ofNullable(amendment);
    }

    /**
     * The day it takes effect.
     *
     * @return the value, never null
     */
    public LocalDate effectiveDate() {
        return Utils.required(effectiveDate, "effective_date");
    }

    /**
     * The scheduled change's id, as a change made answers it in <code>scheduled_change</code>.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * Asked by the customer, from the portal, rather than by the tenant.
     *
     * @return the value, never null
     */
    public Boolean initiatedByCustomer() {
        return Utils.required(initiatedByCustomer, "initiated_by_customer");
    }

    /**
     * The plan a plan change moves to.
     *
     * @return the value, empty when unset
     */
    public Optional<PlanRef> plan() {
        return Optional.ofNullable(plan);
    }

    /**
     * A cancellation's reason.
     *
     * @return the value, empty when unset
     */
    public Optional<String> reason() {
        return Optional.ofNullable(reason);
    }

    /**
     * What it does.
     *
     * @return the value, never null
     */
    public ScheduledChangeType type() {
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
        ScheduledChange that = (ScheduledChange) o;
        return Objects.equals(amendment, that.amendment)
                && Objects.equals(effectiveDate, that.effectiveDate)
                && Objects.equals(id, that.id)
                && Objects.equals(initiatedByCustomer, that.initiatedByCustomer)
                && Objects.equals(plan, that.plan)
                && Objects.equals(reason, that.reason)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                amendment,
                effectiveDate,
                id,
                initiatedByCustomer,
                plan,
                reason,
                type,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ScheduledChange{"
                + "amendment="
                + amendment
                + ", effectiveDate="
                + effectiveDate
                + ", id="
                + id
                + ", initiatedByCustomer="
                + initiatedByCustomer
                + ", plan="
                + plan
                + ", reason="
                + reason
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ScheduledChange}. */
    public static final class Builder {
        private AmendmentSummary amendment;
        private LocalDate effectiveDate;
        private String id;
        private Boolean initiatedByCustomer;
        private PlanRef plan;
        private String reason;
        private ScheduledChangeType type;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * What an amendment adds and removes.
         *
         * @param amendment the value
         * @return this builder
         */
        public Builder amendment(AmendmentSummary amendment) {
            this.amendment = amendment;
            return this;
        }

        /**
         * The day it takes effect.
         *
         * @param effectiveDate the value
         * @return this builder
         */
        public Builder effectiveDate(LocalDate effectiveDate) {
            this.effectiveDate = effectiveDate;
            return this;
        }

        /**
         * The scheduled change's id, as a change made answers it in <code>scheduled_change</code>.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * Asked by the customer, from the portal, rather than by the tenant.
         *
         * @param initiatedByCustomer the value
         * @return this builder
         */
        public Builder initiatedByCustomer(Boolean initiatedByCustomer) {
            this.initiatedByCustomer = initiatedByCustomer;
            return this;
        }

        /**
         * The plan a plan change moves to.
         *
         * @param plan the value
         * @return this builder
         */
        public Builder plan(PlanRef plan) {
            this.plan = plan;
            return this;
        }

        /**
         * A cancellation's reason.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = reason;
            return this;
        }

        /**
         * What it does.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(ScheduledChangeType type) {
            this.type = type;
            return this;
        }

        /**
         * What it does.
         *
         * @param type the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder type(String type) {
            return type(ScheduledChangeType.of(type));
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
         * The {@code ScheduledChange}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ScheduledChange build() {
            Utils.checkRequired(effectiveDate, "effective_date");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(initiatedByCustomer, "initiated_by_customer");
            Utils.checkRequired(type, "type");
            return new ScheduledChange(this);
        }
    }

    /**
     * Parse {@code json} as {@code ScheduledChange}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static ScheduledChange fromJson(String json) {
        return Utils.parse(json, ScheduledChange.class);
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
