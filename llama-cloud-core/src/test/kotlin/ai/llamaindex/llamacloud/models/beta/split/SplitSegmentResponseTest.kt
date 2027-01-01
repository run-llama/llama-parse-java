// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.models.beta.split

import ai.llamaindex.llamacloud.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SplitSegmentResponseTest {

    @Test
    fun create() {
        val splitSegmentResponse =
            SplitSegmentResponse.builder()
                .category("category")
                .confidenceCategory("confidence_category")
                .addPage(0L)
                .confidence(0.0)
                .build()

        assertThat(splitSegmentResponse.category()).isEqualTo("category")
        assertThat(splitSegmentResponse.confidenceCategory()).isEqualTo("confidence_category")
        assertThat(splitSegmentResponse.pages()).containsExactly(0L)
        assertThat(splitSegmentResponse.confidence()).contains(0.0)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val splitSegmentResponse =
            SplitSegmentResponse.builder()
                .category("category")
                .confidenceCategory("confidence_category")
                .addPage(0L)
                .confidence(0.0)
                .build()

        val roundtrippedSplitSegmentResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(splitSegmentResponse),
                jacksonTypeRef<SplitSegmentResponse>(),
            )

        assertThat(roundtrippedSplitSegmentResponse).isEqualTo(splitSegmentResponse)
    }
}
