// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.services.async.organizations

import ai.llamaindex.llamacloud.client.okhttp.LlamaCloudOkHttpClientAsync
import ai.llamaindex.llamacloud.models.organizations.users.UserSetAccessParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class UserServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun setAccess() {
        val client = LlamaCloudOkHttpClientAsync.builder().apiKey("My API Key").build()
        val userServiceAsync = client.organizations().users()

        val memberAccessFuture =
            userServiceAsync.setAccess(
                UserSetAccessParams.builder()
                    .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .userId("user_id")
                    .organizationRole(UserSetAccessParams.OrganizationRole.VIEWER_V2)
                    .addProjectRole(
                        UserSetAccessParams.ProjectRole.builder()
                            .projectId("9b1f2c3d-4e5f-4a6b-8c7d-0e1f2a3b4c5d")
                            .role(UserSetAccessParams.ProjectRole.Role.ADMIN)
                            .build()
                    )
                    .build()
            )

        val memberAccess = memberAccessFuture.get()
        memberAccess.validate()
    }
}
