// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.models.parsing

import ai.llamaindex.llamacloud.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ParsingGetCompletionParamsTest {

    @Test
    fun create() {
        ParsingGetCompletionParams.builder()
            .jobId("job_id")
            .condition(ParsingGetCompletionParams.Condition.RUNNING)
            .addExpand("string")
            .imageFilenames("image_filenames")
            .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .projectId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .timeoutSeconds(0.0)
            .build()
    }

    @Test
    fun pathParams() {
        val params = ParsingGetCompletionParams.builder().jobId("job_id").build()

        assertThat(params._pathParam(0)).isEqualTo("job_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun queryParams() {
        val params =
            ParsingGetCompletionParams.builder()
                .jobId("job_id")
                .condition(ParsingGetCompletionParams.Condition.RUNNING)
                .addExpand("string")
                .imageFilenames("image_filenames")
                .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .projectId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .timeoutSeconds(0.0)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("condition", "running")
                    .put("expand", "string")
                    .put("image_filenames", "image_filenames")
                    .put("organization_id", "182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .put("project_id", "182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .put("timeout_seconds", "0.0")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = ParsingGetCompletionParams.builder().jobId("job_id").build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
