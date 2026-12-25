// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.services.async

import ai.llamaindex.llamacloud.client.okhttp.LlamaCloudOkHttpClientAsync
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class RoleServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = LlamaCloudOkHttpClientAsync.builder().apiKey("My API Key").build()
        val roleServiceAsync = client.roles()

        val roleDefinitionsFuture = roleServiceAsync.list()

        val roleDefinitions = roleDefinitionsFuture.get()
        roleDefinitions.forEach { it.validate() }
    }
}
