// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.models.organizations.grants

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class GrantUpdateParamsTest {

    @Test
    fun create() {
        GrantUpdateParams.builder()
            .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .grantId("grant_id")
            .role(GrantUpdateParams.Role.ADMIN)
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            GrantUpdateParams.builder()
                .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .grantId("grant_id")
                .role(GrantUpdateParams.Role.ADMIN)
                .build()

        assertThat(params._pathParam(0)).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(params._pathParam(1)).isEqualTo("grant_id")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            GrantUpdateParams.builder()
                .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .grantId("grant_id")
                .role(GrantUpdateParams.Role.ADMIN)
                .build()

        val body = params._body()

        assertThat(body.role()).isEqualTo(GrantUpdateParams.Role.ADMIN)
    }
}
