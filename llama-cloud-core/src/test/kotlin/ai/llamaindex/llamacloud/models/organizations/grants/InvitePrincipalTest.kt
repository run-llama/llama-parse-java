// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.models.organizations.grants

import ai.llamaindex.llamacloud.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class InvitePrincipalTest {

    @Test
    fun create() {
        val invitePrincipal =
            InvitePrincipal.builder().email("email").type(InvitePrincipal.Type.INVITE).build()

        assertThat(invitePrincipal.email()).isEqualTo("email")
        assertThat(invitePrincipal.type()).contains(InvitePrincipal.Type.INVITE)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val invitePrincipal =
            InvitePrincipal.builder().email("email").type(InvitePrincipal.Type.INVITE).build()

        val roundtrippedInvitePrincipal =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(invitePrincipal),
                jacksonTypeRef<InvitePrincipal>(),
            )

        assertThat(roundtrippedInvitePrincipal).isEqualTo(invitePrincipal)
    }
}
