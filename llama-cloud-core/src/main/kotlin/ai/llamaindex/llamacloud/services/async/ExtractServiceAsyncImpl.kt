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
import ai.llamaindex.llamacloud.models.extract.ExtractV2JobQueryResponse
import ai.llamaindex.llamacloud.models.extract.ExtractV2SchemaValidateResponse
import ai.llamaindex.llamacloud.models.extract.ExtractValidateSchemaParams
import ai.llamaindex.llamacloud.services.async.extract.ReviewServiceAsync
import ai.llamaindex.llamacloud.services.async.extract.ReviewServiceAsyncImpl
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class ExtractServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    ExtractServiceAsync {

    private val withRawResponse: ExtractServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val review: ReviewServiceAsync by lazy { ReviewServiceAsyncImpl(clientOptions) }

    override fun withRawResponse(): ExtractServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): ExtractServiceAsync =
        ExtractServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun review(): ReviewServiceAsync = review

    override fun create(
        params: ExtractCreateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ExtractV2Job> =
        // post /api/v2/extract
        withRawResponse().create(params, requestOptions).thenApply { it.parse() }

    override fun list(
        params: ExtractListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ExtractListPageAsync> =
        // get /api/v2/extract
        withRawResponse().list(params, requestOptions).thenApply { it.parse() }

    override fun delete(
        params: ExtractDeleteParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ExtractDeleteResponse> =
        // delete /api/v2/extract/{job_id}
        withRawResponse().delete(params, requestOptions).thenApply { it.parse() }

    override fun cancel(
        params: ExtractCancelParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ExtractV2Job> =
        // post /api/v2/extract/{job_id}/cancel
        withRawResponse().cancel(params, requestOptions).thenApply { it.parse() }

    override fun generateSchema(
        params: ExtractGenerateSchemaParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ConfigurationCreate> =
        // post /api/v2/extract/schema/generate
        withRawResponse().generateSchema(params, requestOptions).thenApply { it.parse() }

    override fun get(
        params: ExtractGetParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ExtractV2Job> =
        // get /api/v2/extract/{job_id}
        withRawResponse().get(params, requestOptions).thenApply { it.parse() }

    override fun getCompletion(
        params: ExtractGetCompletionParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ExtractV2Job> =
        // get /api/v2/extract/{job_id}/completion
        withRawResponse().getCompletion(params, requestOptions).thenApply { it.parse() }

    override fun validateSchema(
        params: ExtractValidateSchemaParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ExtractV2SchemaValidateResponse> =
        // post /api/v2/extract/schema/validation
        withRawResponse().validateSchema(params, requestOptions).thenApply { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        ExtractServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val review: ReviewServiceAsync.WithRawResponse by lazy {
            ReviewServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ExtractServiceAsync.WithRawResponse =
            ExtractServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun review(): ReviewServiceAsync.WithRawResponse = review

        private val createHandler: Handler<ExtractV2Job> =
            jsonHandler<ExtractV2Job>(clientOptions.jsonMapper)

        override fun create(
            params: ExtractCreateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ExtractV2Job>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v2", "extract")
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

        private val listHandler: Handler<ExtractV2JobQueryResponse> =
            jsonHandler<ExtractV2JobQueryResponse>(clientOptions.jsonMapper)

        override fun list(
            params: ExtractListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ExtractListPageAsync>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v2", "extract")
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
                                ExtractListPageAsync.builder()
                                    .service(ExtractServiceAsyncImpl(clientOptions))
                                    .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                    .params(params)
                                    .response(it)
                                    .build()
                            }
                    }
                }
        }

        private val deleteHandler: Handler<ExtractDeleteResponse> =
            jsonHandler<ExtractDeleteResponse>(clientOptions.jsonMapper)

        override fun delete(
            params: ExtractDeleteParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ExtractDeleteResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("jobId", params.jobId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v2", "extract", params._pathParam(0))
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

        private val cancelHandler: Handler<ExtractV2Job> =
            jsonHandler<ExtractV2Job>(clientOptions.jsonMapper)

        override fun cancel(
            params: ExtractCancelParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ExtractV2Job>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("jobId", params.jobId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v2", "extract", params._pathParam(0), "cancel")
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

        private val generateSchemaHandler: Handler<ConfigurationCreate> =
            jsonHandler<ConfigurationCreate>(clientOptions.jsonMapper)

        override fun generateSchema(
            params: ExtractGenerateSchemaParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ConfigurationCreate>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v2", "extract", "schema", "generate")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { generateSchemaHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val getHandler: Handler<ExtractV2Job> =
            jsonHandler<ExtractV2Job>(clientOptions.jsonMapper)

        override fun get(
            params: ExtractGetParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ExtractV2Job>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("jobId", params.jobId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v2", "extract", params._pathParam(0))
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

        private val getCompletionHandler: Handler<ExtractV2Job> =
            jsonHandler<ExtractV2Job>(clientOptions.jsonMapper)

        override fun getCompletion(
            params: ExtractGetCompletionParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ExtractV2Job>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("jobId", params.jobId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v2", "extract", params._pathParam(0), "completion")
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

        private val validateSchemaHandler: Handler<ExtractV2SchemaValidateResponse> =
            jsonHandler<ExtractV2SchemaValidateResponse>(clientOptions.jsonMapper)

        override fun validateSchema(
            params: ExtractValidateSchemaParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ExtractV2SchemaValidateResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v2", "extract", "schema", "validation")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { validateSchemaHandler.handle(it) }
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
