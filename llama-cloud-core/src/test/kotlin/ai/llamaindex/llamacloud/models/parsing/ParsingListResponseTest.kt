// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.models.parsing

import ai.llamaindex.llamacloud.core.JsonValue
import ai.llamaindex.llamacloud.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ParsingListResponseTest {

    @Test
    fun create() {
        val parsingListResponse =
            ParsingListResponse.builder()
                .id("pjb-aaaaaaaa-bbbb-cccc-dddd-eeeeeeeeeeee")
                .projectId("prj-aaaaaaaa-bbbb-cccc-dddd-eeeeeeeeeeee")
                .status(ParsingListResponse.Status.CANCELLED)
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .errorCode(ParsingListResponse.ErrorCode.PDF_IS_PROTECTED)
                .errorMessage("error_message")
                .name("Q4 Financial Report")
                .tier("fast")
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .usage(ParsingListResponse.Usage.builder().credits(30.0).build())
                .userMetadata(
                    ParsingListResponse.UserMetadata.builder()
                        .putAdditionalProperty("owner", JsonValue.from("jerry"))
                        .putAdditionalProperty("team", JsonValue.from("research"))
                        .build()
                )
                .build()

        assertThat(parsingListResponse.id()).isEqualTo("pjb-aaaaaaaa-bbbb-cccc-dddd-eeeeeeeeeeee")
        assertThat(parsingListResponse.projectId())
            .isEqualTo("prj-aaaaaaaa-bbbb-cccc-dddd-eeeeeeeeeeee")
        assertThat(parsingListResponse.status()).isEqualTo(ParsingListResponse.Status.CANCELLED)
        assertThat(parsingListResponse.createdAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(parsingListResponse.errorCode())
            .contains(ParsingListResponse.ErrorCode.PDF_IS_PROTECTED)
        assertThat(parsingListResponse.errorMessage()).contains("error_message")
        assertThat(parsingListResponse.name()).contains("Q4 Financial Report")
        assertThat(parsingListResponse.tier()).contains("fast")
        assertThat(parsingListResponse.updatedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(parsingListResponse.usage())
            .contains(ParsingListResponse.Usage.builder().credits(30.0).build())
        assertThat(parsingListResponse.userMetadata())
            .contains(
                ParsingListResponse.UserMetadata.builder()
                    .putAdditionalProperty("owner", JsonValue.from("jerry"))
                    .putAdditionalProperty("team", JsonValue.from("research"))
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val parsingListResponse =
            ParsingListResponse.builder()
                .id("pjb-aaaaaaaa-bbbb-cccc-dddd-eeeeeeeeeeee")
                .projectId("prj-aaaaaaaa-bbbb-cccc-dddd-eeeeeeeeeeee")
                .status(ParsingListResponse.Status.CANCELLED)
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .errorCode(ParsingListResponse.ErrorCode.PDF_IS_PROTECTED)
                .errorMessage("error_message")
                .name("Q4 Financial Report")
                .tier("fast")
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .usage(ParsingListResponse.Usage.builder().credits(30.0).build())
                .userMetadata(
                    ParsingListResponse.UserMetadata.builder()
                        .putAdditionalProperty("owner", JsonValue.from("jerry"))
                        .putAdditionalProperty("team", JsonValue.from("research"))
                        .build()
                )
                .build()

        val roundtrippedParsingListResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(parsingListResponse),
                jacksonTypeRef<ParsingListResponse>(),
            )

        assertThat(roundtrippedParsingListResponse).isEqualTo(parsingListResponse)
    }
}
