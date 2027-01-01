// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.services.async.organizations

import ai.llamaindex.llamacloud.core.ClientOptions
import ai.llamaindex.llamacloud.core.RequestOptions
import ai.llamaindex.llamacloud.core.http.HttpResponseFor
import ai.llamaindex.llamacloud.models.organizations.users.MemberAccess
import ai.llamaindex.llamacloud.models.organizations.users.UserSetAccessParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface UserServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): UserServiceAsync

    /**
     * Set every role a member holds in the organization, replacing the ones they hold now.
     *
     * The changes apply together or not at all. Returns the member's grants afterwards. Needs the
     * `admin` role on the organization: other members get 404, as if it didn't exist, and a
     * project-scoped API key gets 403.
     */
    fun setAccess(userId: String, params: UserSetAccessParams): CompletableFuture<MemberAccess> =
        setAccess(userId, params, RequestOptions.none())

    /** @see setAccess */
    fun setAccess(
        userId: String,
        params: UserSetAccessParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<MemberAccess> =
        setAccess(params.toBuilder().userId(userId).build(), requestOptions)

    /** @see setAccess */
    fun setAccess(params: UserSetAccessParams): CompletableFuture<MemberAccess> =
        setAccess(params, RequestOptions.none())

    /** @see setAccess */
    fun setAccess(
        params: UserSetAccessParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<MemberAccess>

    /** A view of [UserServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): UserServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `put
         * /api/v2/organizations/{organization_id}/users/{user_id}/access`, but is otherwise the
         * same as [UserServiceAsync.setAccess].
         */
        fun setAccess(
            userId: String,
            params: UserSetAccessParams,
        ): CompletableFuture<HttpResponseFor<MemberAccess>> =
            setAccess(userId, params, RequestOptions.none())

        /** @see setAccess */
        fun setAccess(
            userId: String,
            params: UserSetAccessParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<MemberAccess>> =
            setAccess(params.toBuilder().userId(userId).build(), requestOptions)

        /** @see setAccess */
        fun setAccess(
            params: UserSetAccessParams
        ): CompletableFuture<HttpResponseFor<MemberAccess>> =
            setAccess(params, RequestOptions.none())

        /** @see setAccess */
        fun setAccess(
            params: UserSetAccessParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<MemberAccess>>
    }
}
