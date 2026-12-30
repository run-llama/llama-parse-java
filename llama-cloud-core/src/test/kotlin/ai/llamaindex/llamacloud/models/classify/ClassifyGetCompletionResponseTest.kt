// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.models.classify

import ai.llamaindex.llamacloud.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ClassifyGetCompletionResponseTest {

    @Test
    fun create() {
        val classifyGetCompletionResponse =
            ClassifyGetCompletionResponse.builder()
                .id("id")
                .configuration(
                    ClassifyConfiguration.builder()
                        .addRule(
                            ClassifyConfiguration.Rule.builder()
                                .description(
                                    "contains invoice number, line items, and total amount"
                                )
                                .type("invoice")
                                .build()
                        )
                        .allowNoMatch(ClassifyConfiguration.AllowNoMatch.FORBID)
                        .disableCache(true)
                        .mode(ClassifyConfiguration.Mode.FAST)
                        .parsingConfiguration(
                            ClassifyConfiguration.ParsingConfiguration.builder()
                                .lang("en")
                                .maxPages(10L)
                                .targetPages("1,3,5-7")
                                .build()
                        )
                        .version("latest")
                        .build()
                )
                .documentInputType(ClassifyGetCompletionResponse.DocumentInputType.FILE_ID)
                .fileInput("file_input")
                .projectId("project_id")
                .status(ClassifyGetCompletionResponse.Status.CANCELLED)
                .userId("user_id")
                .configurationId("configuration_id")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .errorMessage("error_message")
                .parseJobId("parse_job_id")
                .result(
                    ClassifyResult.builder()
                        .confidence(0.0)
                        .reasoning("reasoning")
                        .type("type")
                        .truncated(true)
                        .build()
                )
                .transactionId("transaction_id")
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .usage(
                    ClassifyGetCompletionResponse.Usage.builder()
                        .classifyCredits(3.0)
                        .credits(30.0)
                        .parseCredits(3.0)
                        .build()
                )
                .addWarning(
                    ClassifyGetCompletionResponse.Warning.builder()
                        .code(ClassifyGetCompletionResponse.Warning.Code.CATCH_ALL_RULE)
                        .message("message")
                        .addRuleType("string")
                        .build()
                )
                .build()

        assertThat(classifyGetCompletionResponse.id()).isEqualTo("id")
        assertThat(classifyGetCompletionResponse.configuration())
            .isEqualTo(
                ClassifyConfiguration.builder()
                    .addRule(
                        ClassifyConfiguration.Rule.builder()
                            .description("contains invoice number, line items, and total amount")
                            .type("invoice")
                            .build()
                    )
                    .allowNoMatch(ClassifyConfiguration.AllowNoMatch.FORBID)
                    .disableCache(true)
                    .mode(ClassifyConfiguration.Mode.FAST)
                    .parsingConfiguration(
                        ClassifyConfiguration.ParsingConfiguration.builder()
                            .lang("en")
                            .maxPages(10L)
                            .targetPages("1,3,5-7")
                            .build()
                    )
                    .version("latest")
                    .build()
            )
        assertThat(classifyGetCompletionResponse.documentInputType())
            .isEqualTo(ClassifyGetCompletionResponse.DocumentInputType.FILE_ID)
        assertThat(classifyGetCompletionResponse.fileInput()).isEqualTo("file_input")
        assertThat(classifyGetCompletionResponse.projectId()).isEqualTo("project_id")
        assertThat(classifyGetCompletionResponse.status())
            .isEqualTo(ClassifyGetCompletionResponse.Status.CANCELLED)
        assertThat(classifyGetCompletionResponse.userId()).isEqualTo("user_id")
        assertThat(classifyGetCompletionResponse.configurationId()).contains("configuration_id")
        assertThat(classifyGetCompletionResponse.createdAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(classifyGetCompletionResponse.errorMessage()).contains("error_message")
        assertThat(classifyGetCompletionResponse.parseJobId()).contains("parse_job_id")
        assertThat(classifyGetCompletionResponse.result())
            .contains(
                ClassifyResult.builder()
                    .confidence(0.0)
                    .reasoning("reasoning")
                    .type("type")
                    .truncated(true)
                    .build()
            )
        assertThat(classifyGetCompletionResponse.transactionId()).contains("transaction_id")
        assertThat(classifyGetCompletionResponse.updatedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(classifyGetCompletionResponse.usage())
            .contains(
                ClassifyGetCompletionResponse.Usage.builder()
                    .classifyCredits(3.0)
                    .credits(30.0)
                    .parseCredits(3.0)
                    .build()
            )
        assertThat(classifyGetCompletionResponse.warnings().getOrNull())
            .containsExactly(
                ClassifyGetCompletionResponse.Warning.builder()
                    .code(ClassifyGetCompletionResponse.Warning.Code.CATCH_ALL_RULE)
                    .message("message")
                    .addRuleType("string")
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val classifyGetCompletionResponse =
            ClassifyGetCompletionResponse.builder()
                .id("id")
                .configuration(
                    ClassifyConfiguration.builder()
                        .addRule(
                            ClassifyConfiguration.Rule.builder()
                                .description(
                                    "contains invoice number, line items, and total amount"
                                )
                                .type("invoice")
                                .build()
                        )
                        .allowNoMatch(ClassifyConfiguration.AllowNoMatch.FORBID)
                        .disableCache(true)
                        .mode(ClassifyConfiguration.Mode.FAST)
                        .parsingConfiguration(
                            ClassifyConfiguration.ParsingConfiguration.builder()
                                .lang("en")
                                .maxPages(10L)
                                .targetPages("1,3,5-7")
                                .build()
                        )
                        .version("latest")
                        .build()
                )
                .documentInputType(ClassifyGetCompletionResponse.DocumentInputType.FILE_ID)
                .fileInput("file_input")
                .projectId("project_id")
                .status(ClassifyGetCompletionResponse.Status.CANCELLED)
                .userId("user_id")
                .configurationId("configuration_id")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .errorMessage("error_message")
                .parseJobId("parse_job_id")
                .result(
                    ClassifyResult.builder()
                        .confidence(0.0)
                        .reasoning("reasoning")
                        .type("type")
                        .truncated(true)
                        .build()
                )
                .transactionId("transaction_id")
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .usage(
                    ClassifyGetCompletionResponse.Usage.builder()
                        .classifyCredits(3.0)
                        .credits(30.0)
                        .parseCredits(3.0)
                        .build()
                )
                .addWarning(
                    ClassifyGetCompletionResponse.Warning.builder()
                        .code(ClassifyGetCompletionResponse.Warning.Code.CATCH_ALL_RULE)
                        .message("message")
                        .addRuleType("string")
                        .build()
                )
                .build()

        val roundtrippedClassifyGetCompletionResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(classifyGetCompletionResponse),
                jacksonTypeRef<ClassifyGetCompletionResponse>(),
            )

        assertThat(roundtrippedClassifyGetCompletionResponse)
            .isEqualTo(classifyGetCompletionResponse)
    }
}
