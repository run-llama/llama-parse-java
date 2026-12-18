// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.models.classify

import ai.llamaindex.llamacloud.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ClassifyResultTest {

    @Test
    fun create() {
        val classifyResult =
            ClassifyResult.builder()
                .confidence(0.0)
                .reasoning("reasoning")
                .type("type")
                .truncated(true)
                .build()

        assertThat(classifyResult.confidence()).isEqualTo(0.0)
        assertThat(classifyResult.reasoning()).isEqualTo("reasoning")
        assertThat(classifyResult.type()).contains("type")
        assertThat(classifyResult.truncated()).contains(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val classifyResult =
            ClassifyResult.builder()
                .confidence(0.0)
                .reasoning("reasoning")
                .type("type")
                .truncated(true)
                .build()

        val roundtrippedClassifyResult =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(classifyResult),
                jacksonTypeRef<ClassifyResult>(),
            )

        assertThat(roundtrippedClassifyResult).isEqualTo(classifyResult)
    }
}
