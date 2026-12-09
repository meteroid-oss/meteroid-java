// this file is @generated
package com.meteroid;

import com.meteroid.api.AddOnsAsync;
import com.meteroid.api.AdoptionAsync;
import com.meteroid.api.AiAsync;
import com.meteroid.api.CancellationFlowAsync;
import com.meteroid.api.CheckoutSessionsAsync;
import com.meteroid.api.ConnectedAccountsAsync;
import com.meteroid.api.CouponsAsync;
import com.meteroid.api.CreditNotesAsync;
import com.meteroid.api.CreditUnitsAsync;
import com.meteroid.api.CreditsAsync;
import com.meteroid.api.CustomPropertyDefinitionsAsync;
import com.meteroid.api.CustomersAsync;
import com.meteroid.api.EntitlementsAsync;
import com.meteroid.api.EventsAsync;
import com.meteroid.api.FeatureRequestsAsync;
import com.meteroid.api.FeaturesAsync;
import com.meteroid.api.InvoicesAsync;
import com.meteroid.api.InvoicingEntitiesAsync;
import com.meteroid.api.LicensesAsync;
import com.meteroid.api.ManagedQuantitiesAsync;
import com.meteroid.api.MeAsync;
import com.meteroid.api.MetricsAsync;
import com.meteroid.api.OauthAppsAsync;
import com.meteroid.api.OffersAsync;
import com.meteroid.api.PlansAsync;
import com.meteroid.api.PricingPagesAsync;
import com.meteroid.api.ProductFamiliesAsync;
import com.meteroid.api.ProductsAsync;
import com.meteroid.api.QuotesAsync;
import com.meteroid.api.RateCardsAsync;
import com.meteroid.api.ResourceTypesAsync;
import com.meteroid.api.ResourcesAsync;
import com.meteroid.api.RolloutsAsync;
import com.meteroid.api.SpendLimitsAsync;
import com.meteroid.api.SubscriptionsAsync;
import com.meteroid.api.TenantApiAsync;
import com.meteroid.api.UsageAsync;
import com.meteroid.api.WebhooksAsync;

/**
 * The Meteroid client without blocking: every method returns a {@link
 * java.util.concurrent.CompletableFuture}. Obtained from {@link Meteroid#async()}, it shares the
 * connections of the blocking client.
 */
public final class MeteroidAsync implements AutoCloseable {
    private final Meteroid sync;
    private final WithRawResponse withRawResponse;
    private final AddOnsAsync addOns;
    private final AdoptionAsync adoption;
    private final AiAsync ai;
    private final CancellationFlowAsync cancellationFlow;
    private final CheckoutSessionsAsync checkoutSessions;
    private final ConnectedAccountsAsync connectedAccounts;
    private final CouponsAsync coupons;
    private final CreditNotesAsync creditNotes;
    private final CreditUnitsAsync creditUnits;
    private final CreditsAsync credits;
    private final CustomPropertyDefinitionsAsync customPropertyDefinitions;
    private final CustomersAsync customers;
    private final EntitlementsAsync entitlements;
    private final EventsAsync events;
    private final FeatureRequestsAsync featureRequests;
    private final FeaturesAsync features;
    private final InvoicesAsync invoices;
    private final InvoicingEntitiesAsync invoicingEntities;
    private final LicensesAsync licenses;
    private final ManagedQuantitiesAsync managedQuantities;
    private final MeAsync me;
    private final MetricsAsync metrics;
    private final OauthAppsAsync oauthApps;
    private final OffersAsync offers;
    private final PlansAsync plans;
    private final PricingPagesAsync pricingPages;
    private final ProductFamiliesAsync productFamilies;
    private final ProductsAsync products;
    private final QuotesAsync quotes;
    private final RateCardsAsync rateCards;
    private final ResourceTypesAsync resourceTypes;
    private final ResourcesAsync resources;
    private final RolloutsAsync rollouts;
    private final SpendLimitsAsync spendLimits;
    private final SubscriptionsAsync subscriptions;
    private final TenantApiAsync tenantApi;
    private final UsageAsync usage;
    private final WebhooksAsync webhooks;

