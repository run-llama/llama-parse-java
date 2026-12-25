// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.models.organizations.users

import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UserSetAccessParamsTest {

    @Test
    fun create() {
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
    }

    @Test
    fun pathParams() {
        val params =
            UserSetAccessParams.builder()
                .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .userId("user_id")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(params._pathParam(1)).isEqualTo("user_id")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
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

        val body = params._body()

        assertThat(body.organizationRole()).contains(UserSetAccessParams.OrganizationRole.VIEWER_V2)
        assertThat(body.projectRoles().getOrNull())
            .containsExactly(
                UserSetAccessParams.ProjectRole.builder()
                    .projectId("9b1f2c3d-4e5f-4a6b-8c7d-0e1f2a3b4c5d")
                    .role(UserSetAccessParams.ProjectRole.Role.ADMIN)
                    .build()
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            UserSetAccessParams.builder()
                .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .userId("user_id")
                .build()

        val body = params._body()
    }
}
