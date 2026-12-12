package com.thalzeronlabs.billing

import com.android.billingclient.api.BillingClient.BillingResponseCode

/** Maps a Google Play Billing response code to the library's status. */
@Suppress("DEPRECATION")
internal fun billingStatusOf(responseCode: Int): BillingStatus = when (responseCode) {
    BillingResponseCode.OK -> BillingStatus.OK
    BillingResponseCode.USER_CANCELED -> BillingStatus.USER_CANCELED
    BillingResponseCode.ITEM_ALREADY_OWNED -> BillingStatus.ITEM_ALREADY_OWNED
    BillingResponseCode.ITEM_NOT_OWNED -> BillingStatus.ITEM_NOT_OWNED
    BillingResponseCode.ITEM_UNAVAILABLE -> BillingStatus.ITEM_UNAVAILABLE
    BillingResponseCode.SERVICE_UNAVAILABLE -> BillingStatus.SERVICE_UNAVAILABLE
    BillingResponseCode.SERVICE_DISCONNECTED -> BillingStatus.SERVICE_DISCONNECTED
    BillingResponseCode.BILLING_UNAVAILABLE -> BillingStatus.BILLING_UNAVAILABLE
    BillingResponseCode.NETWORK_ERROR -> BillingStatus.NETWORK_ERROR
    BillingResponseCode.DEVELOPER_ERROR -> BillingStatus.DEVELOPER_ERROR
    BillingResponseCode.FEATURE_NOT_SUPPORTED -> BillingStatus.FEATURE_NOT_SUPPORTED
    BillingResponseCode.ERROR, BillingResponseCode.SERVICE_TIMEOUT -> BillingStatus.ERROR
    else -> BillingStatus.ERROR
}
