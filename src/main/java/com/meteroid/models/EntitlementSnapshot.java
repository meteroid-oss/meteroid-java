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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Every feature with its levels. <code>etag</code> is also the <code>ETag</code> header: send it
 * back as <code>If-None-Match</code> to get a 304 while nothing changed.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EntitlementSnapshot {
    @JsonProperty("attributes_ignored")
    private List<String> attributesIgnored;

    @JsonProperty("data")
    private List<SnapshotEntitlement> data;

    @JsonProperty("etag")
    private String etag;

    @JsonProperty("warnings")
    private List<String> warnings;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EntitlementSnapshot() {}

    private EntitlementSnapshot(Builder builder) {
        this.attributesIgnored = Utils.copyList(builder.attributesIgnored);
        this.data = Utils.copyList(builder.data);
        this.etag = builder.etag;
        this.warnings = Utils.copyList(builder.warnings);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EntitlementSnapshot}.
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
        builder.attributesIgnored = Utils.mutableList(attributesIgnored);
        builder.data = Utils.mutableList(data);
        builder.etag = etag;
        builder.warnings = Utils.mutableList(warnings);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Asserted attributes the stored resource's own overrode.
     *
     * @return the value, never null
     */
    public List<String> attributesIgnored() {
        return Utils.required(attributesIgnored, "attributes_ignored");
    }

    /**
     * The {@code data} property.
     *
     * @return the value, never null
     */
    public List<SnapshotEntitlement> data() {
        return Utils.required(data, "data");
    }

    /**
     * The {@code etag} property.
     *
     * @return the value, never null
     */
    public String etag() {
        return Utils.required(etag, "etag");
    }

    /**
     * <code>usage_unavailable</code>: a level's usage could not be read, its <code>used</code> is
     * absent.
     *
     * @return the value, never null
     */
    public List<String> warnings() {
        return Utils.required(warnings, "warnings");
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
        EntitlementSnapshot that = (EntitlementSnapshot) o;
        return Objects.equals(attributesIgnored, that.attributesIgnored)
                && Objects.equals(data, that.data)
                && Objects.equals(etag, that.etag)
                && Objects.equals(warnings, that.warnings)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(attributesIgnored, data, etag, warnings, additionalProperties);
    }

    @Override
    public String toString() {
        return "EntitlementSnapshot{"
                + "attributesIgnored="
                + attributesIgnored
                + ", data="
                + data
                + ", etag="
                + etag
                + ", warnings="
                + warnings
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EntitlementSnapshot}. */
    public static final class Builder {
        private List<String> attributesIgnored;
        private List<SnapshotEntitlement> data;
        private String etag;
        private List<String> warnings;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Asserted attributes the stored resource's own overrode.
         *
         * @param attributesIgnored the value
         * @return this builder
         */
        public Builder attributesIgnored(List<String> attributesIgnored) {
            this.attributesIgnored = Utils.mutableList(attributesIgnored);
            return this;
        }

        /**
         * Adds an item to {@code attributes_ignored}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAttributesIgnoredItem(String item) {
            if (this.attributesIgnored == null) {
                this.attributesIgnored = new ArrayList<>();
            }
            this.attributesIgnored.add(item);
            return this;
        }

        /**
         * The {@code data} property.
         *
         * @param data the value
         * @return this builder
         */
        public Builder data(List<SnapshotEntitlement> data) {
            this.data = Utils.mutableList(data);
            return this;
        }

        /**
         * Adds an item to {@code data}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDataItem(SnapshotEntitlement item) {
            if (this.data == null) {
                this.data = new ArrayList<>();
            }
            this.data.add(item);
            return this;
        }

        /**
         * The {@code etag} property.
         *
         * @param etag the value
         * @return this builder
         */
        public Builder etag(String etag) {
            this.etag = etag;
            return this;
        }

        /**
         * <code>usage_unavailable</code>: a level's usage could not be read, its <code>used</code>
         * is absent.
         *
         * @param warnings the value
         * @return this builder
         */
        public Builder warnings(List<String> warnings) {
            this.warnings = Utils.mutableList(warnings);
            return this;
        }

        /**
         * Adds an item to {@code warnings}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addWarningsItem(String item) {
            if (this.warnings == null) {
                this.warnings = new ArrayList<>();
            }
            this.warnings.add(item);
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
         * The {@code EntitlementSnapshot}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EntitlementSnapshot build() {
            Utils.checkRequired(attributesIgnored, "attributes_ignored");
            Utils.checkRequired(data, "data");
            Utils.checkRequired(etag, "etag");
            Utils.checkRequired(warnings, "warnings");
            return new EntitlementSnapshot(this);
        }
    }

    /**
     * Parse {@code json} as {@code EntitlementSnapshot}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static EntitlementSnapshot fromJson(String json) {
        return Utils.parse(json, EntitlementSnapshot.class);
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
