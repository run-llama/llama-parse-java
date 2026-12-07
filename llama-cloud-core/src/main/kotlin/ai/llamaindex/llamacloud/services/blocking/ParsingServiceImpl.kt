// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.services.blocking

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
import ai.llamaindex.llamacloud.core.prepare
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
import ai.llamaindex.llamacloud.models.parsing.ParsingListPageResponse
import ai.llamaindex.llamacloud.models.parsing.ParsingListParams
import ai.llamaindex.llamacloud.models.parsing.ParsingListVersionsParams
import ai.llamaindex.llamacloud.models.parsing.ParsingListVersionsResponse
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class ParsingServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    ParsingService {

    private val withRawResponse: ParsingService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): ParsingService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): ParsingService =
        ParsingServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun create(
        params: ParsingCreateParams,
        requestOptions: RequestOptions,
    ): ParsingCreateResponse =
        // post /api/v2/parse
        withRawResponse().create(params, requestOptions).parse()

    override fun list(params: ParsingListParams, requestOptions: RequestOptions): ParsingListPage =
        // get /api/v2/parse
        withRawResponse().list(params, requestOptions).parse()

    override fun delete(
        params: ParsingDeleteParams,
        requestOptions: RequestOptions,
    ): ParsingDeleteResponse =
        // delete /api/v2/parse/{job_id}
        withRawResponse().delete(params, requestOptions).parse()

    override fun cancel(
        params: ParsingCancelParams,
        requestOptions: RequestOptions,
    ): ParsingCancelResponse =
        // post /api/v2/parse/{job_id}/cancel
        withRawResponse().cancel(params, requestOptions).parse()

    override fun get(params: ParsingGetParams, requestOptions: RequestOptions): ParsingGetResponse =
        // get /api/v2/parse/{job_id}
        withRawResponse().get(params, requestOptions).parse()

    override fun getCompletion(
        params: ParsingGetCompletionParams,
        requestOptions: RequestOptions,
    ): ParsingGetCompletionResponse =
        // get /api/v2/parse/{job_id}/completion
        withRawResponse().getCompletion(params, requestOptions).parse()

    override fun listVersions(
        params: ParsingListVersionsParams,
        requestOptions: RequestOptions,
    ): ParsingListVersionsResponse =
        // get /api/v2/parse/versions
        withRawResponse().listVersions(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        ParsingService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ParsingService.WithRawResponse =
            ParsingServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<ParsingCreateResponse> =
            jsonHandler<ParsingCreateResponse>(clientOptions.jsonMapper)

        override fun create(
            params: ParsingCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ParsingCreateResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v2", "parse")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { createHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val listHandler: Handler<ParsingListPageResponse> =
            jsonHandler<ParsingListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: ParsingListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ParsingListPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v2", "parse")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { listHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
                    .let {
                        ParsingListPage.builder()
                            .service(ParsingServiceImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val deleteHandler: Handler<ParsingDeleteResponse> =
            jsonHandler<ParsingDeleteResponse>(clientOptions.jsonMapper)

        override fun delete(
            params: ParsingDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ParsingDeleteResponse> {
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
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { deleteHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val cancelHandler: Handler<ParsingCancelResponse> =
            jsonHandler<ParsingCancelResponse>(clientOptions.jsonMapper)

        override fun cancel(
            params: ParsingCancelParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ParsingCancelResponse> {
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
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { cancelHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val getHandler: Handler<ParsingGetResponse> =
            jsonHandler<ParsingGetResponse>(clientOptions.jsonMapper)

        override fun get(
            params: ParsingGetParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ParsingGetResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("jobId", params.jobId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v2", "parse", params._pathParam(0))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { getHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val getCompletionHandler: Handler<ParsingGetCompletionResponse> =
            jsonHandler<ParsingGetCompletionResponse>(clientOptions.jsonMapper)

        override fun getCompletion(
            params: ParsingGetCompletionParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ParsingGetCompletionResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("jobId", params.jobId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v2", "parse", params._pathParam(0), "completion")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { getCompletionHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val listVersionsHandler: Handler<ParsingListVersionsResponse> =
            jsonHandler<ParsingListVersionsResponse>(clientOptions.jsonMapper)

        override fun listVersions(
            params: ParsingListVersionsParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ParsingListVersionsResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v2", "parse", "versions")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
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
