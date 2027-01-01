// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.services.async.organizations

import ai.llamaindex.llamacloud.client.okhttp.LlamaCloudOkHttpClientAsync
import ai.llamaindex.llamacloud.models.organizations.grants.GrantCreateParams
import ai.llamaindex.llamacloud.models.organizations.grants.GrantDeleteParams
import ai.llamaindex.llamacloud.models.organizations.grants.GrantUpdateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class GrantServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = LlamaCloudOkHttpClientAsync.builder().apiKey("My API Key").build()
        val grantServiceAsync = client.organizations().grants()

        val grantFuture =
            grantServiceAsync.create(
                GrantCreateParams.builder()
                    .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .role(GrantCreateParams.Role.VIEWER_V2)
                    .email("teammate@example.com")
                    .projectId("9b1f2c3d-4e5f-4a6b-8c7d-0e1f2a3b4c5d")
                    .userId("user_2abc")
                    .build()
            )

        val grant = grantFuture.get()
        grant.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client = LlamaCloudOkHttpClientAsync.builder().apiKey("My API Key").build()
        val grantServiceAsync = client.organizations().grants()

        val grantFuture =
            grantServiceAsync.update(
                GrantUpdateParams.builder()
                    .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .grantId("grant_id")
                    .role(GrantUpdateParams.Role.ADMIN)
                    .build()
            )

        val grant = grantFuture.get()
        grant.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = LlamaCloudOkHttpClientAsync.builder().apiKey("My API Key").build()
        val grantServiceAsync = client.organizations().grants()

        val pageFuture = grantServiceAsync.list("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

        val page = pageFuture.get()
        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = LlamaCloudOkHttpClientAsync.builder().apiKey("My API Key").build()
        val grantServiceAsync = client.organizations().grants()

        val future =
            grantServiceAsync.delete(
                GrantDeleteParams.builder()
                    .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .grantId("grant_id")
                    .build()
            )

        val response = future.get()
    }
}
