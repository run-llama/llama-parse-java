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

internal class SplitListResponseTest {

    @Test
    fun create() {
        val splitListResponse =
            SplitListResponse.builder()
                .id("id")
                .addCategory(SplitCategory.builder().name("x").description("x").build())
                .documentInputType(SplitListResponse.DocumentInputType.FILE_ID)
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
                    SplitListResponse.SplittingStrategy.builder()
                        .allowUncategorized(
                            SplitListResponse.SplittingStrategy.AllowUncategorized.FORBID
                        )
                        .customInstructions("Start a new segment at every signature page.")
                        .minPagesPerSplit(1L)
                        .segmentBoundary(
                            SplitListResponse.SplittingStrategy.SegmentBoundary.CATEGORY
                        )
                        .build()
                )
                .targetPages("target_pages")
                .transactionId("transaction_id")
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .addWarning(
                    SplitListResponse.Warning.builder()
                        .addCategoryName("string")
                        .code(SplitListResponse.Warning.Code.CATCH_ALL_CATEGORY)
                        .message("message")
                        .build()
                )
                .build()

        assertThat(splitListResponse.id()).isEqualTo("id")
        assertThat(splitListResponse.categories())
            .containsExactly(SplitCategory.builder().name("x").description("x").build())
        assertThat(splitListResponse.documentInputType())
            .isEqualTo(SplitListResponse.DocumentInputType.FILE_ID)
        assertThat(splitListResponse.fileInput())
            .isEqualTo("dfl-aaaaaaaa-bbbb-cccc-dddd-eeeeeeeeeeee")
        assertThat(splitListResponse.projectId()).isEqualTo("project_id")
        assertThat(splitListResponse.status()).isEqualTo("status")
        assertThat(splitListResponse.userId()).isEqualTo("user_id")
        assertThat(splitListResponse.version()).isEqualTo("1.1.0")
        assertThat(splitListResponse.configurationId()).contains("configuration_id")
        assertThat(splitListResponse.createdAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(splitListResponse.errorMessage()).contains("error_message")
        assertThat(splitListResponse.parseConfigId()).contains("parse_config_id")
        assertThat(splitListResponse.parseTier()).contains("parse_tier")
        assertThat(splitListResponse.result())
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
        assertThat(splitListResponse.splittingStrategy())
            .contains(
                SplitListResponse.SplittingStrategy.builder()
                    .allowUncategorized(
                        SplitListResponse.SplittingStrategy.AllowUncategorized.FORBID
                    )
                    .customInstructions("Start a new segment at every signature page.")
                    .minPagesPerSplit(1L)
                    .segmentBoundary(SplitListResponse.SplittingStrategy.SegmentBoundary.CATEGORY)
                    .build()
            )
        assertThat(splitListResponse.targetPages()).contains("target_pages")
        assertThat(splitListResponse.transactionId()).contains("transaction_id")
        assertThat(splitListResponse.updatedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(splitListResponse.warnings().getOrNull())
            .containsExactly(
                SplitListResponse.Warning.builder()
                    .addCategoryName("string")
                    .code(SplitListResponse.Warning.Code.CATCH_ALL_CATEGORY)
                    .message("message")
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val splitListResponse =
            SplitListResponse.builder()
                .id("id")
                .addCategory(SplitCategory.builder().name("x").description("x").build())
                .documentInputType(SplitListResponse.DocumentInputType.FILE_ID)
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
                    SplitListResponse.SplittingStrategy.builder()
                        .allowUncategorized(
                            SplitListResponse.SplittingStrategy.AllowUncategorized.FORBID
                        )
                        .customInstructions("Start a new segment at every signature page.")
                        .minPagesPerSplit(1L)
                        .segmentBoundary(
                            SplitListResponse.SplittingStrategy.SegmentBoundary.CATEGORY
                        )
                        .build()
                )
                .targetPages("target_pages")
                .transactionId("transaction_id")
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .addWarning(
                    SplitListResponse.Warning.builder()
                        .addCategoryName("string")
                        .code(SplitListResponse.Warning.Code.CATCH_ALL_CATEGORY)
                        .message("message")
                        .build()
                )
                .build()

        val roundtrippedSplitListResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(splitListResponse),
                jacksonTypeRef<SplitListResponse>(),
            )

        assertThat(roundtrippedSplitListResponse).isEqualTo(splitListResponse)
    }
}
