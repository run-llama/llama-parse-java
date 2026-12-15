// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.services.async

import ai.llamaindex.llamacloud.client.okhttp.LlamaCloudOkHttpClientAsync
import ai.llamaindex.llamacloud.core.JsonValue
import ai.llamaindex.llamacloud.models.extract.ExtractCancelParams
import ai.llamaindex.llamacloud.models.extract.ExtractConfiguration
import ai.llamaindex.llamacloud.models.extract.ExtractCreateParams
import ai.llamaindex.llamacloud.models.extract.ExtractDeleteParams
import ai.llamaindex.llamacloud.models.extract.ExtractGenerateSchemaParams
import ai.llamaindex.llamacloud.models.extract.ExtractGetCompletionParams
import ai.llamaindex.llamacloud.models.extract.ExtractGetParams
import ai.llamaindex.llamacloud.models.extract.ExtractV2JobCreate
import ai.llamaindex.llamacloud.models.extract.ExtractV2SchemaGenerateRequest
import ai.llamaindex.llamacloud.models.extract.ExtractV2SchemaValidateRequest
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class ExtractServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = LlamaCloudOkHttpClientAsync.builder().apiKey("My API Key").build()
        val extractServiceAsync = client.extract()

        val extractV2JobFuture =
            extractServiceAsync.create(
                ExtractCreateParams.builder()
                    .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .projectId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .extractV2JobCreate(
                        ExtractV2JobCreate.builder()
                            .fileInput("dfl-aaaaaaaa-bbbb-cccc-dddd-eeeeeeeeeeee")
                            .configuration(
                                ExtractConfiguration.builder()
                                    .dataSchema(
                                        ExtractConfiguration.DataSchema.builder()
                                            .putAdditionalProperty(
                                                "properties",
                                                JsonValue.from(
                                                    mapOf(
                                                        "total_amount" to "bar",
                                                        "vendor_name" to "bar",
                                                    )
                                                ),
                                            )
                                            .putAdditionalProperty(
                                                "required",
                                                JsonValue.from(
                                                    listOf("total_amount", "vendor_name")
                                                ),
                                            )
                                            .putAdditionalProperty("type", JsonValue.from("object"))
                                            .build()
                                    )
                                    .advancedCitations(false)
                                    .citeSources(true)
                                    .confidenceScores(true)
                                    .disableCache(true)
                                    .effort(ExtractConfiguration.Effort.MAX)
                                    .extractionTarget(ExtractConfiguration.ExtractionTarget.PER_DOC)
                                    .maxCreditsPerPage(300L)
                                    .maxPages(10L)
                                    .parseConfigId("cfg-11111111-2222-3333-4444-555555555555")
                                    .parseTier(ExtractConfiguration.ParseTier.FAST)
                                    .addSheetName("Sheet 1")
                                    .addSheetName("Q4 Summary")
                                    .spreadsheetMode(true)
                                    .systemPrompt(
                                        "Extract all monetary values in USD. If a currency is not specified, assume USD."
                                    )
                                    .targetPages("1,3,5-7")
                                    .tier(ExtractConfiguration.Tier.COST_EFFECTIVE)
                                    .version("latest")
                                    .build()
                            )
                            .configurationId("cfg-11111111-2222-3333-4444-555555555555")
                            .addWebhookConfigurationId("whc-...")
                            .addWebhookConfigurationId("whc-...")
                            .addWebhookConfiguration(
                                ExtractV2JobCreate.WebhookConfiguration.builder()
                                    .addWebhookEvent(
                                        ExtractV2JobCreate.WebhookConfiguration.WebhookEvent
                                            .PARSE_SUCCESS
                                    )
                                    .addWebhookEvent(
                                        ExtractV2JobCreate.WebhookConfiguration.WebhookEvent
                                            .PARSE_ERROR
                                    )
                                    .webhookHeaders(
                                        ExtractV2JobCreate.WebhookConfiguration.WebhookHeaders
                                            .builder()
                                            .putAdditionalProperty(
                                                "Authorization",
                                                JsonValue.from("Bearer sk-..."),
                                            )
                                            .build()
                                    )
                                    .webhookOutputFormat("json")
                                    .webhookSigningSecret("whsec_...")
                                    .webhookUrl("https://example.com/webhooks/llamacloud")
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )

        val extractV2Job = extractV2JobFuture.get()
        extractV2Job.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = LlamaCloudOkHttpClientAsync.builder().apiKey("My API Key").build()
        val extractServiceAsync = client.extract()

        val pageFuture = extractServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = LlamaCloudOkHttpClientAsync.builder().apiKey("My API Key").build()
        val extractServiceAsync = client.extract()

        val extractFuture =
            extractServiceAsync.delete(
                ExtractDeleteParams.builder()
                    .jobId("job_id")
                    .force(true)
                    .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .projectId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        val extract = extractFuture.get()
        extract.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun cancel() {
        val client = LlamaCloudOkHttpClientAsync.builder().apiKey("My API Key").build()
        val extractServiceAsync = client.extract()

        val extractV2JobFuture =
            extractServiceAsync.cancel(
                ExtractCancelParams.builder()
                    .jobId("job_id")
                    .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .projectId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        val extractV2Job = extractV2JobFuture.get()
        extractV2Job.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun generateSchema() {
        val client = LlamaCloudOkHttpClientAsync.builder().apiKey("My API Key").build()
        val extractServiceAsync = client.extract()

        val configurationCreateFuture =
            extractServiceAsync.generateSchema(
                ExtractGenerateSchemaParams.builder()
                    .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .projectId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .extractV2SchemaGenerateRequest(
                        ExtractV2SchemaGenerateRequest.builder()
                            .dataSchema(
                                ExtractV2SchemaGenerateRequest.DataSchema.builder()
                                    .putAdditionalProperty(
                                        "foo",
                                        JsonValue.from(mapOf("foo" to "bar")),
                                    )
                                    .build()
                            )
                            .fileId("dfl-aaaaaaaa-bbbb-cccc-dddd-eeeeeeeeeeee")
                            .name("invoice_extraction")
                            .prompt(
                                "Extract vendor name, invoice number, date, line items with descriptions and amounts, and total amount from invoices."
                            )
                            .build()
                    )
                    .build()
            )

        val configurationCreate = configurationCreateFuture.get()
        configurationCreate.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun get() {
        val client = LlamaCloudOkHttpClientAsync.builder().apiKey("My API Key").build()
        val extractServiceAsync = client.extract()

        val extractV2JobFuture =
            extractServiceAsync.get(
                ExtractGetParams.builder()
                    .jobId("job_id")
                    .addExpand("string")
                    .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .projectId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        val extractV2Job = extractV2JobFuture.get()
        extractV2Job.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun getCompletion() {
        val client = LlamaCloudOkHttpClientAsync.builder().apiKey("My API Key").build()
        val extractServiceAsync = client.extract()

        val extractV2JobFuture =
            extractServiceAsync.getCompletion(
                ExtractGetCompletionParams.builder()
                    .jobId("job_id")
                    .condition(ExtractGetCompletionParams.Condition.RUNNING)
                    .addExpand("string")
                    .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .projectId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .timeoutSeconds(0.0)
                    .build()
            )

        val extractV2Job = extractV2JobFuture.get()
        extractV2Job.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun validateSchema() {
        val client = LlamaCloudOkHttpClientAsync.builder().apiKey("My API Key").build()
        val extractServiceAsync = client.extract()

        val extractV2SchemaValidateResponseFuture =
            extractServiceAsync.validateSchema(
                ExtractV2SchemaValidateRequest.builder()
                    .dataSchema(
                        ExtractV2SchemaValidateRequest.DataSchema.builder()
                            .putAdditionalProperty(
                                "properties",
                                JsonValue.from(
                                    mapOf(
                                        "invoice_number" to "bar",
                                        "line_items" to "bar",
                                        "total_amount" to "bar",
                                        "vendor_name" to "bar",
                                    )
                                ),
                            )
                            .putAdditionalProperty(
                                "required",
                                JsonValue.from(
                                    listOf("invoice_number", "total_amount", "vendor_name")
                                ),
                            )
                            .putAdditionalProperty("type", JsonValue.from("object"))
                            .build()
                    )
                    .build()
            )

        val extractV2SchemaValidateResponse = extractV2SchemaValidateResponseFuture.get()
        extractV2SchemaValidateResponse.validate()
    }
}
