// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.models.classify

import ai.llamaindex.llamacloud.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ClassifyCreateResponseTest {

    @Test
    fun create() {
        val classifyCreateResponse =
            ClassifyCreateResponse.builder()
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
                .documentInputType(ClassifyCreateResponse.DocumentInputType.FILE_ID)
                .fileInput("file_input")
                .projectId("project_id")
                .status(ClassifyCreateResponse.Status.CANCELLED)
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
                    ClassifyCreateResponse.Usage.builder()
                        .classifyCredits(3.0)
                        .credits(30.0)
                        .parseCredits(3.0)
                        .build()
                )
                .addWarning(
                    ClassifyCreateResponse.Warning.builder()
                        .code(ClassifyCreateResponse.Warning.Code.CATCH_ALL_RULE)
                        .message("message")
                        .addRuleType("string")
                        .build()
                )
                .build()

        assertThat(classifyCreateResponse.id()).isEqualTo("id")
        assertThat(classifyCreateResponse.configuration())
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
        assertThat(classifyCreateResponse.documentInputType())
            .isEqualTo(ClassifyCreateResponse.DocumentInputType.FILE_ID)
        assertThat(classifyCreateResponse.fileInput()).isEqualTo("file_input")
        assertThat(classifyCreateResponse.projectId()).isEqualTo("project_id")
        assertThat(classifyCreateResponse.status())
            .isEqualTo(ClassifyCreateResponse.Status.CANCELLED)
        assertThat(classifyCreateResponse.userId()).isEqualTo("user_id")
        assertThat(classifyCreateResponse.configurationId()).contains("configuration_id")
        assertThat(classifyCreateResponse.createdAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(classifyCreateResponse.errorMessage()).contains("error_message")
        assertThat(classifyCreateResponse.parseJobId()).contains("parse_job_id")
        assertThat(classifyCreateResponse.result())
            .contains(
                ClassifyResult.builder()
                    .confidence(0.0)
                    .reasoning("reasoning")
                    .type("type")
                    .truncated(true)
                    .build()
            )
        assertThat(classifyCreateResponse.transactionId()).contains("transaction_id")
        assertThat(classifyCreateResponse.updatedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(classifyCreateResponse.usage())
            .contains(
                ClassifyCreateResponse.Usage.builder()
                    .classifyCredits(3.0)
                    .credits(30.0)
                    .parseCredits(3.0)
                    .build()
            )
        assertThat(classifyCreateResponse.warnings().getOrNull())
            .containsExactly(
                ClassifyCreateResponse.Warning.builder()
                    .code(ClassifyCreateResponse.Warning.Code.CATCH_ALL_RULE)
                    .message("message")
                    .addRuleType("string")
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val classifyCreateResponse =
            ClassifyCreateResponse.builder()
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
                .documentInputType(ClassifyCreateResponse.DocumentInputType.FILE_ID)
                .fileInput("file_input")
                .projectId("project_id")
                .status(ClassifyCreateResponse.Status.CANCELLED)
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
                    ClassifyCreateResponse.Usage.builder()
                        .classifyCredits(3.0)
                        .credits(30.0)
                        .parseCredits(3.0)
                        .build()
                )
                .addWarning(
                    ClassifyCreateResponse.Warning.builder()
                        .code(ClassifyCreateResponse.Warning.Code.CATCH_ALL_RULE)
                        .message("message")
                        .addRuleType("string")
                        .build()
                )
                .build()

        val roundtrippedClassifyCreateResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(classifyCreateResponse),
                jacksonTypeRef<ClassifyCreateResponse>(),
            )

        assertThat(roundtrippedClassifyCreateResponse).isEqualTo(classifyCreateResponse)
    }
}