    MeteroidAsync(Meteroid sync) {
        this.sync = sync;
        this.addOns = new AddOnsAsync(sync.addOns());
        this.adoption = new AdoptionAsync(sync.adoption());
        this.ai = new AiAsync(sync.ai());
        this.cancellationFlow = new CancellationFlowAsync(sync.cancellationFlow());
        this.checkoutSessions = new CheckoutSessionsAsync(sync.checkoutSessions());
        this.connectedAccounts = new ConnectedAccountsAsync(sync.connectedAccounts());
        this.coupons = new CouponsAsync(sync.coupons());
        this.creditNotes = new CreditNotesAsync(sync.creditNotes());
        this.creditUnits = new CreditUnitsAsync(sync.creditUnits());
        this.credits = new CreditsAsync(sync.credits());
        this.customPropertyDefinitions =
                new CustomPropertyDefinitionsAsync(sync.customPropertyDefinitions());
        this.customers = new CustomersAsync(sync.customers());
        this.entitlements = new EntitlementsAsync(sync.entitlements());
        this.events = new EventsAsync(sync.events());
        this.featureRequests = new FeatureRequestsAsync(sync.featureRequests());
        this.features = new FeaturesAsync(sync.features());
        this.invoices = new InvoicesAsync(sync.invoices());
        this.invoicingEntities = new InvoicingEntitiesAsync(sync.invoicingEntities());
        this.licenses = new LicensesAsync(sync.licenses());
        this.managedQuantities = new ManagedQuantitiesAsync(sync.managedQuantities());
        this.me = new MeAsync(sync.me());
        this.metrics = new MetricsAsync(sync.metrics());
        this.oauthApps = new OauthAppsAsync(sync.oauthApps());
        this.offers = new OffersAsync(sync.offers());
        this.plans = new PlansAsync(sync.plans());
        this.pricingPages = new PricingPagesAsync(sync.pricingPages());
        this.productFamilies = new ProductFamiliesAsync(sync.productFamilies());
        this.products = new ProductsAsync(sync.products());
        this.quotes = new QuotesAsync(sync.quotes());
        this.rateCards = new RateCardsAsync(sync.rateCards());
        this.resourceTypes = new ResourceTypesAsync(sync.resourceTypes());
        this.resources = new ResourcesAsync(sync.resources());
        this.rollouts = new RolloutsAsync(sync.rollouts());
        this.spendLimits = new SpendLimitsAsync(sync.spendLimits());
        this.subscriptions = new SubscriptionsAsync(sync.subscriptions());
        this.tenantApi = new TenantApiAsync(sync.tenantApi());
        this.usage = new UsageAsync(sync.usage());
        this.webhooks = new WebhooksAsync(sync.webhooks());
        this.withRawResponse = new WithRawResponse();
    }

