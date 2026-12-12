package com.thalzeronlabs.billing

import com.android.billingclient.api.BillingClient.BillingResponseCode
import org.junit.Assert.assertEquals
import org.junit.Test

class PlayMappingTest {

    @Suppress("DEPRECATION")
    @Test
    fun `every BillingResponseCode maps to the existing BillingStatus`() {
        val expected = mapOf(
            BillingResponseCode.OK to BillingStatus.OK,
            BillingResponseCode.USER_CANCELED to BillingStatus.USER_CANCELED,
            BillingResponseCode.ITEM_ALREADY_OWNED to BillingStatus.ITEM_ALREADY_OWNED,
            BillingResponseCode.ITEM_NOT_OWNED to BillingStatus.ITEM_NOT_OWNED,
            BillingResponseCode.ITEM_UNAVAILABLE to BillingStatus.ITEM_UNAVAILABLE,
            BillingResponseCode.SERVICE_UNAVAILABLE to BillingStatus.SERVICE_UNAVAILABLE,
            BillingResponseCode.SERVICE_DISCONNECTED to BillingStatus.SERVICE_DISCONNECTED,
            BillingResponseCode.BILLING_UNAVAILABLE to BillingStatus.BILLING_UNAVAILABLE,
            BillingResponseCode.NETWORK_ERROR to BillingStatus.NETWORK_ERROR,
            BillingResponseCode.DEVELOPER_ERROR to BillingStatus.DEVELOPER_ERROR,
            BillingResponseCode.FEATURE_NOT_SUPPORTED to BillingStatus.FEATURE_NOT_SUPPORTED,
            BillingResponseCode.ERROR to BillingStatus.ERROR,
            BillingResponseCode.SERVICE_TIMEOUT to BillingStatus.ERROR,
        )

        expected.forEach { (responseCode, status) ->
            assertEquals("responseCode=$responseCode", status, billingStatusOf(responseCode))
        }
    }

    @Test
    fun `unknown response codes map to error`() {
        assertEquals(BillingStatus.ERROR, billingStatusOf(999))
    }
}
