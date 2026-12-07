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
 * What a change would do, nothing written.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ChangePreview {
    @JsonProperty("direction")
    private Direction direction;

    @JsonProperty("documents")
    private List<Document> documents;

    @JsonProperty("early_termination")
    private EarlyTermination earlyTermination;

    @JsonProperty("effective_date")
    private LocalDate effectiveDate;

    @JsonProperty("incomplete")
    private Boolean incomplete;

    @JsonProperty("missing")
    private List<PreviewPart> missing;

    @JsonProperty("subscription_after")
    private Subscription subscriptionAfter;

    @JsonProperty("timeline")
    private TimelineEffect timeline;

    @JsonProperty("when")
    private WhenType when;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ChangePreview() {}

    private ChangePreview(Builder builder) {
        this.direction = builder.direction;
        this.documents = Utils.copyList(builder.documents);
        this.earlyTermination = builder.earlyTermination;
        this.effectiveDate = builder.effectiveDate;
        this.incomplete = builder.incomplete;
        this.missing = Utils.copyList(builder.missing);
        this.subscriptionAfter = builder.subscriptionAfter;
        this.timeline = builder.timeline;
        this.when = builder.when;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ChangePreview}.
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
        builder.direction = direction;
        builder.documents = Utils.mutableList(documents);
        builder.earlyTermination = earlyTermination;
        builder.effectiveDate = effectiveDate;
        builder.incomplete = incomplete;
        builder.missing = Utils.mutableList(missing);
        builder.subscriptionAfter = subscriptionAfter;
        builder.timeline = timeline;
        builder.when = when;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Which way it goes.
     *
     * @return the value, never null
     */
    public Direction direction() {
        return Utils.required(direction, "direction");
    }

    /**
     * The documents it would issue: the invoice and credit note when it applies, the renewal under
     * it.
     *
     * @return the value, never null
     */
    public List<Document> documents() {
        return Utils.required(documents, "documents");
    }

    /**
     * A cancellation ending its contract term early: what that bills. Absent otherwise.
     *
     * @return the value, empty when unset
     */
    public Optional<EarlyTermination> earlyTermination() {
        return Optional.ofNullable(earlyTermination);
    }

    /**
     * The day it would take effect.
     *
     * @return the value, never null
     */
    public LocalDate effectiveDate() {
        return Utils.required(effectiveDate, "effective_date");
    }

    /**
     * True when a part of the preview could not be priced and is left out (<code>missing</code>
     * names it): <code>documents</code> then never reads as the change billing nothing.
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
     * The subscription as it would read once the change is in force: its plan and option, charges,
     * add-ons, quantities, levels, minimum and MRR.
     *
     * @return the value, never null
     */
    public Subscription subscriptionAfter() {
        return Utils.required(subscriptionAfter, "subscription_after");
    }

    /**
     * What the change does to the subscription's timeline (its phases, dated add-ons and discounts,
     * renewal), when one follows it: each written again over the change.
     *
     * @return the value, empty when unset
     */
    public Optional<TimelineEffect> timeline() {
        return Optional.ofNullable(timeline);
    }

    /**
     * When it takes effect, as asked or as its rules decide.
     *
     * @return the value, never null
     */
    public WhenType when() {
        return Utils.required(when, "when");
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
        ChangePreview that = (ChangePreview) o;
        return Objects.equals(direction, that.direction)
                && Objects.equals(documents, that.documents)
                && Objects.equals(earlyTermination, that.earlyTermination)
                && Objects.equals(effectiveDate, that.effectiveDate)
                && Objects.equals(incomplete, that.incomplete)
                && Objects.equals(missing, that.missing)
                && Objects.equals(subscriptionAfter, that.subscriptionAfter)
                && Objects.equals(timeline, that.timeline)
                && Objects.equals(when, that.when)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                direction,
                documents,
                earlyTermination,
                effectiveDate,
                incomplete,
                missing,
                subscriptionAfter,
                timeline,
                when,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ChangePreview{"
                + "direction="
                + direction
                + ", documents="
                + documents
                + ", earlyTermination="
                + earlyTermination
                + ", effectiveDate="
                + effectiveDate
                + ", incomplete="
                + incomplete
                + ", missing="
                + missing
                + ", subscriptionAfter="
                + subscriptionAfter
                + ", timeline="
                + timeline
                + ", when="
                + when
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ChangePreview}. */
    public static final class Builder {
        private Direction direction;
        private List<Document> documents;
        private EarlyTermination earlyTermination;
        private LocalDate effectiveDate;
        private Boolean incomplete;
        private List<PreviewPart> missing;
        private Subscription subscriptionAfter;
        private TimelineEffect timeline;
        private WhenType when;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Which way it goes.
         *
         * @param direction the value
         * @return this builder
         */
        public Builder direction(Direction direction) {
            this.direction = direction;
            return this;
        }

        /**
         * Which way it goes.
         *
         * @param direction the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder direction(String direction) {
            return direction(Direction.of(direction));
        }

        /**
         * The documents it would issue: the invoice and credit note when it applies, the renewal
         * under it.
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
         * A cancellation ending its contract term early: what that bills. Absent otherwise.
         *
         * @param earlyTermination the value
         * @return this builder
         */
        public Builder earlyTermination(EarlyTermination earlyTermination) {
            this.earlyTermination = earlyTermination;
            return this;
        }

        /**
         * The day it would take effect.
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
         * names it): <code>documents</code> then never reads as the change billing nothing.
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
         * The subscription as it would read once the change is in force: its plan and option,
         * charges, add-ons, quantities, levels, minimum and MRR.
         *
         * @param subscriptionAfter the value
         * @return this builder
         */
        public Builder subscriptionAfter(Subscription subscriptionAfter) {
            this.subscriptionAfter = subscriptionAfter;
            return this;
        }

        /**
         * What the change does to the subscription's timeline (its phases, dated add-ons and
         * discounts, renewal), when one follows it: each written again over the change.
         *
         * @param timeline the value
         * @return this builder
         */
        public Builder timeline(TimelineEffect timeline) {
            this.timeline = timeline;
            return this;
        }

        /**
         * When it takes effect, as asked or as its rules decide.
         *
         * @param when the value
         * @return this builder
         */
        public Builder when(WhenType when) {
            this.when = when;
            return this;
        }

        /**
         * When it takes effect, as asked or as its rules decide.
         *
         * @param when the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder when(String when) {
            return when(WhenType.of(when));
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
         * The {@code ChangePreview}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ChangePreview build() {
            Utils.checkRequired(direction, "direction");
            Utils.checkRequired(documents, "documents");
            Utils.checkRequired(effectiveDate, "effective_date");
            Utils.checkRequired(incomplete, "incomplete");
            Utils.checkRequired(subscriptionAfter, "subscription_after");
            Utils.checkRequired(when, "when");
            return new ChangePreview(this);
        }
    }

    /**
     * Parse {@code json} as {@code ChangePreview}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static ChangePreview fromJson(String json) {
        return Utils.parse(json, ChangePreview.class);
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
