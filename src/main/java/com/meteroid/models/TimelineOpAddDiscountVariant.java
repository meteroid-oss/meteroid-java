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

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A percentage off one of the subscription's charges for a window.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TimelineOpAddDiscountVariant {
    @JsonProperty("charge")
    private String charge;

    @JsonProperty("end_date")
    private LocalDate endDate;

    @JsonProperty("label")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> label = JsonField.missing();

    @JsonProperty("percent")
    private BigDecimal percent;

    @JsonProperty("prorated")
    private Boolean prorated;

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reason = JsonField.missing();

    @JsonProperty("start_date")
    private LocalDate startDate;

    @JsonProperty("type")
    private String type = "add_discount";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TimelineOpAddDiscountVariant() {}

    private TimelineOpAddDiscountVariant(Builder builder) {
        this.charge = builder.charge;
        this.endDate = builder.endDate;
        this.label = builder.label;
        this.percent = builder.percent;
        this.prorated = builder.prorated;
        this.reason = builder.reason;
        this.startDate = builder.startDate;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TimelineOpAddDiscountVariant}.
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
        builder.label = label;
        builder.percent = percent;
        builder.prorated = prorated;
        builder.reason = reason;
        builder.startDate = startDate;
        builder.type = type;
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
     * The {@code label} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> label() {
        return label.asOptional();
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
     * @return the value, empty when unset
     */
    public Optional<Boolean> prorated() {
        return Optional.ofNullable(prorated);
    }

    /**
     * The {@code reason} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reason() {
        return reason.asOptional();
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
     * The {@code type} property.
     *
     * @return the value, never null
     */
    public String type() {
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
        TimelineOpAddDiscountVariant that = (TimelineOpAddDiscountVariant) o;
        return Objects.equals(charge, that.charge)
                && Objects.equals(endDate, that.endDate)
                && Objects.equals(label, that.label)
                && Objects.equals(percent, that.percent)
                && Objects.equals(prorated, that.prorated)
                && Objects.equals(reason, that.reason)
                && Objects.equals(startDate, that.startDate)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                charge,
                endDate,
                label,
                percent,
                prorated,
                reason,
                startDate,
                type,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "TimelineOpAddDiscountVariant{"
                + "charge="
                + charge
                + ", endDate="
                + endDate
                + ", label="
                + label
                + ", percent="
                + percent
                + ", prorated="
                + prorated
                + ", reason="
                + reason
                + ", startDate="
                + startDate
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TimelineOpAddDiscountVariant}. */
    public static final class Builder {
        private String charge;
        private LocalDate endDate;
        private JsonField<String> label = JsonField.missing();
        private BigDecimal percent;
        private Boolean prorated;
        private JsonField<String> reason = JsonField.missing();
        private LocalDate startDate;
        private String type = "add_discount";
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
         * @param reason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = JsonField.ofNullable(reason);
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
         * The {@code type} property.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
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
         * The {@code TimelineOpAddDiscountVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TimelineOpAddDiscountVariant build() {
            Utils.checkRequired(charge, "charge");
            Utils.checkRequired(endDate, "end_date");
            Utils.checkRequired(percent, "percent");
            Utils.checkRequired(startDate, "start_date");
            Utils.checkRequired(type, "type");
            return new TimelineOpAddDiscountVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code TimelineOpAddDiscountVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static TimelineOpAddDiscountVariant fromJson(String json) {
        return Utils.parse(json, TimelineOpAddDiscountVariant.class);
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
