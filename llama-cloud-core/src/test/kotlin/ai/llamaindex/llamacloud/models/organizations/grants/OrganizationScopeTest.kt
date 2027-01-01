// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.models.organizations.grants

import ai.llamaindex.llamacloud.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class OrganizationScopeTest {

    @Test
    fun create() {
        val organizationScope =
            OrganizationScope.builder()
                .organizationId("organization_id")
                .type(OrganizationScope.Type.ORGANIZATION)
                .build()

        assertThat(organizationScope.organizationId()).isEqualTo("organization_id")
        assertThat(organizationScope.type()).contains(OrganizationScope.Type.ORGANIZATION)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val organizationScope =
            OrganizationScope.builder()
                .organizationId("organization_id")
                .type(OrganizationScope.Type.ORGANIZATION)
                .build()

        val roundtrippedOrganizationScope =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(organizationScope),
                jacksonTypeRef<OrganizationScope>(),
            )

        assertThat(roundtrippedOrganizationScope).isEqualTo(organizationScope)
    }
}
