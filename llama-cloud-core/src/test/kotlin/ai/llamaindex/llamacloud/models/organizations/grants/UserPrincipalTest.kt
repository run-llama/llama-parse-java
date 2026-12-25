// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.models.organizations.grants

import ai.llamaindex.llamacloud.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UserPrincipalTest {

    @Test
    fun create() {
        val userPrincipal =
            UserPrincipal.builder()
                .userId("user_id")
                .email("email")
                .type(UserPrincipal.Type.USER)
                .build()

        assertThat(userPrincipal.userId()).isEqualTo("user_id")
        assertThat(userPrincipal.email()).contains("email")
        assertThat(userPrincipal.type()).contains(UserPrincipal.Type.USER)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val userPrincipal =
            UserPrincipal.builder()
                .userId("user_id")
                .email("email")
                .type(UserPrincipal.Type.USER)
                .build()

        val roundtrippedUserPrincipal =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(userPrincipal),
                jacksonTypeRef<UserPrincipal>(),
            )

        assertThat(roundtrippedUserPrincipal).isEqualTo(userPrincipal)
    }
}
