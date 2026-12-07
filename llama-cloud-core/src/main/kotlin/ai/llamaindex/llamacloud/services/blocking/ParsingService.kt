// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.services.blocking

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
import ai.llamaindex.llamacloud.models.parsing.ParsingListPage
import ai.llamaindex.llamacloud.models.parsing.ParsingListParams
import ai.llamaindex.llamacloud.models.parsing.ParsingListVersionsParams
import ai.llamaindex.llamacloud.models.parsing.ParsingListVersionsResponse
import com.google.errorprone.annotations.MustBeClosed
import java.util.function.Consumer

interface ParsingService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ParsingService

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
    fun create(params: ParsingCreateParams): ParsingCreateResponse =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: ParsingCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ParsingCreateResponse

    /**
     * List parse jobs for the current project.
     *
     * Filter by `status` or creation date range. Results are paginated — use `page_token` from the
     * response to fetch subsequent pages.
     */
    fun list(): ParsingListPage = list(ParsingListParams.none())

    /** @see list */
    fun list(
        params: ParsingListParams = ParsingListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ParsingListPage

    /** @see list */
    fun list(params: ParsingListParams = ParsingListParams.none()): ParsingListPage =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): ParsingListPage =
        list(ParsingListParams.none(), requestOptions)

    /**
     * Delete a parse job and its results.
     *
     * The job must be in a terminal state (COMPLETED, FAILED, CANCELLED). Cancel a job that is
     * still running before deleting it.
     *
     * Returns the identifiers of the deleted job.
     */
    fun delete(jobId: String): ParsingDeleteResponse = delete(jobId, ParsingDeleteParams.none())

    /** @see delete */
    fun delete(
        jobId: String,
        params: ParsingDeleteParams = ParsingDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ParsingDeleteResponse = delete(params.toBuilder().jobId(jobId).build(), requestOptions)

    /** @see delete */
    fun delete(
        jobId: String,
        params: ParsingDeleteParams = ParsingDeleteParams.none(),
    ): ParsingDeleteResponse = delete(jobId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: ParsingDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ParsingDeleteResponse

    /** @see delete */
    fun delete(params: ParsingDeleteParams): ParsingDeleteResponse =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(jobId: String, requestOptions: RequestOptions): ParsingDeleteResponse =
        delete(jobId, ParsingDeleteParams.none(), requestOptions)

    /**
     * Cancel a running parse job.
     *
     * Stops processing and marks the job as CANCELLED. Returns the updated job. Jobs already in a
     * terminal state (COMPLETED, FAILED, CANCELLED) cannot be cancelled.
     */
    fun cancel(jobId: String): ParsingCancelResponse = cancel(jobId, ParsingCancelParams.none())

    /** @see cancel */
    fun cancel(
        jobId: String,
        params: ParsingCancelParams = ParsingCancelParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ParsingCancelResponse = cancel(params.toBuilder().jobId(jobId).build(), requestOptions)

    /** @see cancel */
    fun cancel(
        jobId: String,
        params: ParsingCancelParams = ParsingCancelParams.none(),
    ): ParsingCancelResponse = cancel(jobId, params, RequestOptions.none())

    /** @see cancel */
    fun cancel(
        params: ParsingCancelParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ParsingCancelResponse

    /** @see cancel */
    fun cancel(params: ParsingCancelParams): ParsingCancelResponse =
        cancel(params, RequestOptions.none())

    /** @see cancel */
    fun cancel(jobId: String, requestOptions: RequestOptions): ParsingCancelResponse =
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
    fun get(jobId: String): ParsingGetResponse = get(jobId, ParsingGetParams.none())

    /** @see get */
    fun get(
        jobId: String,
        params: ParsingGetParams = ParsingGetParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ParsingGetResponse = get(params.toBuilder().jobId(jobId).build(), requestOptions)

    /** @see get */
    fun get(jobId: String, params: ParsingGetParams = ParsingGetParams.none()): ParsingGetResponse =
        get(jobId, params, RequestOptions.none())

    /** @see get */
    fun get(
        params: ParsingGetParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ParsingGetResponse

    /** @see get */
    fun get(params: ParsingGetParams): ParsingGetResponse = get(params, RequestOptions.none())

    /** @see get */
    fun get(jobId: String, requestOptions: RequestOptions): ParsingGetResponse =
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
    fun getCompletion(jobId: String): ParsingGetCompletionResponse =
        getCompletion(jobId, ParsingGetCompletionParams.none())

    /** @see getCompletion */
    fun getCompletion(
        jobId: String,
        params: ParsingGetCompletionParams = ParsingGetCompletionParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ParsingGetCompletionResponse =
        getCompletion(params.toBuilder().jobId(jobId).build(), requestOptions)

    /** @see getCompletion */
    fun getCompletion(
        jobId: String,
        params: ParsingGetCompletionParams = ParsingGetCompletionParams.none(),
    ): ParsingGetCompletionResponse = getCompletion(jobId, params, RequestOptions.none())

    /** @see getCompletion */
    fun getCompletion(
        params: ParsingGetCompletionParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ParsingGetCompletionResponse

    /** @see getCompletion */
    fun getCompletion(params: ParsingGetCompletionParams): ParsingGetCompletionResponse =
        getCompletion(params, RequestOptions.none())

    /** @see getCompletion */
    fun getCompletion(jobId: String, requestOptions: RequestOptions): ParsingGetCompletionResponse =
        getCompletion(jobId, ParsingGetCompletionParams.none(), requestOptions)

    /** List the parse versions accepted by each tier and what `latest` resolves to. */
    fun listVersions(): ParsingListVersionsResponse = listVersions(ParsingListVersionsParams.none())

    /** @see listVersions */
    fun listVersions(
        params: ParsingListVersionsParams = ParsingListVersionsParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ParsingListVersionsResponse

    /** @see listVersions */
    fun listVersions(
        params: ParsingListVersionsParams = ParsingListVersionsParams.none()
    ): ParsingListVersionsResponse = listVersions(params, RequestOptions.none())

    /** @see listVersions */
    fun listVersions(requestOptions: RequestOptions): ParsingListVersionsResponse =
        listVersions(ParsingListVersionsParams.none(), requestOptions)

    /** A view of [ParsingService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): ParsingService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/v2/parse`, but is otherwise the same as
         * [ParsingService.create].
         */
        @MustBeClosed
        fun create(params: ParsingCreateParams): HttpResponseFor<ParsingCreateResponse> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: ParsingCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ParsingCreateResponse>

        /**
         * Returns a raw HTTP response for `get /api/v2/parse`, but is otherwise the same as
         * [ParsingService.list].
         */
        @MustBeClosed fun list(): HttpResponseFor<ParsingListPage> = list(ParsingListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: ParsingListParams = ParsingListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ParsingListPage>

        /** @see list */
        @MustBeClosed
        fun list(
            params: ParsingListParams = ParsingListParams.none()
        ): HttpResponseFor<ParsingListPage> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<ParsingListPage> =
            list(ParsingListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /api/v2/parse/{job_id}`, but is otherwise the
         * same as [ParsingService.delete].
         */
        @MustBeClosed
        fun delete(jobId: String): HttpResponseFor<ParsingDeleteResponse> =
            delete(jobId, ParsingDeleteParams.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            jobId: String,
            params: ParsingDeleteParams = ParsingDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ParsingDeleteResponse> =
            delete(params.toBuilder().jobId(jobId).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(
            jobId: String,
            params: ParsingDeleteParams = ParsingDeleteParams.none(),
        ): HttpResponseFor<ParsingDeleteResponse> = delete(jobId, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: ParsingDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ParsingDeleteResponse>

        /** @see delete */
        @MustBeClosed
        fun delete(params: ParsingDeleteParams): HttpResponseFor<ParsingDeleteResponse> =
            delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            jobId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ParsingDeleteResponse> =
            delete(jobId, ParsingDeleteParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /api/v2/parse/{job_id}/cancel`, but is otherwise
         * the same as [ParsingService.cancel].
         */
        @MustBeClosed
        fun cancel(jobId: String): HttpResponseFor<ParsingCancelResponse> =
            cancel(jobId, ParsingCancelParams.none())

        /** @see cancel */
        @MustBeClosed
        fun cancel(
            jobId: String,
            params: ParsingCancelParams = ParsingCancelParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ParsingCancelResponse> =
            cancel(params.toBuilder().jobId(jobId).build(), requestOptions)

        /** @see cancel */
        @MustBeClosed
        fun cancel(
            jobId: String,
            params: ParsingCancelParams = ParsingCancelParams.none(),
        ): HttpResponseFor<ParsingCancelResponse> = cancel(jobId, params, RequestOptions.none())

        /** @see cancel */
        @MustBeClosed
        fun cancel(
            params: ParsingCancelParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ParsingCancelResponse>

        /** @see cancel */
        @MustBeClosed
        fun cancel(params: ParsingCancelParams): HttpResponseFor<ParsingCancelResponse> =
            cancel(params, RequestOptions.none())

        /** @see cancel */
        @MustBeClosed
        fun cancel(
            jobId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ParsingCancelResponse> =
            cancel(jobId, ParsingCancelParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /api/v2/parse/{job_id}`, but is otherwise the same
         * as [ParsingService.get].
         */
        @MustBeClosed
        fun get(jobId: String): HttpResponseFor<ParsingGetResponse> =
            get(jobId, ParsingGetParams.none())

        /** @see get */
        @MustBeClosed
        fun get(
            jobId: String,
            params: ParsingGetParams = ParsingGetParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ParsingGetResponse> =
            get(params.toBuilder().jobId(jobId).build(), requestOptions)

        /** @see get */
        @MustBeClosed
        fun get(
            jobId: String,
            params: ParsingGetParams = ParsingGetParams.none(),
        ): HttpResponseFor<ParsingGetResponse> = get(jobId, params, RequestOptions.none())

        /** @see get */
        @MustBeClosed
        fun get(
            params: ParsingGetParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ParsingGetResponse>

        /** @see get */
        @MustBeClosed
        fun get(params: ParsingGetParams): HttpResponseFor<ParsingGetResponse> =
            get(params, RequestOptions.none())

        /** @see get */
        @MustBeClosed
        fun get(
            jobId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ParsingGetResponse> = get(jobId, ParsingGetParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /api/v2/parse/{job_id}/completion`, but is otherwise
         * the same as [ParsingService.getCompletion].
         */
        @MustBeClosed
        fun getCompletion(jobId: String): HttpResponseFor<ParsingGetCompletionResponse> =
            getCompletion(jobId, ParsingGetCompletionParams.none())

        /** @see getCompletion */
        @MustBeClosed
        fun getCompletion(
            jobId: String,
            params: ParsingGetCompletionParams = ParsingGetCompletionParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ParsingGetCompletionResponse> =
            getCompletion(params.toBuilder().jobId(jobId).build(), requestOptions)

        /** @see getCompletion */
        @MustBeClosed
        fun getCompletion(
            jobId: String,
            params: ParsingGetCompletionParams = ParsingGetCompletionParams.none(),
        ): HttpResponseFor<ParsingGetCompletionResponse> =
            getCompletion(jobId, params, RequestOptions.none())

        /** @see getCompletion */
        @MustBeClosed
        fun getCompletion(
            params: ParsingGetCompletionParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ParsingGetCompletionResponse>

        /** @see getCompletion */
        @MustBeClosed
        fun getCompletion(
            params: ParsingGetCompletionParams
        ): HttpResponseFor<ParsingGetCompletionResponse> =
            getCompletion(params, RequestOptions.none())

        /** @see getCompletion */
        @MustBeClosed
        fun getCompletion(
            jobId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ParsingGetCompletionResponse> =
            getCompletion(jobId, ParsingGetCompletionParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /api/v2/parse/versions`, but is otherwise the same
         * as [ParsingService.listVersions].
         */
        @MustBeClosed
        fun listVersions(): HttpResponseFor<ParsingListVersionsResponse> =
            listVersions(ParsingListVersionsParams.none())

        /** @see listVersions */
        @MustBeClosed
        fun listVersions(
            params: ParsingListVersionsParams = ParsingListVersionsParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ParsingListVersionsResponse>

        /** @see listVersions */
        @MustBeClosed
        fun listVersions(
            params: ParsingListVersionsParams = ParsingListVersionsParams.none()
        ): HttpResponseFor<ParsingListVersionsResponse> =
            listVersions(params, RequestOptions.none())

        /** @see listVersions */
        @MustBeClosed
        fun listVersions(
            requestOptions: RequestOptions
        ): HttpResponseFor<ParsingListVersionsResponse> =
            listVersions(ParsingListVersionsParams.none(), requestOptions)
    }
}
