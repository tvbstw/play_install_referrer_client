package tw.com.tvbs.play_install_referrer_client

import com.android.installreferrer.api.ReferrerDetails
import org.mockito.Mockito.mock
import org.mockito.Mockito.`when`
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class ReferrerDetailsMappingTest {
    @Test
    fun nullBundleMapsToNull() {
        assertNull(ReferrerDetails(null).toResultMap())
    }

    @Test
    fun nullDetailsMapsToNull() {
        val details: ReferrerDetails? = null
        assertNull(details.toResultMap())
    }

    @Test
    fun populatedDetailsMapToSameValues() {
        val details = mock(ReferrerDetails::class.java)
        `when`(details.installReferrer).thenReturn("utm_source=abc")
        `when`(details.referrerClickTimestampSeconds).thenReturn(1L)
        `when`(details.installBeginTimestampSeconds).thenReturn(2L)
        `when`(details.referrerClickTimestampServerSeconds).thenReturn(3L)
        `when`(details.installBeginTimestampServerSeconds).thenReturn(4L)
        `when`(details.installVersion).thenReturn("1.2.2")
        `when`(details.googlePlayInstantParam).thenReturn(true)

        assertEquals(
            mapOf<String, Any?>(
                "installReferrer" to "utm_source=abc",
                "referrerClickTimestampSeconds" to 1L,
                "installBeginTimestampSeconds" to 2L,
                "referrerClickTimestampServerSeconds" to 3L,
                "installBeginTimestampServerSeconds" to 4L,
                "installVersion" to "1.2.2",
                "googlePlayInstantParam" to true
            ),
            details.toResultMap()
        )
    }
}
