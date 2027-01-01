// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.services.blocking.organizations

import ai.llamaindex.llamacloud.core.ClientOptions
import ai.llamaindex.llamacloud.core.RequestOptions
import ai.llamaindex.llamacloud.core.http.HttpResponse
import ai.llamaindex.llamacloud.core.http.HttpResponseFor
import ai.llamaindex.llamacloud.models.organizations.grants.Grant
import ai.llamaindex.llamacloud.models.organizations.grants.GrantCreateParams
import ai.llamaindex.llamacloud.models.organizations.grants.GrantDeleteParams
import ai.llamaindex.llamacloud.models.organizations.grants.GrantListPage
import ai.llamaindex.llamacloud.models.organizations.grants.GrantListParams
import ai.llamaindex.llamacloud.models.organizations.grants.GrantUpdateParams
import com.google.errorprone.annotations.MustBeClosed
import java.util.function.Consumer

interface GrantService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): GrantService

    /**
     * Grant a member a role on the organization or one of its projects.
     *
     * Returns 409 when the member already holds a role at that scope; change that grant instead.
     * Needs the `admin` role on the organization: other members get 404, as if it didn't exist, and
     * a project-scoped API key gets 403.
     */
    fun create(organizationId: String, params: GrantCreateParams): Grant =
        create(organizationId, params, RequestOptions.none())

    /** @see create */
    fun create(
        organizationId: String,
        params: GrantCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Grant = create(params.toBuilder().organizationId(organizationId).build(), requestOptions)

    /** @see create */
    fun create(params: GrantCreateParams): Grant = create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: GrantCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Grant

    /**
     * Change the role a grant holds.
     *
     * Needs the `admin` role on the organization: other members get 404, as if it didn't exist, and
     * a project-scoped API key gets 403.
     */
    fun update(grantId: String, params: GrantUpdateParams): Grant =
        update(grantId, params, RequestOptions.none())

    /** @see update */
    fun update(
        grantId: String,
        params: GrantUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Grant = update(params.toBuilder().grantId(grantId).build(), requestOptions)

    /** @see update */
    fun update(params: GrantUpdateParams): Grant = update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: GrantUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Grant

    /**
     * List the grants on an organization and its projects, newest first.
     *
     * Anyone in the organization can list their own grants (`user_id` set to their ID, no `email`).
     * Listing anyone else's needs a role on the organization.
     */
    fun list(organizationId: String): GrantListPage = list(organizationId, GrantListParams.none())

    /** @see list */
    fun list(
        organizationId: String,
        params: GrantListParams = GrantListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): GrantListPage =
        list(params.toBuilder().organizationId(organizationId).build(), requestOptions)

    /** @see list */
    fun list(
        organizationId: String,
        params: GrantListParams = GrantListParams.none(),
    ): GrantListPage = list(organizationId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: GrantListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): GrantListPage

    /** @see list */
    fun list(params: GrantListParams): GrantListPage = list(params, RequestOptions.none())

    /** @see list */
    fun list(organizationId: String, requestOptions: RequestOptions): GrantListPage =
        list(organizationId, GrantListParams.none(), requestOptions)

    /**
     * Delete a grant.
     *
     * Returns 409 when it is the member's last grant in the organization; remove the member
     * instead. Needs the `admin` role on the organization: other members get 404, as if it didn't
     * exist, and a project-scoped API key gets 403.
     */
    fun delete(grantId: String, params: GrantDeleteParams) =
        delete(grantId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        grantId: String,
        params: GrantDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ) = delete(params.toBuilder().grantId(grantId).build(), requestOptions)

    /** @see delete */
    fun delete(params: GrantDeleteParams) = delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(params: GrantDeleteParams, requestOptions: RequestOptions = RequestOptions.none())

    /** A view of [GrantService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): GrantService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/v2/organizations/{organization_id}/grants`,
         * but is otherwise the same as [GrantService.create].
         */
        @MustBeClosed
        fun create(organizationId: String, params: GrantCreateParams): HttpResponseFor<Grant> =
            create(organizationId, params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            organizationId: String,
            params: GrantCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Grant> =
            create(params.toBuilder().organizationId(organizationId).build(), requestOptions)

        /** @see create */
        @MustBeClosed
        fun create(params: GrantCreateParams): HttpResponseFor<Grant> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: GrantCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Grant>

        /**
         * Returns a raw HTTP response for `put
         * /api/v2/organizations/{organization_id}/grants/{grant_id}`, but is otherwise the same as
         * [GrantService.update].
         */
        @MustBeClosed
        fun update(grantId: String, params: GrantUpdateParams): HttpResponseFor<Grant> =
            update(grantId, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            grantId: String,
            params: GrantUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Grant> =
            update(params.toBuilder().grantId(grantId).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(params: GrantUpdateParams): HttpResponseFor<Grant> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: GrantUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Grant>

        /**
         * Returns a raw HTTP response for `get /api/v2/organizations/{organization_id}/grants`, but
         * is otherwise the same as [GrantService.list].
         */
        @MustBeClosed
        fun list(organizationId: String): HttpResponseFor<GrantListPage> =
            list(organizationId, GrantListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            organizationId: String,
            params: GrantListParams = GrantListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<GrantListPage> =
            list(params.toBuilder().organizationId(organizationId).build(), requestOptions)

        /** @see list */
        @MustBeClosed
        fun list(
            organizationId: String,
            params: GrantListParams = GrantListParams.none(),
        ): HttpResponseFor<GrantListPage> = list(organizationId, params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: GrantListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<GrantListPage>

        /** @see list */
        @MustBeClosed
        fun list(params: GrantListParams): HttpResponseFor<GrantListPage> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            organizationId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<GrantListPage> =
            list(organizationId, GrantListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete
         * /api/v2/organizations/{organization_id}/grants/{grant_id}`, but is otherwise the same as
         * [GrantService.delete].
         */
        @MustBeClosed
        fun delete(grantId: String, params: GrantDeleteParams): HttpResponse =
            delete(grantId, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            grantId: String,
            params: GrantDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse = delete(params.toBuilder().grantId(grantId).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(params: GrantDeleteParams): HttpResponse = delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: GrantDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse
    }
}