    /**
     * The blocking client sharing these connections.
     *
     * @return the blocking client
     */
    public Meteroid sync() {
        return sync;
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
     * The {@code add_ons} operations.
     *
     * @return the operations
     */
    public AddOnsAsync addOns() {
        return addOns;
    }

    /**
     * The {@code adoption} operations.
     *
     * @return the operations
     */
    public AdoptionAsync adoption() {
        return adoption;
    }

    /**
     * The {@code ai} operations.
     *
     * @return the operations
     */
    public AiAsync ai() {
        return ai;
    }

    /**
     * The {@code cancellation_flow} operations.
     *
     * @return the operations
     */
    public CancellationFlowAsync cancellationFlow() {
        return cancellationFlow;
    }

    /**
     * The {@code checkout_sessions} operations.
     *
     * @return the operations
     */
    public CheckoutSessionsAsync checkoutSessions() {
        return checkoutSessions;
    }

    /**
     * The {@code connected_accounts} operations.
     *
     * @return the operations
     */
    public ConnectedAccountsAsync connectedAccounts() {
        return connectedAccounts;
    }

    /**
     * The {@code coupons} operations.
     *
     * @return the operations
     */
    public CouponsAsync coupons() {
        return coupons;
    }

    /**
     * The {@code credit_notes} operations.
     *
     * @return the operations
     */
    public CreditNotesAsync creditNotes() {
        return creditNotes;
    }

    /**
     * The {@code credit_units} operations.
     *
     * @return the operations
     */
    public CreditUnitsAsync creditUnits() {
        return creditUnits;
    }

    /**
     * The {@code credits} operations.
     *
     * @return the operations
     */
    public CreditsAsync credits() {
        return credits;
    }

    /**
     * The {@code custom_property_definitions} operations.
     *
     * @return the operations
     */
    public CustomPropertyDefinitionsAsync customPropertyDefinitions() {
        return customPropertyDefinitions;
    }

    /**
     * The {@code customers} operations.
     *
     * @return the operations
     */
    public CustomersAsync customers() {
        return customers;
    }

    /**
     * The {@code entitlements} operations.
     *
     * @return the operations
     */
    public EntitlementsAsync entitlements() {
        return entitlements;
    }

    /**
     * The {@code events} operations.
     *
     * @return the operations
     */
    public EventsAsync events() {
        return events;
    }

    /**
     * The {@code feature_requests} operations.
     *
     * @return the operations
     */
    public FeatureRequestsAsync featureRequests() {
        return featureRequests;
    }

    /**
     * The {@code features} operations.
     *
     * @return the operations
     */
    public FeaturesAsync features() {
        return features;
    }

    /**
     * The {@code invoices} operations.
     *
     * @return the operations
     */
    public InvoicesAsync invoices() {
        return invoices;
    }

    /**
     * The {@code invoicing_entities} operations.
     *
     * @return the operations
     */
    public InvoicingEntitiesAsync invoicingEntities() {
        return invoicingEntities;
    }

    /**
     * The {@code licenses} operations.
     *
     * @return the operations
     */
    public LicensesAsync licenses() {
        return licenses;
    }

    /**
     * The {@code managed_quantities} operations.
     *
     * @return the operations
     */
    public ManagedQuantitiesAsync managedQuantities() {
        return managedQuantities;
    }

    /**
     * The {@code me} operations.
     *
     * @return the operations
     */
    public MeAsync me() {
        return me;
    }

    /**
     * The {@code metrics} operations.
     *
     * @return the operations
     */
    public MetricsAsync metrics() {
        return metrics;
    }

    /**
     * The {@code oauth_apps} operations.
     *
     * @return the operations
     */
    public OauthAppsAsync oauthApps() {
        return oauthApps;
    }

    /**
     * The {@code offers} operations.
     *
     * @return the operations
     */
    public OffersAsync offers() {
        return offers;
    }

    /**
     * The {@code plans} operations.
     *
     * @return the operations
     */
    public PlansAsync plans() {
        return plans;
    }

    /**
     * The {@code pricing_pages} operations.
     *
     * @return the operations
     */
    public PricingPagesAsync pricingPages() {
        return pricingPages;
    }

    /**
     * The {@code product_families} operations.
     *
     * @return the operations
     */
    public ProductFamiliesAsync productFamilies() {
        return productFamilies;
    }

    /**
     * The {@code products} operations.
     *
     * @return the operations
     */
    public ProductsAsync products() {
        return products;
    }

    /**
     * The {@code quotes} operations.
     *
     * @return the operations
     */
    public QuotesAsync quotes() {
        return quotes;
    }

    /**
     * The {@code rate_cards} operations.
     *
     * @return the operations
     */
    public RateCardsAsync rateCards() {
        return rateCards;
    }

    /**
     * The {@code resource_types} operations.
     *
     * @return the operations
     */
    public ResourceTypesAsync resourceTypes() {
        return resourceTypes;
    }

    /**
     * The {@code resources} operations.
     *
     * @return the operations
     */
    public ResourcesAsync resources() {
        return resources;
    }

    /**
     * The {@code rollouts} operations.
     *
     * @return the operations
     */
    public RolloutsAsync rollouts() {
        return rollouts;
    }

    /**
     * The {@code spend_limits} operations.
     *
     * @return the operations
     */
    public SpendLimitsAsync spendLimits() {
        return spendLimits;
    }

    /**
     * The {@code subscriptions} operations.
     *
     * @return the operations
     */
    public SubscriptionsAsync subscriptions() {
        return subscriptions;
    }

    /**
     * The {@code tenant_api} operations.
     *
     * @return the operations
     */
    public TenantApiAsync tenantApi() {
        return tenantApi;
    }

    /**
     * The {@code usage} operations.
     *
     * @return the operations
     */
    public UsageAsync usage() {
        return usage;
    }

    /**
     * The {@code webhooks} operations.
     *
     * @return the operations
     */
    public WebhooksAsync webhooks() {
        return webhooks;
    }

    /** Closes the client shared with {@link #sync()}. */
    @Override
    public void close() {
        sync.close();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code add_ons} operations.
         *
         * @return the operations
         */
        public AddOnsAsync.WithRawResponse addOns() {
            return addOns.withRawResponse();
        }

        /**
         * The {@code adoption} operations.
         *
         * @return the operations
         */
        public AdoptionAsync.WithRawResponse adoption() {
            return adoption.withRawResponse();
        }

        /**
         * The {@code ai} operations.
         *
         * @return the operations
         */
        public AiAsync.WithRawResponse ai() {
            return ai.withRawResponse();
        }

        /**
         * The {@code cancellation_flow} operations.
         *
         * @return the operations
         */
        public CancellationFlowAsync.WithRawResponse cancellationFlow() {
            return cancellationFlow.withRawResponse();
        }

        /**
         * The {@code checkout_sessions} operations.
         *
         * @return the operations
         */
        public CheckoutSessionsAsync.WithRawResponse checkoutSessions() {
            return checkoutSessions.withRawResponse();
        }

        /**
         * The {@code connected_accounts} operations.
         *
         * @return the operations
         */
        public ConnectedAccountsAsync.WithRawResponse connectedAccounts() {
            return connectedAccounts.withRawResponse();
        }

        /**
         * The {@code coupons} operations.
         *
         * @return the operations
         */
        public CouponsAsync.WithRawResponse coupons() {
            return coupons.withRawResponse();
        }

        /**
         * The {@code credit_notes} operations.
         *
         * @return the operations
         */
        public CreditNotesAsync.WithRawResponse creditNotes() {
            return creditNotes.withRawResponse();
        }

        /**
         * The {@code credit_units} operations.
         *
         * @return the operations
         */
        public CreditUnitsAsync.WithRawResponse creditUnits() {
            return creditUnits.withRawResponse();
        }

        /**
         * The {@code credits} operations.
         *
         * @return the operations
         */
        public CreditsAsync.WithRawResponse credits() {
            return credits.withRawResponse();
        }

        /**
         * The {@code custom_property_definitions} operations.
         *
         * @return the operations
         */
        public CustomPropertyDefinitionsAsync.WithRawResponse customPropertyDefinitions() {
            return customPropertyDefinitions.withRawResponse();
        }

        /**
         * The {@code customers} operations.
         *
         * @return the operations
         */
        public CustomersAsync.WithRawResponse customers() {
            return customers.withRawResponse();
        }

        /**
         * The {@code entitlements} operations.
         *
         * @return the operations
         */
        public EntitlementsAsync.WithRawResponse entitlements() {
            return entitlements.withRawResponse();
        }

        /**
         * The {@code events} operations.
         *
         * @return the operations
         */
        public EventsAsync.WithRawResponse events() {
            return events.withRawResponse();
        }

        /**
         * The {@code feature_requests} operations.
         *
         * @return the operations
         */
        public FeatureRequestsAsync.WithRawResponse featureRequests() {
            return featureRequests.withRawResponse();
        }

        /**
         * The {@code features} operations.
         *
         * @return the operations
         */
        public FeaturesAsync.WithRawResponse features() {
            return features.withRawResponse();
        }

        /**
         * The {@code invoices} operations.
         *
         * @return the operations
         */
        public InvoicesAsync.WithRawResponse invoices() {
            return invoices.withRawResponse();
        }

        /**
         * The {@code invoicing_entities} operations.
         *
         * @return the operations
         */
        public InvoicingEntitiesAsync.WithRawResponse invoicingEntities() {
            return invoicingEntities.withRawResponse();
        }

        /**
         * The {@code licenses} operations.
         *
         * @return the operations
         */
        public LicensesAsync.WithRawResponse licenses() {
            return licenses.withRawResponse();
        }

        /**
         * The {@code managed_quantities} operations.
         *
         * @return the operations
         */
        public ManagedQuantitiesAsync.WithRawResponse managedQuantities() {
            return managedQuantities.withRawResponse();
        }

        /**
         * The {@code me} operations.
         *
         * @return the operations
         */
        public MeAsync.WithRawResponse me() {
            return me.withRawResponse();
        }

        /**
         * The {@code metrics} operations.
         *
         * @return the operations
         */
        public MetricsAsync.WithRawResponse metrics() {
            return metrics.withRawResponse();
        }

        /**
         * The {@code oauth_apps} operations.
         *
         * @return the operations
         */
        public OauthAppsAsync.WithRawResponse oauthApps() {
            return oauthApps.withRawResponse();
        }

        /**
         * The {@code offers} operations.
         *
         * @return the operations
         */
        public OffersAsync.WithRawResponse offers() {
            return offers.withRawResponse();
        }

        /**
         * The {@code plans} operations.
         *
         * @return the operations
         */
        public PlansAsync.WithRawResponse plans() {
            return plans.withRawResponse();
        }

        /**
         * The {@code pricing_pages} operations.
         *
         * @return the operations
         */
        public PricingPagesAsync.WithRawResponse pricingPages() {
            return pricingPages.withRawResponse();
        }

        /**
         * The {@code product_families} operations.
         *
         * @return the operations
         */
        public ProductFamiliesAsync.WithRawResponse productFamilies() {
            return productFamilies.withRawResponse();
        }

        /**
         * The {@code products} operations.
         *
         * @return the operations
         */
        public ProductsAsync.WithRawResponse products() {
            return products.withRawResponse();
        }

        /**
         * The {@code quotes} operations.
         *
         * @return the operations
         */
        public QuotesAsync.WithRawResponse quotes() {
            return quotes.withRawResponse();
        }

        /**
         * The {@code rate_cards} operations.
         *
         * @return the operations
         */
        public RateCardsAsync.WithRawResponse rateCards() {
            return rateCards.withRawResponse();
        }

        /**
         * The {@code resource_types} operations.
         *
         * @return the operations
         */
        public ResourceTypesAsync.WithRawResponse resourceTypes() {
            return resourceTypes.withRawResponse();
        }

        /**
         * The {@code resources} operations.
         *
         * @return the operations
         */
        public ResourcesAsync.WithRawResponse resources() {
            return resources.withRawResponse();
        }

        /**
         * The {@code rollouts} operations.
         *
         * @return the operations
         */
        public RolloutsAsync.WithRawResponse rollouts() {
            return rollouts.withRawResponse();
        }

        /**
         * The {@code spend_limits} operations.
         *
         * @return the operations
         */
        public SpendLimitsAsync.WithRawResponse spendLimits() {
            return spendLimits.withRawResponse();
        }

        /**
         * The {@code subscriptions} operations.
         *
         * @return the operations
         */
        public SubscriptionsAsync.WithRawResponse subscriptions() {
            return subscriptions.withRawResponse();
        }

        /**
         * The {@code tenant_api} operations.
         *
         * @return the operations
         */
        public TenantApiAsync.WithRawResponse tenantApi() {
            return tenantApi.withRawResponse();
        }

        /**
         * The {@code usage} operations.
         *
         * @return the operations
         */
        public UsageAsync.WithRawResponse usage() {
            return usage.withRawResponse();
        }

        /**
         * The {@code webhooks} operations.
         *
         * @return the operations
         */
        public WebhooksAsync.WithRawResponse webhooks() {
            return webhooks.withRawResponse();
        }
    }
}
