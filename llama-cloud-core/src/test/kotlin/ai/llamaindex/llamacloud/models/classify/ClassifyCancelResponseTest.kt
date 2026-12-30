// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.models.classify

import ai.llamaindex.llamacloud.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ClassifyCancelResponseTest {

    @Test
    fun create() {
        val classifyCancelResponse =
            ClassifyCancelResponse.builder()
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
                .documentInputType(ClassifyCancelResponse.DocumentInputType.FILE_ID)
                .fileInput("file_input")
                .projectId("project_id")
                .status(ClassifyCancelResponse.Status.CANCELLED)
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
                    ClassifyCancelResponse.Usage.builder()
                        .classifyCredits(3.0)
                        .credits(30.0)
                        .parseCredits(3.0)
                        .build()
                )
                .addWarning(
                    ClassifyCancelResponse.Warning.builder()
                        .code(ClassifyCancelResponse.Warning.Code.CATCH_ALL_RULE)
                        .message("message")
                        .addRuleType("string")
                        .build()
                )
                .build()

        assertThat(classifyCancelResponse.id()).isEqualTo("id")
        assertThat(classifyCancelResponse.configuration())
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
        assertThat(classifyCancelResponse.documentInputType())
            .isEqualTo(ClassifyCancelResponse.DocumentInputType.FILE_ID)
        assertThat(classifyCancelResponse.fileInput()).isEqualTo("file_input")
        assertThat(classifyCancelResponse.projectId()).isEqualTo("project_id")
        assertThat(classifyCancelResponse.status())
            .isEqualTo(ClassifyCancelResponse.Status.CANCELLED)
        assertThat(classifyCancelResponse.userId()).isEqualTo("user_id")
        assertThat(classifyCancelResponse.configurationId()).contains("configuration_id")
        assertThat(classifyCancelResponse.createdAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(classifyCancelResponse.errorMessage()).contains("error_message")
        assertThat(classifyCancelResponse.parseJobId()).contains("parse_job_id")
        assertThat(classifyCancelResponse.result())
            .contains(
                ClassifyResult.builder()
                    .confidence(0.0)
                    .reasoning("reasoning")
                    .type("type")
                    .truncated(true)
                    .build()
            )
        assertThat(classifyCancelResponse.transactionId()).contains("transaction_id")
        assertThat(classifyCancelResponse.updatedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(classifyCancelResponse.usage())
            .contains(
                ClassifyCancelResponse.Usage.builder()
                    .classifyCredits(3.0)
                    .credits(30.0)
                    .parseCredits(3.0)
                    .build()
            )
        assertThat(classifyCancelResponse.warnings().getOrNull())
            .containsExactly(
                ClassifyCancelResponse.Warning.builder()
                    .code(ClassifyCancelResponse.Warning.Code.CATCH_ALL_RULE)
                    .message("message")
                    .addRuleType("string")
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val classifyCancelResponse =
            ClassifyCancelResponse.builder()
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
                .documentInputType(ClassifyCancelResponse.DocumentInputType.FILE_ID)
                .fileInput("file_input")
                .projectId("project_id")
                .status(ClassifyCancelResponse.Status.CANCELLED)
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
                    ClassifyCancelResponse.Usage.builder()
                        .classifyCredits(3.0)
                        .credits(30.0)
                        .parseCredits(3.0)
                        .build()
                )
                .addWarning(
                    ClassifyCancelResponse.Warning.builder()
                        .code(ClassifyCancelResponse.Warning.Code.CATCH_ALL_RULE)
                        .message("message")
                        .addRuleType("string")
                        .build()
                )
                .build()

        val roundtrippedClassifyCancelResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(classifyCancelResponse),
                jacksonTypeRef<ClassifyCancelResponse>(),
            )

        assertThat(roundtrippedClassifyCancelResponse).isEqualTo(classifyCancelResponse)
    }
}
