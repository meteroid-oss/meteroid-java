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
 * What the customer is offered to stay.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PresentedRetentionOffer {
    @JsonProperty("description")
    private String description;

    @JsonProperty("discount_label")
    private String discountLabel;

    @JsonProperty("effective_date")
    private LocalDate effectiveDate;

    @JsonProperty("kind")
    private RetentionOfferKind kind;

    @JsonProperty("next_invoice")
    private NextInvoiceChange nextInvoice;

    @JsonProperty("plan_name")
    private String planName;

    @JsonProperty("terms")
    private String terms;

    @JsonProperty("title")
    private String title;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PresentedRetentionOffer() {}

    private PresentedRetentionOffer(Builder builder) {
        this.description = builder.description;
        this.discountLabel = builder.discountLabel;
        this.effectiveDate = builder.effectiveDate;
        this.kind = builder.kind;
        this.nextInvoice = builder.nextInvoice;
        this.planName = builder.planName;
        this.terms = builder.terms;
        this.title = builder.title;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PresentedRetentionOffer}.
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
        builder.description = description;
        builder.discountLabel = discountLabel;
        builder.effectiveDate = effectiveDate;
        builder.kind = kind;
        builder.nextInvoice = nextInvoice;
        builder.planName = planName;
        builder.terms = terms;
        builder.title = title;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code description} property.
     *
     * @return the value, never null
     */
    public String description() {
        return Utils.required(description, "description");
    }

    /**
     * A coupon offer's discount, e.g. "20% off your next 3 invoices".
     *
     * @return the value, empty when unset
     */
    public Optional<String> discountLabel() {
        return Optional.ofNullable(discountLabel);
    }

    /**
     * When the discount or the plan change would apply.
     *
     * @return the value, empty when unset
     */
    public Optional<LocalDate> effectiveDate() {
        return Optional.ofNullable(effectiveDate);
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public RetentionOfferKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code next_invoice} property.
     *
     * @return the value, empty when unset
     */
    public Optional<NextInvoiceChange> nextInvoice() {
        return Optional.ofNullable(nextInvoice);
    }

    /**
     * A plan change offer's target plan.
     *
     * @return the value, empty when unset
     */
    public Optional<String> planName() {
        return Optional.ofNullable(planName);
    }

    /**
     * What else the customer should know, e.g. when the regular price applies again.
     *
     * @return the value, empty when unset
     */
    public Optional<String> terms() {
        return Optional.ofNullable(terms);
    }

    /**
     * The {@code title} property.
     *
     * @return the value, never null
     */
    public String title() {
        return Utils.required(title, "title");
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
        PresentedRetentionOffer that = (PresentedRetentionOffer) o;
        return Objects.equals(description, that.description)
                && Objects.equals(discountLabel, that.discountLabel)
                && Objects.equals(effectiveDate, that.effectiveDate)
                && Objects.equals(kind, that.kind)
                && Objects.equals(nextInvoice, that.nextInvoice)
                && Objects.equals(planName, that.planName)
                && Objects.equals(terms, that.terms)
                && Objects.equals(title, that.title)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                description,
                discountLabel,
                effectiveDate,
                kind,
                nextInvoice,
                planName,
                terms,
                title,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PresentedRetentionOffer{"
                + "description="
                + description
                + ", discountLabel="
                + discountLabel
                + ", effectiveDate="
                + effectiveDate
                + ", kind="
                + kind
                + ", nextInvoice="
                + nextInvoice
                + ", planName="
                + planName
                + ", terms="
                + terms
                + ", title="
                + title
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PresentedRetentionOffer}. */
    public static final class Builder {
        private String description;
        private String discountLabel;
        private LocalDate effectiveDate;
        private RetentionOfferKind kind;
        private NextInvoiceChange nextInvoice;
        private String planName;
        private String terms;
        private String title;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code description} property.
         *
         * @param description the value
         * @return this builder
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * A coupon offer's discount, e.g. "20% off your next 3 invoices".
         *
         * @param discountLabel the value
         * @return this builder
         */
        public Builder discountLabel(String discountLabel) {
            this.discountLabel = discountLabel;
            return this;
        }

        /**
         * When the discount or the plan change would apply.
         *
         * @param effectiveDate the value
         * @return this builder
         */
        public Builder effectiveDate(LocalDate effectiveDate) {
            this.effectiveDate = effectiveDate;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(RetentionOfferKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder kind(String kind) {
            return kind(RetentionOfferKind.of(kind));
        }

        /**
         * The {@code next_invoice} property.
         *
         * @param nextInvoice the value
         * @return this builder
         */
        public Builder nextInvoice(NextInvoiceChange nextInvoice) {
            this.nextInvoice = nextInvoice;
            return this;
        }

        /**
         * A plan change offer's target plan.
         *
         * @param planName the value
         * @return this builder
         */
        public Builder planName(String planName) {
            this.planName = planName;
            return this;
        }

        /**
         * What else the customer should know, e.g. when the regular price applies again.
         *
         * @param terms the value
         * @return this builder
         */
        public Builder terms(String terms) {
            this.terms = terms;
            return this;
        }

        /**
         * The {@code title} property.
         *
         * @param title the value
         * @return this builder
         */
        public Builder title(String title) {
            this.title = title;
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
         * The {@code PresentedRetentionOffer}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PresentedRetentionOffer build() {
            Utils.checkRequired(description, "description");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(title, "title");
            return new PresentedRetentionOffer(this);
        }
    }

    /**
     * Parse {@code json} as {@code PresentedRetentionOffer}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static PresentedRetentionOffer fromJson(String json) {
        return Utils.parse(json, PresentedRetentionOffer.class);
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
