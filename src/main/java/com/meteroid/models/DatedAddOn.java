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
 * An add-on for a window: three months of an assistant, a free trial of one converting to paid.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DatedAddOn {
    @JsonProperty("add_on")
    private String addOn;

    @JsonProperty("at_end")
    private AddOnEnd atEnd;

    @JsonProperty("end_date")
    private LocalDate endDate;

    @JsonProperty("free")
    private Boolean free;

    @JsonProperty("id")
    private String id;

    @JsonProperty("label")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private String label;

    @JsonProperty("prorated")
    private Boolean prorated;

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private String reason;

    @JsonProperty("start_date")
    private LocalDate startDate;

    @JsonProperty("subscription_add_on")
    private String subscriptionAddOn;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DatedAddOn() {}

    private DatedAddOn(Builder builder) {
        this.addOn = builder.addOn;
        this.atEnd = builder.atEnd;
        this.endDate = builder.endDate;
        this.free = builder.free;
        this.id = builder.id;
        this.label = builder.label;
        this.prorated = builder.prorated;
        this.reason = builder.reason;
        this.startDate = builder.startDate;
        this.subscriptionAddOn = builder.subscriptionAddOn;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DatedAddOn}.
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
        builder.atEnd = atEnd;
        builder.endDate = endDate;
        builder.free = free;
        builder.id = id;
        builder.label = label;
        builder.prorated = prorated;
        builder.reason = reason;
        builder.startDate = startDate;
        builder.subscriptionAddOn = subscriptionAddOn;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code add_on} property.
     *
     * @return the value, never null
     */
    public String addOn() {
        return Utils.required(addOn, "add_on");
    }

    /**
     * The {@code at_end} property.
     *
     * @return the value, never null
     */
    public AddOnEnd atEnd() {
        return Utils.required(atEnd, "at_end");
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
     * The {@code free} property.
     *
     * @return the value, never null
     */
    public Boolean free() {
        return Utils.required(free, "free");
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
     * The {@code subscription_add_on} property.
     *
     * @return the value, never null
     */
    public String subscriptionAddOn() {
        return Utils.required(subscriptionAddOn, "subscription_add_on");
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
        DatedAddOn that = (DatedAddOn) o;
        return Objects.equals(addOn, that.addOn)
                && Objects.equals(atEnd, that.atEnd)
                && Objects.equals(endDate, that.endDate)
                && Objects.equals(free, that.free)
                && Objects.equals(id, that.id)
                && Objects.equals(label, that.label)
                && Objects.equals(prorated, that.prorated)
                && Objects.equals(reason, that.reason)
                && Objects.equals(startDate, that.startDate)
                && Objects.equals(subscriptionAddOn, that.subscriptionAddOn)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                addOn,
                atEnd,
                endDate,
                free,
                id,
                label,
                prorated,
                reason,
                startDate,
                subscriptionAddOn,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "DatedAddOn{"
                + "addOn="
                + addOn
                + ", atEnd="
                + atEnd
                + ", endDate="
                + endDate
                + ", free="
                + free
                + ", id="
                + id
                + ", label="
                + label
                + ", prorated="
                + prorated
                + ", reason="
                + reason
                + ", startDate="
                + startDate
                + ", subscriptionAddOn="
                + subscriptionAddOn
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DatedAddOn}. */
    public static final class Builder {
        private String addOn;
        private AddOnEnd atEnd;
        private LocalDate endDate;
        private Boolean free;
        private String id;
        private String label;
        private Boolean prorated;
        private String reason;
        private LocalDate startDate;
        private String subscriptionAddOn;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code add_on} property.
         *
         * @param addOn the value
         * @return this builder
         */
        public Builder addOn(String addOn) {
            this.addOn = addOn;
            return this;
        }

        /**
         * The {@code at_end} property.
         *
         * @param atEnd the value
         * @return this builder
         */
        public Builder atEnd(AddOnEnd atEnd) {
            this.atEnd = atEnd;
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
         * The {@code free} property.
         *
         * @param free the value
         * @return this builder
         */
        public Builder free(Boolean free) {
            this.free = free;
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
         * The {@code subscription_add_on} property.
         *
         * @param subscriptionAddOn the value
         * @return this builder
         */
        public Builder subscriptionAddOn(String subscriptionAddOn) {
            this.subscriptionAddOn = subscriptionAddOn;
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
         * The {@code DatedAddOn}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DatedAddOn build() {
            Utils.checkRequired(addOn, "add_on");
            Utils.checkRequired(atEnd, "at_end");
            Utils.checkRequired(endDate, "end_date");
            Utils.checkRequired(free, "free");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(prorated, "prorated");
            Utils.checkRequired(startDate, "start_date");
            Utils.checkRequired(subscriptionAddOn, "subscription_add_on");
            return new DatedAddOn(this);
        }
    }

    /**
     * Parse {@code json} as {@code DatedAddOn}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static DatedAddOn fromJson(String json) {
        return Utils.parse(json, DatedAddOn.class);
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
