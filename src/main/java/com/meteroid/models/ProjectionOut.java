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

/**
 * The invoices the subscription's facts bill after today, fixed fees before tax and credits; usage
 * to come is not projected.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ProjectionOut {
    @JsonProperty("end_date")
    private LocalDate endDate;

    @JsonProperty("invoices")
    private List<ProjectedInvoice> invoices;

    @JsonProperty("total")
    private Long total;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ProjectionOut() {}

    private ProjectionOut(Builder builder) {
        this.endDate = builder.endDate;
        this.invoices = Utils.copyList(builder.invoices);
        this.total = builder.total;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ProjectionOut}.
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
        builder.endDate = endDate;
        builder.invoices = Utils.mutableList(invoices);
        builder.total = total;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * How far it reads, exclusive.
     *
     * @return the value, never null
     */
    public LocalDate endDate() {
        return Utils.required(endDate, "end_date");
    }

    /**
     * The {@code invoices} property.
     *
     * @return the value, never null
     */
    public List<ProjectedInvoice> invoices() {
        return Utils.required(invoices, "invoices");
    }

    /**
     * Minor units: the contract value up to <code>until</code>.
     *
     * @return the value, never null
     */
    public Long total() {
        return Utils.required(total, "total");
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
        ProjectionOut that = (ProjectionOut) o;
        return Objects.equals(endDate, that.endDate)
                && Objects.equals(invoices, that.invoices)
                && Objects.equals(total, that.total)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(endDate, invoices, total, additionalProperties);
    }

    @Override
    public String toString() {
        return "ProjectionOut{"
                + "endDate="
                + endDate
                + ", invoices="
                + invoices
                + ", total="
                + total
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ProjectionOut}. */
    public static final class Builder {
        private LocalDate endDate;
        private List<ProjectedInvoice> invoices;
        private Long total;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * How far it reads, exclusive.
         *
         * @param endDate the value
         * @return this builder
         */
        public Builder endDate(LocalDate endDate) {
            this.endDate = endDate;
            return this;
        }

        /**
         * The {@code invoices} property.
         *
         * @param invoices the value
         * @return this builder
         */
        public Builder invoices(List<ProjectedInvoice> invoices) {
            this.invoices = Utils.mutableList(invoices);
            return this;
        }

        /**
         * Adds an item to {@code invoices}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addInvoicesItem(ProjectedInvoice item) {
            if (this.invoices == null) {
                this.invoices = new ArrayList<>();
            }
            this.invoices.add(item);
            return this;
        }

        /**
         * Minor units: the contract value up to <code>until</code>.
         *
         * @param total the value
         * @return this builder
         */
        public Builder total(Long total) {
            this.total = total;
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
         * The {@code ProjectionOut}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ProjectionOut build() {
            Utils.checkRequired(endDate, "end_date");
            Utils.checkRequired(invoices, "invoices");
            Utils.checkRequired(total, "total");
            return new ProjectionOut(this);
        }
    }

    /**
     * Parse {@code json} as {@code ProjectionOut}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static ProjectionOut fromJson(String json) {
        return Utils.parse(json, ProjectionOut.class);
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
