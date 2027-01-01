// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.models.organizations.grants

import ai.llamaindex.llamacloud.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class GrantListPageResponseTest {

    @Test
    fun create() {
        val grantListPageResponse =
            GrantListPageResponse.builder()
                .addItem(
                    Grant.builder()
                        .id("id")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .invitePrincipal("email")
                        .role(Grant.Role.ADMIN)
                        .organizationScope("organization_id")
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .nextPageToken("next_page_token")
                .totalSize(0L)
                .build()

        assertThat(grantListPageResponse.items())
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
        assertThat(grantListPageResponse.nextPageToken()).contains("next_page_token")
        assertThat(grantListPageResponse.totalSize()).contains(0L)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val grantListPageResponse =
            GrantListPageResponse.builder()
                .addItem(
                    Grant.builder()
                        .id("id")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .invitePrincipal("email")
                        .role(Grant.Role.ADMIN)
                        .organizationScope("organization_id")
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .nextPageToken("next_page_token")
                .totalSize(0L)
                .build()

        val roundtrippedGrantListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(grantListPageResponse),
                jacksonTypeRef<GrantListPageResponse>(),
            )

        assertThat(roundtrippedGrantListPageResponse).isEqualTo(grantListPageResponse)
    }
}
