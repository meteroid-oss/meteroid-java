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
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * One subscription of a rollout: where it stands and what it is, or was, written.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RolloutSubscription {
    @JsonProperty("applied_at")
    private OffsetDateTime appliedAt;

    @JsonProperty("customer")
    private CustomerRef customer;

    @JsonProperty("detail")
    private String detail;

    @JsonProperty("notice_on")
    private LocalDate noticeOn;

    @JsonProperty("notice_sent_at")
    private OffsetDateTime noticeSentAt;

    @JsonProperty("notify")
    private Boolean notify_;

    @JsonProperty("price_change")
    private PriceChange priceChange;

    @JsonProperty("review")
    private RolloutReview review;

    @JsonProperty("segment")
    private RolloutSegment segment;

    @JsonProperty("segment_reasons")
    private List<RolloutSegmentReason> segmentReasons;

    @JsonProperty("status")
    private RolloutSubscriptionStatus status;

    @JsonProperty("subscription")
    private SubscriptionRef subscription;

    @JsonProperty("track")
    private RolloutTrack track;

    @JsonProperty("written_at")
    private OffsetDateTime writtenAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RolloutSubscription() {}

    private RolloutSubscription(Builder builder) {
        this.appliedAt = builder.appliedAt;
        this.customer = builder.customer;
        this.detail = builder.detail;
        this.noticeOn = builder.noticeOn;
        this.noticeSentAt = builder.noticeSentAt;
        this.notify_ = builder.notify_;
        this.priceChange = builder.priceChange;
        this.review = builder.review;
        this.segment = builder.segment;
        this.segmentReasons = Utils.copyList(builder.segmentReasons);
        this.status = builder.status;
        this.subscription = builder.subscription;
        this.track = builder.track;
        this.writtenAt = builder.writtenAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RolloutSubscription}.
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
        builder.appliedAt = appliedAt;
        builder.customer = customer;
        builder.detail = detail;
        builder.noticeOn = noticeOn;
        builder.noticeSentAt = noticeSentAt;
        builder.notify_ = notify_;
        builder.priceChange = priceChange;
        builder.review = review;
        builder.segment = segment;
        builder.segmentReasons = Utils.mutableList(segmentReasons);
        builder.status = status;
        builder.subscription = subscription;
        builder.track = track;
        builder.writtenAt = writtenAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code applied_at} property.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> appliedAt() {
        return Optional.ofNullable(appliedAt);
    }

    /**
     * The {@code customer} property.
     *
     * @return the value, never null
     */
    public CustomerRef customer() {
        return Utils.required(customer, "customer");
    }

    /**
     * Why it is left out, blocked, changed or withdrawn.
     *
     * @return the value, empty when unset
     */
    public Optional<String> detail() {
        return Optional.ofNullable(detail);
    }

    /**
     * The day its customer is told.
     *
     * @return the value, empty when unset
     */
    public Optional<LocalDate> noticeOn() {
        return Optional.ofNullable(noticeOn);
    }

    /**
     * The {@code notice_sent_at} property.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> noticeSentAt() {
        return Optional.ofNullable(noticeSentAt);
    }

    /**
     * Whether its customer is sent the notice.
     *
     * @return the value, never null
     */
    public Boolean notify_() {
        return Utils.required(notify_, "notify");
    }

    /**
     * What it is proposed, or was written; absent when left out or blocked.
     *
     * @return the value, empty when unset
     */
    public Optional<PriceChange> priceChange() {
        return Optional.ofNullable(priceChange);
    }

    /**
     * The {@code review} property.
     *
     * @return the value, never null
     */
    public RolloutReview review() {
        return Utils.required(review, "review");
    }

    /**
     * The {@code segment} property.
     *
     * @return the value, empty when unset
     */
    public Optional<RolloutSegment> segment() {
        return Optional.ofNullable(segment);
    }

    /**
     * The {@code segment_reasons} property.
     *
     * @return the value, never null
     */
    public List<RolloutSegmentReason> segmentReasons() {
        return Utils.required(segmentReasons, "segment_reasons");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public RolloutSubscriptionStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * The {@code subscription} property.
     *
     * @return the value, never null
     */
    public SubscriptionRef subscription() {
        return Utils.required(subscription, "subscription");
    }

    /**
     * The {@code track} property.
     *
     * @return the value, empty when unset
     */
    public Optional<RolloutTrack> track() {
        return Optional.ofNullable(track);
    }

    /**
     * The {@code written_at} property.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> writtenAt() {
        return Optional.ofNullable(writtenAt);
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
        RolloutSubscription that = (RolloutSubscription) o;
        return Objects.equals(appliedAt, that.appliedAt)
                && Objects.equals(customer, that.customer)
                && Objects.equals(detail, that.detail)
                && Objects.equals(noticeOn, that.noticeOn)
                && Objects.equals(noticeSentAt, that.noticeSentAt)
                && Objects.equals(notify_, that.notify_)
                && Objects.equals(priceChange, that.priceChange)
                && Objects.equals(review, that.review)
                && Objects.equals(segment, that.segment)
                && Objects.equals(segmentReasons, that.segmentReasons)
                && Objects.equals(status, that.status)
                && Objects.equals(subscription, that.subscription)
                && Objects.equals(track, that.track)
                && Objects.equals(writtenAt, that.writtenAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                appliedAt,
                customer,
                detail,
                noticeOn,
                noticeSentAt,
                notify_,
                priceChange,
                review,
                segment,
                segmentReasons,
                status,
                subscription,
                track,
                writtenAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RolloutSubscription{"
                + "appliedAt="
                + appliedAt
                + ", customer="
                + customer
                + ", detail="
                + detail
                + ", noticeOn="
                + noticeOn
                + ", noticeSentAt="
                + noticeSentAt
                + ", notify_="
                + notify_
                + ", priceChange="
                + priceChange
                + ", review="
                + review
                + ", segment="
                + segment
                + ", segmentReasons="
                + segmentReasons
                + ", status="
                + status
                + ", subscription="
                + subscription
                + ", track="
                + track
                + ", writtenAt="
                + writtenAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RolloutSubscription}. */
    public static final class Builder {
        private OffsetDateTime appliedAt;
        private CustomerRef customer;
        private String detail;
        private LocalDate noticeOn;
        private OffsetDateTime noticeSentAt;
        private Boolean notify_;
        private PriceChange priceChange;
        private RolloutReview review;
        private RolloutSegment segment;
        private List<RolloutSegmentReason> segmentReasons;
        private RolloutSubscriptionStatus status;
        private SubscriptionRef subscription;
        private RolloutTrack track;
        private OffsetDateTime writtenAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code applied_at} property.
         *
         * @param appliedAt the value
         * @return this builder
         */
        public Builder appliedAt(OffsetDateTime appliedAt) {
            this.appliedAt = appliedAt;
            return this;
        }

        /**
         * The {@code customer} property.
         *
         * @param customer the value
         * @return this builder
         */
        public Builder customer(CustomerRef customer) {
            this.customer = customer;
            return this;
        }

        /**
         * Why it is left out, blocked, changed or withdrawn.
         *
         * @param detail the value
         * @return this builder
         */
        public Builder detail(String detail) {
            this.detail = detail;
            return this;
        }

        /**
         * The day its customer is told.
         *
         * @param noticeOn the value
         * @return this builder
         */
        public Builder noticeOn(LocalDate noticeOn) {
            this.noticeOn = noticeOn;
            return this;
        }

        /**
         * The {@code notice_sent_at} property.
         *
         * @param noticeSentAt the value
         * @return this builder
         */
        public Builder noticeSentAt(OffsetDateTime noticeSentAt) {
            this.noticeSentAt = noticeSentAt;
            return this;
        }

        /**
         * Whether its customer is sent the notice.
         *
         * @param notify_ the value
         * @return this builder
         */
        public Builder notify_(Boolean notify_) {
            this.notify_ = notify_;
            return this;
        }

        /**
         * What it is proposed, or was written; absent when left out or blocked.
         *
         * @param priceChange the value
         * @return this builder
         */
        public Builder priceChange(PriceChange priceChange) {
            this.priceChange = priceChange;
            return this;
        }

        /**
         * The {@code review} property.
         *
         * @param review the value
         * @return this builder
         */
        public Builder review(RolloutReview review) {
            this.review = review;
            return this;
        }

        /**
         * The {@code review} property.
         *
         * @param review the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder review(String review) {
            return review(RolloutReview.of(review));
        }

        /**
         * The {@code segment} property.
         *
         * @param segment the value
         * @return this builder
         */
        public Builder segment(RolloutSegment segment) {
            this.segment = segment;
            return this;
        }

        /**
         * The {@code segment} property.
         *
         * @param segment the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder segment(String segment) {
            return segment(RolloutSegment.of(segment));
        }

        /**
         * The {@code segment_reasons} property.
         *
         * @param segmentReasons the value
         * @return this builder
         */
        public Builder segmentReasons(List<RolloutSegmentReason> segmentReasons) {
            this.segmentReasons = Utils.mutableList(segmentReasons);
            return this;
        }

        /**
         * Adds an item to {@code segment_reasons}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSegmentReasonsItem(RolloutSegmentReason item) {
            if (this.segmentReasons == null) {
                this.segmentReasons = new ArrayList<>();
            }
            this.segmentReasons.add(item);
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(RolloutSubscriptionStatus status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder status(String status) {
            return status(RolloutSubscriptionStatus.of(status));
        }

        /**
         * The {@code subscription} property.
         *
         * @param subscription the value
         * @return this builder
         */
        public Builder subscription(SubscriptionRef subscription) {
            this.subscription = subscription;
            return this;
        }

        /**
         * The {@code track} property.
         *
         * @param track the value
         * @return this builder
         */
        public Builder track(RolloutTrack track) {
            this.track = track;
            return this;
        }

        /**
         * The {@code track} property.
         *
         * @param track the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder track(String track) {
            return track(RolloutTrack.of(track));
        }

        /**
         * The {@code written_at} property.
         *
         * @param writtenAt the value
         * @return this builder
         */
        public Builder writtenAt(OffsetDateTime writtenAt) {
            this.writtenAt = writtenAt;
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
         * The {@code RolloutSubscription}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RolloutSubscription build() {
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(notify_, "notify");
            Utils.checkRequired(review, "review");
            Utils.checkRequired(segmentReasons, "segment_reasons");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(subscription, "subscription");
            return new RolloutSubscription(this);
        }
    }

    /**
     * Parse {@code json} as {@code RolloutSubscription}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static RolloutSubscription fromJson(String json) {
        return Utils.parse(json, RolloutSubscription.class);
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
