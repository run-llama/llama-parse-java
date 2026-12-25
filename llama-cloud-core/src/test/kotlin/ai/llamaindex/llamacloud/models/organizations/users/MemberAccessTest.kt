// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.models.organizations.users

import ai.llamaindex.llamacloud.core.jsonMapper
import ai.llamaindex.llamacloud.models.organizations.grants.Grant
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MemberAccessTest {

    @Test
    fun create() {
        val memberAccess =
            MemberAccess.builder()
                .addGrant(
                    Grant.builder()
                        .id("id")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .invitePrincipal("email")
                        .role(Grant.Role.ADMIN)
                        .organizationScope("organization_id")
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .userId("user_id")
                .build()

        assertThat(memberAccess.grants())
            .containsExactly(
                Grant.builder()
                    .id("id")
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .invitePrincipal("email")
                    .role(Grant.Role.ADMIN)
                    .organizationScope("organization_id")
                    .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )
        assertThat(memberAccess.userId()).isEqualTo("user_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val memberAccess =
            MemberAccess.builder()
                .addGrant(
                    Grant.builder()
                        .id("id")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .invitePrincipal("email")
                        .role(Grant.Role.ADMIN)
                        .organizationScope("organization_id")
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .userId("user_id")
                .build()

        val roundtrippedMemberAccess =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(memberAccess),
                jacksonTypeRef<MemberAccess>(),
            )

        assertThat(roundtrippedMemberAccess).isEqualTo(memberAccess)
    }
}
