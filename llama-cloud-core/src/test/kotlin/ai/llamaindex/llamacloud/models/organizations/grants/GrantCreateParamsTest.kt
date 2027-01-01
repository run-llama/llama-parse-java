// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.models.organizations.grants

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class GrantCreateParamsTest {

    @Test
    fun create() {
        GrantCreateParams.builder()
            .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .role(GrantCreateParams.Role.VIEWER_V2)
            .email("teammate@example.com")
            .projectId("9b1f2c3d-4e5f-4a6b-8c7d-0e1f2a3b4c5d")
            .userId("user_2abc")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            GrantCreateParams.builder()
                .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .role(GrantCreateParams.Role.VIEWER_V2)
                .build()

        assertThat(params._pathParam(0)).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            GrantCreateParams.builder()
                .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .role(GrantCreateParams.Role.VIEWER_V2)
                .email("teammate@example.com")
                .projectId("9b1f2c3d-4e5f-4a6b-8c7d-0e1f2a3b4c5d")
                .userId("user_2abc")
                .build()

        val body = params._body()

        assertThat(body.role()).isEqualTo(GrantCreateParams.Role.VIEWER_V2)
        assertThat(body.email()).contains("teammate@example.com")
        assertThat(body.projectId()).contains("9b1f2c3d-4e5f-4a6b-8c7d-0e1f2a3b4c5d")
        assertThat(body.userId()).contains("user_2abc")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            GrantCreateParams.builder()
                .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .role(GrantCreateParams.Role.VIEWER_V2)
                .build()

        val body = params._body()

        assertThat(body.role()).isEqualTo(GrantCreateParams.Role.VIEWER_V2)
    }
}
