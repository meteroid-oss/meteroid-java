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

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PhaseInput {
    @JsonProperty("add_ons")
    private List<PhaseAddOn> addOns;

    @JsonProperty("charges")
    private List<PhaseCharge> charges;

    @JsonProperty("label")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> label = JsonField.missing();

    @JsonProperty("min_seats")
    private List<PhaseSeatFloor> minSeats;

    @JsonProperty("minimum")
    private PhaseMinimum minimum;

    @JsonProperty("plan")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PhasePlan> plan = JsonField.missing();

    @JsonProperty("promotions")
    private List<PhasePromotionInput> promotions;

    @JsonProperty("prorated")
    private Boolean prorated;

    @JsonProperty("start_date")
    private LocalDate startDate;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PhaseInput() {}

    private PhaseInput(Builder builder) {
        this.addOns = Utils.copyList(builder.addOns);
        this.charges = Utils.copyList(builder.charges);
        this.label = builder.label;
        this.minSeats = Utils.copyList(builder.minSeats);
        this.minimum = builder.minimum;
        this.plan = builder.plan;
        this.promotions = Utils.copyList(builder.promotions);
        this.prorated = builder.prorated;
        this.startDate = builder.startDate;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PhaseInput}.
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
        builder.addOns = Utils.mutableList(addOns);
        builder.charges = Utils.mutableList(charges);
        builder.label = label;
        builder.minSeats = Utils.mutableList(minSeats);
        builder.minimum = minimum;
        builder.plan = plan;
        builder.promotions = Utils.mutableList(promotions);
        builder.prorated = prorated;
        builder.startDate = startDate;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Every add-on it adds, prices or removes: one it leaves out is held as before any phase.
     *
     * @return the value, empty when unset
     */
    public Optional<List<PhaseAddOn>> addOns() {
        return Optional.ofNullable(addOns);
    }

    /**
     * Every charge the phase prices, adds or removes: one it leaves out bills its price before any
     * phase.
     *
     * @return the value, empty when unset
     */
    public Optional<List<PhaseCharge>> charges() {
        return Optional.ofNullable(charges);
    }

    /**
     * The {@code label} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> label() {
        return label.asOptional();
    }

    /**
     * The {@code min_seats} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<PhaseSeatFloor>> minSeats() {
        return Optional.ofNullable(minSeats);
    }

    /**
     * The {@code minimum} property.
     *
     * @return the value, empty when unset
     */
    public Optional<PhaseMinimum> minimum() {
        return Optional.ofNullable(minimum);
    }

    /**
     * The {@code plan} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PhasePlan> plan() {
        return plan.asOptional();
    }

    /**
     * Discounts, credit and features over the phase, given as its own offer.
     *
     * @return the value, empty when unset
     */
    public Optional<List<PhasePromotionInput>> promotions() {
        return Optional.ofNullable(promotions);
    }

    /**
     * Starts within a period, the period settled on its day.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> prorated() {
        return Optional.ofNullable(prorated);
    }

    /**
     * A renewal of the subscription; any day when <code>prorated</code>.
     *
     * @return the value, never null
     */
    public LocalDate startDate() {
        return Utils.required(startDate, "start_date");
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
        PhaseInput that = (PhaseInput) o;
        return Objects.equals(addOns, that.addOns)
                && Objects.equals(charges, that.charges)
                && Objects.equals(label, that.label)
                && Objects.equals(minSeats, that.minSeats)
                && Objects.equals(minimum, that.minimum)
                && Objects.equals(plan, that.plan)
                && Objects.equals(promotions, that.promotions)
                && Objects.equals(prorated, that.prorated)
                && Objects.equals(startDate, that.startDate)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                addOns,
                charges,
                label,
                minSeats,
                minimum,
                plan,
                promotions,
                prorated,
                startDate,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PhaseInput{"
                + "addOns="
                + addOns
                + ", charges="
                + charges
                + ", label="
                + label
                + ", minSeats="
                + minSeats
                + ", minimum="
                + minimum
                + ", plan="
                + plan
                + ", promotions="
                + promotions
                + ", prorated="
                + prorated
                + ", startDate="
                + startDate
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PhaseInput}. */
    public static final class Builder {
        private List<PhaseAddOn> addOns;
        private List<PhaseCharge> charges;
        private JsonField<String> label = JsonField.missing();
        private List<PhaseSeatFloor> minSeats;
        private PhaseMinimum minimum;
        private JsonField<PhasePlan> plan = JsonField.missing();
        private List<PhasePromotionInput> promotions;
        private Boolean prorated;
        private LocalDate startDate;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Every add-on it adds, prices or removes: one it leaves out is held as before any phase.
         *
         * @param addOns the value
         * @return this builder
         */
        public Builder addOns(List<PhaseAddOn> addOns) {
            this.addOns = Utils.mutableList(addOns);
            return this;
        }

        /**
         * Adds an item to {@code add_ons}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAddOnsItem(PhaseAddOn item) {
            if (this.addOns == null) {
                this.addOns = new ArrayList<>();
            }
            this.addOns.add(item);
            return this;
        }

        /**
         * Every charge the phase prices, adds or removes: one it leaves out bills its price before
         * any phase.
         *
         * @param charges the value
         * @return this builder
         */
        public Builder charges(List<PhaseCharge> charges) {
            this.charges = Utils.mutableList(charges);
            return this;
        }

        /**
         * Adds an item to {@code charges}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addChargesItem(PhaseCharge item) {
            if (this.charges == null) {
                this.charges = new ArrayList<>();
            }
            this.charges.add(item);
            return this;
        }

        /**
         * The {@code label} property.
         *
         * @param label the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder label(String label) {
            this.label = JsonField.ofNullable(label);
            return this;
        }

        /**
         * The {@code min_seats} property.
         *
         * @param minSeats the value
         * @return this builder
         */
        public Builder minSeats(List<PhaseSeatFloor> minSeats) {
            this.minSeats = Utils.mutableList(minSeats);
            return this;
        }

        /**
         * Adds an item to {@code min_seats}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addMinSeatsItem(PhaseSeatFloor item) {
            if (this.minSeats == null) {
                this.minSeats = new ArrayList<>();
            }
            this.minSeats.add(item);
            return this;
        }

        /**
         * The {@code minimum} property.
         *
         * @param minimum the value
         * @return this builder
         */
        public Builder minimum(PhaseMinimum minimum) {
            this.minimum = minimum;
            return this;
        }

        /**
         * The {@code plan} property.
         *
         * @param plan the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder plan(PhasePlan plan) {
            this.plan = JsonField.ofNullable(plan);
            return this;
        }

        /**
         * Discounts, credit and features over the phase, given as its own offer.
         *
         * @param promotions the value
         * @return this builder
         */
        public Builder promotions(List<PhasePromotionInput> promotions) {
            this.promotions = Utils.mutableList(promotions);
            return this;
        }

        /**
         * Adds an item to {@code promotions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPromotionsItem(PhasePromotionInput item) {
            if (this.promotions == null) {
                this.promotions = new ArrayList<>();
            }
            this.promotions.add(item);
            return this;
        }

        /**
         * Starts within a period, the period settled on its day.
         *
         * @param prorated the value
         * @return this builder
         */
        public Builder prorated(Boolean prorated) {
            this.prorated = prorated;
            return this;
        }

        /**
         * A renewal of the subscription; any day when <code>prorated</code>.
         *
         * @param startDate the value
         * @return this builder
         */
        public Builder startDate(LocalDate startDate) {
            this.startDate = startDate;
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
         * The {@code PhaseInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PhaseInput build() {
            Utils.checkRequired(startDate, "start_date");
            return new PhaseInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code PhaseInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static PhaseInput fromJson(String json) {
        return Utils.parse(json, PhaseInput.class);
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
