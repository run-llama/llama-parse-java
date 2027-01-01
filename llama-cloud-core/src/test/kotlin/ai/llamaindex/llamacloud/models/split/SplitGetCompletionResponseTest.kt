// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.models.split

import ai.llamaindex.llamacloud.core.jsonMapper
import ai.llamaindex.llamacloud.models.beta.split.SplitCategory
import ai.llamaindex.llamacloud.models.beta.split.SplitResultResponse
import ai.llamaindex.llamacloud.models.beta.split.SplitSegmentResponse
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SplitGetCompletionResponseTest {

    @Test
    fun create() {
        val splitGetCompletionResponse =
            SplitGetCompletionResponse.builder()
                .id("id")
                .addCategory(SplitCategory.builder().name("x").description("x").build())
                .documentInputType(SplitGetCompletionResponse.DocumentInputType.FILE_ID)
                .fileInput("dfl-aaaaaaaa-bbbb-cccc-dddd-eeeeeeeeeeee")
                .projectId("project_id")
                .status("status")
                .userId("user_id")
                .version("1.1.0")
                .configurationId("configuration_id")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .errorMessage("error_message")
                .parseConfigId("parse_config_id")
                .parseTier("parse_tier")
                .result(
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
                )
                .splittingStrategy(
                    SplitGetCompletionResponse.SplittingStrategy.builder()
                        .allowUncategorized(
                            SplitGetCompletionResponse.SplittingStrategy.AllowUncategorized.FORBID
                        )
                        .customInstructions("Start a new segment at every signature page.")
                        .minPagesPerSplit(1L)
                        .segmentBoundary(
                            SplitGetCompletionResponse.SplittingStrategy.SegmentBoundary.CATEGORY
                        )
                        .build()
                )
                .targetPages("target_pages")
                .transactionId("transaction_id")
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .addWarning(
                    SplitGetCompletionResponse.Warning.builder()
                        .addCategoryName("string")
                        .code(SplitGetCompletionResponse.Warning.Code.CATCH_ALL_CATEGORY)
                        .message("message")
                        .build()
                )
                .build()

        assertThat(splitGetCompletionResponse.id()).isEqualTo("id")
        assertThat(splitGetCompletionResponse.categories())
            .containsExactly(SplitCategory.builder().name("x").description("x").build())
        assertThat(splitGetCompletionResponse.documentInputType())
            .isEqualTo(SplitGetCompletionResponse.DocumentInputType.FILE_ID)
        assertThat(splitGetCompletionResponse.fileInput())
            .isEqualTo("dfl-aaaaaaaa-bbbb-cccc-dddd-eeeeeeeeeeee")
        assertThat(splitGetCompletionResponse.projectId()).isEqualTo("project_id")
        assertThat(splitGetCompletionResponse.status()).isEqualTo("status")
        assertThat(splitGetCompletionResponse.userId()).isEqualTo("user_id")
        assertThat(splitGetCompletionResponse.version()).isEqualTo("1.1.0")
        assertThat(splitGetCompletionResponse.configurationId()).contains("configuration_id")
        assertThat(splitGetCompletionResponse.createdAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(splitGetCompletionResponse.errorMessage()).contains("error_message")
        assertThat(splitGetCompletionResponse.parseConfigId()).contains("parse_config_id")
        assertThat(splitGetCompletionResponse.parseTier()).contains("parse_tier")
        assertThat(splitGetCompletionResponse.result())
            .contains(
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
            )
        assertThat(splitGetCompletionResponse.splittingStrategy())
            .contains(
                SplitGetCompletionResponse.SplittingStrategy.builder()
                    .allowUncategorized(
                        SplitGetCompletionResponse.SplittingStrategy.AllowUncategorized.FORBID
                    )
                    .customInstructions("Start a new segment at every signature page.")
                    .minPagesPerSplit(1L)
                    .segmentBoundary(
                        SplitGetCompletionResponse.SplittingStrategy.SegmentBoundary.CATEGORY
                    )
                    .build()
            )
        assertThat(splitGetCompletionResponse.targetPages()).contains("target_pages")
        assertThat(splitGetCompletionResponse.transactionId()).contains("transaction_id")
        assertThat(splitGetCompletionResponse.updatedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(splitGetCompletionResponse.warnings().getOrNull())
            .containsExactly(
                SplitGetCompletionResponse.Warning.builder()
                    .addCategoryName("string")
                    .code(SplitGetCompletionResponse.Warning.Code.CATCH_ALL_CATEGORY)
                    .message("message")
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val splitGetCompletionResponse =
            SplitGetCompletionResponse.builder()
                .id("id")
                .addCategory(SplitCategory.builder().name("x").description("x").build())
                .documentInputType(SplitGetCompletionResponse.DocumentInputType.FILE_ID)
                .fileInput("dfl-aaaaaaaa-bbbb-cccc-dddd-eeeeeeeeeeee")
                .projectId("project_id")
                .status("status")
                .userId("user_id")
                .version("1.1.0")
                .configurationId("configuration_id")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .errorMessage("error_message")
                .parseConfigId("parse_config_id")
                .parseTier("parse_tier")
                .result(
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
                )
                .splittingStrategy(
                    SplitGetCompletionResponse.SplittingStrategy.builder()
                        .allowUncategorized(
                            SplitGetCompletionResponse.SplittingStrategy.AllowUncategorized.FORBID
                        )
                        .customInstructions("Start a new segment at every signature page.")
                        .minPagesPerSplit(1L)
                        .segmentBoundary(
                            SplitGetCompletionResponse.SplittingStrategy.SegmentBoundary.CATEGORY
                        )
                        .build()
                )
                .targetPages("target_pages")
                .transactionId("transaction_id")
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .addWarning(
                    SplitGetCompletionResponse.Warning.builder()
                        .addCategoryName("string")
                        .code(SplitGetCompletionResponse.Warning.Code.CATCH_ALL_CATEGORY)
                        .message("message")
                        .build()
                )
                .build()

        val roundtrippedSplitGetCompletionResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(splitGetCompletionResponse),
                jacksonTypeRef<SplitGetCompletionResponse>(),
            )

        assertThat(roundtrippedSplitGetCompletionResponse).isEqualTo(splitGetCompletionResponse)
    }
}
