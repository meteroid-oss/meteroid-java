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

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A percentage off one charge for a window.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DatedDiscount {
    @JsonProperty("charge")
    private String charge;

    @JsonProperty("end_date")
    private LocalDate endDate;

    @JsonProperty("id")
    private String id;

    @JsonProperty("label")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private String label;

    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private String name;

    @JsonProperty("percent")
    private BigDecimal percent;

    @JsonProperty("prorated")
    private Boolean prorated;

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private String reason;

    @JsonProperty("start_date")
    private LocalDate startDate;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DatedDiscount() {}

    private DatedDiscount(Builder builder) {
        this.charge = builder.charge;
        this.endDate = builder.endDate;
        this.id = builder.id;
        this.label = builder.label;
        this.name = builder.name;
        this.percent = builder.percent;
        this.prorated = builder.prorated;
        this.reason = builder.reason;
        this.startDate = builder.startDate;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DatedDiscount}.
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
        builder.charge = charge;
        builder.endDate = endDate;
        builder.id = id;
        builder.label = label;
        builder.name = name;
        builder.percent = percent;
        builder.prorated = prorated;
        builder.reason = reason;
        builder.startDate = startDate;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code charge} property.
     *
     * @return the value, never null
     */
    public String charge() {
        return Utils.required(charge, "charge");
    }

    /**
     * Exclusive.
     *
     * @return the value, never null
     */
    public LocalDate endDate() {
        return Utils.required(endDate, "end_date");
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
     * The {@code name} property.
     *
     * @return the value, empty when null
     */
    public Optional<String> name() {
        return Optional.ofNullable(name);
    }

    /**
     * Above 0, at most 100: <code>"20"</code> is 20%.
     *
     * @return the value, never null
     */
    public BigDecimal percent() {
        return Utils.required(percent, "percent");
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
     * The {@code reason} property.
     *
     * @return the value, empty when null
     */
    public Optional<String> reason() {
        return Optional.ofNullable(reason);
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
        DatedDiscount that = (DatedDiscount) o;
        return Objects.equals(charge, that.charge)
                && Objects.equals(endDate, that.endDate)
                && Objects.equals(id, that.id)
                && Objects.equals(label, that.label)
                && Objects.equals(name, that.name)
                && Objects.equals(percent, that.percent)
                && Objects.equals(prorated, that.prorated)
                && Objects.equals(reason, that.reason)
                && Objects.equals(startDate, that.startDate)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                charge,
                endDate,
                id,
                label,
                name,
                percent,
                prorated,
                reason,
                startDate,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "DatedDiscount{"
                + "charge="
                + charge
                + ", endDate="
                + endDate
                + ", id="
                + id
                + ", label="
                + label
                + ", name="
                + name
                + ", percent="
                + percent
                + ", prorated="
                + prorated
                + ", reason="
                + reason
                + ", startDate="
                + startDate
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DatedDiscount}. */
    public static final class Builder {
        private String charge;
        private LocalDate endDate;
        private String id;
        private String label;
        private String name;
        private BigDecimal percent;
        private Boolean prorated;
        private String reason;
        private LocalDate startDate;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code charge} property.
         *
         * @param charge the value
         * @return this builder
         */
        public Builder charge(String charge) {
            this.charge = charge;
            return this;
        }

        /**
         * Exclusive.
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
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Above 0, at most 100: <code>"20"</code> is 20%.
         *
         * @param percent the value
         * @return this builder
         */
        public Builder percent(BigDecimal percent) {
            this.percent = percent;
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
         * The {@code reason} property.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = reason;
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
         * The {@code DatedDiscount}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DatedDiscount build() {
            Utils.checkRequired(charge, "charge");
            Utils.checkRequired(endDate, "end_date");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(percent, "percent");
            Utils.checkRequired(prorated, "prorated");
            Utils.checkRequired(startDate, "start_date");
            return new DatedDiscount(this);
        }
    }

    /**
     * Parse {@code json} as {@code DatedDiscount}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static DatedDiscount fromJson(String json) {
        return Utils.parse(json, DatedDiscount.class);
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
