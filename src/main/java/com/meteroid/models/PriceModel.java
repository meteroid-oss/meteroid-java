// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonTypeName;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
import com.fasterxml.jackson.databind.JsonNode;
import com.meteroid.internal.Utils;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * How a price turns the quantity into an amount, by <code>type</code>. <code>flat</code> prices a
 * quantity of 1 only; <code>dimension_rates</code>, <code>rate_card</code>, <code>levels</code>,
 * <code>percentage</code> and <code>dynamic</code> price metered usage only.
 *
 * <p>One of the variants below, told apart by {@code type}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = PriceModel.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = PriceModel.PerUnit.class, name = "per_unit"),
    @JsonSubTypes.Type(value = PriceModel.Graduated.class, name = "graduated"),
    @JsonSubTypes.Type(value = PriceModel.Volume.class, name = "volume"),
    @JsonSubTypes.Type(value = PriceModel.Package.class, name = "package"),
    @JsonSubTypes.Type(value = PriceModel.Flat.class, name = "flat"),
    @JsonSubTypes.Type(value = PriceModel.DimensionRates.class, name = "dimension_rates"),
    @JsonSubTypes.Type(value = PriceModel.RateCard.class, name = "rate_card"),
    @JsonSubTypes.Type(value = PriceModel.Levels.class, name = "levels"),
    @JsonSubTypes.Type(value = PriceModel.Percentage.class, name = "percentage"),
    @JsonSubTypes.Type(value = PriceModel.Dynamic.class, name = "dynamic"),
    @JsonSubTypes.Type(value = PriceModel.Legacy.class, name = "legacy")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class PriceModel {

    private PriceModel() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code type} value
     */
    @JsonProperty("type")
    public abstract String type();

    /**
     * Whether this is the {@code per_unit} variant.
     *
     * @return whether it is
     */
    public final boolean isPerUnit() {
        return this instanceof PerUnit;
    }

    /**
     * This value as the {@code per_unit} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final PerUnit asPerUnit() {
        if (this instanceof PerUnit) {
            return (PerUnit) this;
        }
        throw new IllegalStateException("not the per_unit variant: " + type());
    }

    /**
     * Whether this is the {@code graduated} variant.
     *
     * @return whether it is
     */
    public final boolean isGraduated() {
        return this instanceof Graduated;
    }

    /**
     * This value as the {@code graduated} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Graduated asGraduated() {
        if (this instanceof Graduated) {
            return (Graduated) this;
        }
        throw new IllegalStateException("not the graduated variant: " + type());
    }

    /**
     * Whether this is the {@code volume} variant.
     *
     * @return whether it is
     */
    public final boolean isVolume() {
        return this instanceof Volume;
    }

    /**
     * This value as the {@code volume} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Volume asVolume() {
        if (this instanceof Volume) {
            return (Volume) this;
        }
        throw new IllegalStateException("not the volume variant: " + type());
    }

    /**
     * Whether this is the {@code package} variant.
     *
     * @return whether it is
     */
    public final boolean isPackage() {
        return this instanceof Package;
    }

    /**
     * This value as the {@code package} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Package asPackage() {
        if (this instanceof Package) {
            return (Package) this;
        }
        throw new IllegalStateException("not the package variant: " + type());
    }

    /**
     * Whether this is the {@code flat} variant.
     *
     * @return whether it is
     */
    public final boolean isFlat() {
        return this instanceof Flat;
    }

    /**
     * This value as the {@code flat} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Flat asFlat() {
        if (this instanceof Flat) {
            return (Flat) this;
        }
        throw new IllegalStateException("not the flat variant: " + type());
    }

    /**
     * Whether this is the {@code dimension_rates} variant.
     *
     * @return whether it is
     */
    public final boolean isDimensionRates() {
        return this instanceof DimensionRates;
    }

    /**
     * This value as the {@code dimension_rates} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final DimensionRates asDimensionRates() {
        if (this instanceof DimensionRates) {
            return (DimensionRates) this;
        }
        throw new IllegalStateException("not the dimension_rates variant: " + type());
    }

    /**
     * Whether this is the {@code rate_card} variant.
     *
     * @return whether it is
     */
    public final boolean isRateCard() {
        return this instanceof RateCard;
    }

    /**
     * This value as the {@code rate_card} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final RateCard asRateCard() {
        if (this instanceof RateCard) {
            return (RateCard) this;
        }
        throw new IllegalStateException("not the rate_card variant: " + type());
    }

    /**
     * Whether this is the {@code levels} variant.
     *
     * @return whether it is
     */
    public final boolean isLevels() {
        return this instanceof Levels;
    }

    /**
     * This value as the {@code levels} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Levels asLevels() {
        if (this instanceof Levels) {
            return (Levels) this;
        }
        throw new IllegalStateException("not the levels variant: " + type());
    }

    /**
     * Whether this is the {@code percentage} variant.
     *
     * @return whether it is
     */
    public final boolean isPercentage() {
        return this instanceof Percentage;
    }

    /**
     * This value as the {@code percentage} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Percentage asPercentage() {
        if (this instanceof Percentage) {
            return (Percentage) this;
        }
        throw new IllegalStateException("not the percentage variant: " + type());
    }

    /**
     * Whether this is the {@code dynamic} variant.
     *
     * @return whether it is
     */
    public final boolean isDynamic() {
        return this instanceof Dynamic;
    }

    /**
     * This value as the {@code dynamic} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Dynamic asDynamic() {
        if (this instanceof Dynamic) {
            return (Dynamic) this;
        }
        throw new IllegalStateException("not the dynamic variant: " + type());
    }

    /**
     * Whether this is the {@code legacy} variant.
     *
     * @return whether it is
     */
    public final boolean isLegacy() {
        return this instanceof Legacy;
    }

    /**
     * This value as the {@code legacy} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Legacy asLegacy() {
        if (this instanceof Legacy) {
            return (Legacy) this;
        }
        throw new IllegalStateException("not the legacy variant: " + type());
    }

    /**
     * Whether this is a variant this version of the SDK does not know.
     *
     * @return whether it is
     */
    public final boolean isUnrecognized() {
        return this instanceof Unrecognized;
    }

    /**
     * This value as a variant this version of the SDK does not know.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Unrecognized asUnrecognized() {
        if (this instanceof Unrecognized) {
            return (Unrecognized) this;
        }
        throw new IllegalStateException("not a known variant: " + type());
    }

    /**
     * Calls the method of {@code visitor} for this variant.
     *
     * @param <R> the result type
     * @param visitor the visitor
     * @return the result of the visitor
     */
    public abstract <R> R accept(Visitor<R> visitor);

    /**
     * A function of each variant, called by {@link #accept}.
     *
     * @param <R> the result type
     */
    public interface Visitor<R> {
        /**
         * Visits the {@code per_unit} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitPerUnit(PerUnitModel value);

        /**
         * Visits the {@code graduated} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitGraduated(GraduatedModel value);

        /**
         * Visits the {@code volume} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitVolume(VolumeModel value);

        /**
         * Visits the {@code package} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitPackage(PackageModel value);

        /**
         * Visits the {@code flat} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitFlat(FlatModel value);

        /**
         * Visits the {@code dimension_rates} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitDimensionRates(DimensionRatesModel value);

        /**
         * Visits the {@code rate_card} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitRateCard(RateCardModel value);

        /**
         * Visits the {@code levels} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitLevels(LevelsModel value);

        /**
         * Visits the {@code percentage} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitPercentage(PercentageModel value);

        /**
         * Visits the {@code dynamic} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitDynamic(DynamicModel value);

        /**
         * Visits the {@code legacy} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitLegacy(LegacyModel value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws com.meteroid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new com.meteroid.exceptions.InvalidDataException(
                    "unknown PriceModel variant: " + value.type());
        }
    }

    /**
     * Parse {@code json} as {@code PriceModel}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static PriceModel fromJson(String json) {
        return Utils.parse(json, PriceModel.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code per_unit} variant. */
    @JsonTypeName("per_unit")
    public static final class PerUnit extends PriceModel {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private PerUnitModel data;

        private PerUnit() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public PerUnit(PerUnitModel data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static PerUnit of(PerUnitModel data) {
            return new PerUnit(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "per_unit";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public PerUnitModel data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            PerUnit that = (PerUnit) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "PerUnit{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitPerUnit(data);
        }
    }

    /** The {@code graduated} variant. */
    @JsonTypeName("graduated")
    public static final class Graduated extends PriceModel {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private GraduatedModel data;

        private Graduated() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Graduated(GraduatedModel data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Graduated of(GraduatedModel data) {
            return new Graduated(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "graduated";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public GraduatedModel data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Graduated that = (Graduated) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Graduated{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitGraduated(data);
        }
    }

    /** The {@code volume} variant. */
    @JsonTypeName("volume")
    public static final class Volume extends PriceModel {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private VolumeModel data;

        private Volume() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Volume(VolumeModel data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Volume of(VolumeModel data) {
            return new Volume(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "volume";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public VolumeModel data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Volume that = (Volume) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Volume{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitVolume(data);
        }
    }

    /** The {@code package} variant. */
    @JsonTypeName("package")
    public static final class Package extends PriceModel {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private PackageModel data;

        private Package() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Package(PackageModel data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Package of(PackageModel data) {
            return new Package(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "package";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public PackageModel data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Package that = (Package) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Package{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitPackage(data);
        }
    }

    /** The {@code flat} variant. */
    @JsonTypeName("flat")
    public static final class Flat extends PriceModel {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private FlatModel data;

        private Flat() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Flat(FlatModel data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Flat of(FlatModel data) {
            return new Flat(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "flat";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public FlatModel data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Flat that = (Flat) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Flat{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitFlat(data);
        }
    }

    /** The {@code dimension_rates} variant. */
    @JsonTypeName("dimension_rates")
    public static final class DimensionRates extends PriceModel {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private DimensionRatesModel data;

        private DimensionRates() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public DimensionRates(DimensionRatesModel data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static DimensionRates of(DimensionRatesModel data) {
            return new DimensionRates(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "dimension_rates";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public DimensionRatesModel data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            DimensionRates that = (DimensionRates) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "DimensionRates{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitDimensionRates(data);
        }
    }

    /** The {@code rate_card} variant. */
    @JsonTypeName("rate_card")
    public static final class RateCard extends PriceModel {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private RateCardModel data;

        private RateCard() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public RateCard(RateCardModel data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static RateCard of(RateCardModel data) {
            return new RateCard(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "rate_card";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public RateCardModel data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            RateCard that = (RateCard) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "RateCard{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitRateCard(data);
        }
    }

    /** The {@code levels} variant. */
    @JsonTypeName("levels")
    public static final class Levels extends PriceModel {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private LevelsModel data;

        private Levels() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Levels(LevelsModel data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Levels of(LevelsModel data) {
            return new Levels(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "levels";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public LevelsModel data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Levels that = (Levels) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Levels{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitLevels(data);
        }
    }

    /** The {@code percentage} variant. */
    @JsonTypeName("percentage")
    public static final class Percentage extends PriceModel {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private PercentageModel data;

        private Percentage() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Percentage(PercentageModel data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Percentage of(PercentageModel data) {
            return new Percentage(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "percentage";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public PercentageModel data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Percentage that = (Percentage) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Percentage{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitPercentage(data);
        }
    }

    /** The {@code dynamic} variant. */
    @JsonTypeName("dynamic")
    public static final class Dynamic extends PriceModel {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private DynamicModel data;

        private Dynamic() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Dynamic(DynamicModel data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Dynamic of(DynamicModel data) {
            return new Dynamic(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "dynamic";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public DynamicModel data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Dynamic that = (Dynamic) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Dynamic{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitDynamic(data);
        }
    }

    /** The {@code legacy} variant. */
    @JsonTypeName("legacy")
    public static final class Legacy extends PriceModel {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private LegacyModel data;

        private Legacy() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Legacy(LegacyModel data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Legacy of(LegacyModel data) {
            return new Legacy(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "legacy";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public LegacyModel data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Legacy that = (Legacy) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Legacy{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitLegacy(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends PriceModel {
        @JsonProperty("type")
        private String discriminator;

        private final Map<String, JsonNode> properties = new LinkedHashMap<>();

        private Unrecognized() {}

        @Override
        @JsonProperty("type")
        public String type() {
            return discriminator;
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitUnknown(this);
        }

        /**
         * Every other property of the variant.
         *
         * @return the properties by name, unmodifiable
         */
        @JsonAnyGetter
        public Map<String, JsonNode> properties() {
            return Collections.unmodifiableMap(properties);
        }

        @JsonAnySetter
        private void putProperty(String name, JsonNode value) {
            properties.put(name, value);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Unrecognized that = (Unrecognized) o;
            return Objects.equals(discriminator, that.discriminator)
                    && Objects.equals(properties, that.properties);
        }

        @Override
        public int hashCode() {
            return Objects.hash(discriminator, properties);
        }

        @Override
        public String toString() {
            return "Unrecognized{"
                    + "discriminator="
                    + discriminator
                    + ", properties="
                    + properties
                    + "}";
        }
    }
}
