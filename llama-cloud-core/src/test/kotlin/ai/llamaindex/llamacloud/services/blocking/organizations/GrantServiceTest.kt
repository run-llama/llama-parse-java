// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.services.blocking.organizations

import ai.llamaindex.llamacloud.client.okhttp.LlamaCloudOkHttpClient
import ai.llamaindex.llamacloud.models.organizations.grants.GrantCreateParams
import ai.llamaindex.llamacloud.models.organizations.grants.GrantDeleteParams
import ai.llamaindex.llamacloud.models.organizations.grants.GrantUpdateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class GrantServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = LlamaCloudOkHttpClient.builder().apiKey("My API Key").build()
        val grantService = client.organizations().grants()

        val grant =
            grantService.create(
                GrantCreateParams.builder()
                    .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .role(GrantCreateParams.Role.VIEWER_V2)
                    .email("teammate@example.com")
                    .projectId("9b1f2c3d-4e5f-4a6b-8c7d-0e1f2a3b4c5d")
                    .userId("user_2abc")
                    .build()
            )

        grant.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client = LlamaCloudOkHttpClient.builder().apiKey("My API Key").build()
        val grantService = client.organizations().grants()

        val grant =
            grantService.update(
                GrantUpdateParams.builder()
                    .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .grantId("grant_id")
                    .role(GrantUpdateParams.Role.ADMIN)
                    .build()
            )

        grant.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = LlamaCloudOkHttpClient.builder().apiKey("My API Key").build()
        val grantService = client.organizations().grants()

        val page = grantService.list("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = LlamaCloudOkHttpClient.builder().apiKey("My API Key").build()
        val grantService = client.organizations().grants()

        grantService.delete(
            GrantDeleteParams.builder()
                .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .grantId("grant_id")
                .build()
        )
    }
}
