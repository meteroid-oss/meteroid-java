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
 * An operator ending a contract term before the day it lets the subscription end.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EndTermEarlyInput {
    @JsonProperty("reason")
    private String reason;

    @JsonProperty("refund_unused")
    private Boolean refundUnused;

    @JsonProperty("waive_charges")
    private Boolean waiveCharges;

    @JsonProperty("when")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<When> when = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EndTermEarlyInput() {}

    private EndTermEarlyInput(Builder builder) {
        this.reason = builder.reason;
        this.refundUnused = builder.refundUnused;
        this.waiveCharges = builder.waiveCharges;
        this.when = builder.when;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EndTermEarlyInput}.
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
        builder.reason = reason;
        builder.refundUnused = refundUnused;
        builder.waiveCharges = waiveCharges;
        builder.when = when;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Why the term ends early, 1 to 500 characters; kept with the cancellation and recorded on the
     * subscription's activity.
     *
     * @return the value, never null
     */
    public String reason() {
        return Utils.required(reason, "reason");
    }

    /**
     * Give back the unused time billed in advance for the period it ends in, which an early ending
     * keeps otherwise.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> refundUnused() {
        return Optional.ofNullable(refundUnused);
    }

    /**
     * Bill neither the early-termination fee nor the milestones of the payment schedule not billed
     * yet.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> waiveCharges() {
        return Optional.ofNullable(waiveCharges);
    }

    /**
     * Required: <code>immediate</code>, <code>period_end</code> or <code>date</code>, as a
     * cancellation's.
     *
     * @return the value, empty when unset or null
     */
    public Optional<When> when() {
        return when.asOptional();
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
        EndTermEarlyInput that = (EndTermEarlyInput) o;
        return Objects.equals(reason, that.reason)
                && Objects.equals(refundUnused, that.refundUnused)
                && Objects.equals(waiveCharges, that.waiveCharges)
                && Objects.equals(when, that.when)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(reason, refundUnused, waiveCharges, when, additionalProperties);
    }

    @Override
    public String toString() {
        return "EndTermEarlyInput{"
                + "reason="
                + reason
                + ", refundUnused="
                + refundUnused
                + ", waiveCharges="
                + waiveCharges
                + ", when="
                + when
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EndTermEarlyInput}. */
    public static final class Builder {
        private String reason;
        private Boolean refundUnused;
        private Boolean waiveCharges;
        private JsonField<When> when = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Why the term ends early, 1 to 500 characters; kept with the cancellation and recorded on
         * the subscription's activity.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = reason;
            return this;
        }

        /**
         * Give back the unused time billed in advance for the period it ends in, which an early
         * ending keeps otherwise.
         *
         * @param refundUnused the value
         * @return this builder
         */
        public Builder refundUnused(Boolean refundUnused) {
            this.refundUnused = refundUnused;
            return this;
        }

        /**
         * Bill neither the early-termination fee nor the milestones of the payment schedule not
         * billed yet.
         *
         * @param waiveCharges the value
         * @return this builder
         */
        public Builder waiveCharges(Boolean waiveCharges) {
            this.waiveCharges = waiveCharges;
            return this;
        }

        /**
         * Required: <code>immediate</code>, <code>period_end</code> or <code>date</code>, as a
         * cancellation's.
         *
         * @param when the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder when(When when) {
            this.when = JsonField.ofNullable(when);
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
         * The {@code EndTermEarlyInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EndTermEarlyInput build() {
            Utils.checkRequired(reason, "reason");
            return new EndTermEarlyInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code EndTermEarlyInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static EndTermEarlyInput fromJson(String json) {
        return Utils.parse(json, EndTermEarlyInput.class);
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
