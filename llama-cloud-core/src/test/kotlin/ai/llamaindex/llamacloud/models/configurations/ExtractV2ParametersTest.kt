// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.models.configurations

import ai.llamaindex.llamacloud.core.JsonValue
import ai.llamaindex.llamacloud.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ExtractV2ParametersTest {

    @Test
    fun create() {
        val extractV2Parameters =
            ExtractV2Parameters.builder()
                .dataSchema(
                    ExtractV2Parameters.DataSchema.builder()
                        .putAdditionalProperty("foo", JsonValue.from(mapOf("foo" to "bar")))
                        .build()
                )
                .advancedCitations(false)
                .citeSources(true)
                .confidenceScores(true)
                .disableCache(true)
                .effort(ExtractV2Parameters.Effort.MAX)
                .extractionTarget(ExtractV2Parameters.ExtractionTarget.PER_DOC)
                .maxCreditsPerPage(300L)
                .maxPages(10L)
                .parseConfigId("cfg-11111111-2222-3333-4444-555555555555")
                .parseTier(ExtractV2Parameters.ParseTier.FAST)
                .addSheetName("Sheet 1")
                .addSheetName("Q4 Summary")
                .spreadsheetMode(true)
                .systemPrompt(
                    "Extract all monetary values in USD. If a currency is not specified, assume USD."
                )
                .targetPages("1,3,5-7")
                .tier(ExtractV2Parameters.Tier.COST_EFFECTIVE)
                .version("latest")
                .build()

        assertThat(extractV2Parameters.dataSchema())
            .isEqualTo(
                ExtractV2Parameters.DataSchema.builder()
                    .putAdditionalProperty("foo", JsonValue.from(mapOf("foo" to "bar")))
                    .build()
            )
        assertThat(extractV2Parameters.advancedCitations()).contains(false)
        assertThat(extractV2Parameters.citeSources()).contains(true)
        assertThat(extractV2Parameters.confidenceScores()).contains(true)
        assertThat(extractV2Parameters.disableCache()).contains(true)
        assertThat(extractV2Parameters.effort()).contains(ExtractV2Parameters.Effort.MAX)
        assertThat(extractV2Parameters.extractionTarget())
            .contains(ExtractV2Parameters.ExtractionTarget.PER_DOC)
        assertThat(extractV2Parameters.maxCreditsPerPage()).contains(300L)
        assertThat(extractV2Parameters.maxPages()).contains(10L)
        assertThat(extractV2Parameters.parseConfigId())
            .contains("cfg-11111111-2222-3333-4444-555555555555")
        assertThat(extractV2Parameters.parseTier()).contains(ExtractV2Parameters.ParseTier.FAST)
        assertThat(extractV2Parameters.sheetNames().getOrNull())
            .containsExactly("Sheet 1", "Q4 Summary")
        assertThat(extractV2Parameters.spreadsheetMode()).contains(true)
        assertThat(extractV2Parameters.systemPrompt())
            .contains(
                "Extract all monetary values in USD. If a currency is not specified, assume USD."
            )
        assertThat(extractV2Parameters.targetPages()).contains("1,3,5-7")
        assertThat(extractV2Parameters.tier()).contains(ExtractV2Parameters.Tier.COST_EFFECTIVE)
        assertThat(extractV2Parameters.version()).contains("latest")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val extractV2Parameters =
            ExtractV2Parameters.builder()
                .dataSchema(
                    ExtractV2Parameters.DataSchema.builder()
                        .putAdditionalProperty("foo", JsonValue.from(mapOf("foo" to "bar")))
                        .build()
                )
                .advancedCitations(false)
                .citeSources(true)
                .confidenceScores(true)
                .disableCache(true)
                .effort(ExtractV2Parameters.Effort.MAX)
                .extractionTarget(ExtractV2Parameters.ExtractionTarget.PER_DOC)
                .maxCreditsPerPage(300L)
                .maxPages(10L)
                .parseConfigId("cfg-11111111-2222-3333-4444-555555555555")
                .parseTier(ExtractV2Parameters.ParseTier.FAST)
                .addSheetName("Sheet 1")
                .addSheetName("Q4 Summary")
                .spreadsheetMode(true)
                .systemPrompt(
                    "Extract all monetary values in USD. If a currency is not specified, assume USD."
                )
                .targetPages("1,3,5-7")
                .tier(ExtractV2Parameters.Tier.COST_EFFECTIVE)
                .version("latest")
                .build()

        val roundtrippedExtractV2Parameters =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(extractV2Parameters),
                jacksonTypeRef<ExtractV2Parameters>(),
            )

        assertThat(roundtrippedExtractV2Parameters).isEqualTo(extractV2Parameters)
    }
}
