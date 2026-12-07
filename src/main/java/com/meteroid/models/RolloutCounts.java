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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * How many of its subscriptions stand where.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RolloutCounts {
    @JsonProperty("applied")
    private Long applied;

    @JsonProperty("blocked")
    private Long blocked;

    @JsonProperty("changed")
    private Long changed;

    @JsonProperty("failed")
    private Long failed;

    @JsonProperty("left_out")
    private Long leftOut;

    @JsonProperty("notices_sent")
    private Long noticesSent;

    @JsonProperty("preparing")
    private Long preparing;

    @JsonProperty("ready")
    private Long ready;

    @JsonProperty("sales_led")
    private Long salesLed;

    @JsonProperty("self_serve")
    private Long selfServe;

    @JsonProperty("superseded")
    private Long superseded;

    @JsonProperty("to_review")
    private Long toReview;

    @JsonProperty("total")
    private Long total;

    @JsonProperty("withdrawn")
    private Long withdrawn;

    @JsonProperty("written")
    private Long written;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RolloutCounts() {}

    private RolloutCounts(Builder builder) {
        this.applied = builder.applied;
        this.blocked = builder.blocked;
        this.changed = builder.changed;
        this.failed = builder.failed;
        this.leftOut = builder.leftOut;
        this.noticesSent = builder.noticesSent;
        this.preparing = builder.preparing;
        this.ready = builder.ready;
        this.salesLed = builder.salesLed;
        this.selfServe = builder.selfServe;
        this.superseded = builder.superseded;
        this.toReview = builder.toReview;
        this.total = builder.total;
        this.withdrawn = builder.withdrawn;
        this.written = builder.written;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RolloutCounts}.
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
        builder.applied = applied;
        builder.blocked = blocked;
        builder.changed = changed;
        builder.failed = failed;
        builder.leftOut = leftOut;
        builder.noticesSent = noticesSent;
        builder.preparing = preparing;
        builder.ready = ready;
        builder.salesLed = salesLed;
        builder.selfServe = selfServe;
        builder.superseded = superseded;
        builder.toReview = toReview;
        builder.total = total;
        builder.withdrawn = withdrawn;
        builder.written = written;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code applied} property.
     *
     * @return the value, never null
     */
    public Long applied() {
        return Utils.required(applied, "applied");
    }

    /**
     * The {@code blocked} property.
     *
     * @return the value, never null
     */
    public Long blocked() {
        return Utils.required(blocked, "blocked");
    }

    /**
     * The {@code changed} property.
     *
     * @return the value, never null
     */
    public Long changed() {
        return Utils.required(changed, "changed");
    }

    /**
     * The {@code failed} property.
     *
     * @return the value, never null
     */
    public Long failed() {
        return Utils.required(failed, "failed");
    }

    /**
     * The {@code left_out} property.
     *
     * @return the value, never null
     */
    public Long leftOut() {
        return Utils.required(leftOut, "left_out");
    }

    /**
     * The {@code notices_sent} property.
     *
     * @return the value, never null
     */
    public Long noticesSent() {
        return Utils.required(noticesSent, "notices_sent");
    }

    /**
     * Being prepared, on its current settings.
     *
     * @return the value, never null
     */
    public Long preparing() {
        return Utils.required(preparing, "preparing");
    }

    /**
     * The {@code ready} property.
     *
     * @return the value, never null
     */
    public Long ready() {
        return Utils.required(ready, "ready");
    }

    /**
     * The {@code sales_led} property.
     *
     * @return the value, never null
     */
    public Long salesLed() {
        return Utils.required(salesLed, "sales_led");
    }

    /**
     * The {@code self_serve} property.
     *
     * @return the value, never null
     */
    public Long selfServe() {
        return Utils.required(selfServe, "self_serve");
    }

    /**
     * The {@code superseded} property.
     *
     * @return the value, never null
     */
    public Long superseded() {
        return Utils.required(superseded, "superseded");
    }

    /**
     * Ready, waiting for their owner's decision.
     *
     * @return the value, never null
     */
    public Long toReview() {
        return Utils.required(toReview, "to_review");
    }

    /**
     * The {@code total} property.
     *
     * @return the value, never null
     */
    public Long total() {
        return Utils.required(total, "total");
    }

    /**
     * The {@code withdrawn} property.
     *
     * @return the value, never null
     */
    public Long withdrawn() {
        return Utils.required(withdrawn, "withdrawn");
    }

    /**
     * The {@code written} property.
     *
     * @return the value, never null
     */
    public Long written() {
        return Utils.required(written, "written");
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
        RolloutCounts that = (RolloutCounts) o;
        return Objects.equals(applied, that.applied)
                && Objects.equals(blocked, that.blocked)
                && Objects.equals(changed, that.changed)
                && Objects.equals(failed, that.failed)
                && Objects.equals(leftOut, that.leftOut)
                && Objects.equals(noticesSent, that.noticesSent)
                && Objects.equals(preparing, that.preparing)
                && Objects.equals(ready, that.ready)
                && Objects.equals(salesLed, that.salesLed)
                && Objects.equals(selfServe, that.selfServe)
                && Objects.equals(superseded, that.superseded)
                && Objects.equals(toReview, that.toReview)
                && Objects.equals(total, that.total)
                && Objects.equals(withdrawn, that.withdrawn)
                && Objects.equals(written, that.written)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                applied,
                blocked,
                changed,
                failed,
                leftOut,
                noticesSent,
                preparing,
                ready,
                salesLed,
                selfServe,
                superseded,
                toReview,
                total,
                withdrawn,
                written,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RolloutCounts{"
                + "applied="
                + applied
                + ", blocked="
                + blocked
                + ", changed="
                + changed
                + ", failed="
                + failed
                + ", leftOut="
                + leftOut
                + ", noticesSent="
                + noticesSent
                + ", preparing="
                + preparing
                + ", ready="
                + ready
                + ", salesLed="
                + salesLed
                + ", selfServe="
                + selfServe
                + ", superseded="
                + superseded
                + ", toReview="
                + toReview
                + ", total="
                + total
                + ", withdrawn="
                + withdrawn
                + ", written="
                + written
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RolloutCounts}. */
    public static final class Builder {
        private Long applied;
        private Long blocked;
        private Long changed;
        private Long failed;
        private Long leftOut;
        private Long noticesSent;
        private Long preparing;
        private Long ready;
        private Long salesLed;
        private Long selfServe;
        private Long superseded;
        private Long toReview;
        private Long total;
        private Long withdrawn;
        private Long written;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code applied} property.
         *
         * @param applied the value
         * @return this builder
         */
        public Builder applied(Long applied) {
            this.applied = applied;
            return this;
        }

        /**
         * The {@code blocked} property.
         *
         * @param blocked the value
         * @return this builder
         */
        public Builder blocked(Long blocked) {
            this.blocked = blocked;
            return this;
        }

        /**
         * The {@code changed} property.
         *
         * @param changed the value
         * @return this builder
         */
        public Builder changed(Long changed) {
            this.changed = changed;
            return this;
        }

        /**
         * The {@code failed} property.
         *
         * @param failed the value
         * @return this builder
         */
        public Builder failed(Long failed) {
            this.failed = failed;
            return this;
        }

        /**
         * The {@code left_out} property.
         *
         * @param leftOut the value
         * @return this builder
         */
        public Builder leftOut(Long leftOut) {
            this.leftOut = leftOut;
            return this;
        }

        /**
         * The {@code notices_sent} property.
         *
         * @param noticesSent the value
         * @return this builder
         */
        public Builder noticesSent(Long noticesSent) {
            this.noticesSent = noticesSent;
            return this;
        }

        /**
         * Being prepared, on its current settings.
         *
         * @param preparing the value
         * @return this builder
         */
        public Builder preparing(Long preparing) {
            this.preparing = preparing;
            return this;
        }

        /**
         * The {@code ready} property.
         *
         * @param ready the value
         * @return this builder
         */
        public Builder ready(Long ready) {
            this.ready = ready;
            return this;
        }

        /**
         * The {@code sales_led} property.
         *
         * @param salesLed the value
         * @return this builder
         */
        public Builder salesLed(Long salesLed) {
            this.salesLed = salesLed;
            return this;
        }

        /**
         * The {@code self_serve} property.
         *
         * @param selfServe the value
         * @return this builder
         */
        public Builder selfServe(Long selfServe) {
            this.selfServe = selfServe;
            return this;
        }

        /**
         * The {@code superseded} property.
         *
         * @param superseded the value
         * @return this builder
         */
        public Builder superseded(Long superseded) {
            this.superseded = superseded;
            return this;
        }

        /**
         * Ready, waiting for their owner's decision.
         *
         * @param toReview the value
         * @return this builder
         */
        public Builder toReview(Long toReview) {
            this.toReview = toReview;
            return this;
        }

        /**
         * The {@code total} property.
         *
         * @param total the value
         * @return this builder
         */
        public Builder total(Long total) {
            this.total = total;
            return this;
        }

        /**
         * The {@code withdrawn} property.
         *
         * @param withdrawn the value
         * @return this builder
         */
        public Builder withdrawn(Long withdrawn) {
            this.withdrawn = withdrawn;
            return this;
        }

        /**
         * The {@code written} property.
         *
         * @param written the value
         * @return this builder
         */
        public Builder written(Long written) {
            this.written = written;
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
         * The {@code RolloutCounts}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RolloutCounts build() {
            Utils.checkRequired(applied, "applied");
            Utils.checkRequired(blocked, "blocked");
            Utils.checkRequired(changed, "changed");
            Utils.checkRequired(failed, "failed");
            Utils.checkRequired(leftOut, "left_out");
            Utils.checkRequired(noticesSent, "notices_sent");
            Utils.checkRequired(preparing, "preparing");
            Utils.checkRequired(ready, "ready");
            Utils.checkRequired(salesLed, "sales_led");
            Utils.checkRequired(selfServe, "self_serve");
            Utils.checkRequired(superseded, "superseded");
            Utils.checkRequired(toReview, "to_review");
            Utils.checkRequired(total, "total");
            Utils.checkRequired(withdrawn, "withdrawn");
            Utils.checkRequired(written, "written");
            return new RolloutCounts(this);
        }
    }

    /**
     * Parse {@code json} as {@code RolloutCounts}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static RolloutCounts fromJson(String json) {
        return Utils.parse(json, RolloutCounts.class);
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
