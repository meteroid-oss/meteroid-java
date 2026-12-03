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
import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A limit counted by your app, per path: the exact count, the last set, and the adds since.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AppCountExplain {
    @JsonProperty("adds_since")
    private Long addsSince;

    @JsonProperty("adds_sum")
    private BigDecimal addsSum;

    @JsonProperty("count")
    private BigDecimal count;

    @JsonProperty("last_add_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> lastAddAt = JsonField.missing();

    @JsonProperty("last_set_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> lastSetAt = JsonField.missing();

    @JsonProperty("last_set_key")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastSetKey = JsonField.missing();

    @JsonProperty("last_set_value")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BigDecimal> lastSetValue = JsonField.missing();

    @JsonProperty("path")
    private String path;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AppCountExplain() {}

    private AppCountExplain(Builder builder) {
        this.addsSince = builder.addsSince;
        this.addsSum = builder.addsSum;
        this.count = builder.count;
        this.lastAddAt = builder.lastAddAt;
        this.lastSetAt = builder.lastSetAt;
        this.lastSetKey = builder.lastSetKey;
        this.lastSetValue = builder.lastSetValue;
        this.path = builder.path;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AppCountExplain}.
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
        builder.addsSince = addsSince;
        builder.addsSum = addsSum;
        builder.count = count;
        builder.lastAddAt = lastAddAt;
        builder.lastSetAt = lastSetAt;
        builder.lastSetKey = lastSetKey;
        builder.lastSetValue = lastSetValue;
        builder.path = path;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code adds_since} property.
     *
     * @return the value, never null
     */
    public Long addsSince() {
        return Utils.required(addsSince, "adds_since");
    }

    /**
     * The {@code adds_sum} property.
     *
     * @return the value, never null
     */
    public BigDecimal addsSum() {
        return Utils.required(addsSum, "adds_sum");
    }

    /**
     * The {@code count} property.
     *
     * @return the value, never null
     */
    public BigDecimal count() {
        return Utils.required(count, "count");
    }

    /**
     * The {@code last_add_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> lastAddAt() {
        return lastAddAt.asOptional();
    }

    /**
     * The {@code last_set_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> lastSetAt() {
        return lastSetAt.asOptional();
    }

    /**
     * The {@code last_set_key} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastSetKey() {
        return lastSetKey.asOptional();
    }

    /**
     * The {@code last_set_value} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BigDecimal> lastSetValue() {
        return lastSetValue.asOptional();
    }

    /**
     * The {@code path} property.
     *
     * @return the value, never null
     */
    public String path() {
        return Utils.required(path, "path");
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
        AppCountExplain that = (AppCountExplain) o;
        return Objects.equals(addsSince, that.addsSince)
                && Objects.equals(addsSum, that.addsSum)
                && Objects.equals(count, that.count)
                && Objects.equals(lastAddAt, that.lastAddAt)
                && Objects.equals(lastSetAt, that.lastSetAt)
                && Objects.equals(lastSetKey, that.lastSetKey)
                && Objects.equals(lastSetValue, that.lastSetValue)
                && Objects.equals(path, that.path)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                addsSince,
                addsSum,
                count,
                lastAddAt,
                lastSetAt,
                lastSetKey,
                lastSetValue,
                path,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AppCountExplain{"
                + "addsSince="
                + addsSince
                + ", addsSum="
                + addsSum
                + ", count="
                + count
                + ", lastAddAt="
                + lastAddAt
                + ", lastSetAt="
                + lastSetAt
                + ", lastSetKey="
                + lastSetKey
                + ", lastSetValue="
                + lastSetValue
                + ", path="
                + path
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AppCountExplain}. */
    public static final class Builder {
        private Long addsSince;
        private BigDecimal addsSum;
        private BigDecimal count;
        private JsonField<OffsetDateTime> lastAddAt = JsonField.missing();
        private JsonField<OffsetDateTime> lastSetAt = JsonField.missing();
        private JsonField<String> lastSetKey = JsonField.missing();
        private JsonField<BigDecimal> lastSetValue = JsonField.missing();
        private String path;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code adds_since} property.
         *
         * @param addsSince the value
         * @return this builder
         */
        public Builder addsSince(Long addsSince) {
            this.addsSince = addsSince;
            return this;
        }

        /**
         * The {@code adds_sum} property.
         *
         * @param addsSum the value
         * @return this builder
         */
        public Builder addsSum(BigDecimal addsSum) {
            this.addsSum = addsSum;
            return this;
        }

        /**
         * The {@code count} property.
         *
         * @param count the value
         * @return this builder
         */
        public Builder count(BigDecimal count) {
            this.count = count;
            return this;
        }

        /**
         * The {@code last_add_at} property.
         *
         * @param lastAddAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastAddAt(OffsetDateTime lastAddAt) {
            this.lastAddAt = JsonField.ofNullable(lastAddAt);
            return this;
        }

        /**
         * The {@code last_set_at} property.
         *
         * @param lastSetAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastSetAt(OffsetDateTime lastSetAt) {
            this.lastSetAt = JsonField.ofNullable(lastSetAt);
            return this;
        }

        /**
         * The {@code last_set_key} property.
         *
         * @param lastSetKey the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastSetKey(String lastSetKey) {
            this.lastSetKey = JsonField.ofNullable(lastSetKey);
            return this;
        }

        /**
         * The {@code last_set_value} property.
         *
         * @param lastSetValue the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastSetValue(BigDecimal lastSetValue) {
            this.lastSetValue = JsonField.ofNullable(lastSetValue);
            return this;
        }

        /**
         * The {@code path} property.
         *
         * @param path the value
         * @return this builder
         */
        public Builder path(String path) {
            this.path = path;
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
         * The {@code AppCountExplain}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AppCountExplain build() {
            Utils.checkRequired(addsSince, "adds_since");
            Utils.checkRequired(addsSum, "adds_sum");
            Utils.checkRequired(count, "count");
            Utils.checkRequired(path, "path");
            return new AppCountExplain(this);
        }
    }

    /**
     * Parse {@code json} as {@code AppCountExplain}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static AppCountExplain fromJson(String json) {
        return Utils.parse(json, AppCountExplain.class);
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
