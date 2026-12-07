// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.services.async

import ai.llamaindex.llamacloud.core.ClientOptions
import ai.llamaindex.llamacloud.core.RequestOptions
import ai.llamaindex.llamacloud.core.http.HttpResponseFor
import ai.llamaindex.llamacloud.models.parsing.ParsingCancelParams
import ai.llamaindex.llamacloud.models.parsing.ParsingCancelResponse
import ai.llamaindex.llamacloud.models.parsing.ParsingCreateParams
import ai.llamaindex.llamacloud.models.parsing.ParsingCreateResponse
import ai.llamaindex.llamacloud.models.parsing.ParsingDeleteParams
import ai.llamaindex.llamacloud.models.parsing.ParsingDeleteResponse
import ai.llamaindex.llamacloud.models.parsing.ParsingGetCompletionParams
import ai.llamaindex.llamacloud.models.parsing.ParsingGetCompletionResponse
import ai.llamaindex.llamacloud.models.parsing.ParsingGetParams
import ai.llamaindex.llamacloud.models.parsing.ParsingGetResponse
import ai.llamaindex.llamacloud.models.parsing.ParsingListPageAsync
import ai.llamaindex.llamacloud.models.parsing.ParsingListParams
import ai.llamaindex.llamacloud.models.parsing.ParsingListVersionsParams
import ai.llamaindex.llamacloud.models.parsing.ParsingListVersionsResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface ParsingServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ParsingServiceAsync

    /**
     * Parse a file by file ID or URL.
     *
     * Provide either `file_id` (a previously uploaded file) or `source_url` (a publicly accessible
     * URL). Configure parsing with options like `tier`, `target_pages`, and `lang`.
     *
     * ## Tiers
     * - `fast` — rule-based, cheapest, no AI
     * - `cost_effective` — balanced speed and quality
     * - `agentic` — full AI-powered parsing
     * - `agentic_plus` — premium AI with specialized features
     *
     * The job runs asynchronously. Poll `GET /parse/{job_id}` with `expand=text` or
     * `expand=markdown` to retrieve results.
     */
    fun create(params: ParsingCreateParams): CompletableFuture<ParsingCreateResponse> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: ParsingCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParsingCreateResponse>

    /**
     * List parse jobs for the current project.
     *
     * Filter by `status` or creation date range. Results are paginated — use `page_token` from the
     * response to fetch subsequent pages.
     */
    fun list(): CompletableFuture<ParsingListPageAsync> = list(ParsingListParams.none())

    /** @see list */
    fun list(
        params: ParsingListParams = ParsingListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParsingListPageAsync>

    /** @see list */
    fun list(
        params: ParsingListParams = ParsingListParams.none()
    ): CompletableFuture<ParsingListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<ParsingListPageAsync> =
        list(ParsingListParams.none(), requestOptions)

    /**
     * Delete a parse job and its results.
     *
     * The job must be in a terminal state (COMPLETED, FAILED, CANCELLED). Cancel a job that is
     * still running before deleting it.
     *
     * Returns the identifiers of the deleted job.
     */
    fun delete(jobId: String): CompletableFuture<ParsingDeleteResponse> =
        delete(jobId, ParsingDeleteParams.none())

    /** @see delete */
    fun delete(
        jobId: String,
        params: ParsingDeleteParams = ParsingDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParsingDeleteResponse> =
        delete(params.toBuilder().jobId(jobId).build(), requestOptions)

    /** @see delete */
    fun delete(
        jobId: String,
        params: ParsingDeleteParams = ParsingDeleteParams.none(),
    ): CompletableFuture<ParsingDeleteResponse> = delete(jobId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: ParsingDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParsingDeleteResponse>

    /** @see delete */
    fun delete(params: ParsingDeleteParams): CompletableFuture<ParsingDeleteResponse> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        jobId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<ParsingDeleteResponse> =
        delete(jobId, ParsingDeleteParams.none(), requestOptions)

    /**
     * Cancel a running parse job.
     *
     * Stops processing and marks the job as CANCELLED. Returns the updated job. Jobs already in a
     * terminal state (COMPLETED, FAILED, CANCELLED) cannot be cancelled.
     */
    fun cancel(jobId: String): CompletableFuture<ParsingCancelResponse> =
        cancel(jobId, ParsingCancelParams.none())

    /** @see cancel */
    fun cancel(
        jobId: String,
        params: ParsingCancelParams = ParsingCancelParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParsingCancelResponse> =
        cancel(params.toBuilder().jobId(jobId).build(), requestOptions)

    /** @see cancel */
    fun cancel(
        jobId: String,
        params: ParsingCancelParams = ParsingCancelParams.none(),
    ): CompletableFuture<ParsingCancelResponse> = cancel(jobId, params, RequestOptions.none())

    /** @see cancel */
    fun cancel(
        params: ParsingCancelParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParsingCancelResponse>

    /** @see cancel */
    fun cancel(params: ParsingCancelParams): CompletableFuture<ParsingCancelResponse> =
        cancel(params, RequestOptions.none())

    /** @see cancel */
    fun cancel(
        jobId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<ParsingCancelResponse> =
        cancel(jobId, ParsingCancelParams.none(), requestOptions)

    /**
     * Retrieve a parse job with optional expanded content.
     *
     * By default returns job metadata only. Use `expand` to include parsed content:
     * - `text` — plain text output
     * - `markdown` — markdown output
     * - `items` — structured page-by-page output
     * - `job_metadata` — processing details
     * - `usage` — credits billed against the job
     *
     * Content metadata fields (e.g. `text_content_metadata`) return presigned URLs for downloading
     * large results.
     */
    fun get(jobId: String): CompletableFuture<ParsingGetResponse> =
        get(jobId, ParsingGetParams.none())

    /** @see get */
    fun get(
        jobId: String,
        params: ParsingGetParams = ParsingGetParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParsingGetResponse> =
        get(params.toBuilder().jobId(jobId).build(), requestOptions)

    /** @see get */
    fun get(
        jobId: String,
        params: ParsingGetParams = ParsingGetParams.none(),
    ): CompletableFuture<ParsingGetResponse> = get(jobId, params, RequestOptions.none())

    /** @see get */
    fun get(
        params: ParsingGetParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParsingGetResponse>

    /** @see get */
    fun get(params: ParsingGetParams): CompletableFuture<ParsingGetResponse> =
        get(params, RequestOptions.none())

    /** @see get */
    fun get(jobId: String, requestOptions: RequestOptions): CompletableFuture<ParsingGetResponse> =
        get(jobId, ParsingGetParams.none(), requestOptions)

    /**
     * Retrieve a parse job once it reaches a status (long-polling).
     *
     * The request stays open until the job reaches `condition` or `timeout_seconds` passes, then
     * returns the job as `GET /parse/{job_id}` does, `expand` included. `terminal` (the default)
     * waits for COMPLETED, FAILED or CANCELLED; `running` returns once the job has started or
     * finished.
     *
     * The `X-Wait-Outcome` header says why the request ended: `met` when the job reached the
     * condition, `timeout` when the wait ended before the job got there (send the request again to
     * keep waiting), and `skipped` when the server answered without waiting (pause a second or two
     * before asking again).
     */
    fun getCompletion(jobId: String): CompletableFuture<ParsingGetCompletionResponse> =
        getCompletion(jobId, ParsingGetCompletionParams.none())

    /** @see getCompletion */
    fun getCompletion(
        jobId: String,
        params: ParsingGetCompletionParams = ParsingGetCompletionParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParsingGetCompletionResponse> =
        getCompletion(params.toBuilder().jobId(jobId).build(), requestOptions)

    /** @see getCompletion */
    fun getCompletion(
        jobId: String,
        params: ParsingGetCompletionParams = ParsingGetCompletionParams.none(),
    ): CompletableFuture<ParsingGetCompletionResponse> =
        getCompletion(jobId, params, RequestOptions.none())

    /** @see getCompletion */
    fun getCompletion(
        params: ParsingGetCompletionParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParsingGetCompletionResponse>

    /** @see getCompletion */
    fun getCompletion(
        params: ParsingGetCompletionParams
    ): CompletableFuture<ParsingGetCompletionResponse> =
        getCompletion(params, RequestOptions.none())

    /** @see getCompletion */
    fun getCompletion(
        jobId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<ParsingGetCompletionResponse> =
        getCompletion(jobId, ParsingGetCompletionParams.none(), requestOptions)

    /** List the parse versions accepted by each tier and what `latest` resolves to. */
    fun listVersions(): CompletableFuture<ParsingListVersionsResponse> =
        listVersions(ParsingListVersionsParams.none())

    /** @see listVersions */
    fun listVersions(
        params: ParsingListVersionsParams = ParsingListVersionsParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParsingListVersionsResponse>

    /** @see listVersions */
    fun listVersions(
        params: ParsingListVersionsParams = ParsingListVersionsParams.none()
    ): CompletableFuture<ParsingListVersionsResponse> = listVersions(params, RequestOptions.none())

    /** @see listVersions */
    fun listVersions(
        requestOptions: RequestOptions
    ): CompletableFuture<ParsingListVersionsResponse> =
        listVersions(ParsingListVersionsParams.none(), requestOptions)

    /**
     * A view of [ParsingServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ParsingServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/v2/parse`, but is otherwise the same as
         * [ParsingServiceAsync.create].
         */
        fun create(
            params: ParsingCreateParams
        ): CompletableFuture<HttpResponseFor<ParsingCreateResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: ParsingCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParsingCreateResponse>>

        /**
         * Returns a raw HTTP response for `get /api/v2/parse`, but is otherwise the same as
         * [ParsingServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<ParsingListPageAsync>> =
            list(ParsingListParams.none())

        /** @see list */
        fun list(
            params: ParsingListParams = ParsingListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParsingListPageAsync>>

        /** @see list */
        fun list(
            params: ParsingListParams = ParsingListParams.none()
        ): CompletableFuture<HttpResponseFor<ParsingListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<ParsingListPageAsync>> =
            list(ParsingListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /api/v2/parse/{job_id}`, but is otherwise the
         * same as [ParsingServiceAsync.delete].
         */
        fun delete(jobId: String): CompletableFuture<HttpResponseFor<ParsingDeleteResponse>> =
            delete(jobId, ParsingDeleteParams.none())

        /** @see delete */
        fun delete(
            jobId: String,
            params: ParsingDeleteParams = ParsingDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParsingDeleteResponse>> =
            delete(params.toBuilder().jobId(jobId).build(), requestOptions)

        /** @see delete */
        fun delete(
            jobId: String,
            params: ParsingDeleteParams = ParsingDeleteParams.none(),
        ): CompletableFuture<HttpResponseFor<ParsingDeleteResponse>> =
            delete(jobId, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: ParsingDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParsingDeleteResponse>>

        /** @see delete */
        fun delete(
            params: ParsingDeleteParams
        ): CompletableFuture<HttpResponseFor<ParsingDeleteResponse>> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            jobId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ParsingDeleteResponse>> =
            delete(jobId, ParsingDeleteParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /api/v2/parse/{job_id}/cancel`, but is otherwise
         * the same as [ParsingServiceAsync.cancel].
         */
        fun cancel(jobId: String): CompletableFuture<HttpResponseFor<ParsingCancelResponse>> =
            cancel(jobId, ParsingCancelParams.none())

        /** @see cancel */
        fun cancel(
            jobId: String,
            params: ParsingCancelParams = ParsingCancelParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParsingCancelResponse>> =
            cancel(params.toBuilder().jobId(jobId).build(), requestOptions)

        /** @see cancel */
        fun cancel(
            jobId: String,
            params: ParsingCancelParams = ParsingCancelParams.none(),
        ): CompletableFuture<HttpResponseFor<ParsingCancelResponse>> =
            cancel(jobId, params, RequestOptions.none())

        /** @see cancel */
        fun cancel(
            params: ParsingCancelParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParsingCancelResponse>>

        /** @see cancel */
        fun cancel(
            params: ParsingCancelParams
        ): CompletableFuture<HttpResponseFor<ParsingCancelResponse>> =
            cancel(params, RequestOptions.none())

        /** @see cancel */
        fun cancel(
            jobId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ParsingCancelResponse>> =
            cancel(jobId, ParsingCancelParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /api/v2/parse/{job_id}`, but is otherwise the same
         * as [ParsingServiceAsync.get].
         */
        fun get(jobId: String): CompletableFuture<HttpResponseFor<ParsingGetResponse>> =
            get(jobId, ParsingGetParams.none())

        /** @see get */
        fun get(
            jobId: String,
            params: ParsingGetParams = ParsingGetParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParsingGetResponse>> =
            get(params.toBuilder().jobId(jobId).build(), requestOptions)

        /** @see get */
        fun get(
            jobId: String,
            params: ParsingGetParams = ParsingGetParams.none(),
        ): CompletableFuture<HttpResponseFor<ParsingGetResponse>> =
            get(jobId, params, RequestOptions.none())

        /** @see get */
        fun get(
            params: ParsingGetParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParsingGetResponse>>

        /** @see get */
        fun get(params: ParsingGetParams): CompletableFuture<HttpResponseFor<ParsingGetResponse>> =
            get(params, RequestOptions.none())

        /** @see get */
        fun get(
            jobId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ParsingGetResponse>> =
            get(jobId, ParsingGetParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /api/v2/parse/{job_id}/completion`, but is otherwise
         * the same as [ParsingServiceAsync.getCompletion].
         */
        fun getCompletion(
            jobId: String
        ): CompletableFuture<HttpResponseFor<ParsingGetCompletionResponse>> =
            getCompletion(jobId, ParsingGetCompletionParams.none())

        /** @see getCompletion */
        fun getCompletion(
            jobId: String,
            params: ParsingGetCompletionParams = ParsingGetCompletionParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParsingGetCompletionResponse>> =
            getCompletion(params.toBuilder().jobId(jobId).build(), requestOptions)

        /** @see getCompletion */
        fun getCompletion(
            jobId: String,
            params: ParsingGetCompletionParams = ParsingGetCompletionParams.none(),
        ): CompletableFuture<HttpResponseFor<ParsingGetCompletionResponse>> =
            getCompletion(jobId, params, RequestOptions.none())

        /** @see getCompletion */
        fun getCompletion(
            params: ParsingGetCompletionParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParsingGetCompletionResponse>>

        /** @see getCompletion */
        fun getCompletion(
            params: ParsingGetCompletionParams
        ): CompletableFuture<HttpResponseFor<ParsingGetCompletionResponse>> =
            getCompletion(params, RequestOptions.none())

        /** @see getCompletion */
        fun getCompletion(
            jobId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ParsingGetCompletionResponse>> =
            getCompletion(jobId, ParsingGetCompletionParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /api/v2/parse/versions`, but is otherwise the same
         * as [ParsingServiceAsync.listVersions].
         */
        fun listVersions(): CompletableFuture<HttpResponseFor<ParsingListVersionsResponse>> =
            listVersions(ParsingListVersionsParams.none())

        /** @see listVersions */
        fun listVersions(
            params: ParsingListVersionsParams = ParsingListVersionsParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParsingListVersionsResponse>>

        /** @see listVersions */
        fun listVersions(
            params: ParsingListVersionsParams = ParsingListVersionsParams.none()
        ): CompletableFuture<HttpResponseFor<ParsingListVersionsResponse>> =
            listVersions(params, RequestOptions.none())

        /** @see listVersions */
        fun listVersions(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<ParsingListVersionsResponse>> =
            listVersions(ParsingListVersionsParams.none(), requestOptions)
    }
}
