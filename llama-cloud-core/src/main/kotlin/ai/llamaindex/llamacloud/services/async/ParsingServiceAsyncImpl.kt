// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.services.async

import ai.llamaindex.llamacloud.core.ClientOptions
import ai.llamaindex.llamacloud.core.RequestOptions
import ai.llamaindex.llamacloud.core.checkRequired
import ai.llamaindex.llamacloud.core.handlers.errorBodyHandler
import ai.llamaindex.llamacloud.core.handlers.errorHandler
import ai.llamaindex.llamacloud.core.handlers.jsonHandler
import ai.llamaindex.llamacloud.core.http.HttpMethod
import ai.llamaindex.llamacloud.core.http.HttpRequest
import ai.llamaindex.llamacloud.core.http.HttpResponse
import ai.llamaindex.llamacloud.core.http.HttpResponse.Handler
import ai.llamaindex.llamacloud.core.http.HttpResponseFor
import ai.llamaindex.llamacloud.core.http.json
import ai.llamaindex.llamacloud.core.http.parseable
import ai.llamaindex.llamacloud.core.prepareAsync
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
import ai.llamaindex.llamacloud.models.parsing.ParsingListPageResponse
import ai.llamaindex.llamacloud.models.parsing.ParsingListParams
import ai.llamaindex.llamacloud.models.parsing.ParsingListVersionsParams
import ai.llamaindex.llamacloud.models.parsing.ParsingListVersionsResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class ParsingServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    ParsingServiceAsync {

    private val withRawResponse: ParsingServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): ParsingServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): ParsingServiceAsync =
        ParsingServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun create(
        params: ParsingCreateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ParsingCreateResponse> =
        // post /api/v2/parse
        withRawResponse().create(params, requestOptions).thenApply { it.parse() }

    override fun list(
        params: ParsingListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ParsingListPageAsync> =
        // get /api/v2/parse
        withRawResponse().list(params, requestOptions).thenApply { it.parse() }

    override fun delete(
        params: ParsingDeleteParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ParsingDeleteResponse> =
        // delete /api/v2/parse/{job_id}
        withRawResponse().delete(params, requestOptions).thenApply { it.parse() }

    override fun cancel(
        params: ParsingCancelParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ParsingCancelResponse> =
        // post /api/v2/parse/{job_id}/cancel
        withRawResponse().cancel(params, requestOptions).thenApply { it.parse() }

    override fun get(
        params: ParsingGetParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ParsingGetResponse> =
        // get /api/v2/parse/{job_id}
        withRawResponse().get(params, requestOptions).thenApply { it.parse() }

    override fun getCompletion(
        params: ParsingGetCompletionParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ParsingGetCompletionResponse> =
        // get /api/v2/parse/{job_id}/completion
        withRawResponse().getCompletion(params, requestOptions).thenApply { it.parse() }

    override fun listVersions(
        params: ParsingListVersionsParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ParsingListVersionsResponse> =
        // get /api/v2/parse/versions
        withRawResponse().listVersions(params, requestOptions).thenApply { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        ParsingServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ParsingServiceAsync.WithRawResponse =
            ParsingServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<ParsingCreateResponse> =
            jsonHandler<ParsingCreateResponse>(clientOptions.jsonMapper)

        override fun create(
            params: ParsingCreateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ParsingCreateResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v2", "parse")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { createHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val listHandler: Handler<ParsingListPageResponse> =
            jsonHandler<ParsingListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: ParsingListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ParsingListPageAsync>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v2", "parse")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { listHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                            .let {
                                ParsingListPageAsync.builder()
                                    .service(ParsingServiceAsyncImpl(clientOptions))
                                    .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                    .params(params)
                                    .response(it)
                                    .build()
                            }
                    }
                }
        }

        private val deleteHandler: Handler<ParsingDeleteResponse> =
            jsonHandler<ParsingDeleteResponse>(clientOptions.jsonMapper)

        override fun delete(
            params: ParsingDeleteParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ParsingDeleteResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("jobId", params.jobId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v2", "parse", params._pathParam(0))
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { deleteHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val cancelHandler: Handler<ParsingCancelResponse> =
            jsonHandler<ParsingCancelResponse>(clientOptions.jsonMapper)

        override fun cancel(
            params: ParsingCancelParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ParsingCancelResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("jobId", params.jobId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v2", "parse", params._pathParam(0), "cancel")
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { cancelHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val getHandler: Handler<ParsingGetResponse> =
            jsonHandler<ParsingGetResponse>(clientOptions.jsonMapper)

        override fun get(
            params: ParsingGetParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ParsingGetResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("jobId", params.jobId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v2", "parse", params._pathParam(0))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { getHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val getCompletionHandler: Handler<ParsingGetCompletionResponse> =
            jsonHandler<ParsingGetCompletionResponse>(clientOptions.jsonMapper)

        override fun getCompletion(
            params: ParsingGetCompletionParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ParsingGetCompletionResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("jobId", params.jobId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v2", "parse", params._pathParam(0), "completion")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { getCompletionHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val listVersionsHandler: Handler<ParsingListVersionsResponse> =
            jsonHandler<ParsingListVersionsResponse>(clientOptions.jsonMapper)

        override fun listVersions(
            params: ParsingListVersionsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ParsingListVersionsResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v2", "parse", "versions")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { listVersionsHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }
    }
}
