// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.services.blocking.beta

import ai.llamaindex.llamacloud.core.ClientOptions
import ai.llamaindex.llamacloud.core.RequestOptions
import ai.llamaindex.llamacloud.core.http.HttpResponse
import ai.llamaindex.llamacloud.core.http.HttpResponseFor
import ai.llamaindex.llamacloud.models.beta.indexes.IndexCreateParams
import ai.llamaindex.llamacloud.models.beta.indexes.IndexCreateResponse
import ai.llamaindex.llamacloud.models.beta.indexes.IndexDeleteParams
import ai.llamaindex.llamacloud.models.beta.indexes.IndexGetParams
import ai.llamaindex.llamacloud.models.beta.indexes.IndexGetResponse
import ai.llamaindex.llamacloud.models.beta.indexes.IndexListPage
import ai.llamaindex.llamacloud.models.beta.indexes.IndexListParams
import ai.llamaindex.llamacloud.models.beta.indexes.IndexSyncParams
import ai.llamaindex.llamacloud.models.beta.indexes.IndexSyncResponse
import com.google.errorprone.annotations.MustBeClosed
import java.util.function.Consumer

interface IndexService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): IndexService

    /** Create a searchable index over a source directory. */
    @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
    fun create(params: IndexCreateParams): IndexCreateResponse =
        create(params, RequestOptions.none())

    /** @see create */
    @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
    fun create(
        params: IndexCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IndexCreateResponse

    /** List indexes for the current project. */
    @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
    fun list(): IndexListPage = list(IndexListParams.none())

    /** @see list */
    @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
    fun list(
        params: IndexListParams = IndexListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IndexListPage

    /** @see list */
    @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
    fun list(params: IndexListParams = IndexListParams.none()): IndexListPage =
        list(params, RequestOptions.none())

    /** @see list */
    @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
    fun list(requestOptions: RequestOptions): IndexListPage =
        list(IndexListParams.none(), requestOptions)

    /**
     * Delete an index.
     *
     * Also deletes the data the index exported to its destination store. Answers 409 when that
     * store is not available; the index and its exported data are then kept.
     */
    @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
    fun delete(indexId: String) = delete(indexId, IndexDeleteParams.none())

    /** @see delete */
    @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
    fun delete(
        indexId: String,
        params: IndexDeleteParams = IndexDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ) = delete(params.toBuilder().indexId(indexId).build(), requestOptions)

    /** @see delete */
    @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
    fun delete(indexId: String, params: IndexDeleteParams = IndexDeleteParams.none()) =
        delete(indexId, params, RequestOptions.none())

    /** @see delete */
    @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
    fun delete(params: IndexDeleteParams, requestOptions: RequestOptions = RequestOptions.none())

    /** @see delete */
    @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
    fun delete(params: IndexDeleteParams) = delete(params, RequestOptions.none())

    /** @see delete */
    @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
    fun delete(indexId: String, requestOptions: RequestOptions) =
        delete(indexId, IndexDeleteParams.none(), requestOptions)

    /** Get an index by ID. */
    @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
    fun get(indexId: String): IndexGetResponse = get(indexId, IndexGetParams.none())

    /** @see get */
    @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
    fun get(
        indexId: String,
        params: IndexGetParams = IndexGetParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IndexGetResponse = get(params.toBuilder().indexId(indexId).build(), requestOptions)

    /** @see get */
    @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
    fun get(indexId: String, params: IndexGetParams = IndexGetParams.none()): IndexGetResponse =
        get(indexId, params, RequestOptions.none())

    /** @see get */
    @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
    fun get(
        params: IndexGetParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IndexGetResponse

    /** @see get */
    @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
    fun get(params: IndexGetParams): IndexGetResponse = get(params, RequestOptions.none())

    /** @see get */
    @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
    fun get(indexId: String, requestOptions: RequestOptions): IndexGetResponse =
        get(indexId, IndexGetParams.none(), requestOptions)

    /**
     * Trigger a sync and export for an existing index, re-parsing changed files and exporting
     * updated chunks.
     */
    @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
    fun sync(indexId: String): IndexSyncResponse = sync(indexId, IndexSyncParams.none())

    /** @see sync */
    @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
    fun sync(
        indexId: String,
        params: IndexSyncParams = IndexSyncParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IndexSyncResponse = sync(params.toBuilder().indexId(indexId).build(), requestOptions)

    /** @see sync */
    @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
    fun sync(indexId: String, params: IndexSyncParams = IndexSyncParams.none()): IndexSyncResponse =
        sync(indexId, params, RequestOptions.none())

    /** @see sync */
    @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
    fun sync(
        params: IndexSyncParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IndexSyncResponse

    /** @see sync */
    @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
    fun sync(params: IndexSyncParams): IndexSyncResponse = sync(params, RequestOptions.none())

    /** @see sync */
    @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
    fun sync(indexId: String, requestOptions: RequestOptions): IndexSyncResponse =
        sync(indexId, IndexSyncParams.none(), requestOptions)

    /** A view of [IndexService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): IndexService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/v1/indexes`, but is otherwise the same as
         * [IndexService.create].
         */
        @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
        @MustBeClosed
        fun create(params: IndexCreateParams): HttpResponseFor<IndexCreateResponse> =
            create(params, RequestOptions.none())

        /** @see create */
        @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
        @MustBeClosed
        fun create(
            params: IndexCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IndexCreateResponse>

        /**
         * Returns a raw HTTP response for `get /api/v1/indexes`, but is otherwise the same as
         * [IndexService.list].
         */
        @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
        @MustBeClosed
        fun list(): HttpResponseFor<IndexListPage> = list(IndexListParams.none())

        /** @see list */
        @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
        @MustBeClosed
        fun list(
            params: IndexListParams = IndexListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IndexListPage>

        /** @see list */
        @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
        @MustBeClosed
        fun list(params: IndexListParams = IndexListParams.none()): HttpResponseFor<IndexListPage> =
            list(params, RequestOptions.none())

        /** @see list */
        @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<IndexListPage> =
            list(IndexListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /api/v1/indexes/{index_id}`, but is otherwise the
         * same as [IndexService.delete].
         */
        @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
        @MustBeClosed
        fun delete(indexId: String): HttpResponse = delete(indexId, IndexDeleteParams.none())

        /** @see delete */
        @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
        @MustBeClosed
        fun delete(
            indexId: String,
            params: IndexDeleteParams = IndexDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse = delete(params.toBuilder().indexId(indexId).build(), requestOptions)

        /** @see delete */
        @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
        @MustBeClosed
        fun delete(
            indexId: String,
            params: IndexDeleteParams = IndexDeleteParams.none(),
        ): HttpResponse = delete(indexId, params, RequestOptions.none())

        /** @see delete */
        @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
        @MustBeClosed
        fun delete(
            params: IndexDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /** @see delete */
        @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
        @MustBeClosed
        fun delete(params: IndexDeleteParams): HttpResponse = delete(params, RequestOptions.none())

        /** @see delete */
        @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
        @MustBeClosed
        fun delete(indexId: String, requestOptions: RequestOptions): HttpResponse =
            delete(indexId, IndexDeleteParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /api/v1/indexes/{index_id}`, but is otherwise the
         * same as [IndexService.get].
         */
        @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
        @MustBeClosed
        fun get(indexId: String): HttpResponseFor<IndexGetResponse> =
            get(indexId, IndexGetParams.none())

        /** @see get */
        @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
        @MustBeClosed
        fun get(
            indexId: String,
            params: IndexGetParams = IndexGetParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IndexGetResponse> =
            get(params.toBuilder().indexId(indexId).build(), requestOptions)

        /** @see get */
        @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
        @MustBeClosed
        fun get(
            indexId: String,
            params: IndexGetParams = IndexGetParams.none(),
        ): HttpResponseFor<IndexGetResponse> = get(indexId, params, RequestOptions.none())

        /** @see get */
        @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
        @MustBeClosed
        fun get(
            params: IndexGetParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IndexGetResponse>

        /** @see get */
        @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
        @MustBeClosed
        fun get(params: IndexGetParams): HttpResponseFor<IndexGetResponse> =
            get(params, RequestOptions.none())

        /** @see get */
        @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
        @MustBeClosed
        fun get(
            indexId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<IndexGetResponse> = get(indexId, IndexGetParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /api/v1/indexes/{index_id}/sync`, but is otherwise
         * the same as [IndexService.sync].
         */
        @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
        @MustBeClosed
        fun sync(indexId: String): HttpResponseFor<IndexSyncResponse> =
            sync(indexId, IndexSyncParams.none())

        /** @see sync */
        @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
        @MustBeClosed
        fun sync(
            indexId: String,
            params: IndexSyncParams = IndexSyncParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IndexSyncResponse> =
            sync(params.toBuilder().indexId(indexId).build(), requestOptions)

        /** @see sync */
        @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
        @MustBeClosed
        fun sync(
            indexId: String,
            params: IndexSyncParams = IndexSyncParams.none(),
        ): HttpResponseFor<IndexSyncResponse> = sync(indexId, params, RequestOptions.none())

        /** @see sync */
        @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
        @MustBeClosed
        fun sync(
            params: IndexSyncParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IndexSyncResponse>

        /** @see sync */
        @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
        @MustBeClosed
        fun sync(params: IndexSyncParams): HttpResponseFor<IndexSyncResponse> =
            sync(params, RequestOptions.none())

        /** @see sync */
        @Deprecated("Moved out of beta. Use the top-level indexes resource instead")
        @MustBeClosed
        fun sync(
            indexId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<IndexSyncResponse> =
            sync(indexId, IndexSyncParams.none(), requestOptions)
    }
}
