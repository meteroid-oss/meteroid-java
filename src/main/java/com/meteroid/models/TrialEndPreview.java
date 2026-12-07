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
 * What ending a trial today would do, nothing written.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TrialEndPreview {
    @JsonProperty("documents")
    private List<Document> documents;

    @JsonProperty("effective_date")
    private LocalDate effectiveDate;

    @JsonProperty("incomplete")
    private Boolean incomplete;

    @JsonProperty("missing")
    private List<PreviewPart> missing;

    @JsonProperty("status")
    private TrialStatus status;

    @JsonProperty("subscription_after")
    private Subscription subscriptionAfter;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TrialEndPreview() {}

    private TrialEndPreview(Builder builder) {
        this.documents = Utils.copyList(builder.documents);
        this.effectiveDate = builder.effectiveDate;
        this.incomplete = builder.incomplete;
        this.missing = Utils.copyList(builder.missing);
        this.status = builder.status;
        this.subscriptionAfter = builder.subscriptionAfter;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TrialEndPreview}.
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
        builder.documents = Utils.mutableList(documents);
        builder.effectiveDate = effectiveDate;
        builder.incomplete = incomplete;
        builder.missing = Utils.mutableList(missing);
        builder.status = status;
        builder.subscriptionAfter = subscriptionAfter;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * What it would issue today: the opening invoice of a conversion, or what a switch of plan
     * issues.
     *
     * @return the value, never null
     */
    public List<Document> documents() {
        return Utils.required(documents, "documents");
    }

    /**
     * The day it would end: today.
     *
     * @return the value, never null
     */
    public LocalDate effectiveDate() {
        return Utils.required(effectiveDate, "effective_date");
    }

    /**
     * True when a part of the preview could not be priced and is left out (<code>missing</code>
     * names it).
     *
     * @return the value, never null
     */
    public Boolean incomplete() {
        return Utils.required(incomplete, "incomplete");
    }

    /**
     * What is left out, when <code>incomplete</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<List<PreviewPart>> missing() {
        return Optional.ofNullable(missing);
    }

    /**
     * Where it would stand: its end action applied today (one awaiting a decision converts).
     *
     * @return the value, never null
     */
    public TrialStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * The subscription as it would read once its trial ended.
     *
     * @return the value, never null
     */
    public Subscription subscriptionAfter() {
        return Utils.required(subscriptionAfter, "subscription_after");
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
        TrialEndPreview that = (TrialEndPreview) o;
        return Objects.equals(documents, that.documents)
                && Objects.equals(effectiveDate, that.effectiveDate)
                && Objects.equals(incomplete, that.incomplete)
                && Objects.equals(missing, that.missing)
                && Objects.equals(status, that.status)
                && Objects.equals(subscriptionAfter, that.subscriptionAfter)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                documents,
                effectiveDate,
                incomplete,
                missing,
                status,
                subscriptionAfter,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "TrialEndPreview{"
                + "documents="
                + documents
                + ", effectiveDate="
                + effectiveDate
                + ", incomplete="
                + incomplete
                + ", missing="
                + missing
                + ", status="
                + status
                + ", subscriptionAfter="
                + subscriptionAfter
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TrialEndPreview}. */
    public static final class Builder {
        private List<Document> documents;
        private LocalDate effectiveDate;
        private Boolean incomplete;
        private List<PreviewPart> missing;
        private TrialStatus status;
        private Subscription subscriptionAfter;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * What it would issue today: the opening invoice of a conversion, or what a switch of plan
         * issues.
         *
         * @param documents the value
         * @return this builder
         */
        public Builder documents(List<Document> documents) {
            this.documents = Utils.mutableList(documents);
            return this;
        }

        /**
         * Adds an item to {@code documents}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDocumentsItem(Document item) {
            if (this.documents == null) {
                this.documents = new ArrayList<>();
            }
            this.documents.add(item);
            return this;
        }

        /**
         * The day it would end: today.
         *
         * @param effectiveDate the value
         * @return this builder
         */
        public Builder effectiveDate(LocalDate effectiveDate) {
            this.effectiveDate = effectiveDate;
            return this;
        }

        /**
         * True when a part of the preview could not be priced and is left out (<code>missing</code>
         * names it).
         *
         * @param incomplete the value
         * @return this builder
         */
        public Builder incomplete(Boolean incomplete) {
            this.incomplete = incomplete;
            return this;
        }

        /**
         * What is left out, when <code>incomplete</code>.
         *
         * @param missing the value
         * @return this builder
         */
        public Builder missing(List<PreviewPart> missing) {
            this.missing = Utils.mutableList(missing);
            return this;
        }

        /**
         * Adds an item to {@code missing}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addMissingItem(PreviewPart item) {
            if (this.missing == null) {
                this.missing = new ArrayList<>();
            }
            this.missing.add(item);
            return this;
        }

        /**
         * Where it would stand: its end action applied today (one awaiting a decision converts).
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(TrialStatus status) {
            this.status = status;
            return this;
        }

        /**
         * Where it would stand: its end action applied today (one awaiting a decision converts).
         *
         * @param status the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder status(String status) {
            return status(TrialStatus.of(status));
        }

        /**
         * The subscription as it would read once its trial ended.
         *
         * @param subscriptionAfter the value
         * @return this builder
         */
        public Builder subscriptionAfter(Subscription subscriptionAfter) {
            this.subscriptionAfter = subscriptionAfter;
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
         * The {@code TrialEndPreview}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TrialEndPreview build() {
            Utils.checkRequired(documents, "documents");
            Utils.checkRequired(effectiveDate, "effective_date");
            Utils.checkRequired(incomplete, "incomplete");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(subscriptionAfter, "subscription_after");
            return new TrialEndPreview(this);
        }
    }

    /**
     * Parse {@code json} as {@code TrialEndPreview}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static TrialEndPreview fromJson(String json) {
        return Utils.parse(json, TrialEndPreview.class);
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
