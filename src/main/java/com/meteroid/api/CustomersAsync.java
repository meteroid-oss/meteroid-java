// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.CreateCustomer;
import com.meteroid.models.CreatePortalToken;
import com.meteroid.models.Customer;
import com.meteroid.models.CustomerList;
import com.meteroid.models.PaymentMethodOptionList;
import com.meteroid.models.PaymentMethodSetup;
import com.meteroid.models.PaymentMethodSetupInput;
import com.meteroid.models.PortalToken;
import com.meteroid.models.UpdateCustomer;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code customers} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class CustomersAsync {
    private final Customers sync;
    private final WithRawResponse withRawResponse;

    private final CustomersPaymentMethodsAsync paymentMethods;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public CustomersAsync(Customers sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.paymentMethods = new CustomersPaymentMethodsAsync(sync.paymentMethods());
    }

    /**
     * The same operations, returning the status and headers along with the body.
     *
     * @return the operations
     */
    public WithRawResponse withRawResponse() {
        return withRawResponse;
    }

    /**
     * The {@code payment_methods} operations.
     *
     * @return the operations
     */
    public CustomersPaymentMethodsAsync paymentMethods() {
        return paymentMethods;
    }

    /**
     * List customers
     *
     * <p>The tenant's live customers, newest first unless <code>order=asc</code>, paged by cursor;
     * the archived ones too with <code>include_archived=true</code>.
     *
     * @return the page, once received
     */
    public CompletableFuture<CustomersListAsyncPage> list() {
        return list(CustomersListOptions.none(), RequestOptions.none());
    }

    /**
     * List customers
     *
     * <p>The tenant's live customers, newest first unless <code>order=asc</code>, paged by cursor;
     * the archived ones too with <code>include_archived=true</code>.
     *
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<CustomersListAsyncPage> list(final CustomersListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List customers
     *
     * <p>The tenant's live customers, newest first unless <code>order=asc</code>, paged by cursor;
     * the archived ones too with <code>include_archived=true</code>.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<CustomersListAsyncPage> list(final RequestOptions requestOptions) {
        return list(CustomersListOptions.none(), requestOptions);
    }

    /**
     * List customers
     *
     * <p>The tenant's live customers, newest first unless <code>order=asc</code>, paged by cursor;
     * the archived ones too with <code>include_archived=true</code>.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<CustomersListAsyncPage> list(
            final CustomersListOptions options, final RequestOptions requestOptions) {
        return sync.exchangeList(options, requestOptions)
                .sendAsync()
                .thenApply(response -> pageOfList(response, options, requestOptions));
    }

    private CustomersListAsyncPage pageOfList(
            CustomerList response,
            final CustomersListOptions options,
            final RequestOptions requestOptions) {
        List<Customer> items = Customers.itemsOfList(response);
        String next = Customers.nextOfList(response, items, options.after().orElse(null));
        return new CustomersListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    /**
     * Create a customer
     *
     * <p>Answers the customer created. A company needs a <code>name</code>; an individual a <code>
     * first_name</code>, a <code>last_name</code> and a billing country, its <code>name</code> made
     * of them. <code>currency</code> is one of the tenant's, else set by the customer's first
     * subscription, invoice or wallet credit, and fixed once it has one of them; the invoicing
     * entity is the tenant's default unless <code>invoicing.entity</code> names another. An <code>
     * external_id</code> another customer has is refused (<code>409 code_taken</code> at <code>
     * /external_id</code>). With <code>signup</code>, the customer is subscribed to a product
     * family's sign-up plan in the same transaction: a plan that cannot sign it up refuses the
     * customer too (<code>422</code> under <code>/signup</code>).
     *
     * @param createCustomer the request body
     * @return the response body, once received
     */
    public CompletableFuture<Customer> create(final CreateCustomer createCustomer) {
        return create(createCustomer, CustomersCreateOptions.none(), RequestOptions.none());
    }

    /**
     * Create a customer
     *
     * <p>Answers the customer created. A company needs a <code>name</code>; an individual a <code>
     * first_name</code>, a <code>last_name</code> and a billing country, its <code>name</code> made
     * of them. <code>currency</code> is one of the tenant's, else set by the customer's first
     * subscription, invoice or wallet credit, and fixed once it has one of them; the invoicing
     * entity is the tenant's default unless <code>invoicing.entity</code> names another. An <code>
     * external_id</code> another customer has is refused (<code>409 code_taken</code> at <code>
     * /external_id</code>). With <code>signup</code>, the customer is subscribed to a product
     * family's sign-up plan in the same transaction: a plan that cannot sign it up refuses the
     * customer too (<code>422</code> under <code>/signup</code>).
     *
     * @param createCustomer the request body
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Customer> create(
            final CreateCustomer createCustomer, final CustomersCreateOptions options) {
        return create(createCustomer, options, RequestOptions.none());
    }

    /**
     * Create a customer
     *
     * <p>Answers the customer created. A company needs a <code>name</code>; an individual a <code>
     * first_name</code>, a <code>last_name</code> and a billing country, its <code>name</code> made
     * of them. <code>currency</code> is one of the tenant's, else set by the customer's first
     * subscription, invoice or wallet credit, and fixed once it has one of them; the invoicing
     * entity is the tenant's default unless <code>invoicing.entity</code> names another. An <code>
     * external_id</code> another customer has is refused (<code>409 code_taken</code> at <code>
     * /external_id</code>). With <code>signup</code>, the customer is subscribed to a product
     * family's sign-up plan in the same transaction: a plan that cannot sign it up refuses the
     * customer too (<code>422</code> under <code>/signup</code>).
     *
     * @param createCustomer the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Customer> create(
            final CreateCustomer createCustomer, final RequestOptions requestOptions) {
        return create(createCustomer, CustomersCreateOptions.none(), requestOptions);
    }

    /**
     * Create a customer
     *
     * <p>Answers the customer created. A company needs a <code>name</code>; an individual a <code>
     * first_name</code>, a <code>last_name</code> and a billing country, its <code>name</code> made
     * of them. <code>currency</code> is one of the tenant's, else set by the customer's first
     * subscription, invoice or wallet credit, and fixed once it has one of them; the invoicing
     * entity is the tenant's default unless <code>invoicing.entity</code> names another. An <code>
     * external_id</code> another customer has is refused (<code>409 code_taken</code> at <code>
     * /external_id</code>). With <code>signup</code>, the customer is subscribed to a product
     * family's sign-up plan in the same transaction: a plan that cannot sign it up refuses the
     * customer too (<code>422</code> under <code>/signup</code>).
     *
     * @param createCustomer the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Customer> create(
            final CreateCustomer createCustomer,
            final CustomersCreateOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(createCustomer, options, requestOptions).sendAsync();
    }

    /**
     * Get a customer
     *
     * <p>By id or external id; an archived one too.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Customer> retrieve(final String idOrExternalId) {
        return retrieve(idOrExternalId, RequestOptions.none());
    }

    /**
     * Get a customer
     *
     * <p>By id or external id; an archived one too.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Customer> retrieve(
            final String idOrExternalId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(idOrExternalId, requestOptions).sendAsync();
    }

    /**
     * Update a customer
     *
     * <p>A JSON merge patch of the customer as written (<code>POST /customers</code>): a field left
     * out is unchanged, <code>null</code> clears it, an object (an address, <code>tax</code>,
     * <code>invoicing</code>, <code>custom_properties</code>) is merged field by field and a list
     * is replaced.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param updateCustomer the request body
     * @return the response body, once received
     */
    public CompletableFuture<Customer> update(
            final String idOrExternalId, final UpdateCustomer updateCustomer) {
        return update(idOrExternalId, updateCustomer, RequestOptions.none());
    }

    /**
     * Update a customer
     *
     * <p>A JSON merge patch of the customer as written (<code>POST /customers</code>): a field left
     * out is unchanged, <code>null</code> clears it, an object (an address, <code>tax</code>,
     * <code>invoicing</code>, <code>custom_properties</code>) is merged field by field and a list
     * is replaced.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param updateCustomer the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Customer> update(
            final String idOrExternalId,
            final UpdateCustomer updateCustomer,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(idOrExternalId, updateCustomer, requestOptions).sendAsync();
    }

    /**
     * Archive a customer
     *
     * <p>Nothing linked to it is deleted. A customer with a subscription that is active, in trial
     * or waiting for its activation is refused: cancel them first.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Customer> archive(final String idOrExternalId) {
        return archive(idOrExternalId, CustomersArchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Archive a customer
     *
     * <p>Nothing linked to it is deleted. A customer with a subscription that is active, in trial
     * or waiting for its activation is refused: cancel them first.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Customer> archive(
            final String idOrExternalId, final CustomersArchiveOptions options) {
        return archive(idOrExternalId, options, RequestOptions.none());
    }

    /**
     * Archive a customer
     *
     * <p>Nothing linked to it is deleted. A customer with a subscription that is active, in trial
     * or waiting for its activation is refused: cancel them first.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Customer> archive(
            final String idOrExternalId, final RequestOptions requestOptions) {
        return archive(idOrExternalId, CustomersArchiveOptions.none(), requestOptions);
    }

    /**
     * Archive a customer
     *
     * <p>Nothing linked to it is deleted. A customer with a subscription that is active, in trial
     * or waiting for its activation is refused: cancel them first.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Customer> archive(
            final String idOrExternalId,
            final CustomersArchiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeArchive(idOrExternalId, options, requestOptions).sendAsync();
    }

    /**
     * List a customer's payment method options
     *
     * <p>The payment methods the customer may set up with <code>POST …/payment-method-setups</code>
     * , per the providers of their invoicing entity.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<PaymentMethodOptionList> listPaymentMethodOptions(
            final String idOrExternalId) {
        return listPaymentMethodOptions(idOrExternalId, RequestOptions.none());
    }

    /**
     * List a customer's payment method options
     *
     * <p>The payment methods the customer may set up with <code>POST …/payment-method-setups</code>
     * , per the providers of their invoicing entity.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PaymentMethodOptionList> listPaymentMethodOptions(
            final String idOrExternalId, final RequestOptions requestOptions) {
        return sync.exchangeListPaymentMethodOptions(idOrExternalId, requestOptions).sendAsync();
    }

    /**
     * Start a payment method set-up
     *
     * <p>The page to send the customer's browser to, to add a card or a direct debit mandate from
     * your own UI. They come back to <code>return_url</code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param paymentMethodSetupInput the request body
     * @return the response body, once received
     */
    public CompletableFuture<PaymentMethodSetup> createPaymentMethodSetup(
            final String idOrExternalId, final PaymentMethodSetupInput paymentMethodSetupInput) {
        return createPaymentMethodSetup(
                idOrExternalId,
                paymentMethodSetupInput,
                CustomersCreatePaymentMethodSetupOptions.none(),
                RequestOptions.none());
    }

    /**
     * Start a payment method set-up
     *
     * <p>The page to send the customer's browser to, to add a card or a direct debit mandate from
     * your own UI. They come back to <code>return_url</code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param paymentMethodSetupInput the request body
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<PaymentMethodSetup> createPaymentMethodSetup(
            final String idOrExternalId,
            final PaymentMethodSetupInput paymentMethodSetupInput,
            final CustomersCreatePaymentMethodSetupOptions options) {
        return createPaymentMethodSetup(
                idOrExternalId, paymentMethodSetupInput, options, RequestOptions.none());
    }

    /**
     * Start a payment method set-up
     *
     * <p>The page to send the customer's browser to, to add a card or a direct debit mandate from
     * your own UI. They come back to <code>return_url</code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param paymentMethodSetupInput the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PaymentMethodSetup> createPaymentMethodSetup(
            final String idOrExternalId,
            final PaymentMethodSetupInput paymentMethodSetupInput,
            final RequestOptions requestOptions) {
        return createPaymentMethodSetup(
                idOrExternalId,
                paymentMethodSetupInput,
                CustomersCreatePaymentMethodSetupOptions.none(),
                requestOptions);
    }

    /**
     * Start a payment method set-up
     *
     * <p>The page to send the customer's browser to, to add a card or a direct debit mandate from
     * your own UI. They come back to <code>return_url</code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param paymentMethodSetupInput the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PaymentMethodSetup> createPaymentMethodSetup(
            final String idOrExternalId,
            final PaymentMethodSetupInput paymentMethodSetupInput,
            final CustomersCreatePaymentMethodSetupOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCreatePaymentMethodSetup(
                        idOrExternalId, paymentMethodSetupInput, options, requestOptions)
                .sendAsync();
    }

    /**
     * Issue a portal token
     *
     * <p>A token opening the customer portal, or reading the customer's billing state from a
     * browser with the read scope. The body may be left out: a day, every scope.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param createPortalToken the request body
     * @return the response body, once received
     */
    public CompletableFuture<PortalToken> createPortalToken(
            final String idOrExternalId, final CreatePortalToken createPortalToken) {
        return createPortalToken(
                idOrExternalId,
                createPortalToken,
                CustomersCreatePortalTokenOptions.none(),
                RequestOptions.none());
    }

    /**
     * Issue a portal token
     *
     * <p>A token opening the customer portal, or reading the customer's billing state from a
     * browser with the read scope. The body may be left out: a day, every scope.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param createPortalToken the request body
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<PortalToken> createPortalToken(
            final String idOrExternalId,
            final CreatePortalToken createPortalToken,
            final CustomersCreatePortalTokenOptions options) {
        return createPortalToken(idOrExternalId, createPortalToken, options, RequestOptions.none());
    }

    /**
     * Issue a portal token
     *
     * <p>A token opening the customer portal, or reading the customer's billing state from a
     * browser with the read scope. The body may be left out: a day, every scope.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param createPortalToken the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PortalToken> createPortalToken(
            final String idOrExternalId,
            final CreatePortalToken createPortalToken,
            final RequestOptions requestOptions) {
        return createPortalToken(
                idOrExternalId,
                createPortalToken,
                CustomersCreatePortalTokenOptions.none(),
                requestOptions);
    }

    /**
     * Issue a portal token
     *
     * <p>A token opening the customer portal, or reading the customer's billing state from a
     * browser with the read scope. The body may be left out: a day, every scope.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param createPortalToken the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PortalToken> createPortalToken(
            final String idOrExternalId,
            final CreatePortalToken createPortalToken,
            final CustomersCreatePortalTokenOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCreatePortalToken(
                        idOrExternalId, createPortalToken, options, requestOptions)
                .sendAsync();
    }

    /**
     * Restore an archived customer
     *
     * <p>Brings the customer back into lists and new uses, and answers it. Restoring a live
     * customer changes nothing.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Customer> unarchive(final String idOrExternalId) {
        return unarchive(idOrExternalId, CustomersUnarchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Restore an archived customer
     *
     * <p>Brings the customer back into lists and new uses, and answers it. Restoring a live
     * customer changes nothing.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Customer> unarchive(
            final String idOrExternalId, final CustomersUnarchiveOptions options) {
        return unarchive(idOrExternalId, options, RequestOptions.none());
    }

    /**
     * Restore an archived customer
     *
     * <p>Brings the customer back into lists and new uses, and answers it. Restoring a live
     * customer changes nothing.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Customer> unarchive(
            final String idOrExternalId, final RequestOptions requestOptions) {
        return unarchive(idOrExternalId, CustomersUnarchiveOptions.none(), requestOptions);
    }

    /**
     * Restore an archived customer
     *
     * <p>Brings the customer back into lists and new uses, and answers it. Restoring a live
     * customer changes nothing.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Customer> unarchive(
            final String idOrExternalId,
            final CustomersUnarchiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeUnarchive(idOrExternalId, options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code payment_methods} operations.
         *
         * @return the operations
         */
        public CustomersPaymentMethodsAsync.WithRawResponse paymentMethods() {
            return CustomersAsync.this.paymentMethods.withRawResponse();
        }

        /**
         * List customers
         *
         * <p>The tenant's live customers, newest first unless <code>order=asc</code>, paged by
         * cursor; the archived ones too with <code>include_archived=true</code>.
         *
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CustomersListAsyncPage>> list() {
            return list(CustomersListOptions.none(), RequestOptions.none());
        }

        /**
         * List customers
         *
         * <p>The tenant's live customers, newest first unless <code>order=asc</code>, paged by
         * cursor; the archived ones too with <code>include_archived=true</code>.
         *
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CustomersListAsyncPage>> list(
                final CustomersListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List customers
         *
         * <p>The tenant's live customers, newest first unless <code>order=asc</code>, paged by
         * cursor; the archived ones too with <code>include_archived=true</code>.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CustomersListAsyncPage>> list(
                final RequestOptions requestOptions) {
            return list(CustomersListOptions.none(), requestOptions);
        }

        /**
         * List customers
         *
         * <p>The tenant's live customers, newest first unless <code>order=asc</code>, paged by
         * cursor; the archived ones too with <code>include_archived=true</code>.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CustomersListAsyncPage>> list(
                final CustomersListOptions options, final RequestOptions requestOptions) {
            return sync.exchangeList(options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfList(response.body(), options, requestOptions)));
        }

        /**
         * Create a customer
         *
         * <p>Answers the customer created. A company needs a <code>name</code>; an individual a
         * <code>first_name</code>, a <code>last_name</code> and a billing country, its <code>name
         * </code> made of them. <code>currency</code> is one of the tenant's, else set by the
         * customer's first subscription, invoice or wallet credit, and fixed once it has one of
         * them; the invoicing entity is the tenant's default unless <code>invoicing.entity</code>
         * names another. An <code>external_id</code> another customer has is refused (<code>
         * 409 code_taken</code> at <code>/external_id</code>). With <code>signup</code>, the
         * customer is subscribed to a product family's sign-up plan in the same transaction: a plan
         * that cannot sign it up refuses the customer too (<code>422</code> under <code>/signup
         * </code>).
         *
         * @param createCustomer the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Customer>> create(
                final CreateCustomer createCustomer) {
            return create(createCustomer, CustomersCreateOptions.none(), RequestOptions.none());
        }

        /**
         * Create a customer
         *
         * <p>Answers the customer created. A company needs a <code>name</code>; an individual a
         * <code>first_name</code>, a <code>last_name</code> and a billing country, its <code>name
         * </code> made of them. <code>currency</code> is one of the tenant's, else set by the
         * customer's first subscription, invoice or wallet credit, and fixed once it has one of
         * them; the invoicing entity is the tenant's default unless <code>invoicing.entity</code>
         * names another. An <code>external_id</code> another customer has is refused (<code>
         * 409 code_taken</code> at <code>/external_id</code>). With <code>signup</code>, the
         * customer is subscribed to a product family's sign-up plan in the same transaction: a plan
         * that cannot sign it up refuses the customer too (<code>422</code> under <code>/signup
         * </code>).
         *
         * @param createCustomer the request body
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Customer>> create(
                final CreateCustomer createCustomer, final CustomersCreateOptions options) {
            return create(createCustomer, options, RequestOptions.none());
        }

        /**
         * Create a customer
         *
         * <p>Answers the customer created. A company needs a <code>name</code>; an individual a
         * <code>first_name</code>, a <code>last_name</code> and a billing country, its <code>name
         * </code> made of them. <code>currency</code> is one of the tenant's, else set by the
         * customer's first subscription, invoice or wallet credit, and fixed once it has one of
         * them; the invoicing entity is the tenant's default unless <code>invoicing.entity</code>
         * names another. An <code>external_id</code> another customer has is refused (<code>
         * 409 code_taken</code> at <code>/external_id</code>). With <code>signup</code>, the
         * customer is subscribed to a product family's sign-up plan in the same transaction: a plan
         * that cannot sign it up refuses the customer too (<code>422</code> under <code>/signup
         * </code>).
         *
         * @param createCustomer the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Customer>> create(
                final CreateCustomer createCustomer, final RequestOptions requestOptions) {
            return create(createCustomer, CustomersCreateOptions.none(), requestOptions);
        }

        /**
         * Create a customer
         *
         * <p>Answers the customer created. A company needs a <code>name</code>; an individual a
         * <code>first_name</code>, a <code>last_name</code> and a billing country, its <code>name
         * </code> made of them. <code>currency</code> is one of the tenant's, else set by the
         * customer's first subscription, invoice or wallet credit, and fixed once it has one of
         * them; the invoicing entity is the tenant's default unless <code>invoicing.entity</code>
         * names another. An <code>external_id</code> another customer has is refused (<code>
         * 409 code_taken</code> at <code>/external_id</code>). With <code>signup</code>, the
         * customer is subscribed to a product family's sign-up plan in the same transaction: a plan
         * that cannot sign it up refuses the customer too (<code>422</code> under <code>/signup
         * </code>).
         *
         * @param createCustomer the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Customer>> create(
                final CreateCustomer createCustomer,
                final CustomersCreateOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(createCustomer, options, requestOptions).sendRawAsync();
        }

        /**
         * Get a customer
         *
         * <p>By id or external id; an archived one too.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Customer>> retrieve(final String idOrExternalId) {
            return retrieve(idOrExternalId, RequestOptions.none());
        }

        /**
         * Get a customer
         *
         * <p>By id or external id; an archived one too.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Customer>> retrieve(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(idOrExternalId, requestOptions).sendRawAsync();
        }

        /**
         * Update a customer
         *
         * <p>A JSON merge patch of the customer as written (<code>POST /customers</code>): a field
         * left out is unchanged, <code>null</code> clears it, an object (an address, <code>tax
         * </code>, <code>invoicing</code>, <code>custom_properties</code>) is merged field by field
         * and a list is replaced.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param updateCustomer the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Customer>> update(
                final String idOrExternalId, final UpdateCustomer updateCustomer) {
            return update(idOrExternalId, updateCustomer, RequestOptions.none());
        }

        /**
         * Update a customer
         *
         * <p>A JSON merge patch of the customer as written (<code>POST /customers</code>): a field
         * left out is unchanged, <code>null</code> clears it, an object (an address, <code>tax
         * </code>, <code>invoicing</code>, <code>custom_properties</code>) is merged field by field
         * and a list is replaced.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param updateCustomer the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Customer>> update(
                final String idOrExternalId,
                final UpdateCustomer updateCustomer,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(idOrExternalId, updateCustomer, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Archive a customer
         *
         * <p>Nothing linked to it is deleted. A customer with a subscription that is active, in
         * trial or waiting for its activation is refused: cancel them first.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Customer>> archive(final String idOrExternalId) {
            return archive(idOrExternalId, CustomersArchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Archive a customer
         *
         * <p>Nothing linked to it is deleted. A customer with a subscription that is active, in
         * trial or waiting for its activation is refused: cancel them first.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Customer>> archive(
                final String idOrExternalId, final CustomersArchiveOptions options) {
            return archive(idOrExternalId, options, RequestOptions.none());
        }

        /**
         * Archive a customer
         *
         * <p>Nothing linked to it is deleted. A customer with a subscription that is active, in
         * trial or waiting for its activation is refused: cancel them first.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Customer>> archive(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return archive(idOrExternalId, CustomersArchiveOptions.none(), requestOptions);
        }

        /**
         * Archive a customer
         *
         * <p>Nothing linked to it is deleted. A customer with a subscription that is active, in
         * trial or waiting for its activation is refused: cancel them first.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Customer>> archive(
                final String idOrExternalId,
                final CustomersArchiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeArchive(idOrExternalId, options, requestOptions).sendRawAsync();
        }

        /**
         * List a customer's payment method options
         *
         * <p>The payment methods the customer may set up with <code>POST …/payment-method-setups
         * </code>, per the providers of their invoicing entity.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PaymentMethodOptionList>> listPaymentMethodOptions(
                final String idOrExternalId) {
            return listPaymentMethodOptions(idOrExternalId, RequestOptions.none());
        }

        /**
         * List a customer's payment method options
         *
         * <p>The payment methods the customer may set up with <code>POST …/payment-method-setups
         * </code>, per the providers of their invoicing entity.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PaymentMethodOptionList>> listPaymentMethodOptions(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return sync.exchangeListPaymentMethodOptions(idOrExternalId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Start a payment method set-up
         *
         * <p>The page to send the customer's browser to, to add a card or a direct debit mandate
         * from your own UI. They come back to <code>return_url</code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param paymentMethodSetupInput the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PaymentMethodSetup>> createPaymentMethodSetup(
                final String idOrExternalId,
                final PaymentMethodSetupInput paymentMethodSetupInput) {
            return createPaymentMethodSetup(
                    idOrExternalId,
                    paymentMethodSetupInput,
                    CustomersCreatePaymentMethodSetupOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Start a payment method set-up
         *
         * <p>The page to send the customer's browser to, to add a card or a direct debit mandate
         * from your own UI. They come back to <code>return_url</code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param paymentMethodSetupInput the request body
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PaymentMethodSetup>> createPaymentMethodSetup(
                final String idOrExternalId,
                final PaymentMethodSetupInput paymentMethodSetupInput,
                final CustomersCreatePaymentMethodSetupOptions options) {
            return createPaymentMethodSetup(
                    idOrExternalId, paymentMethodSetupInput, options, RequestOptions.none());
        }

        /**
         * Start a payment method set-up
         *
         * <p>The page to send the customer's browser to, to add a card or a direct debit mandate
         * from your own UI. They come back to <code>return_url</code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param paymentMethodSetupInput the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PaymentMethodSetup>> createPaymentMethodSetup(
                final String idOrExternalId,
                final PaymentMethodSetupInput paymentMethodSetupInput,
                final RequestOptions requestOptions) {
            return createPaymentMethodSetup(
                    idOrExternalId,
                    paymentMethodSetupInput,
                    CustomersCreatePaymentMethodSetupOptions.none(),
                    requestOptions);
        }

        /**
         * Start a payment method set-up
         *
         * <p>The page to send the customer's browser to, to add a card or a direct debit mandate
         * from your own UI. They come back to <code>return_url</code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param paymentMethodSetupInput the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PaymentMethodSetup>> createPaymentMethodSetup(
                final String idOrExternalId,
                final PaymentMethodSetupInput paymentMethodSetupInput,
                final CustomersCreatePaymentMethodSetupOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCreatePaymentMethodSetup(
                            idOrExternalId, paymentMethodSetupInput, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Issue a portal token
         *
         * <p>A token opening the customer portal, or reading the customer's billing state from a
         * browser with the read scope. The body may be left out: a day, every scope.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param createPortalToken the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PortalToken>> createPortalToken(
                final String idOrExternalId, final CreatePortalToken createPortalToken) {
            return createPortalToken(
                    idOrExternalId,
                    createPortalToken,
                    CustomersCreatePortalTokenOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Issue a portal token
         *
         * <p>A token opening the customer portal, or reading the customer's billing state from a
         * browser with the read scope. The body may be left out: a day, every scope.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param createPortalToken the request body
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PortalToken>> createPortalToken(
                final String idOrExternalId,
                final CreatePortalToken createPortalToken,
                final CustomersCreatePortalTokenOptions options) {
            return createPortalToken(
                    idOrExternalId, createPortalToken, options, RequestOptions.none());
        }

        /**
         * Issue a portal token
         *
         * <p>A token opening the customer portal, or reading the customer's billing state from a
         * browser with the read scope. The body may be left out: a day, every scope.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param createPortalToken the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PortalToken>> createPortalToken(
                final String idOrExternalId,
                final CreatePortalToken createPortalToken,
                final RequestOptions requestOptions) {
            return createPortalToken(
                    idOrExternalId,
                    createPortalToken,
                    CustomersCreatePortalTokenOptions.none(),
                    requestOptions);
        }

        /**
         * Issue a portal token
         *
         * <p>A token opening the customer portal, or reading the customer's billing state from a
         * browser with the read scope. The body may be left out: a day, every scope.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param createPortalToken the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PortalToken>> createPortalToken(
                final String idOrExternalId,
                final CreatePortalToken createPortalToken,
                final CustomersCreatePortalTokenOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCreatePortalToken(
                            idOrExternalId, createPortalToken, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Restore an archived customer
         *
         * <p>Brings the customer back into lists and new uses, and answers it. Restoring a live
         * customer changes nothing.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Customer>> unarchive(final String idOrExternalId) {
            return unarchive(
                    idOrExternalId, CustomersUnarchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Restore an archived customer
         *
         * <p>Brings the customer back into lists and new uses, and answers it. Restoring a live
         * customer changes nothing.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Customer>> unarchive(
                final String idOrExternalId, final CustomersUnarchiveOptions options) {
            return unarchive(idOrExternalId, options, RequestOptions.none());
        }

        /**
         * Restore an archived customer
         *
         * <p>Brings the customer back into lists and new uses, and answers it. Restoring a live
         * customer changes nothing.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Customer>> unarchive(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return unarchive(idOrExternalId, CustomersUnarchiveOptions.none(), requestOptions);
        }

        /**
         * Restore an archived customer
         *
         * <p>Brings the customer back into lists and new uses, and answers it. Restoring a live
         * customer changes nothing.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Customer>> unarchive(
                final String idOrExternalId,
                final CustomersUnarchiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeUnarchive(idOrExternalId, options, requestOptions).sendRawAsync();
        }
    }
}
