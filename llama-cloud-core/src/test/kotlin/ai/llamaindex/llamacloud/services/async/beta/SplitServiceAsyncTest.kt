// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.services.async.beta

import ai.llamaindex.llamacloud.client.okhttp.LlamaCloudOkHttpClientAsync
import ai.llamaindex.llamacloud.models.beta.split.SplitCategory
import ai.llamaindex.llamacloud.models.beta.split.SplitCreateParams
import ai.llamaindex.llamacloud.models.beta.split.SplitDocumentInput
import ai.llamaindex.llamacloud.models.beta.split.SplitGetParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class SplitServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = LlamaCloudOkHttpClientAsync.builder().apiKey("My API Key").build()
        val splitServiceAsync = client.beta().split()

        val splitFuture =
            splitServiceAsync.create(
                SplitCreateParams.builder()
                    .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .projectId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .documentInput(SplitDocumentInput.builder().type("type").value("value").build())
                    .configuration(
                        SplitCreateParams.Configuration.builder()
                            .addCategory(SplitCategory.builder().name("x").description("x").build())
                            .disableCache(true)
                            .splittingStrategy(
                                SplitCreateParams.Configuration.SplittingStrategy.builder()
                                    .allowUncategorized(
                                        SplitCreateParams.Configuration.SplittingStrategy
                                            .AllowUncategorized
                                            .FORBID
                                    )
                                    .customInstructions(
                                        "Start a new segment at every signature page."
                                    )
                                    .minPagesPerSplit(1L)
                                    .segmentBoundary(
                                        SplitCreateParams.Configuration.SplittingStrategy
                                            .SegmentBoundary
                                            .CATEGORY
                                    )
                                    .build()
                            )
                            .version("latest")
                            .build()
                    )
                    .configurationId("configuration_id")
                    .build()
            )

        val split = splitFuture.get()
        split.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = LlamaCloudOkHttpClientAsync.builder().apiKey("My API Key").build()
        val splitServiceAsync = client.beta().split()

        val pageFuture = splitServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun get() {
        val client = LlamaCloudOkHttpClientAsync.builder().apiKey("My API Key").build()
        val splitServiceAsync = client.beta().split()

        val splitFuture =
            splitServiceAsync.get(
                SplitGetParams.builder()
                    .splitJobId("split_job_id")
                    .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .projectId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        val split = splitFuture.get()
        split.validate()
    }
}
