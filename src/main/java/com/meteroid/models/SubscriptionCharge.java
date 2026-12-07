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
import com.meteroid.internal.Unions;
import com.meteroid.internal.Utils;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A charge the subscription bills, as a plan's charge reads: its one price is the one this
 * subscription is billed (<code>*</code>, in its currency and cadence).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SubscriptionCharge {
    @JsonProperty("add_on")
    private AddOnRef addOn;

    @JsonProperty("id")
    private String id;

    @JsonProperty("origin")
    private ChargeOrigin origin;

    @JsonProperty("plan_charge")
    private String planCharge;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SubscriptionCharge() {}

    private SubscriptionCharge(Builder builder) {
        this.addOn = builder.addOn;
        this.id = builder.id;
        this.origin = builder.origin;
        this.planCharge = builder.planCharge;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SubscriptionCharge}.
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
        builder.addOn = addOn;
        builder.id = id;
        builder.origin = origin;
        builder.planCharge = planCharge;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The properties of {@link Charge}, which this schema extends.
     *
     * @return the properties of this part
     */
    public Charge charge() {
        return Unions.convert(additionalProperties, Charge.class);
    }

    /**
     * The add-on of a charge from an add-on.
     *
     * @return the value, empty when unset
     */
    public Optional<AddOnRef> addOn() {
        return Optional.ofNullable(addOn);
    }

    /**
     * The subscription's charge, <code>sub_price_…</code>, the same across its price changes: what
     * a timeline edit names by <code>charge</code> (a phase pricing it, a dated discount). Absent
     * on an add-on's charge.
     *
     * @return the value, empty when unset
     */
    public Optional<String> id() {
        return Optional.ofNullable(id);
    }

    /**
     * Where the charge comes from.
     *
     * @return the value, never null
     */
    public ChargeOrigin origin() {
        return Utils.required(origin, "origin");
    }

    /**
     * The plan charge it bills, <code>price_…</code>: what a phase names by <code>plan_charge
     * </code>. Absent on a charge added beside the plan and on an add-on's.
     *
     * @return the value, empty when unset
     */
    public Optional<String> planCharge() {
        return Optional.ofNullable(planCharge);
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        Map<String, JsonNode> unknown = new LinkedHashMap<>(additionalProperties);
        unknown.keySet().retainAll(charge().additionalProperties().keySet());
        return Collections.unmodifiableMap(unknown);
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
        SubscriptionCharge that = (SubscriptionCharge) o;
        return Objects.equals(addOn, that.addOn)
                && Objects.equals(id, that.id)
                && Objects.equals(origin, that.origin)
                && Objects.equals(planCharge, that.planCharge)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(addOn, id, origin, planCharge, additionalProperties);
    }

    @Override
    public String toString() {
        return "SubscriptionCharge{"
                + "addOn="
                + addOn
                + ", id="
                + id
                + ", origin="
                + origin
                + ", planCharge="
                + planCharge
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SubscriptionCharge}. */
    public static final class Builder {
        private AddOnRef addOn;
        private String id;
        private ChargeOrigin origin;
        private String planCharge;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Sets the properties of {@link Charge}, which this schema extends.
         *
         * @param charge the properties
         * @return this builder
         */
        public Builder charge(Charge charge) {
            additionalProperties.putAll(Utils.properties(charge));
            return this;
        }

        /**
         * The add-on of a charge from an add-on.
         *
         * @param addOn the value
         * @return this builder
         */
        public Builder addOn(AddOnRef addOn) {
            this.addOn = addOn;
            return this;
        }

        /**
         * The subscription's charge, <code>sub_price_…</code>, the same across its price changes:
         * what a timeline edit names by <code>charge</code> (a phase pricing it, a dated discount).
         * Absent on an add-on's charge.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * Where the charge comes from.
         *
         * @param origin the value
         * @return this builder
         */
        public Builder origin(ChargeOrigin origin) {
            this.origin = origin;
            return this;
        }

        /**
         * Where the charge comes from.
         *
         * @param origin the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder origin(String origin) {
            return origin(ChargeOrigin.of(origin));
        }

        /**
         * The plan charge it bills, <code>price_…</code>: what a phase names by <code>plan_charge
         * </code>. Absent on a charge added beside the plan and on an add-on's.
         *
         * @param planCharge the value
         * @return this builder
         */
        public Builder planCharge(String planCharge) {
            this.planCharge = planCharge;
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
         * The {@code SubscriptionCharge}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SubscriptionCharge build() {
            Utils.checkRequired(origin, "origin");
            return new SubscriptionCharge(this);
        }
    }

    /**
     * Parse {@code json} as {@code SubscriptionCharge}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static SubscriptionCharge fromJson(String json) {
        return Utils.parse(json, SubscriptionCharge.class);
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
