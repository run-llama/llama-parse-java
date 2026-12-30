// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.models.split

import ai.llamaindex.llamacloud.core.Enum
import ai.llamaindex.llamacloud.core.ExcludeMissing
import ai.llamaindex.llamacloud.core.JsonField
import ai.llamaindex.llamacloud.core.JsonMissing
import ai.llamaindex.llamacloud.core.JsonValue
import ai.llamaindex.llamacloud.core.Params
import ai.llamaindex.llamacloud.core.checkKnown
import ai.llamaindex.llamacloud.core.checkRequired
import ai.llamaindex.llamacloud.core.http.Headers
import ai.llamaindex.llamacloud.core.http.QueryParams
import ai.llamaindex.llamacloud.core.toImmutable
import ai.llamaindex.llamacloud.errors.LlamaCloudInvalidDataException
import ai.llamaindex.llamacloud.models.beta.split.SplitCategory
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Create a split job.
 *
 * ## Document input
 *
 * Set `file_input` to a file ID or a completed parse job ID (`pjb-...`). Supplying a parse job
 * reuses its output instead of reading the document again.
 *
 * ## Page selection
 *
 * `configuration.target_pages` selects which pages of a supplied parse job to split (1-based;
 * `1-50`, `1,3,5-7`). Pages are read in ascending document order, and each segment's `pages` are
 * the parse job's own page numbers, so segments map straight back to the original document.
 * Requires a parse job as `file_input`; passing it with a file ID returns 400.
 *
 * ## Parse settings
 *
 * `configuration.parse_tier` and `configuration.parse_config_id` control how the document is read
 * before splitting; both are ignored when a parse job is supplied. A parse configuration restricted
 * to a page subset (`target_pages` or `max_pages`) is rejected, since split results always number
 * pages relative to the full document.
 *
 * The job runs asynchronously. Poll `GET /split/jobs/{split_job_id}` or register a webhook to
 * monitor completion.
 */
