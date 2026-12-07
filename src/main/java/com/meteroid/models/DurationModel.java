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
 * How long something lasts from where it counts: <code>forever</code>, <code>days</code>, <code>
 * months</code>, <code>until_billing_starts</code>, or the first <code>invoices</code> (coupons
 * made before durations in months).
 *
 * <p>One of the variants below, told apart by {@code type}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = DurationModel.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = DurationModel.Forever.class, name = "forever"),
    @JsonSubTypes.Type(value = DurationModel.Days.class, name = "days"),
    @JsonSubTypes.Type(value = DurationModel.Months.class, name = "months"),
    @JsonSubTypes.Type(
            value = DurationModel.UntilBillingStarts.class,
            name = "until_billing_starts"),
    @JsonSubTypes.Type(value = DurationModel.Invoices.class, name = "invoices")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class DurationModel {

    private DurationModel() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code type} value
     */
    @JsonProperty("type")
    public abstract String type();

    /**
     * Whether this is the {@code forever} variant.
     *
     * @return whether it is
     */
    public final boolean isForever() {
        return this instanceof Forever;
    }

    /**
     * This value as the {@code forever} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Forever asForever() {
        if (this instanceof Forever) {
            return (Forever) this;
        }
        throw new IllegalStateException("not the forever variant: " + type());
    }

    /**
     * Whether this is the {@code days} variant.
     *
     * @return whether it is
     */
    public final boolean isDays() {
        return this instanceof Days;
    }

    /**
     * This value as the {@code days} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Days asDays() {
        if (this instanceof Days) {
            return (Days) this;
        }
        throw new IllegalStateException("not the days variant: " + type());
    }

    /**
     * Whether this is the {@code months} variant.
     *
     * @return whether it is
     */
    public final boolean isMonths() {
        return this instanceof Months;
    }

    /**
     * This value as the {@code months} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Months asMonths() {
        if (this instanceof Months) {
            return (Months) this;
        }
        throw new IllegalStateException("not the months variant: " + type());
    }

    /**
     * Whether this is the {@code until_billing_starts} variant.
     *
     * @return whether it is
     */
    public final boolean isUntilBillingStarts() {
        return this instanceof UntilBillingStarts;
    }

    /**
     * This value as the {@code until_billing_starts} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final UntilBillingStarts asUntilBillingStarts() {
        if (this instanceof UntilBillingStarts) {
            return (UntilBillingStarts) this;
        }
        throw new IllegalStateException("not the until_billing_starts variant: " + type());
    }

    /**
     * Whether this is the {@code invoices} variant.
     *
     * @return whether it is
     */
    public final boolean isInvoices() {
        return this instanceof Invoices;
    }

    /**
     * This value as the {@code invoices} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Invoices asInvoices() {
        if (this instanceof Invoices) {
            return (Invoices) this;
        }
        throw new IllegalStateException("not the invoices variant: " + type());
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
         * Visits the {@code forever} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitForever(ForeverDuration value);

        /**
         * Visits the {@code days} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitDays(DaysDuration value);

        /**
         * Visits the {@code months} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitMonths(MonthsDuration value);

        /**
         * Visits the {@code until_billing_starts} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitUntilBillingStarts(UntilBillingStartsDuration value);

        /**
         * Visits the {@code invoices} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitInvoices(InvoicesDuration value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws com.meteroid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new com.meteroid.exceptions.InvalidDataException(
                    "unknown DurationModel variant: " + value.type());
        }
    }

    /**
     * Parse {@code json} as {@code DurationModel}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static DurationModel fromJson(String json) {
        return Utils.parse(json, DurationModel.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code forever} variant. */
    @JsonTypeName("forever")
    public static final class Forever extends DurationModel {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private ForeverDuration data;

        private Forever() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Forever(ForeverDuration data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Forever of(ForeverDuration data) {
            return new Forever(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "forever";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public ForeverDuration data() {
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
            Forever that = (Forever) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Forever{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitForever(data);
        }
    }

    /** The {@code days} variant. */
    @JsonTypeName("days")
    public static final class Days extends DurationModel {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private DaysDuration data;

        private Days() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Days(DaysDuration data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Days of(DaysDuration data) {
            return new Days(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "days";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public DaysDuration data() {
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
            Days that = (Days) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Days{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitDays(data);
        }
    }

    /** The {@code months} variant. */
    @JsonTypeName("months")
    public static final class Months extends DurationModel {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private MonthsDuration data;

        private Months() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Months(MonthsDuration data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Months of(MonthsDuration data) {
            return new Months(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "months";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public MonthsDuration data() {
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
            Months that = (Months) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Months{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitMonths(data);
        }
    }

    /** The {@code until_billing_starts} variant. */
    @JsonTypeName("until_billing_starts")
    public static final class UntilBillingStarts extends DurationModel {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private UntilBillingStartsDuration data;

        private UntilBillingStarts() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public UntilBillingStarts(UntilBillingStartsDuration data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static UntilBillingStarts of(UntilBillingStartsDuration data) {
            return new UntilBillingStarts(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "until_billing_starts";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public UntilBillingStartsDuration data() {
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
            UntilBillingStarts that = (UntilBillingStarts) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "UntilBillingStarts{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitUntilBillingStarts(data);
        }
    }

    /** The {@code invoices} variant. */
    @JsonTypeName("invoices")
    public static final class Invoices extends DurationModel {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private InvoicesDuration data;

        private Invoices() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Invoices(InvoicesDuration data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Invoices of(InvoicesDuration data) {
            return new Invoices(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "invoices";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public InvoicesDuration data() {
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
            Invoices that = (Invoices) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Invoices{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitInvoices(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends DurationModel {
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
