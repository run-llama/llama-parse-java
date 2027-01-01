// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.services.async.organizations

import ai.llamaindex.llamacloud.core.ClientOptions
import ai.llamaindex.llamacloud.core.RequestOptions
import ai.llamaindex.llamacloud.core.http.HttpResponse
import ai.llamaindex.llamacloud.core.http.HttpResponseFor
import ai.llamaindex.llamacloud.models.organizations.grants.Grant
import ai.llamaindex.llamacloud.models.organizations.grants.GrantCreateParams
import ai.llamaindex.llamacloud.models.organizations.grants.GrantDeleteParams
import ai.llamaindex.llamacloud.models.organizations.grants.GrantListPageAsync
import ai.llamaindex.llamacloud.models.organizations.grants.GrantListParams
import ai.llamaindex.llamacloud.models.organizations.grants.GrantUpdateParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface GrantServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): GrantServiceAsync

    /**
     * Grant a member a role on the organization or one of its projects.
     *
     * Returns 409 when the member already holds a role at that scope; change that grant instead.
     * Needs the `admin` role on the organization: other members get 404, as if it didn't exist, and
     * a project-scoped API key gets 403.
     */
    fun create(organizationId: String, params: GrantCreateParams): CompletableFuture<Grant> =
        create(organizationId, params, RequestOptions.none())

    /** @see create */
    fun create(
        organizationId: String,
        params: GrantCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Grant> =
        create(params.toBuilder().organizationId(organizationId).build(), requestOptions)

    /** @see create */
    fun create(params: GrantCreateParams): CompletableFuture<Grant> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: GrantCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Grant>

    /**
     * Change the role a grant holds.
     *
     * Needs the `admin` role on the organization: other members get 404, as if it didn't exist, and
     * a project-scoped API key gets 403.
     */
    fun update(grantId: String, params: GrantUpdateParams): CompletableFuture<Grant> =
        update(grantId, params, RequestOptions.none())

    /** @see update */
    fun update(
        grantId: String,
        params: GrantUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Grant> =
        update(params.toBuilder().grantId(grantId).build(), requestOptions)

    /** @see update */
    fun update(params: GrantUpdateParams): CompletableFuture<Grant> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: GrantUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Grant>

    /**
     * List the grants on an organization and its projects, newest first.
     *
     * Anyone in the organization can list their own grants (`user_id` set to their ID, no `email`).
     * Listing anyone else's needs a role on the organization.
     */
    fun list(organizationId: String): CompletableFuture<GrantListPageAsync> =
        list(organizationId, GrantListParams.none())

    /** @see list */
    fun list(
        organizationId: String,
        params: GrantListParams = GrantListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<GrantListPageAsync> =
        list(params.toBuilder().organizationId(organizationId).build(), requestOptions)

    /** @see list */
    fun list(
        organizationId: String,
        params: GrantListParams = GrantListParams.none(),
    ): CompletableFuture<GrantListPageAsync> = list(organizationId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: GrantListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<GrantListPageAsync>

    /** @see list */
    fun list(params: GrantListParams): CompletableFuture<GrantListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        organizationId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<GrantListPageAsync> =
        list(organizationId, GrantListParams.none(), requestOptions)

    /**
     * Delete a grant.
     *
     * Returns 409 when it is the member's last grant in the organization; remove the member
     * instead. Needs the `admin` role on the organization: other members get 404, as if it didn't
     * exist, and a project-scoped API key gets 403.
     */
    fun delete(grantId: String, params: GrantDeleteParams): CompletableFuture<Void?> =
        delete(grantId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        grantId: String,
        params: GrantDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> =
        delete(params.toBuilder().grantId(grantId).build(), requestOptions)

    /** @see delete */
    fun delete(params: GrantDeleteParams): CompletableFuture<Void?> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: GrantDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /** A view of [GrantServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): GrantServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/v2/organizations/{organization_id}/grants`,
         * but is otherwise the same as [GrantServiceAsync.create].
         */
        fun create(
            organizationId: String,
            params: GrantCreateParams,
        ): CompletableFuture<HttpResponseFor<Grant>> =
            create(organizationId, params, RequestOptions.none())

        /** @see create */
        fun create(
            organizationId: String,
            params: GrantCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Grant>> =
            create(params.toBuilder().organizationId(organizationId).build(), requestOptions)

        /** @see create */
        fun create(params: GrantCreateParams): CompletableFuture<HttpResponseFor<Grant>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: GrantCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Grant>>

        /**
         * Returns a raw HTTP response for `put
         * /api/v2/organizations/{organization_id}/grants/{grant_id}`, but is otherwise the same as
         * [GrantServiceAsync.update].
         */
        fun update(
            grantId: String,
            params: GrantUpdateParams,
        ): CompletableFuture<HttpResponseFor<Grant>> =
            update(grantId, params, RequestOptions.none())

        /** @see update */
        fun update(
            grantId: String,
            params: GrantUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Grant>> =
            update(params.toBuilder().grantId(grantId).build(), requestOptions)

        /** @see update */
        fun update(params: GrantUpdateParams): CompletableFuture<HttpResponseFor<Grant>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            params: GrantUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Grant>>

        /**
         * Returns a raw HTTP response for `get /api/v2/organizations/{organization_id}/grants`, but
         * is otherwise the same as [GrantServiceAsync.list].
         */
        fun list(organizationId: String): CompletableFuture<HttpResponseFor<GrantListPageAsync>> =
            list(organizationId, GrantListParams.none())

        /** @see list */
        fun list(
            organizationId: String,
            params: GrantListParams = GrantListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<GrantListPageAsync>> =
            list(params.toBuilder().organizationId(organizationId).build(), requestOptions)

        /** @see list */
        fun list(
            organizationId: String,
            params: GrantListParams = GrantListParams.none(),
        ): CompletableFuture<HttpResponseFor<GrantListPageAsync>> =
            list(organizationId, params, RequestOptions.none())

        /** @see list */
        fun list(
            params: GrantListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<GrantListPageAsync>>

        /** @see list */
        fun list(params: GrantListParams): CompletableFuture<HttpResponseFor<GrantListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            organizationId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<GrantListPageAsync>> =
            list(organizationId, GrantListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete
         * /api/v2/organizations/{organization_id}/grants/{grant_id}`, but is otherwise the same as
         * [GrantServiceAsync.delete].
         */
        fun delete(grantId: String, params: GrantDeleteParams): CompletableFuture<HttpResponse> =
            delete(grantId, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            grantId: String,
            params: GrantDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            delete(params.toBuilder().grantId(grantId).build(), requestOptions)

        /** @see delete */
        fun delete(params: GrantDeleteParams): CompletableFuture<HttpResponse> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: GrantDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>
    }
}
