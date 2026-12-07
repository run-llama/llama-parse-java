// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.services.async

import ai.llamaindex.llamacloud.core.ClientOptions
import ai.llamaindex.llamacloud.core.RequestOptions
import ai.llamaindex.llamacloud.core.http.HttpResponseFor
import ai.llamaindex.llamacloud.models.configurations.ConfigurationCreate
import ai.llamaindex.llamacloud.models.extract.ExtractCancelParams
import ai.llamaindex.llamacloud.models.extract.ExtractCreateParams
import ai.llamaindex.llamacloud.models.extract.ExtractDeleteParams
import ai.llamaindex.llamacloud.models.extract.ExtractDeleteResponse
import ai.llamaindex.llamacloud.models.extract.ExtractGenerateSchemaParams
import ai.llamaindex.llamacloud.models.extract.ExtractGetCompletionParams
import ai.llamaindex.llamacloud.models.extract.ExtractGetParams
import ai.llamaindex.llamacloud.models.extract.ExtractListPageAsync
import ai.llamaindex.llamacloud.models.extract.ExtractListParams
import ai.llamaindex.llamacloud.models.extract.ExtractV2Job
import ai.llamaindex.llamacloud.models.extract.ExtractV2JobCreate
import ai.llamaindex.llamacloud.models.extract.ExtractV2SchemaGenerateRequest
import ai.llamaindex.llamacloud.models.extract.ExtractV2SchemaValidateRequest
import ai.llamaindex.llamacloud.models.extract.ExtractV2SchemaValidateResponse
import ai.llamaindex.llamacloud.models.extract.ExtractValidateSchemaParams
import ai.llamaindex.llamacloud.services.async.extract.ReviewServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface ExtractServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ExtractServiceAsync

    fun review(): ReviewServiceAsync

    /**
     * Create an extraction job.
     *
     * Extracts structured data from a document using either a saved configuration or an inline JSON
     * Schema.
     *
     * ## Input
     *
     * Provide exactly one of:
     * - `configuration_id` — reference a saved extraction config
     * - `configuration` — inline configuration with a `data_schema`
     *
     * ## Document input
     *
     * Set `file_input` to a file ID (`dfl-...`) or a completed parse job ID (`pjb-...`).
     *
     * The job runs asynchronously. Poll `GET /extract/{job_id}` or register a webhook to monitor
     * completion.
     */
    fun create(params: ExtractCreateParams): CompletableFuture<ExtractV2Job> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: ExtractCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ExtractV2Job>

    /** @see create */
    fun create(
        extractV2JobCreate: ExtractV2JobCreate,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ExtractV2Job> =
        create(
            ExtractCreateParams.builder().extractV2JobCreate(extractV2JobCreate).build(),
            requestOptions,
        )

    /** @see create */
    fun create(extractV2JobCreate: ExtractV2JobCreate): CompletableFuture<ExtractV2Job> =
        create(extractV2JobCreate, RequestOptions.none())

    /**
     * List extraction jobs with optional filtering and pagination.
     *
     * Filter by `configuration_id`, `status`, `file_input`, `review_status`, or creation date
     * range. Results are returned newest-first. `review_status=pending` lists completed jobs
     * waiting for review, unless `status` names another. A review stays pending when its job fails
     * or is cancelled, so pass that `status` to list those. Use `expand=configuration` to include
     * the full configuration used, and `expand=extract_metadata` for per-field metadata.
     */
    fun list(): CompletableFuture<ExtractListPageAsync> = list(ExtractListParams.none())

    /** @see list */
    fun list(
        params: ExtractListParams = ExtractListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ExtractListPageAsync>

    /** @see list */
    fun list(
        params: ExtractListParams = ExtractListParams.none()
    ): CompletableFuture<ExtractListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<ExtractListPageAsync> =
        list(ExtractListParams.none(), requestOptions)

    /**
     * Delete an extraction job and its results. A non-terminal job is refused; cancel it first, or
     * pass force=true to delete a job whose workflow is gone.
     */
    fun delete(jobId: String): CompletableFuture<ExtractDeleteResponse> =
        delete(jobId, ExtractDeleteParams.none())

    /** @see delete */
    fun delete(
        jobId: String,
        params: ExtractDeleteParams = ExtractDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ExtractDeleteResponse> =
        delete(params.toBuilder().jobId(jobId).build(), requestOptions)

    /** @see delete */
    fun delete(
        jobId: String,
        params: ExtractDeleteParams = ExtractDeleteParams.none(),
    ): CompletableFuture<ExtractDeleteResponse> = delete(jobId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: ExtractDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ExtractDeleteResponse>

    /** @see delete */
    fun delete(params: ExtractDeleteParams): CompletableFuture<ExtractDeleteResponse> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        jobId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<ExtractDeleteResponse> =
        delete(jobId, ExtractDeleteParams.none(), requestOptions)

    /**
     * Cancel a running extraction job.
     *
     * Stops processing and marks the job as CANCELLED. Returns the updated job. Jobs already in a
     * terminal state (COMPLETED, FAILED, CANCELLED) cannot be cancelled.
     */
    fun cancel(jobId: String): CompletableFuture<ExtractV2Job> =
        cancel(jobId, ExtractCancelParams.none())

    /** @see cancel */
    fun cancel(
        jobId: String,
        params: ExtractCancelParams = ExtractCancelParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ExtractV2Job> =
        cancel(params.toBuilder().jobId(jobId).build(), requestOptions)

    /** @see cancel */
    fun cancel(
        jobId: String,
        params: ExtractCancelParams = ExtractCancelParams.none(),
    ): CompletableFuture<ExtractV2Job> = cancel(jobId, params, RequestOptions.none())

    /** @see cancel */
    fun cancel(
        params: ExtractCancelParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ExtractV2Job>

    /** @see cancel */
    fun cancel(params: ExtractCancelParams): CompletableFuture<ExtractV2Job> =
        cancel(params, RequestOptions.none())

    /** @see cancel */
    fun cancel(jobId: String, requestOptions: RequestOptions): CompletableFuture<ExtractV2Job> =
        cancel(jobId, ExtractCancelParams.none(), requestOptions)

    /** Generate a JSON schema and return a product configuration request. */
    fun generateSchema(
        params: ExtractGenerateSchemaParams
    ): CompletableFuture<ConfigurationCreate> = generateSchema(params, RequestOptions.none())

    /** @see generateSchema */
    fun generateSchema(
        params: ExtractGenerateSchemaParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ConfigurationCreate>

    /** @see generateSchema */
    fun generateSchema(
        extractV2SchemaGenerateRequest: ExtractV2SchemaGenerateRequest,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ConfigurationCreate> =
        generateSchema(
            ExtractGenerateSchemaParams.builder()
                .extractV2SchemaGenerateRequest(extractV2SchemaGenerateRequest)
                .build(),
            requestOptions,
        )

    /** @see generateSchema */
    fun generateSchema(
        extractV2SchemaGenerateRequest: ExtractV2SchemaGenerateRequest
    ): CompletableFuture<ConfigurationCreate> =
        generateSchema(extractV2SchemaGenerateRequest, RequestOptions.none())

    /**
     * Get a single extraction job by ID.
     *
     * Returns the job status and results when complete. Use `expand=configuration` to include the
     * full configuration used, `expand=extract_metadata` for per-field metadata, and `expand=usage`
     * for credits billed against the job.
     */
    fun get(jobId: String): CompletableFuture<ExtractV2Job> = get(jobId, ExtractGetParams.none())

    /** @see get */
    fun get(
        jobId: String,
        params: ExtractGetParams = ExtractGetParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ExtractV2Job> =
        get(params.toBuilder().jobId(jobId).build(), requestOptions)

    /** @see get */
    fun get(
        jobId: String,
        params: ExtractGetParams = ExtractGetParams.none(),
    ): CompletableFuture<ExtractV2Job> = get(jobId, params, RequestOptions.none())

    /** @see get */
    fun get(
        params: ExtractGetParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ExtractV2Job>

    /** @see get */
    fun get(params: ExtractGetParams): CompletableFuture<ExtractV2Job> =
        get(params, RequestOptions.none())

    /** @see get */
    fun get(jobId: String, requestOptions: RequestOptions): CompletableFuture<ExtractV2Job> =
        get(jobId, ExtractGetParams.none(), requestOptions)

    /**
     * Get an extraction job once it reaches a status (long-polling).
     *
     * The request stays open until the job reaches `condition` or `timeout_seconds` passes, then
     * returns the job as `GET /extract/{job_id}` does, `expand` included. `terminal` (the default)
     * waits for COMPLETED, FAILED or CANCELLED; `running` returns once the job has started or
     * finished.
     *
     * The `X-Wait-Outcome` header says why the request ended: `met` when the job reached the
     * condition, `timeout` when the wait ended before the job got there (send the request again to
     * keep waiting), and `skipped` when the server answered without waiting (pause a second or two
     * before asking again).
     */
    fun getCompletion(jobId: String): CompletableFuture<ExtractV2Job> =
        getCompletion(jobId, ExtractGetCompletionParams.none())

    /** @see getCompletion */
    fun getCompletion(
        jobId: String,
        params: ExtractGetCompletionParams = ExtractGetCompletionParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ExtractV2Job> =
        getCompletion(params.toBuilder().jobId(jobId).build(), requestOptions)

    /** @see getCompletion */
    fun getCompletion(
        jobId: String,
        params: ExtractGetCompletionParams = ExtractGetCompletionParams.none(),
    ): CompletableFuture<ExtractV2Job> = getCompletion(jobId, params, RequestOptions.none())

    /** @see getCompletion */
    fun getCompletion(
        params: ExtractGetCompletionParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ExtractV2Job>

    /** @see getCompletion */
    fun getCompletion(params: ExtractGetCompletionParams): CompletableFuture<ExtractV2Job> =
        getCompletion(params, RequestOptions.none())

    /** @see getCompletion */
    fun getCompletion(
        jobId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<ExtractV2Job> =
        getCompletion(jobId, ExtractGetCompletionParams.none(), requestOptions)

    /** Validate a JSON schema for extraction. */
    fun validateSchema(
        params: ExtractValidateSchemaParams
    ): CompletableFuture<ExtractV2SchemaValidateResponse> =
        validateSchema(params, RequestOptions.none())

    /** @see validateSchema */
    fun validateSchema(
        params: ExtractValidateSchemaParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ExtractV2SchemaValidateResponse>

    /** @see validateSchema */
    fun validateSchema(
        extractV2SchemaValidateRequest: ExtractV2SchemaValidateRequest,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ExtractV2SchemaValidateResponse> =
        validateSchema(
            ExtractValidateSchemaParams.builder()
                .extractV2SchemaValidateRequest(extractV2SchemaValidateRequest)
                .build(),
            requestOptions,
        )

    /** @see validateSchema */
    fun validateSchema(
        extractV2SchemaValidateRequest: ExtractV2SchemaValidateRequest
    ): CompletableFuture<ExtractV2SchemaValidateResponse> =
        validateSchema(extractV2SchemaValidateRequest, RequestOptions.none())

    /**
     * A view of [ExtractServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ExtractServiceAsync.WithRawResponse

        fun review(): ReviewServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/v2/extract`, but is otherwise the same as
         * [ExtractServiceAsync.create].
         */
        fun create(params: ExtractCreateParams): CompletableFuture<HttpResponseFor<ExtractV2Job>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: ExtractCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ExtractV2Job>>

        /** @see create */
        fun create(
            extractV2JobCreate: ExtractV2JobCreate,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ExtractV2Job>> =
            create(
                ExtractCreateParams.builder().extractV2JobCreate(extractV2JobCreate).build(),
                requestOptions,
            )

        /** @see create */
        fun create(
            extractV2JobCreate: ExtractV2JobCreate
        ): CompletableFuture<HttpResponseFor<ExtractV2Job>> =
            create(extractV2JobCreate, RequestOptions.none())

        /**
         * Returns a raw HTTP response for `get /api/v2/extract`, but is otherwise the same as
         * [ExtractServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<ExtractListPageAsync>> =
            list(ExtractListParams.none())

        /** @see list */
        fun list(
            params: ExtractListParams = ExtractListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ExtractListPageAsync>>

        /** @see list */
        fun list(
            params: ExtractListParams = ExtractListParams.none()
        ): CompletableFuture<HttpResponseFor<ExtractListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<ExtractListPageAsync>> =
            list(ExtractListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /api/v2/extract/{job_id}`, but is otherwise the
         * same as [ExtractServiceAsync.delete].
         */
        fun delete(jobId: String): CompletableFuture<HttpResponseFor<ExtractDeleteResponse>> =
            delete(jobId, ExtractDeleteParams.none())

        /** @see delete */
        fun delete(
            jobId: String,
            params: ExtractDeleteParams = ExtractDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ExtractDeleteResponse>> =
            delete(params.toBuilder().jobId(jobId).build(), requestOptions)

        /** @see delete */
        fun delete(
            jobId: String,
            params: ExtractDeleteParams = ExtractDeleteParams.none(),
        ): CompletableFuture<HttpResponseFor<ExtractDeleteResponse>> =
            delete(jobId, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: ExtractDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ExtractDeleteResponse>>

        /** @see delete */
        fun delete(
            params: ExtractDeleteParams
        ): CompletableFuture<HttpResponseFor<ExtractDeleteResponse>> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            jobId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ExtractDeleteResponse>> =
            delete(jobId, ExtractDeleteParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /api/v2/extract/{job_id}/cancel`, but is otherwise
         * the same as [ExtractServiceAsync.cancel].
         */
        fun cancel(jobId: String): CompletableFuture<HttpResponseFor<ExtractV2Job>> =
            cancel(jobId, ExtractCancelParams.none())

        /** @see cancel */
        fun cancel(
            jobId: String,
            params: ExtractCancelParams = ExtractCancelParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ExtractV2Job>> =
            cancel(params.toBuilder().jobId(jobId).build(), requestOptions)

        /** @see cancel */
        fun cancel(
            jobId: String,
            params: ExtractCancelParams = ExtractCancelParams.none(),
        ): CompletableFuture<HttpResponseFor<ExtractV2Job>> =
            cancel(jobId, params, RequestOptions.none())

        /** @see cancel */
        fun cancel(
            params: ExtractCancelParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ExtractV2Job>>

        /** @see cancel */
        fun cancel(params: ExtractCancelParams): CompletableFuture<HttpResponseFor<ExtractV2Job>> =
            cancel(params, RequestOptions.none())

        /** @see cancel */
        fun cancel(
            jobId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ExtractV2Job>> =
            cancel(jobId, ExtractCancelParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /api/v2/extract/schema/generate`, but is otherwise
         * the same as [ExtractServiceAsync.generateSchema].
         */
        fun generateSchema(
            params: ExtractGenerateSchemaParams
        ): CompletableFuture<HttpResponseFor<ConfigurationCreate>> =
            generateSchema(params, RequestOptions.none())

        /** @see generateSchema */
        fun generateSchema(
            params: ExtractGenerateSchemaParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ConfigurationCreate>>

        /** @see generateSchema */
        fun generateSchema(
            extractV2SchemaGenerateRequest: ExtractV2SchemaGenerateRequest,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ConfigurationCreate>> =
            generateSchema(
                ExtractGenerateSchemaParams.builder()
                    .extractV2SchemaGenerateRequest(extractV2SchemaGenerateRequest)
                    .build(),
                requestOptions,
            )

        /** @see generateSchema */
        fun generateSchema(
            extractV2SchemaGenerateRequest: ExtractV2SchemaGenerateRequest
        ): CompletableFuture<HttpResponseFor<ConfigurationCreate>> =
            generateSchema(extractV2SchemaGenerateRequest, RequestOptions.none())

        /**
         * Returns a raw HTTP response for `get /api/v2/extract/{job_id}`, but is otherwise the same
         * as [ExtractServiceAsync.get].
         */
        fun get(jobId: String): CompletableFuture<HttpResponseFor<ExtractV2Job>> =
            get(jobId, ExtractGetParams.none())

        /** @see get */
        fun get(
            jobId: String,
            params: ExtractGetParams = ExtractGetParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ExtractV2Job>> =
            get(params.toBuilder().jobId(jobId).build(), requestOptions)

        /** @see get */
        fun get(
            jobId: String,
            params: ExtractGetParams = ExtractGetParams.none(),
        ): CompletableFuture<HttpResponseFor<ExtractV2Job>> =
            get(jobId, params, RequestOptions.none())

        /** @see get */
        fun get(
            params: ExtractGetParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ExtractV2Job>>

        /** @see get */
        fun get(params: ExtractGetParams): CompletableFuture<HttpResponseFor<ExtractV2Job>> =
            get(params, RequestOptions.none())

        /** @see get */
        fun get(
            jobId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ExtractV2Job>> =
            get(jobId, ExtractGetParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /api/v2/extract/{job_id}/completion`, but is
         * otherwise the same as [ExtractServiceAsync.getCompletion].
         */
        fun getCompletion(jobId: String): CompletableFuture<HttpResponseFor<ExtractV2Job>> =
            getCompletion(jobId, ExtractGetCompletionParams.none())

        /** @see getCompletion */
        fun getCompletion(
            jobId: String,
            params: ExtractGetCompletionParams = ExtractGetCompletionParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ExtractV2Job>> =
            getCompletion(params.toBuilder().jobId(jobId).build(), requestOptions)

        /** @see getCompletion */
        fun getCompletion(
            jobId: String,
            params: ExtractGetCompletionParams = ExtractGetCompletionParams.none(),
        ): CompletableFuture<HttpResponseFor<ExtractV2Job>> =
            getCompletion(jobId, params, RequestOptions.none())

        /** @see getCompletion */
        fun getCompletion(
            params: ExtractGetCompletionParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ExtractV2Job>>

        /** @see getCompletion */
        fun getCompletion(
            params: ExtractGetCompletionParams
        ): CompletableFuture<HttpResponseFor<ExtractV2Job>> =
            getCompletion(params, RequestOptions.none())

        /** @see getCompletion */
        fun getCompletion(
            jobId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ExtractV2Job>> =
            getCompletion(jobId, ExtractGetCompletionParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /api/v2/extract/schema/validation`, but is
         * otherwise the same as [ExtractServiceAsync.validateSchema].
         */
        fun validateSchema(
            params: ExtractValidateSchemaParams
        ): CompletableFuture<HttpResponseFor<ExtractV2SchemaValidateResponse>> =
            validateSchema(params, RequestOptions.none())

        /** @see validateSchema */
        fun validateSchema(
            params: ExtractValidateSchemaParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ExtractV2SchemaValidateResponse>>

        /** @see validateSchema */
        fun validateSchema(
            extractV2SchemaValidateRequest: ExtractV2SchemaValidateRequest,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ExtractV2SchemaValidateResponse>> =
            validateSchema(
                ExtractValidateSchemaParams.builder()
                    .extractV2SchemaValidateRequest(extractV2SchemaValidateRequest)
                    .build(),
                requestOptions,
            )

        /** @see validateSchema */
        fun validateSchema(
            extractV2SchemaValidateRequest: ExtractV2SchemaValidateRequest
        ): CompletableFuture<HttpResponseFor<ExtractV2SchemaValidateResponse>> =
            validateSchema(extractV2SchemaValidateRequest, RequestOptions.none())
    }
}
