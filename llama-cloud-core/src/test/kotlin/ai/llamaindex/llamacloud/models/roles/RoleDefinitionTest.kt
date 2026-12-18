// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.models.roles

import ai.llamaindex.llamacloud.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RoleDefinitionTest {

    @Test
    fun create() {
        val roleDefinition =
            RoleDefinition.builder()
                .assignable(true)
                .name(RoleDefinition.Name.ADMIN)
                .addPermission(RoleDefinition.Permission.ORG_MEMBER_MANAGE)
                .scopeType(RoleDefinition.ScopeType.ORGANIZATION)
                .build()

        assertThat(roleDefinition.assignable()).isEqualTo(true)
        assertThat(roleDefinition.name()).isEqualTo(RoleDefinition.Name.ADMIN)
        assertThat(roleDefinition.permissions())
            .containsExactly(RoleDefinition.Permission.ORG_MEMBER_MANAGE)
        assertThat(roleDefinition.scopeType()).isEqualTo(RoleDefinition.ScopeType.ORGANIZATION)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val roleDefinition =
            RoleDefinition.builder()
                .assignable(true)
                .name(RoleDefinition.Name.ADMIN)
                .addPermission(RoleDefinition.Permission.ORG_MEMBER_MANAGE)
                .scopeType(RoleDefinition.ScopeType.ORGANIZATION)
                .build()

        val roundtrippedRoleDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(roleDefinition),
                jacksonTypeRef<RoleDefinition>(),
            )

        assertThat(roundtrippedRoleDefinition).isEqualTo(roleDefinition)
    }
}
