// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.models.parsing

import ai.llamaindex.llamacloud.core.Enum
import ai.llamaindex.llamacloud.core.JsonField
import ai.llamaindex.llamacloud.core.Params
import ai.llamaindex.llamacloud.core.http.Headers
import ai.llamaindex.llamacloud.core.http.QueryParams
import ai.llamaindex.llamacloud.core.toImmutable
import ai.llamaindex.llamacloud.errors.LlamaCloudInvalidDataException
import com.fasterxml.jackson.annotation.JsonCreator
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Retrieve a parse job once it reaches a status (long-polling).
 *
 * The request stays open until the job reaches `condition` or `timeout_seconds` passes, then
 * returns the job as `GET /parse/{job_id}` does, `expand` included. `terminal` (the default) waits
 * for COMPLETED, FAILED or CANCELLED; `running` returns once the job has started or finished.
 *
 * The `X-Wait-Outcome` header says why the request ended: `met` when the job reached the condition,
 * `timeout` when the wait ended before the job got there (send the request again to keep waiting),
 * and `skipped` when the server answered without waiting (pause a second or two before asking
 * again).
 */
class ParsingGetCompletionParams
private constructor(
    private val jobId: String?,
    private val condition: Condition?,
    private val expand: List<String>?,
    private val imageFilenames: String?,
    private val organizationId: String?,
    private val projectId: String?,
    private val timeoutSeconds: Double?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun jobId(): Optional<String> = Optional.ofNullable(jobId)

    /** How far along the job must be for the request to answer. */
    fun condition(): Optional<Condition> = Optional.ofNullable(condition)

    /**
     * Fields to include: text, markdown, items, metadata, forms, job_metadata, usage,
     * text_content_metadata, markdown_content_metadata, items_content_metadata,
     * metadata_content_metadata, forms_content_metadata, raw_words_content_metadata,
     * xlsx_content_metadata, output_pdf_content_metadata, images_content_metadata. Metadata fields
     * include presigned URLs.
     */
    fun expand(): Optional<List<String>> = Optional.ofNullable(expand)

    /** Filter to specific image filenames (optional). Example: image_0.png,image_1.jpg */
    fun imageFilenames(): Optional<String> = Optional.ofNullable(imageFilenames)

    fun organizationId(): Optional<String> = Optional.ofNullable(organizationId)

    fun projectId(): Optional<String> = Optional.ofNullable(projectId)

    /** Longest time to hold the request, in seconds. The server may answer sooner. */
    fun timeoutSeconds(): Optional<Double> = Optional.ofNullable(timeoutSeconds)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): ParsingGetCompletionParams = builder().build()

        /**
         * Returns a mutable builder for constructing an instance of [ParsingGetCompletionParams].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ParsingGetCompletionParams]. */
    class Builder internal constructor() {

        private var jobId: String? = null
        private var condition: Condition? = null
        private var expand: MutableList<String>? = null
        private var imageFilenames: String? = null
        private var organizationId: String? = null
        private var projectId: String? = null
        private var timeoutSeconds: Double? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(parsingGetCompletionParams: ParsingGetCompletionParams) = apply {
            jobId = parsingGetCompletionParams.jobId
            condition = parsingGetCompletionParams.condition
            expand = parsingGetCompletionParams.expand?.toMutableList()
            imageFilenames = parsingGetCompletionParams.imageFilenames
            organizationId = parsingGetCompletionParams.organizationId
            projectId = parsingGetCompletionParams.projectId
            timeoutSeconds = parsingGetCompletionParams.timeoutSeconds
            additionalHeaders = parsingGetCompletionParams.additionalHeaders.toBuilder()
            additionalQueryParams = parsingGetCompletionParams.additionalQueryParams.toBuilder()
        }

        fun jobId(jobId: String?) = apply { this.jobId = jobId }

        /** Alias for calling [Builder.jobId] with `jobId.orElse(null)`. */
        fun jobId(jobId: Optional<String>) = jobId(jobId.getOrNull())

        /** How far along the job must be for the request to answer. */
        fun condition(condition: Condition?) = apply { this.condition = condition }

        /** Alias for calling [Builder.condition] with `condition.orElse(null)`. */
        fun condition(condition: Optional<Condition>) = condition(condition.getOrNull())

        /**
         * Fields to include: text, markdown, items, metadata, forms, job_metadata, usage,
         * text_content_metadata, markdown_content_metadata, items_content_metadata,
         * metadata_content_metadata, forms_content_metadata, raw_words_content_metadata,
         * xlsx_content_metadata, output_pdf_content_metadata, images_content_metadata. Metadata
         * fields include presigned URLs.
         */
        fun expand(expand: List<String>?) = apply { this.expand = expand?.toMutableList() }

        /** Alias for calling [Builder.expand] with `expand.orElse(null)`. */
        fun expand(expand: Optional<List<String>>) = expand(expand.getOrNull())

        /**
         * Adds a single [String] to [Builder.expand].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addExpand(expand: String) = apply {
            this.expand = (this.expand ?: mutableListOf()).apply { add(expand) }
        }

        /** Filter to specific image filenames (optional). Example: image_0.png,image_1.jpg */
        fun imageFilenames(imageFilenames: String?) = apply { this.imageFilenames = imageFilenames }

        /** Alias for calling [Builder.imageFilenames] with `imageFilenames.orElse(null)`. */
        fun imageFilenames(imageFilenames: Optional<String>) =
            imageFilenames(imageFilenames.getOrNull())

        fun organizationId(organizationId: String?) = apply { this.organizationId = organizationId }

        /** Alias for calling [Builder.organizationId] with `organizationId.orElse(null)`. */
        fun organizationId(organizationId: Optional<String>) =
            organizationId(organizationId.getOrNull())

        fun projectId(projectId: String?) = apply { this.projectId = projectId }

        /** Alias for calling [Builder.projectId] with `projectId.orElse(null)`. */
        fun projectId(projectId: Optional<String>) = projectId(projectId.getOrNull())

        /** Longest time to hold the request, in seconds. The server may answer sooner. */
        fun timeoutSeconds(timeoutSeconds: Double?) = apply { this.timeoutSeconds = timeoutSeconds }

        /**
         * Alias for [Builder.timeoutSeconds].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun timeoutSeconds(timeoutSeconds: Double) = timeoutSeconds(timeoutSeconds as Double?)

        /** Alias for calling [Builder.timeoutSeconds] with `timeoutSeconds.orElse(null)`. */
        fun timeoutSeconds(timeoutSeconds: Optional<Double>) =
            timeoutSeconds(timeoutSeconds.getOrNull())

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
         * Returns an immutable instance of [ParsingGetCompletionParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): ParsingGetCompletionParams =
            ParsingGetCompletionParams(
                jobId,
                condition,
                expand?.toImmutable(),
                imageFilenames,
                organizationId,
                projectId,
                timeoutSeconds,
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> jobId ?: ""
            else -> ""
        }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                condition?.let { put("condition", it.toString()) }
                expand?.forEach { put("expand", it) }
                imageFilenames?.let { put("image_filenames", it) }
                organizationId?.let { put("organization_id", it) }
                projectId?.let { put("project_id", it) }
                timeoutSeconds?.let { put("timeout_seconds", it.toString()) }
                putAll(additionalQueryParams)
            }
            .build()

    /** How far along the job must be for the request to answer. */
    class Condition @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val RUNNING = of("running")

            @JvmField val TERMINAL = of("terminal")

            @JvmStatic fun of(value: String) = Condition(JsonField.of(value))
        }

        /** An enum containing [Condition]'s known values. */
        enum class Known {
            RUNNING,
            TERMINAL,
        }

        /**
         * An enum containing [Condition]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Condition] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            RUNNING,
            TERMINAL,
            /**
             * An enum member indicating that [Condition] was instantiated with an unknown value.
             */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                RUNNING -> Value.RUNNING
                TERMINAL -> Value.TERMINAL
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws LlamaCloudInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                RUNNING -> Known.RUNNING
                TERMINAL -> Known.TERMINAL
                else -> throw LlamaCloudInvalidDataException("Unknown Condition: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws LlamaCloudInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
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
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws LlamaCloudInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Condition = apply {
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

            return other is Condition && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ParsingGetCompletionParams &&
            jobId == other.jobId &&
            condition == other.condition &&
            expand == other.expand &&
            imageFilenames == other.imageFilenames &&
            organizationId == other.organizationId &&
            projectId == other.projectId &&
            timeoutSeconds == other.timeoutSeconds &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            jobId,
            condition,
            expand,
            imageFilenames,
            organizationId,
            projectId,
            timeoutSeconds,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "ParsingGetCompletionParams{jobId=$jobId, condition=$condition, expand=$expand, imageFilenames=$imageFilenames, organizationId=$organizationId, projectId=$projectId, timeoutSeconds=$timeoutSeconds, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