class SplitCreateParams
private constructor(
    private val organizationId: String?,
    private val projectId: String?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun organizationId(): Optional<String> = Optional.ofNullable(organizationId)

    fun projectId(): Optional<String> = Optional.ofNullable(projectId)

    /**
     * File ID or parse job ID
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun fileInput(): String = body.fileInput()

    /**
     * Split configuration with categories and splitting strategy.
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun configuration(): Optional<Configuration> = body.configuration()

    /**
     * Saved configuration ID
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun configurationId(): Optional<String> = body.configurationId()

    /**
     * Idempotency key scoped to the project. Reusing a key returns the original job; the new
     * request body is ignored.
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun transactionId(): Optional<String> = body.transactionId()

    /**
     * IDs of saved webhook configurations to notify for this job.
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun webhookConfigurationIds(): Optional<List<String>> = body.webhookConfigurationIds()

    /**
     * Outbound webhook endpoints to notify on job status changes
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun webhookConfigurations(): Optional<List<WebhookConfiguration>> = body.webhookConfigurations()

    /**
     * Returns the raw JSON value of [fileInput].
     *
     * Unlike [fileInput], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _fileInput(): JsonField<String> = body._fileInput()

    /**
     * Returns the raw JSON value of [configuration].
     *
     * Unlike [configuration], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _configuration(): JsonField<Configuration> = body._configuration()

    /**
     * Returns the raw JSON value of [configurationId].
     *
     * Unlike [configurationId], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _configurationId(): JsonField<String> = body._configurationId()

    /**
     * Returns the raw JSON value of [transactionId].
     *
     * Unlike [transactionId], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _transactionId(): JsonField<String> = body._transactionId()

    /**
     * Returns the raw JSON value of [webhookConfigurationIds].
     *
     * Unlike [webhookConfigurationIds], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _webhookConfigurationIds(): JsonField<List<String>> = body._webhookConfigurationIds()

    /**
     * Returns the raw JSON value of [webhookConfigurations].
     *
     * Unlike [webhookConfigurations], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _webhookConfigurations(): JsonField<List<WebhookConfiguration>> =
        body._webhookConfigurations()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [SplitCreateParams].
         *
         * The following fields are required:
         * ```java
         * .fileInput()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [SplitCreateParams]. */
    class Builder internal constructor() {

        private var organizationId: String? = null
        private var projectId: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(splitCreateParams: SplitCreateParams) = apply {
            organizationId = splitCreateParams.organizationId
            projectId = splitCreateParams.projectId
            body = splitCreateParams.body.toBuilder()
            additionalHeaders = splitCreateParams.additionalHeaders.toBuilder()
            additionalQueryParams = splitCreateParams.additionalQueryParams.toBuilder()
        }

        fun organizationId(organizationId: String?) = apply { this.organizationId = organizationId }

        /** Alias for calling [Builder.organizationId] with `organizationId.orElse(null)`. */
        fun organizationId(organizationId: Optional<String>) =
            organizationId(organizationId.getOrNull())

        fun projectId(projectId: String?) = apply { this.projectId = projectId }

        /** Alias for calling [Builder.projectId] with `projectId.orElse(null)`. */
        fun projectId(projectId: Optional<String>) = projectId(projectId.getOrNull())

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [fileInput]
         * - [configuration]
         * - [configurationId]
         * - [transactionId]
         * - [webhookConfigurationIds]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /** File ID or parse job ID */
        fun fileInput(fileInput: String) = apply { body.fileInput(fileInput) }

        /**
         * Sets [Builder.fileInput] to an arbitrary JSON value.
         *
         * You should usually call [Builder.fileInput] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun fileInput(fileInput: JsonField<String>) = apply { body.fileInput(fileInput) }

        /** Split configuration with categories and splitting strategy. */
        fun configuration(configuration: Configuration?) = apply {
            body.configuration(configuration)
        }

        /** Alias for calling [Builder.configuration] with `configuration.orElse(null)`. */
        fun configuration(configuration: Optional<Configuration>) =
            configuration(configuration.getOrNull())

        /**
         * Sets [Builder.configuration] to an arbitrary JSON value.
         *
         * You should usually call [Builder.configuration] with a well-typed [Configuration] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun configuration(configuration: JsonField<Configuration>) = apply {
            body.configuration(configuration)
        }

        /** Saved configuration ID */
        fun configurationId(configurationId: String?) = apply {
            body.configurationId(configurationId)
        }

        /** Alias for calling [Builder.configurationId] with `configurationId.orElse(null)`. */
        fun configurationId(configurationId: Optional<String>) =
            configurationId(configurationId.getOrNull())

        /**
         * Sets [Builder.configurationId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.configurationId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun configurationId(configurationId: JsonField<String>) = apply {
            body.configurationId(configurationId)
        }

        /**
         * Idempotency key scoped to the project. Reusing a key returns the original job; the new
         * request body is ignored.
         */
        fun transactionId(transactionId: String?) = apply { body.transactionId(transactionId) }

        /** Alias for calling [Builder.transactionId] with `transactionId.orElse(null)`. */
        fun transactionId(transactionId: Optional<String>) =
            transactionId(transactionId.getOrNull())

        /**
         * Sets [Builder.transactionId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.transactionId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun transactionId(transactionId: JsonField<String>) = apply {
            body.transactionId(transactionId)
        }

        /** IDs of saved webhook configurations to notify for this job. */
        fun webhookConfigurationIds(webhookConfigurationIds: List<String>?) = apply {
            body.webhookConfigurationIds(webhookConfigurationIds)
        }

        /**
         * Alias for calling [Builder.webhookConfigurationIds] with
         * `webhookConfigurationIds.orElse(null)`.
         */
        fun webhookConfigurationIds(webhookConfigurationIds: Optional<List<String>>) =
            webhookConfigurationIds(webhookConfigurationIds.getOrNull())

        /**
         * Sets [Builder.webhookConfigurationIds] to an arbitrary JSON value.
         *
         * You should usually call [Builder.webhookConfigurationIds] with a well-typed
         * `List<String>` value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun webhookConfigurationIds(webhookConfigurationIds: JsonField<List<String>>) = apply {
            body.webhookConfigurationIds(webhookConfigurationIds)
        }

        /**
         * Adds a single [String] to [webhookConfigurationIds].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addWebhookConfigurationId(webhookConfigurationId: String) = apply {
            body.addWebhookConfigurationId(webhookConfigurationId)
        }

        /** Outbound webhook endpoints to notify on job status changes */
        fun webhookConfigurations(webhookConfigurations: List<WebhookConfiguration>?) = apply {
            body.webhookConfigurations(webhookConfigurations)
        }

        /**
         * Alias for calling [Builder.webhookConfigurations] with
         * `webhookConfigurations.orElse(null)`.
         */
        fun webhookConfigurations(webhookConfigurations: Optional<List<WebhookConfiguration>>) =
            webhookConfigurations(webhookConfigurations.getOrNull())

        /**
         * Sets [Builder.webhookConfigurations] to an arbitrary JSON value.
         *
         * You should usually call [Builder.webhookConfigurations] with a well-typed
         * `List<WebhookConfiguration>` value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun webhookConfigurations(webhookConfigurations: JsonField<List<WebhookConfiguration>>) =
            apply {
                body.webhookConfigurations(webhookConfigurations)
            }

        /**
         * Adds a single [WebhookConfiguration] to [webhookConfigurations].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addWebhookConfiguration(webhookConfiguration: WebhookConfiguration) = apply {
            body.addWebhookConfiguration(webhookConfiguration)
        }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            body.additionalProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            body.putAdditionalProperty(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.putAllAdditionalProperties(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply { body.removeAdditionalProperty(key) }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            body.removeAllAdditionalProperties(keys)
        }

        fun additionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { additionalHeaders.remove(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply { additionalQueryParams.remove(key) }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        /**
         * Returns an immutable instance of [SplitCreateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .fileInput()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): SplitCreateParams =
            SplitCreateParams(
                organizationId,
                projectId,
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                organizationId?.let { put("organization_id", it) }
                projectId?.let { put("project_id", it) }
                putAll(additionalQueryParams)
            }
            .build()

    /** Create a split job. */
    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val fileInput: JsonField<String>,
        private val configuration: JsonField<Configuration>,
        private val configurationId: JsonField<String>,
        private val transactionId: JsonField<String>,
        private val webhookConfigurationIds: JsonField<List<String>>,
        private val webhookConfigurations: JsonField<List<WebhookConfiguration>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("file_input")
            @ExcludeMissing
            fileInput: JsonField<String> = JsonMissing.of(),
            @JsonProperty("configuration")
            @ExcludeMissing
            configuration: JsonField<Configuration> = JsonMissing.of(),
            @JsonProperty("configuration_id")
            @ExcludeMissing
            configurationId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("transaction_id")
            @ExcludeMissing
            transactionId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("webhook_configuration_ids")
            @ExcludeMissing
            webhookConfigurationIds: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("webhook_configurations")
            @ExcludeMissing
            webhookConfigurations: JsonField<List<WebhookConfiguration>> = JsonMissing.of(),
        ) : this(
            fileInput,
            configuration,
            configurationId,
            transactionId,
            webhookConfigurationIds,
            webhookConfigurations,
            mutableMapOf(),
        )

        /**
         * File ID or parse job ID
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun fileInput(): String = fileInput.getRequired("file_input")

        /**
         * Split configuration with categories and splitting strategy.
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun configuration(): Optional<Configuration> = configuration.getOptional("configuration")

        /**
         * Saved configuration ID
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun configurationId(): Optional<String> = configurationId.getOptional("configuration_id")

        /**
         * Idempotency key scoped to the project. Reusing a key returns the original job; the new
         * request body is ignored.
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun transactionId(): Optional<String> = transactionId.getOptional("transaction_id")

        /**
         * IDs of saved webhook configurations to notify for this job.
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun webhookConfigurationIds(): Optional<List<String>> =
            webhookConfigurationIds.getOptional("webhook_configuration_ids")

        /**
         * Outbound webhook endpoints to notify on job status changes
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun webhookConfigurations(): Optional<List<WebhookConfiguration>> =
            webhookConfigurations.getOptional("webhook_configurations")

        /**
         * Returns the raw JSON value of [fileInput].
         *
         * Unlike [fileInput], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("file_input") @ExcludeMissing fun _fileInput(): JsonField<String> = fileInput

        /**
         * Returns the raw JSON value of [configuration].
         *
         * Unlike [configuration], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("configuration")
        @ExcludeMissing
        fun _configuration(): JsonField<Configuration> = configuration

        /**
         * Returns the raw JSON value of [configurationId].
         *
         * Unlike [configurationId], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("configuration_id")
        @ExcludeMissing
        fun _configurationId(): JsonField<String> = configurationId

        /**
         * Returns the raw JSON value of [transactionId].
         *
         * Unlike [transactionId], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("transaction_id")
        @ExcludeMissing
        fun _transactionId(): JsonField<String> = transactionId

        /**
         * Returns the raw JSON value of [webhookConfigurationIds].
         *
         * Unlike [webhookConfigurationIds], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("webhook_configuration_ids")
        @ExcludeMissing
        fun _webhookConfigurationIds(): JsonField<List<String>> = webhookConfigurationIds

        /**
         * Returns the raw JSON value of [webhookConfigurations].
         *
         * Unlike [webhookConfigurations], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("webhook_configurations")
        @ExcludeMissing
        fun _webhookConfigurations(): JsonField<List<WebhookConfiguration>> = webhookConfigurations

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [Body].
             *
             * The following fields are required:
             * ```java
             * .fileInput()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var fileInput: JsonField<String>? = null
            private var configuration: JsonField<Configuration> = JsonMissing.of()
            private var configurationId: JsonField<String> = JsonMissing.of()
            private var transactionId: JsonField<String> = JsonMissing.of()
            private var webhookConfigurationIds: JsonField<MutableList<String>>? = null
            private var webhookConfigurations: JsonField<MutableList<WebhookConfiguration>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                fileInput = body.fileInput
                configuration = body.configuration
                configurationId = body.configurationId
                transactionId = body.transactionId
                webhookConfigurationIds = body.webhookConfigurationIds.map { it.toMutableList() }
                webhookConfigurations = body.webhookConfigurations.map { it.toMutableList() }
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /** File ID or parse job ID */
            fun fileInput(fileInput: String) = fileInput(JsonField.of(fileInput))

            /**
             * Sets [Builder.fileInput] to an arbitrary JSON value.
             *
             * You should usually call [Builder.fileInput] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun fileInput(fileInput: JsonField<String>) = apply { this.fileInput = fileInput }

            /** Split configuration with categories and splitting strategy. */
            fun configuration(configuration: Configuration?) =
                configuration(JsonField.ofNullable(configuration))

            /** Alias for calling [Builder.configuration] with `configuration.orElse(null)`. */
            fun configuration(configuration: Optional<Configuration>) =
                configuration(configuration.getOrNull())

            /**
             * Sets [Builder.configuration] to an arbitrary JSON value.
             *
             * You should usually call [Builder.configuration] with a well-typed [Configuration]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun configuration(configuration: JsonField<Configuration>) = apply {
                this.configuration = configuration
            }

            /** Saved configuration ID */
            fun configurationId(configurationId: String?) =
                configurationId(JsonField.ofNullable(configurationId))

            /** Alias for calling [Builder.configurationId] with `configurationId.orElse(null)`. */
            fun configurationId(configurationId: Optional<String>) =
                configurationId(configurationId.getOrNull())

            /**
             * Sets [Builder.configurationId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.configurationId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun configurationId(configurationId: JsonField<String>) = apply {
                this.configurationId = configurationId
            }

            /**
             * Idempotency key scoped to the project. Reusing a key returns the original job; the
             * new request body is ignored.
             */
            fun transactionId(transactionId: String?) =
                transactionId(JsonField.ofNullable(transactionId))

            /** Alias for calling [Builder.transactionId] with `transactionId.orElse(null)`. */
            fun transactionId(transactionId: Optional<String>) =
                transactionId(transactionId.getOrNull())

            /**
             * Sets [Builder.transactionId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.transactionId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun transactionId(transactionId: JsonField<String>) = apply {
                this.transactionId = transactionId
            }

            /** IDs of saved webhook configurations to notify for this job. */
            fun webhookConfigurationIds(webhookConfigurationIds: List<String>?) =
                webhookConfigurationIds(JsonField.ofNullable(webhookConfigurationIds))

            /**
             * Alias for calling [Builder.webhookConfigurationIds] with
             * `webhookConfigurationIds.orElse(null)`.
             */
            fun webhookConfigurationIds(webhookConfigurationIds: Optional<List<String>>) =
                webhookConfigurationIds(webhookConfigurationIds.getOrNull())

            /**
             * Sets [Builder.webhookConfigurationIds] to an arbitrary JSON value.
             *
             * You should usually call [Builder.webhookConfigurationIds] with a well-typed
             * `List<String>` value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun webhookConfigurationIds(webhookConfigurationIds: JsonField<List<String>>) = apply {
                this.webhookConfigurationIds = webhookConfigurationIds.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [webhookConfigurationIds].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addWebhookConfigurationId(webhookConfigurationId: String) = apply {
                webhookConfigurationIds =
                    (webhookConfigurationIds ?: JsonField.of(mutableListOf())).also {
                        checkKnown("webhookConfigurationIds", it).add(webhookConfigurationId)
                    }
            }

            /** Outbound webhook endpoints to notify on job status changes */
            fun webhookConfigurations(webhookConfigurations: List<WebhookConfiguration>?) =
                webhookConfigurations(JsonField.ofNullable(webhookConfigurations))

            /**
             * Alias for calling [Builder.webhookConfigurations] with
             * `webhookConfigurations.orElse(null)`.
             */
            fun webhookConfigurations(webhookConfigurations: Optional<List<WebhookConfiguration>>) =
                webhookConfigurations(webhookConfigurations.getOrNull())

            /**
             * Sets [Builder.webhookConfigurations] to an arbitrary JSON value.
             *
             * You should usually call [Builder.webhookConfigurations] with a well-typed
             * `List<WebhookConfiguration>` value instead. This method is primarily for setting the
             * field to an undocumented or not yet supported value.
             */
            fun webhookConfigurations(
                webhookConfigurations: JsonField<List<WebhookConfiguration>>
            ) = apply {
                this.webhookConfigurations = webhookConfigurations.map { it.toMutableList() }
            }

            /**
             * Adds a single [WebhookConfiguration] to [webhookConfigurations].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addWebhookConfiguration(webhookConfiguration: WebhookConfiguration) = apply {
                webhookConfigurations =
                    (webhookConfigurations ?: JsonField.of(mutableListOf())).also {
                        checkKnown("webhookConfigurations", it).add(webhookConfiguration)
                    }
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .fileInput()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("fileInput", fileInput),
                    configuration,
                    configurationId,
                    transactionId,
                    (webhookConfigurationIds ?: JsonMissing.of()).map { it.toImmutable() },
                    (webhookConfigurations ?: JsonMissing.of()).map { it.toImmutable() },
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws LlamaCloudInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            fileInput()
            configuration().ifPresent { it.validate() }
            configurationId()
            transactionId()
            webhookConfigurationIds()
            webhookConfigurations().ifPresent { it.forEach { it.validate() } }
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: LlamaCloudInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (if (fileInput.asKnown().isPresent) 1 else 0) +
                (configuration.asKnown().getOrNull()?.validity() ?: 0) +
                (if (configurationId.asKnown().isPresent) 1 else 0) +
                (if (transactionId.asKnown().isPresent) 1 else 0) +
                (webhookConfigurationIds.asKnown().getOrNull()?.size ?: 0) +
                (webhookConfigurations.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                fileInput == other.fileInput &&
                configuration == other.configuration &&
                configurationId == other.configurationId &&
                transactionId == other.transactionId &&
                webhookConfigurationIds == other.webhookConfigurationIds &&
                webhookConfigurations == other.webhookConfigurations &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                fileInput,
                configuration,
                configurationId,
                transactionId,
                webhookConfigurationIds,
                webhookConfigurations,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{fileInput=$fileInput, configuration=$configuration, configurationId=$configurationId, transactionId=$transactionId, webhookConfigurationIds=$webhookConfigurationIds, webhookConfigurations=$webhookConfigurations, additionalProperties=$additionalProperties}"
    }

    /** Split configuration with categories and splitting strategy. */
    class Configuration
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val categories: JsonField<List<SplitCategory>>,
        private val disableCache: JsonField<Boolean>,
        private val parseConfigId: JsonField<String>,
        private val parseTier: JsonField<ParseTier>,
        private val splittingStrategy: JsonField<SplittingStrategy>,
        private val targetPages: JsonField<String>,
        private val version: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("categories")
            @ExcludeMissing
            categories: JsonField<List<SplitCategory>> = JsonMissing.of(),
            @JsonProperty("disable_cache")
            @ExcludeMissing
            disableCache: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("parse_config_id")
            @ExcludeMissing
            parseConfigId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("parse_tier")
            @ExcludeMissing
            parseTier: JsonField<ParseTier> = JsonMissing.of(),
            @JsonProperty("splitting_strategy")
            @ExcludeMissing
            splittingStrategy: JsonField<SplittingStrategy> = JsonMissing.of(),
            @JsonProperty("target_pages")
            @ExcludeMissing
            targetPages: JsonField<String> = JsonMissing.of(),
            @JsonProperty("version") @ExcludeMissing version: JsonField<String> = JsonMissing.of(),
        ) : this(
            categories,
            disableCache,
            parseConfigId,
            parseTier,
            splittingStrategy,
            targetPages,
            version,
            mutableMapOf(),
        )

        /**
         * Categories to split documents into. Names must be unique; 'uncategorized' is reserved
         * unless allow_uncategorized is 'forbid'.
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun categories(): List<SplitCategory> = categories.getRequired("categories")

        /**
         * Disable reuse and storage of Split results.
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun disableCache(): Optional<Boolean> = disableCache.getOptional("disable_cache")

        /**
         * Saved parse configuration ID to control how the document is parsed before splitting.
         * Takes precedence over parse_tier. Configurations that restrict pages (`target_pages` or
         * `max_pages` on the parse configuration) are rejected: split results number pages relative
         * to the full document. Ignored when a completed parse job is supplied as file_input.
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun parseConfigId(): Optional<String> = parseConfigId.getOptional("parse_config_id")

        /**
         * Parse tier used to read the document before splitting. Defaults to fast. Ignored when a
         * completed parse job is supplied as file_input.
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun parseTier(): Optional<ParseTier> = parseTier.getOptional("parse_tier")

        /**
         * Strategy for splitting documents.
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun splittingStrategy(): Optional<SplittingStrategy> =
            splittingStrategy.getOptional("splitting_strategy")

        /**
         * Comma-separated page numbers or ranges to split (1-based). Pages are split in the order
         * listed. Omit to split all pages. Requires a completed parse job as file_input.
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun targetPages(): Optional<String> = targetPages.getOptional("target_pages")

        /**
         * Split version to run. Omit for the current release. Preview versions are selectable by
         * name and never resolved automatically.
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun version(): Optional<String> = version.getOptional("version")

        /**
         * Returns the raw JSON value of [categories].
         *
         * Unlike [categories], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("categories")
        @ExcludeMissing
        fun _categories(): JsonField<List<SplitCategory>> = categories

        /**
         * Returns the raw JSON value of [disableCache].
         *
         * Unlike [disableCache], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("disable_cache")
        @ExcludeMissing
        fun _disableCache(): JsonField<Boolean> = disableCache

        /**
         * Returns the raw JSON value of [parseConfigId].
         *
         * Unlike [parseConfigId], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("parse_config_id")
        @ExcludeMissing
        fun _parseConfigId(): JsonField<String> = parseConfigId

        /**
         * Returns the raw JSON value of [parseTier].
         *
         * Unlike [parseTier], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("parse_tier")
        @ExcludeMissing
        fun _parseTier(): JsonField<ParseTier> = parseTier

        /**
         * Returns the raw JSON value of [splittingStrategy].
         *
         * Unlike [splittingStrategy], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("splitting_strategy")
        @ExcludeMissing
        fun _splittingStrategy(): JsonField<SplittingStrategy> = splittingStrategy

        /**
         * Returns the raw JSON value of [targetPages].
         *
         * Unlike [targetPages], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("target_pages")
        @ExcludeMissing
        fun _targetPages(): JsonField<String> = targetPages

        /**
         * Returns the raw JSON value of [version].
         *
         * Unlike [version], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("version") @ExcludeMissing fun _version(): JsonField<String> = version

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [Configuration].
             *
             * The following fields are required:
             * ```java
             * .categories()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Configuration]. */
        class Builder internal constructor() {

            private var categories: JsonField<MutableList<SplitCategory>>? = null
            private var disableCache: JsonField<Boolean> = JsonMissing.of()
            private var parseConfigId: JsonField<String> = JsonMissing.of()
            private var parseTier: JsonField<ParseTier> = JsonMissing.of()
            private var splittingStrategy: JsonField<SplittingStrategy> = JsonMissing.of()
            private var targetPages: JsonField<String> = JsonMissing.of()
            private var version: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(configuration: Configuration) = apply {
                categories = configuration.categories.map { it.toMutableList() }
                disableCache = configuration.disableCache
                parseConfigId = configuration.parseConfigId
                parseTier = configuration.parseTier
                splittingStrategy = configuration.splittingStrategy
                targetPages = configuration.targetPages
                version = configuration.version
                additionalProperties = configuration.additionalProperties.toMutableMap()
            }

            /**
             * Categories to split documents into. Names must be unique; 'uncategorized' is reserved
             * unless allow_uncategorized is 'forbid'.
             */
            fun categories(categories: List<SplitCategory>) = categories(JsonField.of(categories))

            /**
             * Sets [Builder.categories] to an arbitrary JSON value.
             *
             * You should usually call [Builder.categories] with a well-typed `List<SplitCategory>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun categories(categories: JsonField<List<SplitCategory>>) = apply {
                this.categories = categories.map { it.toMutableList() }
            }

            /**
             * Adds a single [SplitCategory] to [categories].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addCategory(category: SplitCategory) = apply {
                categories =
                    (categories ?: JsonField.of(mutableListOf())).also {
                        checkKnown("categories", it).add(category)
                    }
            }

            /** Disable reuse and storage of Split results. */
            fun disableCache(disableCache: Boolean) = disableCache(JsonField.of(disableCache))

            /**
             * Sets [Builder.disableCache] to an arbitrary JSON value.
             *
             * You should usually call [Builder.disableCache] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun disableCache(disableCache: JsonField<Boolean>) = apply {
                this.disableCache = disableCache
            }

            /**
             * Saved parse configuration ID to control how the document is parsed before splitting.
             * Takes precedence over parse_tier. Configurations that restrict pages (`target_pages`
             * or `max_pages` on the parse configuration) are rejected: split results number pages
             * relative to the full document. Ignored when a completed parse job is supplied as
             * file_input.
             */
            fun parseConfigId(parseConfigId: String?) =
                parseConfigId(JsonField.ofNullable(parseConfigId))

            /** Alias for calling [Builder.parseConfigId] with `parseConfigId.orElse(null)`. */
            fun parseConfigId(parseConfigId: Optional<String>) =
                parseConfigId(parseConfigId.getOrNull())

            /**
             * Sets [Builder.parseConfigId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.parseConfigId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun parseConfigId(parseConfigId: JsonField<String>) = apply {
                this.parseConfigId = parseConfigId
            }

            /**
             * Parse tier used to read the document before splitting. Defaults to fast. Ignored when
             * a completed parse job is supplied as file_input.
             */
            fun parseTier(parseTier: ParseTier?) = parseTier(JsonField.ofNullable(parseTier))

            /** Alias for calling [Builder.parseTier] with `parseTier.orElse(null)`. */
            fun parseTier(parseTier: Optional<ParseTier>) = parseTier(parseTier.getOrNull())

            /**
             * Sets [Builder.parseTier] to an arbitrary JSON value.
             *
             * You should usually call [Builder.parseTier] with a well-typed [ParseTier] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun parseTier(parseTier: JsonField<ParseTier>) = apply { this.parseTier = parseTier }

            /** Strategy for splitting documents. */
            fun splittingStrategy(splittingStrategy: SplittingStrategy) =
                splittingStrategy(JsonField.of(splittingStrategy))

            /**
             * Sets [Builder.splittingStrategy] to an arbitrary JSON value.
             *
             * You should usually call [Builder.splittingStrategy] with a well-typed
             * [SplittingStrategy] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun splittingStrategy(splittingStrategy: JsonField<SplittingStrategy>) = apply {
                this.splittingStrategy = splittingStrategy
            }

            /**
             * Comma-separated page numbers or ranges to split (1-based). Pages are split in the
             * order listed. Omit to split all pages. Requires a completed parse job as file_input.
             */
            fun targetPages(targetPages: String?) = targetPages(JsonField.ofNullable(targetPages))

            /** Alias for calling [Builder.targetPages] with `targetPages.orElse(null)`. */
            fun targetPages(targetPages: Optional<String>) = targetPages(targetPages.getOrNull())

            /**
             * Sets [Builder.targetPages] to an arbitrary JSON value.
             *
             * You should usually call [Builder.targetPages] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun targetPages(targetPages: JsonField<String>) = apply {
                this.targetPages = targetPages
            }

            /**
             * Split version to run. Omit for the current release. Preview versions are selectable
             * by name and never resolved automatically.
             */
            fun version(version: String?) = version(JsonField.ofNullable(version))

            /** Alias for calling [Builder.version] with `version.orElse(null)`. */
            fun version(version: Optional<String>) = version(version.getOrNull())

            /**
             * Sets [Builder.version] to an arbitrary JSON value.
             *
             * You should usually call [Builder.version] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun version(version: JsonField<String>) = apply { this.version = version }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [Configuration].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .categories()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Configuration =
                Configuration(
                    checkRequired("categories", categories).map { it.toImmutable() },
                    disableCache,
                    parseConfigId,
                    parseTier,
                    splittingStrategy,
                    targetPages,
                    version,
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws LlamaCloudInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Configuration = apply {
            if (validated) {
                return@apply
            }

            categories().forEach { it.validate() }
            disableCache()
            parseConfigId()
            parseTier().ifPresent { it.validate() }
            splittingStrategy().ifPresent { it.validate() }
            targetPages()
            version()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: LlamaCloudInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (categories.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (disableCache.asKnown().isPresent) 1 else 0) +
                (if (parseConfigId.asKnown().isPresent) 1 else 0) +
                (parseTier.asKnown().getOrNull()?.validity() ?: 0) +
                (splittingStrategy.asKnown().getOrNull()?.validity() ?: 0) +
                (if (targetPages.asKnown().isPresent) 1 else 0) +
                (if (version.asKnown().isPresent) 1 else 0)

        /**
         * Parse tier used to read the document before splitting. Defaults to fast. Ignored when a
         * completed parse job is supplied as file_input.
         */
        class ParseTier @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val AGENTIC = of("agentic")

                @JvmField val AGENTIC_PLUS = of("agentic_plus")

                @JvmField val COST_EFFECTIVE = of("cost_effective")

                @JvmField val FAST = of("fast")

                @JvmStatic fun of(value: String) = ParseTier(JsonField.of(value))
            }

            /** An enum containing [ParseTier]'s known values. */
            enum class Known {
                AGENTIC,
                AGENTIC_PLUS,
                COST_EFFECTIVE,
                FAST,
            }

            /**
             * An enum containing [ParseTier]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [ParseTier] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                AGENTIC,
                AGENTIC_PLUS,
                COST_EFFECTIVE,
                FAST,
                /**
                 * An enum member indicating that [ParseTier] was instantiated with an unknown
                 * value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    AGENTIC -> Value.AGENTIC
                    AGENTIC_PLUS -> Value.AGENTIC_PLUS
                    COST_EFFECTIVE -> Value.COST_EFFECTIVE
                    FAST -> Value.FAST
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws LlamaCloudInvalidDataException if this class instance's value is a not a
             *   known member.
             */
            fun known(): Known =
                when (this) {
                    AGENTIC -> Known.AGENTIC
                    AGENTIC_PLUS -> Known.AGENTIC_PLUS
                    COST_EFFECTIVE -> Known.COST_EFFECTIVE
                    FAST -> Known.FAST
                    else -> throw LlamaCloudInvalidDataException("Unknown ParseTier: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws LlamaCloudInvalidDataException if this class instance's value does not have
             *   the expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    LlamaCloudInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LlamaCloudInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): ParseTier = apply {
                if (validated) {
                    return@apply
                }

                known()
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: LlamaCloudInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is ParseTier && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        /** Strategy for splitting documents. */
        class SplittingStrategy
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val allowUncategorized: JsonField<AllowUncategorized>,
            private val customInstructions: JsonField<String>,
            private val minPagesPerSplit: JsonField<Long>,
            private val segmentBoundary: JsonField<SegmentBoundary>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("allow_uncategorized")
                @ExcludeMissing
                allowUncategorized: JsonField<AllowUncategorized> = JsonMissing.of(),
                @JsonProperty("custom_instructions")
                @ExcludeMissing
                customInstructions: JsonField<String> = JsonMissing.of(),
                @JsonProperty("min_pages_per_split")
                @ExcludeMissing
                minPagesPerSplit: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("segment_boundary")
                @ExcludeMissing
                segmentBoundary: JsonField<SegmentBoundary> = JsonMissing.of(),
            ) : this(
                allowUncategorized,
                customInstructions,
                minPagesPerSplit,
                segmentBoundary,
                mutableMapOf(),
            )

            /**
             * Controls handling of pages that don't match any category. 'include': pages can be
             * grouped as 'uncategorized' and included in results. 'forbid': all pages must be
             * assigned to a defined category. 'omit': pages can be classified as 'uncategorized'
             * but are excluded from results.
             *
             * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun allowUncategorized(): Optional<AllowUncategorized> =
                allowUncategorized.getOptional("allow_uncategorized")

            /**
             * Free-form guidance for where segment boundaries are placed.
             *
             * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun customInstructions(): Optional<String> =
                customInstructions.getOptional("custom_instructions")

            /**
             * Minimum pages per segment. Shorter segments are merged into an adjacent segment; 1
             * disables merging.
             *
             * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun minPagesPerSplit(): Optional<Long> =
                minPagesPerSplit.getOptional("min_pages_per_split")

            /**
             * Where a new segment starts: document at each new document, category wherever the
             * category changes. Unset means document. category requires version 1.3.0 or later.
             *
             * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun segmentBoundary(): Optional<SegmentBoundary> =
                segmentBoundary.getOptional("segment_boundary")

            /**
             * Returns the raw JSON value of [allowUncategorized].
             *
             * Unlike [allowUncategorized], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("allow_uncategorized")
            @ExcludeMissing
            fun _allowUncategorized(): JsonField<AllowUncategorized> = allowUncategorized

            /**
             * Returns the raw JSON value of [customInstructions].
             *
             * Unlike [customInstructions], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("custom_instructions")
            @ExcludeMissing
            fun _customInstructions(): JsonField<String> = customInstructions

            /**
             * Returns the raw JSON value of [minPagesPerSplit].
             *
             * Unlike [minPagesPerSplit], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("min_pages_per_split")
            @ExcludeMissing
            fun _minPagesPerSplit(): JsonField<Long> = minPagesPerSplit

            /**
             * Returns the raw JSON value of [segmentBoundary].
             *
             * Unlike [segmentBoundary], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("segment_boundary")
            @ExcludeMissing
            fun _segmentBoundary(): JsonField<SegmentBoundary> = segmentBoundary

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            @JsonAnyGetter
            @ExcludeMissing
            fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            fun toBuilder() = Builder().from(this)

            companion object {

                /**
                 * Returns a mutable builder for constructing an instance of [SplittingStrategy].
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [SplittingStrategy]. */
            class Builder internal constructor() {

                private var allowUncategorized: JsonField<AllowUncategorized> = JsonMissing.of()
                private var customInstructions: JsonField<String> = JsonMissing.of()
                private var minPagesPerSplit: JsonField<Long> = JsonMissing.of()
                private var segmentBoundary: JsonField<SegmentBoundary> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(splittingStrategy: SplittingStrategy) = apply {
                    allowUncategorized = splittingStrategy.allowUncategorized
                    customInstructions = splittingStrategy.customInstructions
                    minPagesPerSplit = splittingStrategy.minPagesPerSplit
                    segmentBoundary = splittingStrategy.segmentBoundary
                    additionalProperties = splittingStrategy.additionalProperties.toMutableMap()
                }

                /**
                 * Controls handling of pages that don't match any category. 'include': pages can be
                 * grouped as 'uncategorized' and included in results. 'forbid': all pages must be
                 * assigned to a defined category. 'omit': pages can be classified as
                 * 'uncategorized' but are excluded from results.
                 */
                fun allowUncategorized(allowUncategorized: AllowUncategorized) =
                    allowUncategorized(JsonField.of(allowUncategorized))

                /**
                 * Sets [Builder.allowUncategorized] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.allowUncategorized] with a well-typed
                 * [AllowUncategorized] value instead. This method is primarily for setting the
                 * field to an undocumented or not yet supported value.
                 */
                fun allowUncategorized(allowUncategorized: JsonField<AllowUncategorized>) = apply {
                    this.allowUncategorized = allowUncategorized
                }

                /** Free-form guidance for where segment boundaries are placed. */
                fun customInstructions(customInstructions: String?) =
                    customInstructions(JsonField.ofNullable(customInstructions))

                /**
                 * Alias for calling [Builder.customInstructions] with
                 * `customInstructions.orElse(null)`.
                 */
                fun customInstructions(customInstructions: Optional<String>) =
                    customInstructions(customInstructions.getOrNull())

                /**
                 * Sets [Builder.customInstructions] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.customInstructions] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun customInstructions(customInstructions: JsonField<String>) = apply {
                    this.customInstructions = customInstructions
                }

                /**
                 * Minimum pages per segment. Shorter segments are merged into an adjacent segment;
                 * 1 disables merging.
                 */
                fun minPagesPerSplit(minPagesPerSplit: Long) =
                    minPagesPerSplit(JsonField.of(minPagesPerSplit))

                /**
                 * Sets [Builder.minPagesPerSplit] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.minPagesPerSplit] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun minPagesPerSplit(minPagesPerSplit: JsonField<Long>) = apply {
                    this.minPagesPerSplit = minPagesPerSplit
                }

                /**
                 * Where a new segment starts: document at each new document, category wherever the
                 * category changes. Unset means document. category requires version 1.3.0 or later.
                 */
                fun segmentBoundary(segmentBoundary: SegmentBoundary?) =
                    segmentBoundary(JsonField.ofNullable(segmentBoundary))

                /**
                 * Alias for calling [Builder.segmentBoundary] with `segmentBoundary.orElse(null)`.
                 */
                fun segmentBoundary(segmentBoundary: Optional<SegmentBoundary>) =
                    segmentBoundary(segmentBoundary.getOrNull())

                /**
                 * Sets [Builder.segmentBoundary] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.segmentBoundary] with a well-typed
                 * [SegmentBoundary] value instead. This method is primarily for setting the field
                 * to an undocumented or not yet supported value.
                 */
                fun segmentBoundary(segmentBoundary: JsonField<SegmentBoundary>) = apply {
                    this.segmentBoundary = segmentBoundary
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [SplittingStrategy].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): SplittingStrategy =
                    SplittingStrategy(
                        allowUncategorized,
                        customInstructions,
                        minPagesPerSplit,
                        segmentBoundary,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LlamaCloudInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): SplittingStrategy = apply {
                if (validated) {
                    return@apply
                }

                allowUncategorized().ifPresent { it.validate() }
                customInstructions()
                minPagesPerSplit()
                segmentBoundary().ifPresent { it.validate() }
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: LlamaCloudInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic
            internal fun validity(): Int =
                (allowUncategorized.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (customInstructions.asKnown().isPresent) 1 else 0) +
                    (if (minPagesPerSplit.asKnown().isPresent) 1 else 0) +
                    (segmentBoundary.asKnown().getOrNull()?.validity() ?: 0)

            /**
             * Controls handling of pages that don't match any category. 'include': pages can be
             * grouped as 'uncategorized' and included in results. 'forbid': all pages must be
             * assigned to a defined category. 'omit': pages can be classified as 'uncategorized'
             * but are excluded from results.
             */
            class AllowUncategorized
            @JsonCreator
            private constructor(private val value: JsonField<String>) : Enum {

                /**
                 * Returns this class instance's raw value.
                 *
                 * This is usually only useful if this instance was deserialized from data that
                 * doesn't match any known member, and you want to know that value. For example, if
                 * the SDK is on an older version than the API, then the API may respond with new
                 * members that the SDK is unaware of.
                 */
                @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

                companion object {

                    @JvmField val FORBID = of("forbid")

                    @JvmField val INCLUDE = of("include")

                    @JvmField val OMIT = of("omit")

                    @JvmStatic fun of(value: String) = AllowUncategorized(JsonField.of(value))
                }

                /** An enum containing [AllowUncategorized]'s known values. */
                enum class Known {
                    FORBID,
                    INCLUDE,
                    OMIT,
                }

                /**
                 * An enum containing [AllowUncategorized]'s known values, as well as an [_UNKNOWN]
                 * member.
                 *
                 * An instance of [AllowUncategorized] can contain an unknown value in a couple of
                 * cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    FORBID,
                    INCLUDE,
                    OMIT,
                    /**
                     * An enum member indicating that [AllowUncategorized] was instantiated with an
                     * unknown value.
                     */
                    _UNKNOWN,
                }

                /**
                 * Returns an enum member corresponding to this class instance's value, or
                 * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                 *
                 * Use the [known] method instead if you're certain the value is always known or if
                 * you want to throw for the unknown case.
                 */
                fun value(): Value =
                    when (this) {
                        FORBID -> Value.FORBID
                        INCLUDE -> Value.INCLUDE
                        OMIT -> Value.OMIT
                        else -> Value._UNKNOWN
                    }

                /**
                 * Returns an enum member corresponding to this class instance's value.
                 *
                 * Use the [value] method instead if you're uncertain the value is always known and
                 * don't want to throw for the unknown case.
                 *
                 * @throws LlamaCloudInvalidDataException if this class instance's value is a not a
                 *   known member.
                 */
                fun known(): Known =
                    when (this) {
                        FORBID -> Known.FORBID
                        INCLUDE -> Known.INCLUDE
                        OMIT -> Known.OMIT
                        else ->
                            throw LlamaCloudInvalidDataException(
                                "Unknown AllowUncategorized: $value"
                            )
                    }

                /**
                 * Returns this class instance's primitive wire representation.
                 *
                 * This differs from the [toString] method because that method is primarily for
                 * debugging and generally doesn't throw.
                 *
                 * @throws LlamaCloudInvalidDataException if this class instance's value does not
                 *   have the expected primitive type.
                 */
                fun asString(): String =
                    _value().asString().orElseThrow {
                        LlamaCloudInvalidDataException("Value is not a String")
                    }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws LlamaCloudInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): AllowUncategorized = apply {
                    if (validated) {
                        return@apply
                    }

                    known()
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: LlamaCloudInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is AllowUncategorized && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            /**
             * Where a new segment starts: document at each new document, category wherever the
             * category changes. Unset means document. category requires version 1.3.0 or later.
             */
            class SegmentBoundary
            @JsonCreator
            private constructor(private val value: JsonField<String>) : Enum {

                /**
                 * Returns this class instance's raw value.
                 *
                 * This is usually only useful if this instance was deserialized from data that
                 * doesn't match any known member, and you want to know that value. For example, if
                 * the SDK is on an older version than the API, then the API may respond with new
                 * members that the SDK is unaware of.
                 */
                @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

                companion object {

                    @JvmField val CATEGORY = of("category")

                    @JvmField val DOCUMENT = of("document")

                    @JvmStatic fun of(value: String) = SegmentBoundary(JsonField.of(value))
                }

                /** An enum containing [SegmentBoundary]'s known values. */
                enum class Known {
                    CATEGORY,
                    DOCUMENT,
                }

                /**
                 * An enum containing [SegmentBoundary]'s known values, as well as an [_UNKNOWN]
                 * member.
                 *
                 * An instance of [SegmentBoundary] can contain an unknown value in a couple of
                 * cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    CATEGORY,
                    DOCUMENT,
                    /**
                     * An enum member indicating that [SegmentBoundary] was instantiated with an
                     * unknown value.
                     */
                    _UNKNOWN,
                }

                /**
                 * Returns an enum member corresponding to this class instance's value, or
                 * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                 *
                 * Use the [known] method instead if you're certain the value is always known or if
                 * you want to throw for the unknown case.
                 */
                fun value(): Value =
                    when (this) {
                        CATEGORY -> Value.CATEGORY
                        DOCUMENT -> Value.DOCUMENT
                        else -> Value._UNKNOWN
                    }

                /**
                 * Returns an enum member corresponding to this class instance's value.
                 *
                 * Use the [value] method instead if you're uncertain the value is always known and
                 * don't want to throw for the unknown case.
                 *
                 * @throws LlamaCloudInvalidDataException if this class instance's value is a not a
                 *   known member.
                 */
                fun known(): Known =
                    when (this) {
                        CATEGORY -> Known.CATEGORY
                        DOCUMENT -> Known.DOCUMENT
                        else ->
                            throw LlamaCloudInvalidDataException("Unknown SegmentBoundary: $value")
                    }

                /**
                 * Returns this class instance's primitive wire representation.
                 *
                 * This differs from the [toString] method because that method is primarily for
                 * debugging and generally doesn't throw.
                 *
                 * @throws LlamaCloudInvalidDataException if this class instance's value does not
                 *   have the expected primitive type.
                 */
                fun asString(): String =
                    _value().asString().orElseThrow {
                        LlamaCloudInvalidDataException("Value is not a String")
                    }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws LlamaCloudInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): SegmentBoundary = apply {
                    if (validated) {
                        return@apply
                    }

                    known()
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: LlamaCloudInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is SegmentBoundary && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is SplittingStrategy &&
                    allowUncategorized == other.allowUncategorized &&
                    customInstructions == other.customInstructions &&
                    minPagesPerSplit == other.minPagesPerSplit &&
                    segmentBoundary == other.segmentBoundary &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    allowUncategorized,
                    customInstructions,
                    minPagesPerSplit,
                    segmentBoundary,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "SplittingStrategy{allowUncategorized=$allowUncategorized, customInstructions=$customInstructions, minPagesPerSplit=$minPagesPerSplit, segmentBoundary=$segmentBoundary, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Configuration &&
                categories == other.categories &&
                disableCache == other.disableCache &&
                parseConfigId == other.parseConfigId &&
                parseTier == other.parseTier &&
                splittingStrategy == other.splittingStrategy &&
                targetPages == other.targetPages &&
                version == other.version &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                categories,
                disableCache,
                parseConfigId,
                parseTier,
                splittingStrategy,
                targetPages,
                version,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Configuration{categories=$categories, disableCache=$disableCache, parseConfigId=$parseConfigId, parseTier=$parseTier, splittingStrategy=$splittingStrategy, targetPages=$targetPages, version=$version, additionalProperties=$additionalProperties}"
    }

    /** Configuration for a single outbound webhook endpoint. */
    class WebhookConfiguration
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val webhookEvents: JsonField<List<WebhookEvent>>,
        private val webhookHeaders: JsonField<WebhookHeaders>,
        private val webhookOutputFormat: JsonField<String>,
        private val webhookSigningSecret: JsonField<String>,
        private val webhookUrl: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("webhook_events")
            @ExcludeMissing
            webhookEvents: JsonField<List<WebhookEvent>> = JsonMissing.of(),
            @JsonProperty("webhook_headers")
            @ExcludeMissing
            webhookHeaders: JsonField<WebhookHeaders> = JsonMissing.of(),
            @JsonProperty("webhook_output_format")
            @ExcludeMissing
            webhookOutputFormat: JsonField<String> = JsonMissing.of(),
            @JsonProperty("webhook_signing_secret")
            @ExcludeMissing
            webhookSigningSecret: JsonField<String> = JsonMissing.of(),
            @JsonProperty("webhook_url")
            @ExcludeMissing
            webhookUrl: JsonField<String> = JsonMissing.of(),
        ) : this(
            webhookEvents,
            webhookHeaders,
            webhookOutputFormat,
            webhookSigningSecret,
            webhookUrl,
            mutableMapOf(),
        )

        /**
         * Events to subscribe to (e.g. 'parse.success', 'extract.error'). If null, all events are
         * delivered.
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun webhookEvents(): Optional<List<WebhookEvent>> =
            webhookEvents.getOptional("webhook_events")

        /**
         * Custom HTTP headers sent with each webhook request (e.g. auth tokens)
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun webhookHeaders(): Optional<WebhookHeaders> =
            webhookHeaders.getOptional("webhook_headers")

        /**
         * Response format sent to the webhook: 'string' (default) or 'json'
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun webhookOutputFormat(): Optional<String> =
            webhookOutputFormat.getOptional("webhook_output_format")

        /**
         * Shared signing secret used to sign webhook deliveries. When set, each request includes an
         * HMAC-SHA256 signature of the request body in the 'LC-Signature' header (value
         * 'sha256=<hex>'). Recompute the HMAC over the raw request body with this secret to verify
         * the delivery is authentic.
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun webhookSigningSecret(): Optional<String> =
            webhookSigningSecret.getOptional("webhook_signing_secret")

        /**
         * URL to receive webhook POST notifications
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun webhookUrl(): Optional<String> = webhookUrl.getOptional("webhook_url")

        /**
         * Returns the raw JSON value of [webhookEvents].
         *
         * Unlike [webhookEvents], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("webhook_events")
        @ExcludeMissing
        fun _webhookEvents(): JsonField<List<WebhookEvent>> = webhookEvents

        /**
         * Returns the raw JSON value of [webhookHeaders].
         *
         * Unlike [webhookHeaders], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("webhook_headers")
        @ExcludeMissing
        fun _webhookHeaders(): JsonField<WebhookHeaders> = webhookHeaders

        /**
         * Returns the raw JSON value of [webhookOutputFormat].
         *
         * Unlike [webhookOutputFormat], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("webhook_output_format")
        @ExcludeMissing
        fun _webhookOutputFormat(): JsonField<String> = webhookOutputFormat

        /**
         * Returns the raw JSON value of [webhookSigningSecret].
         *
         * Unlike [webhookSigningSecret], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("webhook_signing_secret")
        @ExcludeMissing
        fun _webhookSigningSecret(): JsonField<String> = webhookSigningSecret

        /**
         * Returns the raw JSON value of [webhookUrl].
         *
         * Unlike [webhookUrl], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("webhook_url")
        @ExcludeMissing
        fun _webhookUrl(): JsonField<String> = webhookUrl

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [WebhookConfiguration]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [WebhookConfiguration]. */
        class Builder internal constructor() {

            private var webhookEvents: JsonField<MutableList<WebhookEvent>>? = null
            private var webhookHeaders: JsonField<WebhookHeaders> = JsonMissing.of()
            private var webhookOutputFormat: JsonField<String> = JsonMissing.of()
            private var webhookSigningSecret: JsonField<String> = JsonMissing.of()
            private var webhookUrl: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(webhookConfiguration: WebhookConfiguration) = apply {
                webhookEvents = webhookConfiguration.webhookEvents.map { it.toMutableList() }
                webhookHeaders = webhookConfiguration.webhookHeaders
                webhookOutputFormat = webhookConfiguration.webhookOutputFormat
                webhookSigningSecret = webhookConfiguration.webhookSigningSecret
                webhookUrl = webhookConfiguration.webhookUrl
                additionalProperties = webhookConfiguration.additionalProperties.toMutableMap()
            }

            /**
             * Events to subscribe to (e.g. 'parse.success', 'extract.error'). If null, all events
             * are delivered.
             */
            fun webhookEvents(webhookEvents: List<WebhookEvent>?) =
                webhookEvents(JsonField.ofNullable(webhookEvents))

            /** Alias for calling [Builder.webhookEvents] with `webhookEvents.orElse(null)`. */
            fun webhookEvents(webhookEvents: Optional<List<WebhookEvent>>) =
                webhookEvents(webhookEvents.getOrNull())

            /**
             * Sets [Builder.webhookEvents] to an arbitrary JSON value.
             *
             * You should usually call [Builder.webhookEvents] with a well-typed
             * `List<WebhookEvent>` value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun webhookEvents(webhookEvents: JsonField<List<WebhookEvent>>) = apply {
                this.webhookEvents = webhookEvents.map { it.toMutableList() }
            }

            /**
             * Adds a single [WebhookEvent] to [webhookEvents].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addWebhookEvent(webhookEvent: WebhookEvent) = apply {
                webhookEvents =
                    (webhookEvents ?: JsonField.of(mutableListOf())).also {
                        checkKnown("webhookEvents", it).add(webhookEvent)
                    }
            }

            /** Custom HTTP headers sent with each webhook request (e.g. auth tokens) */
            fun webhookHeaders(webhookHeaders: WebhookHeaders?) =
                webhookHeaders(JsonField.ofNullable(webhookHeaders))

            /** Alias for calling [Builder.webhookHeaders] with `webhookHeaders.orElse(null)`. */
            fun webhookHeaders(webhookHeaders: Optional<WebhookHeaders>) =
                webhookHeaders(webhookHeaders.getOrNull())

            /**
             * Sets [Builder.webhookHeaders] to an arbitrary JSON value.
             *
             * You should usually call [Builder.webhookHeaders] with a well-typed [WebhookHeaders]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun webhookHeaders(webhookHeaders: JsonField<WebhookHeaders>) = apply {
                this.webhookHeaders = webhookHeaders
            }

            /** Response format sent to the webhook: 'string' (default) or 'json' */
            fun webhookOutputFormat(webhookOutputFormat: String?) =
                webhookOutputFormat(JsonField.ofNullable(webhookOutputFormat))

            /**
             * Alias for calling [Builder.webhookOutputFormat] with
             * `webhookOutputFormat.orElse(null)`.
             */
            fun webhookOutputFormat(webhookOutputFormat: Optional<String>) =
                webhookOutputFormat(webhookOutputFormat.getOrNull())

            /**
             * Sets [Builder.webhookOutputFormat] to an arbitrary JSON value.
             *
             * You should usually call [Builder.webhookOutputFormat] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun webhookOutputFormat(webhookOutputFormat: JsonField<String>) = apply {
                this.webhookOutputFormat = webhookOutputFormat
            }

            /**
             * Shared signing secret used to sign webhook deliveries. When set, each request
             * includes an HMAC-SHA256 signature of the request body in the 'LC-Signature' header
             * (value 'sha256=<hex>'). Recompute the HMAC over the raw request body with this secret
             * to verify the delivery is authentic.
             */
            fun webhookSigningSecret(webhookSigningSecret: String?) =
                webhookSigningSecret(JsonField.ofNullable(webhookSigningSecret))

            /**
             * Alias for calling [Builder.webhookSigningSecret] with
             * `webhookSigningSecret.orElse(null)`.
             */
            fun webhookSigningSecret(webhookSigningSecret: Optional<String>) =
                webhookSigningSecret(webhookSigningSecret.getOrNull())

            /**
             * Sets [Builder.webhookSigningSecret] to an arbitrary JSON value.
             *
             * You should usually call [Builder.webhookSigningSecret] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun webhookSigningSecret(webhookSigningSecret: JsonField<String>) = apply {
                this.webhookSigningSecret = webhookSigningSecret
            }

            /** URL to receive webhook POST notifications */
            fun webhookUrl(webhookUrl: String?) = webhookUrl(JsonField.ofNullable(webhookUrl))

            /** Alias for calling [Builder.webhookUrl] with `webhookUrl.orElse(null)`. */
            fun webhookUrl(webhookUrl: Optional<String>) = webhookUrl(webhookUrl.getOrNull())

            /**
             * Sets [Builder.webhookUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.webhookUrl] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun webhookUrl(webhookUrl: JsonField<String>) = apply { this.webhookUrl = webhookUrl }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [WebhookConfiguration].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): WebhookConfiguration =
                WebhookConfiguration(
                    (webhookEvents ?: JsonMissing.of()).map { it.toImmutable() },
                    webhookHeaders,
                    webhookOutputFormat,
                    webhookSigningSecret,
                    webhookUrl,
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws LlamaCloudInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): WebhookConfiguration = apply {
            if (validated) {
                return@apply
            }

            webhookEvents().ifPresent { it.forEach { it.validate() } }
            webhookHeaders().ifPresent { it.validate() }
            webhookOutputFormat()
            webhookSigningSecret()
            webhookUrl()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: LlamaCloudInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (webhookEvents.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (webhookHeaders.asKnown().getOrNull()?.validity() ?: 0) +
                (if (webhookOutputFormat.asKnown().isPresent) 1 else 0) +
                (if (webhookSigningSecret.asKnown().isPresent) 1 else 0) +
                (if (webhookUrl.asKnown().isPresent) 1 else 0)

        class WebhookEvent @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val BATCH_CANCELLED = of("batch.cancelled")

                @JvmField val BATCH_ERROR = of("batch.error")

                @JvmField val BATCH_PENDING = of("batch.pending")

                @JvmField val BATCH_RUNNING = of("batch.running")

                @JvmField val BATCH_SUCCESS = of("batch.success")

                @JvmField val CLASSIFY_CANCELLED = of("classify.cancelled")

                @JvmField val CLASSIFY_ERROR = of("classify.error")

                @JvmField val CLASSIFY_PARTIAL_SUCCESS = of("classify.partial_success")

                @JvmField val CLASSIFY_PENDING = of("classify.pending")

                @JvmField val CLASSIFY_RUNNING = of("classify.running")

                @JvmField val CLASSIFY_SUCCESS = of("classify.success")

                @JvmField val EXTRACT_CANCELLED = of("extract.cancelled")

                @JvmField val EXTRACT_ERROR = of("extract.error")

                @JvmField val EXTRACT_PARTIAL_SUCCESS = of("extract.partial_success")

                @JvmField val EXTRACT_PENDING = of("extract.pending")

                @JvmField val EXTRACT_RUNNING = of("extract.running")

                @JvmField val EXTRACT_SUCCESS = of("extract.success")

                @JvmField val PARSE_CANCELLED = of("parse.cancelled")

                @JvmField val PARSE_ERROR = of("parse.error")

                @JvmField val PARSE_PARTIAL_SUCCESS = of("parse.partial_success")

                @JvmField val PARSE_PENDING = of("parse.pending")

                @JvmField val PARSE_RUNNING = of("parse.running")

                @JvmField val PARSE_SUCCESS = of("parse.success")

                @JvmField val SHEETS_CANCELLED = of("sheets.cancelled")

                @JvmField val SHEETS_ERROR = of("sheets.error")

                @JvmField val SHEETS_PARTIAL_SUCCESS = of("sheets.partial_success")

                @JvmField val SHEETS_PENDING = of("sheets.pending")

                @JvmField val SHEETS_SUCCESS = of("sheets.success")

                @JvmField val SPLIT_CANCELLED = of("split.cancelled")

                @JvmField val SPLIT_ERROR = of("split.error")

                @JvmField val SPLIT_PENDING = of("split.pending")

                @JvmField val SPLIT_PROCESSING = of("split.processing")

                @JvmField val SPLIT_SUCCESS = of("split.success")

                @JvmField val UNMAPPED_EVENT = of("unmapped_event")

                @JvmField val VERIFY_CANCELLED = of("verify.cancelled")

                @JvmField val VERIFY_ERROR = of("verify.error")

                @JvmField val VERIFY_PENDING = of("verify.pending")

                @JvmField val VERIFY_RUNNING = of("verify.running")

                @JvmField val VERIFY_SUCCESS = of("verify.success")

                @JvmStatic fun of(value: String) = WebhookEvent(JsonField.of(value))
            }

            /** An enum containing [WebhookEvent]'s known values. */
            enum class Known {
                BATCH_CANCELLED,
                BATCH_ERROR,
                BATCH_PENDING,
                BATCH_RUNNING,
                BATCH_SUCCESS,
                CLASSIFY_CANCELLED,
                CLASSIFY_ERROR,
                CLASSIFY_PARTIAL_SUCCESS,
                CLASSIFY_PENDING,
                CLASSIFY_RUNNING,
                CLASSIFY_SUCCESS,
                EXTRACT_CANCELLED,
                EXTRACT_ERROR,
                EXTRACT_PARTIAL_SUCCESS,
                EXTRACT_PENDING,
                EXTRACT_RUNNING,
                EXTRACT_SUCCESS,
                PARSE_CANCELLED,
                PARSE_ERROR,
                PARSE_PARTIAL_SUCCESS,
                PARSE_PENDING,
                PARSE_RUNNING,
                PARSE_SUCCESS,
                SHEETS_CANCELLED,
                SHEETS_ERROR,
                SHEETS_PARTIAL_SUCCESS,
                SHEETS_PENDING,
                SHEETS_SUCCESS,
                SPLIT_CANCELLED,
                SPLIT_ERROR,
                SPLIT_PENDING,
                SPLIT_PROCESSING,
                SPLIT_SUCCESS,
                UNMAPPED_EVENT,
                VERIFY_CANCELLED,
                VERIFY_ERROR,
                VERIFY_PENDING,
                VERIFY_RUNNING,
                VERIFY_SUCCESS,
            }

            /**
             * An enum containing [WebhookEvent]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [WebhookEvent] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                BATCH_CANCELLED,
                BATCH_ERROR,
                BATCH_PENDING,
                BATCH_RUNNING,
                BATCH_SUCCESS,
                CLASSIFY_CANCELLED,
                CLASSIFY_ERROR,
                CLASSIFY_PARTIAL_SUCCESS,
                CLASSIFY_PENDING,
                CLASSIFY_RUNNING,
                CLASSIFY_SUCCESS,
                EXTRACT_CANCELLED,
                EXTRACT_ERROR,
                EXTRACT_PARTIAL_SUCCESS,
                EXTRACT_PENDING,
                EXTRACT_RUNNING,
                EXTRACT_SUCCESS,
                PARSE_CANCELLED,
                PARSE_ERROR,
                PARSE_PARTIAL_SUCCESS,
                PARSE_PENDING,
                PARSE_RUNNING,
                PARSE_SUCCESS,
                SHEETS_CANCELLED,
                SHEETS_ERROR,
                SHEETS_PARTIAL_SUCCESS,
                SHEETS_PENDING,
                SHEETS_SUCCESS,
                SPLIT_CANCELLED,
                SPLIT_ERROR,
                SPLIT_PENDING,
                SPLIT_PROCESSING,
                SPLIT_SUCCESS,
                UNMAPPED_EVENT,
                VERIFY_CANCELLED,
                VERIFY_ERROR,
                VERIFY_PENDING,
                VERIFY_RUNNING,
                VERIFY_SUCCESS,
                /**
                 * An enum member indicating that [WebhookEvent] was instantiated with an unknown
                 * value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    BATCH_CANCELLED -> Value.BATCH_CANCELLED
                    BATCH_ERROR -> Value.BATCH_ERROR
                    BATCH_PENDING -> Value.BATCH_PENDING
                    BATCH_RUNNING -> Value.BATCH_RUNNING
                    BATCH_SUCCESS -> Value.BATCH_SUCCESS
                    CLASSIFY_CANCELLED -> Value.CLASSIFY_CANCELLED
                    CLASSIFY_ERROR -> Value.CLASSIFY_ERROR
                    CLASSIFY_PARTIAL_SUCCESS -> Value.CLASSIFY_PARTIAL_SUCCESS
                    CLASSIFY_PENDING -> Value.CLASSIFY_PENDING
                    CLASSIFY_RUNNING -> Value.CLASSIFY_RUNNING
                    CLASSIFY_SUCCESS -> Value.CLASSIFY_SUCCESS
                    EXTRACT_CANCELLED -> Value.EXTRACT_CANCELLED
                    EXTRACT_ERROR -> Value.EXTRACT_ERROR
                    EXTRACT_PARTIAL_SUCCESS -> Value.EXTRACT_PARTIAL_SUCCESS
                    EXTRACT_PENDING -> Value.EXTRACT_PENDING
                    EXTRACT_RUNNING -> Value.EXTRACT_RUNNING
                    EXTRACT_SUCCESS -> Value.EXTRACT_SUCCESS
                    PARSE_CANCELLED -> Value.PARSE_CANCELLED
                    PARSE_ERROR -> Value.PARSE_ERROR
                    PARSE_PARTIAL_SUCCESS -> Value.PARSE_PARTIAL_SUCCESS
                    PARSE_PENDING -> Value.PARSE_PENDING
                    PARSE_RUNNING -> Value.PARSE_RUNNING
                    PARSE_SUCCESS -> Value.PARSE_SUCCESS
                    SHEETS_CANCELLED -> Value.SHEETS_CANCELLED
                    SHEETS_ERROR -> Value.SHEETS_ERROR
                    SHEETS_PARTIAL_SUCCESS -> Value.SHEETS_PARTIAL_SUCCESS
                    SHEETS_PENDING -> Value.SHEETS_PENDING
                    SHEETS_SUCCESS -> Value.SHEETS_SUCCESS
                    SPLIT_CANCELLED -> Value.SPLIT_CANCELLED
                    SPLIT_ERROR -> Value.SPLIT_ERROR
                    SPLIT_PENDING -> Value.SPLIT_PENDING
                    SPLIT_PROCESSING -> Value.SPLIT_PROCESSING
                    SPLIT_SUCCESS -> Value.SPLIT_SUCCESS
                    UNMAPPED_EVENT -> Value.UNMAPPED_EVENT
                    VERIFY_CANCELLED -> Value.VERIFY_CANCELLED
                    VERIFY_ERROR -> Value.VERIFY_ERROR
                    VERIFY_PENDING -> Value.VERIFY_PENDING
                    VERIFY_RUNNING -> Value.VERIFY_RUNNING
                    VERIFY_SUCCESS -> Value.VERIFY_SUCCESS
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws LlamaCloudInvalidDataException if this class instance's value is a not a
             *   known member.
             */
            fun known(): Known =
                when (this) {
                    BATCH_CANCELLED -> Known.BATCH_CANCELLED
                    BATCH_ERROR -> Known.BATCH_ERROR
                    BATCH_PENDING -> Known.BATCH_PENDING
                    BATCH_RUNNING -> Known.BATCH_RUNNING
                    BATCH_SUCCESS -> Known.BATCH_SUCCESS
                    CLASSIFY_CANCELLED -> Known.CLASSIFY_CANCELLED
                    CLASSIFY_ERROR -> Known.CLASSIFY_ERROR
                    CLASSIFY_PARTIAL_SUCCESS -> Known.CLASSIFY_PARTIAL_SUCCESS
                    CLASSIFY_PENDING -> Known.CLASSIFY_PENDING
                    CLASSIFY_RUNNING -> Known.CLASSIFY_RUNNING
                    CLASSIFY_SUCCESS -> Known.CLASSIFY_SUCCESS
                    EXTRACT_CANCELLED -> Known.EXTRACT_CANCELLED
                    EXTRACT_ERROR -> Known.EXTRACT_ERROR
                    EXTRACT_PARTIAL_SUCCESS -> Known.EXTRACT_PARTIAL_SUCCESS
                    EXTRACT_PENDING -> Known.EXTRACT_PENDING
                    EXTRACT_RUNNING -> Known.EXTRACT_RUNNING
                    EXTRACT_SUCCESS -> Known.EXTRACT_SUCCESS
                    PARSE_CANCELLED -> Known.PARSE_CANCELLED
                    PARSE_ERROR -> Known.PARSE_ERROR
                    PARSE_PARTIAL_SUCCESS -> Known.PARSE_PARTIAL_SUCCESS
                    PARSE_PENDING -> Known.PARSE_PENDING
                    PARSE_RUNNING -> Known.PARSE_RUNNING
                    PARSE_SUCCESS -> Known.PARSE_SUCCESS
                    SHEETS_CANCELLED -> Known.SHEETS_CANCELLED
                    SHEETS_ERROR -> Known.SHEETS_ERROR
                    SHEETS_PARTIAL_SUCCESS -> Known.SHEETS_PARTIAL_SUCCESS
                    SHEETS_PENDING -> Known.SHEETS_PENDING
                    SHEETS_SUCCESS -> Known.SHEETS_SUCCESS
                    SPLIT_CANCELLED -> Known.SPLIT_CANCELLED
                    SPLIT_ERROR -> Known.SPLIT_ERROR
                    SPLIT_PENDING -> Known.SPLIT_PENDING
                    SPLIT_PROCESSING -> Known.SPLIT_PROCESSING
                    SPLIT_SUCCESS -> Known.SPLIT_SUCCESS
                    UNMAPPED_EVENT -> Known.UNMAPPED_EVENT
                    VERIFY_CANCELLED -> Known.VERIFY_CANCELLED
                    VERIFY_ERROR -> Known.VERIFY_ERROR
                    VERIFY_PENDING -> Known.VERIFY_PENDING
                    VERIFY_RUNNING -> Known.VERIFY_RUNNING
                    VERIFY_SUCCESS -> Known.VERIFY_SUCCESS
                    else -> throw LlamaCloudInvalidDataException("Unknown WebhookEvent: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws LlamaCloudInvalidDataException if this class instance's value does not have
             *   the expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    LlamaCloudInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LlamaCloudInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): WebhookEvent = apply {
                if (validated) {
                    return@apply
                }

                known()
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: LlamaCloudInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is WebhookEvent && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        /** Custom HTTP headers sent with each webhook request (e.g. auth tokens) */
        class WebhookHeaders
        @JsonCreator
        private constructor(
            @com.fasterxml.jackson.annotation.JsonValue
            private val additionalProperties: Map<String, JsonValue>
        ) {

            @JsonAnyGetter
            @ExcludeMissing
            fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

            fun toBuilder() = Builder().from(this)

            companion object {

                /** Returns a mutable builder for constructing an instance of [WebhookHeaders]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [WebhookHeaders]. */
            class Builder internal constructor() {

                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(webhookHeaders: WebhookHeaders) = apply {
                    additionalProperties = webhookHeaders.additionalProperties.toMutableMap()
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [WebhookHeaders].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): WebhookHeaders = WebhookHeaders(additionalProperties.toImmutable())
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LlamaCloudInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): WebhookHeaders = apply {
                if (validated) {
                    return@apply
                }

                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: LlamaCloudInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic
            internal fun validity(): Int =
                additionalProperties.count { (_, value) -> !value.isNull() && !value.isMissing() }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is WebhookHeaders && additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "WebhookHeaders{additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is WebhookConfiguration &&
                webhookEvents == other.webhookEvents &&
                webhookHeaders == other.webhookHeaders &&
                webhookOutputFormat == other.webhookOutputFormat &&
                webhookSigningSecret == other.webhookSigningSecret &&
                webhookUrl == other.webhookUrl &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                webhookEvents,
                webhookHeaders,
                webhookOutputFormat,
                webhookSigningSecret,
                webhookUrl,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "WebhookConfiguration{webhookEvents=$webhookEvents, webhookHeaders=$webhookHeaders, webhookOutputFormat=$webhookOutputFormat, webhookSigningSecret=$webhookSigningSecret, webhookUrl=$webhookUrl, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is SplitCreateParams &&
            organizationId == other.organizationId &&
            projectId == other.projectId &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(organizationId, projectId, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "SplitCreateParams{organizationId=$organizationId, projectId=$projectId, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
