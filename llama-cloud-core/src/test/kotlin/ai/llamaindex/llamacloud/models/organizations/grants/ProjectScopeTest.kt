// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.models.organizations.grants

import ai.llamaindex.llamacloud.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ProjectScopeTest {

    @Test
    fun create() {
        val projectScope =
            ProjectScope.builder().projectId("project_id").type(ProjectScope.Type.PROJECT).build()

        assertThat(projectScope.projectId()).isEqualTo("project_id")
        assertThat(projectScope.type()).contains(ProjectScope.Type.PROJECT)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val projectScope =
            ProjectScope.builder().projectId("project_id").type(ProjectScope.Type.PROJECT).build()

        val roundtrippedProjectScope =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(projectScope),
                jacksonTypeRef<ProjectScope>(),
            )

        assertThat(roundtrippedProjectScope).isEqualTo(projectScope)
    }
}
