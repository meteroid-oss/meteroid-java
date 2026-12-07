// this file is @generated
package com.meteroid.api;

import com.meteroid.models.CreditNoteStatus;
import com.meteroid.models.Order;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class CreditNotesListOptions {
    private final String customer;
    private final String invoice;
    private final String subscription;
    private final List<CreditNoteStatus> status;
    private final OffsetDateTime createdAfter;
    private final OffsetDateTime createdBefore;
    private final Integer limit;
    private final String after;
    private final Order order;

    private CreditNotesListOptions(Builder builder) {
        this.customer = builder.customer;
        this.invoice = builder.invoice;
        this.subscription = builder.subscription;
        this.status = builder.status;
        this.createdAfter = builder.createdAfter;
        this.createdBefore = builder.createdBefore;
        this.limit = builder.limit;
        this.after = builder.after;
        this.order = builder.order;
    }

    /**
     * A builder of parameters.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * No parameters.
     *
     * @return empty parameters
     */
    public static CreditNotesListOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.customer = customer;
        builder.invoice = invoice;
        builder.subscription = subscription;
        builder.status = status;
        builder.createdAfter = createdAfter;
        builder.createdBefore = createdBefore;
        builder.limit = limit;
        builder.after = after;
        builder.order = order;
        return builder;
    }

    /**
     * Only this customer's: its id or external id.
     *
     * @return the value, empty when unset
     */
    public Optional<String> customer() {
        return Optional.ofNullable(customer);
    }

    /**
     * Only those crediting this invoice, by id.
     *
     * @return the value, empty when unset
     */
    public Optional<String> invoice() {
        return Optional.ofNullable(invoice);
    }

    /**
     * Only this subscription's, by id or external id.
     *
     * @return the value, empty when unset
     */
    public Optional<String> subscription() {
        return Optional.ofNullable(subscription);
    }

    /**
     * Only those in one of these statuses: repeat the parameter for several (<code>
     * ?status=draft&amp;status=finalized</code>).
     *
     * @return the value, empty when unset
     */
    public Optional<List<CreditNoteStatus>> status() {
        return Optional.ofNullable(status);
    }

    /**
     * Only those created after this moment (RFC 3339).
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> createdAfter() {
        return Optional.ofNullable(createdAfter);
    }

    /**
     * Only those created before this moment (RFC 3339).
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> createdBefore() {
        return Optional.ofNullable(createdBefore);
    }

    /**
     * How many items, 1 to 100; 20 by default.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> limit() {
        return Optional.ofNullable(limit);
    }

    /**
     * The <code>next_cursor</code> of the previous page; omit it for the first page. Send it back
     * as is, with the same filters and <code>order</code>: pages never repeat or skip an item as
     * the list changes. A cursor from another list is refused (<code>422 validation_failed</code>,
     * <code>invalid</code> at <code>after</code>).
     *
     * @return the value, empty when unset
     */
    public Optional<String> after() {
        return Optional.ofNullable(after);
    }

    /**
     * <code>desc</code>, newest first (the default), or <code>asc</code>, oldest first.
     *
     * @return the value, empty when unset
     */
    public Optional<Order> order() {
        return Optional.ofNullable(order);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CreditNotesListOptions that = (CreditNotesListOptions) o;
        return Objects.equals(customer, that.customer)
                && Objects.equals(invoice, that.invoice)
                && Objects.equals(subscription, that.subscription)
                && Objects.equals(status, that.status)
                && Objects.equals(createdAfter, that.createdAfter)
                && Objects.equals(createdBefore, that.createdBefore)
                && Objects.equals(limit, that.limit)
                && Objects.equals(after, that.after)
                && Objects.equals(order, that.order);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                customer,
                invoice,
                subscription,
                status,
                createdAfter,
                createdBefore,
                limit,
                after,
                order);
    }

    @Override
    public String toString() {
        return "CreditNotesListOptions{"
                + "customer="
                + customer
                + ", invoice="
                + invoice
                + ", subscription="
                + subscription
                + ", status="
                + status
                + ", createdAfter="
                + createdAfter
                + ", createdBefore="
                + createdBefore
                + ", limit="
                + limit
                + ", after="
                + after
                + ", order="
                + order
                + "}";
    }

    /** Builds {@link CreditNotesListOptions}. */
    public static final class Builder {
        private String customer;
        private String invoice;
        private String subscription;
        private List<CreditNoteStatus> status;
        private OffsetDateTime createdAfter;
        private OffsetDateTime createdBefore;
        private Integer limit;
        private String after;
        private Order order;

        private Builder() {}

        /**
         * Only this customer's: its id or external id.
         *
         * @param customer the value, null to leave it out
         * @return this builder
         */
        public Builder customer(String customer) {
            this.customer = customer;
            return this;
        }

        /**
         * Only those crediting this invoice, by id.
         *
         * @param invoice the value, null to leave it out
         * @return this builder
         */
        public Builder invoice(String invoice) {
            this.invoice = invoice;
            return this;
        }

        /**
         * Only this subscription's, by id or external id.
         *
         * @param subscription the value, null to leave it out
         * @return this builder
         */
        public Builder subscription(String subscription) {
            this.subscription = subscription;
            return this;
        }

        /**
         * Only those in one of these statuses: repeat the parameter for several (<code>
         * ?status=draft&amp;status=finalized</code>).
         *
         * @param status the value, null to leave it out
         * @return this builder
         */
        public Builder status(List<CreditNoteStatus> status) {
            this.status = status;
            return this;
        }

        /**
         * Only those created after this moment (RFC 3339).
         *
         * @param createdAfter the value, null to leave it out
         * @return this builder
         */
        public Builder createdAfter(OffsetDateTime createdAfter) {
            this.createdAfter = createdAfter;
            return this;
        }

        /**
         * Only those created before this moment (RFC 3339).
         *
         * @param createdBefore the value, null to leave it out
         * @return this builder
         */
        public Builder createdBefore(OffsetDateTime createdBefore) {
            this.createdBefore = createdBefore;
            return this;
        }

        /**
         * How many items, 1 to 100; 20 by default.
         *
         * @param limit the value, null to leave it out
         * @return this builder
         */
        public Builder limit(Integer limit) {
            this.limit = limit;
            return this;
        }

        /**
         * The <code>next_cursor</code> of the previous page; omit it for the first page. Send it
         * back as is, with the same filters and <code>order</code>: pages never repeat or skip an
         * item as the list changes. A cursor from another list is refused (<code>
         * 422 validation_failed</code>, <code>invalid</code> at <code>after</code>).
         *
         * @param after the value, null to leave it out
         * @return this builder
         */
        public Builder after(String after) {
            this.after = after;
            return this;
        }

        /**
         * <code>desc</code>, newest first (the default), or <code>asc</code>, oldest first.
         *
         * @param order the value, null to leave it out
         * @return this builder
         */
        public Builder order(Order order) {
            this.order = order;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public CreditNotesListOptions build() {
            return new CreditNotesListOptions(this);
        }
    }
}
