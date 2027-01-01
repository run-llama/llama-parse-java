// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.models.organizations.grants

import ai.llamaindex.llamacloud.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class GrantTest {

    @Test
    fun create() {
        val grant =
            Grant.builder()
                .id("id")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .invitePrincipal("email")
                .role(Grant.Role.ADMIN)
                .organizationScope("organization_id")
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        assertThat(grant.id()).isEqualTo("id")
        assertThat(grant.createdAt()).isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(grant.principal())
            .isEqualTo(
                Grant.Principal.ofInvite(
                    InvitePrincipal.builder()
                        .email("email")
                        .type(InvitePrincipal.Type.INVITE)
                        .build()
                )
            )
        assertThat(grant.role()).isEqualTo(Grant.Role.ADMIN)
        assertThat(grant.scope())
            .isEqualTo(
                Grant.Scope.ofOrganization(
                    OrganizationScope.builder()
                        .organizationId("organization_id")
                        .type(OrganizationScope.Type.ORGANIZATION)
                        .build()
                )
            )
        assertThat(grant.updatedAt()).isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val grant =
            Grant.builder()
                .id("id")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .invitePrincipal("email")
                .role(Grant.Role.ADMIN)
                .organizationScope("organization_id")
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val roundtrippedGrant =
            jsonMapper.readValue(jsonMapper.writeValueAsString(grant), jacksonTypeRef<Grant>())

        assertThat(roundtrippedGrant).isEqualTo(grant)
    }
}
