// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.models.beta.split

import ai.llamaindex.llamacloud.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SplitResultResponseTest {

    @Test
    fun create() {
        val splitResultResponse =
            SplitResultResponse.builder()
                .addSegment(
                    SplitSegmentResponse.builder()
                        .category("category")
                        .confidenceCategory("confidence_category")
                        .addPage(0L)
                        .confidence(0.0)
                        .build()
                )
                .build()

        assertThat(splitResultResponse.segments())
            .containsExactly(
                SplitSegmentResponse.builder()
                    .category("category")
                    .confidenceCategory("confidence_category")
                    .addPage(0L)
                    .confidence(0.0)
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val splitResultResponse =
            SplitResultResponse.builder()
                .addSegment(
                    SplitSegmentResponse.builder()
                        .category("category")
                        .confidenceCategory("confidence_category")
                        .addPage(0L)
                        .confidence(0.0)
                        .build()
                )
                .build()

        val roundtrippedSplitResultResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(splitResultResponse),
                jacksonTypeRef<SplitResultResponse>(),
            )

        assertThat(roundtrippedSplitResultResponse).isEqualTo(splitResultResponse)
    }
}
