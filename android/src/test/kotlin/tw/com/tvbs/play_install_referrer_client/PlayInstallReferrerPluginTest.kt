package tw.com.tvbs.play_install_referrer_client

import com.android.installreferrer.api.InstallReferrerClient
import com.android.installreferrer.api.ReferrerDetails
import io.flutter.plugin.common.MethodChannel.Result
import org.mockito.ArgumentMatchers.anyString
import org.mockito.ArgumentMatchers.isNull
import org.mockito.Mockito.eq
import org.mockito.Mockito.mock
import org.mockito.Mockito.never
import org.mockito.Mockito.verify
import org.mockito.Mockito.`when`
import org.mockito.Mockito.any
import kotlin.test.Test

class PlayInstallReferrerPluginTest {
    private fun resolveWith(details: ReferrerDetails): Result {
        val plugin = PlayInstallReferrerPlugin()
        val client = mock(InstallReferrerClient::class.java)
        `when`(client.installReferrer).thenReturn(details)
        val result = mock(Result::class.java)

        PlayInstallReferrerPlugin::class.java.getDeclaredField("referrerClient").apply {
            isAccessible = true
            set(plugin, client)
        }
        PlayInstallReferrerPlugin::class.java.getDeclaredField("pendingResults").apply {
            isAccessible = true
            @Suppress("UNCHECKED_CAST")
            (get(plugin) as MutableList<Result>).add(result)
        }
        PlayInstallReferrerPlugin::class.java
            .getDeclaredMethod("handleOnInstallReferrerSetupFinished", Int::class.javaPrimitiveType)
            .apply { isAccessible = true }
            .invoke(plugin, InstallReferrerClient.InstallReferrerResponse.OK)
        return result
    }

    @Test
    fun emptyBundleCompletesPendingResultWithError() {
        val result = resolveWith(ReferrerDetails(null))

        verify(result).error(eq("EMPTY_REFERRER_DETAILS"), anyString(), isNull())
        verify(result, never()).success(any())
    }
}
