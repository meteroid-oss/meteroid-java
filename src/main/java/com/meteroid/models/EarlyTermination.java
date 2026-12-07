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
 * What ending the contract term early bills, on the final invoice beside the period's charges (
 * <code>documents</code>).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EarlyTermination {
    @JsonProperty("cancellation")
    private TermCancellation cancellation;

    @JsonProperty("fee")
    private Money fee;

    @JsonProperty("free_on")
    private LocalDate freeOn;

    @JsonProperty("milestones")
    private Money milestones;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EarlyTermination() {}

    private EarlyTermination(Builder builder) {
        this.cancellation = builder.cancellation;
        this.fee = builder.fee;
        this.freeOn = builder.freeOn;
        this.milestones = builder.milestones;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EarlyTermination}.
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
        builder.cancellation = cancellation;
        builder.fee = fee;
        builder.freeOn = freeOn;
        builder.milestones = milestones;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The term's cancellation policy.
     *
     * @return the value, never null
     */
    public TermCancellation cancellation() {
        return Utils.required(cancellation, "cancellation");
    }

    /**
     * The early-termination fee billed; absent when the policy bills none or it is waived.
     *
     * @return the value, empty when unset
     */
    public Optional<Money> fee() {
        return Optional.ofNullable(fee);
    }

    /**
     * The first day the term lets the subscription end.
     *
     * @return the value, never null
     */
    public LocalDate freeOn() {
        return Utils.required(freeOn, "free_on");
    }

    /**
     * The milestones of the payment schedule not billed yet, billed on the ending; 0 when waived.
     *
     * @return the value, never null
     */
    public Money milestones() {
        return Utils.required(milestones, "milestones");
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
        EarlyTermination that = (EarlyTermination) o;
        return Objects.equals(cancellation, that.cancellation)
                && Objects.equals(fee, that.fee)
                && Objects.equals(freeOn, that.freeOn)
                && Objects.equals(milestones, that.milestones)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cancellation, fee, freeOn, milestones, additionalProperties);
    }

    @Override
    public String toString() {
        return "EarlyTermination{"
                + "cancellation="
                + cancellation
                + ", fee="
                + fee
                + ", freeOn="
                + freeOn
                + ", milestones="
                + milestones
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EarlyTermination}. */
    public static final class Builder {
        private TermCancellation cancellation;
        private Money fee;
        private LocalDate freeOn;
        private Money milestones;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The term's cancellation policy.
         *
         * @param cancellation the value
         * @return this builder
         */
        public Builder cancellation(TermCancellation cancellation) {
            this.cancellation = cancellation;
            return this;
        }

        /**
         * The early-termination fee billed; absent when the policy bills none or it is waived.
         *
         * @param fee the value
         * @return this builder
         */
        public Builder fee(Money fee) {
            this.fee = fee;
            return this;
        }

        /**
         * The first day the term lets the subscription end.
         *
         * @param freeOn the value
         * @return this builder
         */
        public Builder freeOn(LocalDate freeOn) {
            this.freeOn = freeOn;
            return this;
        }

        /**
         * The milestones of the payment schedule not billed yet, billed on the ending; 0 when
         * waived.
         *
         * @param milestones the value
         * @return this builder
         */
        public Builder milestones(Money milestones) {
            this.milestones = milestones;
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
         * The {@code EarlyTermination}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EarlyTermination build() {
            Utils.checkRequired(cancellation, "cancellation");
            Utils.checkRequired(freeOn, "free_on");
            Utils.checkRequired(milestones, "milestones");
            return new EarlyTermination(this);
        }
    }

    /**
     * Parse {@code json} as {@code EarlyTermination}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static EarlyTermination fromJson(String json) {
        return Utils.parse(json, EarlyTermination.class);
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
