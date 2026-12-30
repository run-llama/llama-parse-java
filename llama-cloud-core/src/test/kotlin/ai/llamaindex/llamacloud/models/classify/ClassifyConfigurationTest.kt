// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.models.classify

import ai.llamaindex.llamacloud.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ClassifyConfigurationTest {

    @Test
    fun create() {
        val classifyConfiguration =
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

        assertThat(classifyConfiguration.rules())
            .containsExactly(
                ClassifyConfiguration.Rule.builder()
                    .description("contains invoice number, line items, and total amount")
                    .type("invoice")
                    .build()
            )
        assertThat(classifyConfiguration.allowNoMatch())
            .contains(ClassifyConfiguration.AllowNoMatch.FORBID)
        assertThat(classifyConfiguration.disableCache()).contains(true)
        assertThat(classifyConfiguration.mode()).contains(ClassifyConfiguration.Mode.FAST)
        assertThat(classifyConfiguration.parsingConfiguration())
            .contains(
                ClassifyConfiguration.ParsingConfiguration.builder()
                    .lang("en")
                    .maxPages(10L)
                    .targetPages("1,3,5-7")
                    .build()
            )
        assertThat(classifyConfiguration.version()).contains("latest")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val classifyConfiguration =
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

        val roundtrippedClassifyConfiguration =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(classifyConfiguration),
                jacksonTypeRef<ClassifyConfiguration>(),
            )

        assertThat(roundtrippedClassifyConfiguration).isEqualTo(classifyConfiguration)
    }
}
