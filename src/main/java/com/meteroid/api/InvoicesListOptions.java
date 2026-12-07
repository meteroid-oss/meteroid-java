// this file is @generated
package com.meteroid.api;

import com.meteroid.models.InvoiceStatus;
import com.meteroid.models.Order;
import com.meteroid.models.PaymentStatus;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class InvoicesListOptions {
    private final String customer;
    private final String subscription;
    private final List<InvoiceStatus> status;
    private final List<PaymentStatus> paymentStatus;
    private final String currency;
    private final OffsetDateTime issuedAfter;
    private final OffsetDateTime updatedAfter;
    private final OffsetDateTime createdAfter;
    private final OffsetDateTime createdBefore;
    private final Integer limit;
    private final String after;
    private final Order order;

    private InvoicesListOptions(Builder builder) {
        this.customer = builder.customer;
        this.subscription = builder.subscription;
        this.status = builder.status;
        this.paymentStatus = builder.paymentStatus;
        this.currency = builder.currency;
        this.issuedAfter = builder.issuedAfter;
        this.updatedAfter = builder.updatedAfter;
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
    public static InvoicesListOptions none() {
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
        builder.subscription = subscription;
        builder.status = status;
        builder.paymentStatus = paymentStatus;
        builder.currency = currency;
        builder.issuedAfter = issuedAfter;
        builder.updatedAfter = updatedAfter;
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
     * Only this subscription's, by id or external id; with the consolidated invoices its drafts
     * were merged into.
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
    public Optional<List<InvoiceStatus>> status() {
        return Optional.ofNullable(status);
    }

    /**
     * Only those in one of these payment statuses; repeat the parameter for several.
     *
     * @return the value, empty when unset
     */
    public Optional<List<PaymentStatus>> paymentStatus() {
        return Optional.ofNullable(paymentStatus);
    }

    /**
     * ISO 4217, like <code>EUR</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<String> currency() {
        return Optional.ofNullable(currency);
    }

    /**
     * Only those finalized after this moment (RFC 3339).
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> issuedAfter() {
        return Optional.ofNullable(issuedAfter);
    }

    /**
     * Only those whose <code>updated_at</code> is after this moment (RFC 3339): created or changed
     * since, a draft's every edit included. A change can commit under a time earlier than one
     * already read: ask from the latest <code>updated_at</code> read minus 5 minutes, and skip what
     * reads again unchanged.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> updatedAfter() {
        return Optional.ofNullable(updatedAfter);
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
        InvoicesListOptions that = (InvoicesListOptions) o;
        return Objects.equals(customer, that.customer)
                && Objects.equals(subscription, that.subscription)
                && Objects.equals(status, that.status)
                && Objects.equals(paymentStatus, that.paymentStatus)
                && Objects.equals(currency, that.currency)
                && Objects.equals(issuedAfter, that.issuedAfter)
                && Objects.equals(updatedAfter, that.updatedAfter)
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
                subscription,
                status,
                paymentStatus,
                currency,
                issuedAfter,
                updatedAfter,
                createdAfter,
                createdBefore,
                limit,
                after,
                order);
    }

    @Override
    public String toString() {
        return "InvoicesListOptions{"
                + "customer="
                + customer
                + ", subscription="
                + subscription
                + ", status="
                + status
                + ", paymentStatus="
                + paymentStatus
                + ", currency="
                + currency
                + ", issuedAfter="
                + issuedAfter
                + ", updatedAfter="
                + updatedAfter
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

    /** Builds {@link InvoicesListOptions}. */
    public static final class Builder {
        private String customer;
        private String subscription;
        private List<InvoiceStatus> status;
        private List<PaymentStatus> paymentStatus;
        private String currency;
        private OffsetDateTime issuedAfter;
        private OffsetDateTime updatedAfter;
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
         * Only this subscription's, by id or external id; with the consolidated invoices its drafts
         * were merged into.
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
        public Builder status(List<InvoiceStatus> status) {
            this.status = status;
            return this;
        }

        /**
         * Only those in one of these payment statuses; repeat the parameter for several.
         *
         * @param paymentStatus the value, null to leave it out
         * @return this builder
         */
        public Builder paymentStatus(List<PaymentStatus> paymentStatus) {
            this.paymentStatus = paymentStatus;
            return this;
        }

        /**
         * ISO 4217, like <code>EUR</code>.
         *
         * @param currency the value, null to leave it out
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * Only those finalized after this moment (RFC 3339).
         *
         * @param issuedAfter the value, null to leave it out
         * @return this builder
         */
        public Builder issuedAfter(OffsetDateTime issuedAfter) {
            this.issuedAfter = issuedAfter;
            return this;
        }

        /**
         * Only those whose <code>updated_at</code> is after this moment (RFC 3339): created or
         * changed since, a draft's every edit included. A change can commit under a time earlier
         * than one already read: ask from the latest <code>updated_at</code> read minus 5 minutes,
         * and skip what reads again unchanged.
         *
         * @param updatedAfter the value, null to leave it out
         * @return this builder
         */
        public Builder updatedAfter(OffsetDateTime updatedAfter) {
            this.updatedAfter = updatedAfter;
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
        public InvoicesListOptions build() {
            return new InvoicesListOptions(this);
        }
    }
}
