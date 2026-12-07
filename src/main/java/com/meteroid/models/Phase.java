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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A dated stretch of the subscription with its own terms.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Phase {
    @JsonProperty("add_ons")
    private List<PhaseAddOn> addOns;

    @JsonProperty("charges")
    private List<PhaseCharge> charges;

    @JsonProperty("end_date")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private LocalDate endDate;

    @JsonProperty("id")
    private String id;

    @JsonProperty("label")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private String label;

    @JsonProperty("min_seats")
    private List<PhaseSeatFloor> minSeats;

    @JsonProperty("minimum")
    private PhaseMinimum minimum;

    @JsonProperty("option")
    private String option;

    @JsonProperty("plan_version")
    private String planVersion;

    @JsonProperty("promotions")
    private List<PhasePromotion> promotions;

    @JsonProperty("prorated")
    private Boolean prorated;

    @JsonProperty("sequence")
    private Integer sequence;

    @JsonProperty("start_date")
    private LocalDate startDate;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Phase() {}

    private Phase(Builder builder) {
        this.addOns = Utils.copyList(builder.addOns);
        this.charges = Utils.copyList(builder.charges);
        this.endDate = builder.endDate;
        this.id = builder.id;
        this.label = builder.label;
        this.minSeats = Utils.copyList(builder.minSeats);
        this.minimum = builder.minimum;
        this.option = builder.option;
        this.planVersion = builder.planVersion;
        this.promotions = Utils.copyList(builder.promotions);
        this.prorated = builder.prorated;
        this.sequence = builder.sequence;
        this.startDate = builder.startDate;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Phase}.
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
        builder.endDate = endDate;
        builder.id = id;
        builder.label = label;
        builder.minSeats = Utils.mutableList(minSeats);
        builder.minimum = minimum;
        builder.option = option;
        builder.planVersion = planVersion;
        builder.promotions = Utils.mutableList(promotions);
        builder.prorated = prorated;
        builder.sequence = sequence;
        builder.startDate = startDate;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code add_ons} property.
     *
     * @return the value, never null
     */
    public List<PhaseAddOn> addOns() {
        return Utils.required(addOns, "add_ons");
    }

    /**
     * The {@code charges} property.
     *
     * @return the value, never null
     */
    public List<PhaseCharge> charges() {
        return Utils.required(charges, "charges");
    }

    /**
     * The next phase's start; none for the last.
     *
     * @return the value, empty when null
     */
    public Optional<LocalDate> endDate() {
        return Optional.ofNullable(endDate);
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code label} property.
     *
     * @return the value, empty when null
     */
    public Optional<String> label() {
        return Optional.ofNullable(label);
    }

    /**
     * The {@code min_seats} property.
     *
     * @return the value, never null
     */
    public List<PhaseSeatFloor> minSeats() {
        return Utils.required(minSeats, "min_seats");
    }

    /**
     * The {@code minimum} property.
     *
     * @return the value, never null
     */
    public PhaseMinimum minimum() {
        return Utils.required(minimum, "minimum");
    }

    /**
     * The {@code option} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> option() {
        return Optional.ofNullable(option);
    }

    /**
     * The {@code plan_version} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> planVersion() {
        return Optional.ofNullable(planVersion);
    }

    /**
     * The {@code promotions} property.
     *
     * @return the value, never null
     */
    public List<PhasePromotion> promotions() {
        return Utils.required(promotions, "promotions");
    }

    /**
     * The {@code prorated} property.
     *
     * @return the value, never null
     */
    public Boolean prorated() {
        return Utils.required(prorated, "prorated");
    }

    /**
     * The {@code sequence} property.
     *
     * @return the value, never null
     */
    public Integer sequence() {
        return Utils.required(sequence, "sequence");
    }

    /**
     * The {@code start_date} property.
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
        Phase that = (Phase) o;
        return Objects.equals(addOns, that.addOns)
                && Objects.equals(charges, that.charges)
                && Objects.equals(endDate, that.endDate)
                && Objects.equals(id, that.id)
                && Objects.equals(label, that.label)
                && Objects.equals(minSeats, that.minSeats)
                && Objects.equals(minimum, that.minimum)
                && Objects.equals(option, that.option)
                && Objects.equals(planVersion, that.planVersion)
                && Objects.equals(promotions, that.promotions)
                && Objects.equals(prorated, that.prorated)
                && Objects.equals(sequence, that.sequence)
                && Objects.equals(startDate, that.startDate)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                addOns,
                charges,
                endDate,
                id,
                label,
                minSeats,
                minimum,
                option,
                planVersion,
                promotions,
                prorated,
                sequence,
                startDate,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "Phase{"
                + "addOns="
                + addOns
                + ", charges="
                + charges
                + ", endDate="
                + endDate
                + ", id="
                + id
                + ", label="
                + label
                + ", minSeats="
                + minSeats
                + ", minimum="
                + minimum
                + ", option="
                + option
                + ", planVersion="
                + planVersion
                + ", promotions="
                + promotions
                + ", prorated="
                + prorated
                + ", sequence="
                + sequence
                + ", startDate="
                + startDate
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Phase}. */
    public static final class Builder {
        private List<PhaseAddOn> addOns;
        private List<PhaseCharge> charges;
        private LocalDate endDate;
        private String id;
        private String label;
        private List<PhaseSeatFloor> minSeats;
        private PhaseMinimum minimum;
        private String option;
        private String planVersion;
        private List<PhasePromotion> promotions;
        private Boolean prorated;
        private Integer sequence;
        private LocalDate startDate;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code add_ons} property.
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
         * The {@code charges} property.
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
         * The next phase's start; none for the last.
         *
         * @param endDate the value
         * @return this builder
         */
        public Builder endDate(LocalDate endDate) {
            this.endDate = endDate;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code label} property.
         *
         * @param label the value
         * @return this builder
         */
        public Builder label(String label) {
            this.label = label;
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
         * The {@code option} property.
         *
         * @param option the value
         * @return this builder
         */
        public Builder option(String option) {
            this.option = option;
            return this;
        }

        /**
         * The {@code plan_version} property.
         *
         * @param planVersion the value
         * @return this builder
         */
        public Builder planVersion(String planVersion) {
            this.planVersion = planVersion;
            return this;
        }

        /**
         * The {@code promotions} property.
         *
         * @param promotions the value
         * @return this builder
         */
        public Builder promotions(List<PhasePromotion> promotions) {
            this.promotions = Utils.mutableList(promotions);
            return this;
        }

        /**
         * Adds an item to {@code promotions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPromotionsItem(PhasePromotion item) {
            if (this.promotions == null) {
                this.promotions = new ArrayList<>();
            }
            this.promotions.add(item);
            return this;
        }

        /**
         * The {@code prorated} property.
         *
         * @param prorated the value
         * @return this builder
         */
        public Builder prorated(Boolean prorated) {
            this.prorated = prorated;
            return this;
        }

        /**
         * The {@code sequence} property.
         *
         * @param sequence the value
         * @return this builder
         */
        public Builder sequence(Integer sequence) {
            this.sequence = sequence;
            return this;
        }

        /**
         * The {@code start_date} property.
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
         * The {@code Phase}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Phase build() {
            Utils.checkRequired(addOns, "add_ons");
            Utils.checkRequired(charges, "charges");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(minSeats, "min_seats");
            Utils.checkRequired(minimum, "minimum");
            Utils.checkRequired(promotions, "promotions");
            Utils.checkRequired(prorated, "prorated");
            Utils.checkRequired(sequence, "sequence");
            Utils.checkRequired(startDate, "start_date");
            return new Phase(this);
        }
    }

    /**
     * Parse {@code json} as {@code Phase}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static Phase fromJson(String json) {
        return Utils.parse(json, Phase.class);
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
