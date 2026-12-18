// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.models.parsing

import ai.llamaindex.llamacloud.core.BaseDeserializer
import ai.llamaindex.llamacloud.core.BaseSerializer
import ai.llamaindex.llamacloud.core.Enum
import ai.llamaindex.llamacloud.core.ExcludeMissing
import ai.llamaindex.llamacloud.core.JsonField
import ai.llamaindex.llamacloud.core.JsonMissing
import ai.llamaindex.llamacloud.core.JsonValue
import ai.llamaindex.llamacloud.core.allMaxBy
import ai.llamaindex.llamacloud.core.checkKnown
import ai.llamaindex.llamacloud.core.checkRequired
import ai.llamaindex.llamacloud.core.getOrThrow
import ai.llamaindex.llamacloud.core.toImmutable
import ai.llamaindex.llamacloud.errors.LlamaCloudInvalidDataException
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Parse result response with job status and optional content or metadata.
 *
 * The job field is always included. Other fields are included based on expand parameters.
 */
class ParsingGetCompletionResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val job: JsonField<Job>,
    private val forms: JsonField<Forms>,
    private val imagesContentMetadata: JsonField<ImagesContentMetadata>,
    private val items: JsonField<Items>,
    private val jobMetadata: JsonField<JobMetadata>,
    private val markdown: JsonField<Markdown>,
    private val markdownFull: JsonField<String>,
    private val metadata: JsonField<Metadata>,
    private val rawParameters: JsonField<RawParameters>,
    private val resultContentMetadata: JsonField<ResultContentMetadata>,
    private val text: JsonField<Text>,
    private val textFull: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("job") @ExcludeMissing job: JsonField<Job> = JsonMissing.of(),
        @JsonProperty("forms") @ExcludeMissing forms: JsonField<Forms> = JsonMissing.of(),
        @JsonProperty("images_content_metadata")
        @ExcludeMissing
        imagesContentMetadata: JsonField<ImagesContentMetadata> = JsonMissing.of(),
        @JsonProperty("items") @ExcludeMissing items: JsonField<Items> = JsonMissing.of(),
        @JsonProperty("job_metadata")
        @ExcludeMissing
        jobMetadata: JsonField<JobMetadata> = JsonMissing.of(),
        @JsonProperty("markdown") @ExcludeMissing markdown: JsonField<Markdown> = JsonMissing.of(),
        @JsonProperty("markdown_full")
        @ExcludeMissing
        markdownFull: JsonField<String> = JsonMissing.of(),
        @JsonProperty("metadata") @ExcludeMissing metadata: JsonField<Metadata> = JsonMissing.of(),
        @JsonProperty("raw_parameters")
        @ExcludeMissing
        rawParameters: JsonField<RawParameters> = JsonMissing.of(),
        @JsonProperty("result_content_metadata")
        @ExcludeMissing
        resultContentMetadata: JsonField<ResultContentMetadata> = JsonMissing.of(),
        @JsonProperty("text") @ExcludeMissing text: JsonField<Text> = JsonMissing.of(),
        @JsonProperty("text_full") @ExcludeMissing textFull: JsonField<String> = JsonMissing.of(),
    ) : this(
        job,
        forms,
        imagesContentMetadata,
        items,
        jobMetadata,
        markdown,
        markdownFull,
        metadata,
        rawParameters,
        resultContentMetadata,
        text,
        textFull,
        mutableMapOf(),
    )

    /**
     * Parse job status and metadata
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun job(): Job = job.getRequired("job")

    /**
     * Beta: per-page form analysis results; node types the calling SDK predates are left out.
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun forms(): Optional<Forms> = forms.getOptional("forms")

    /**
     * Metadata for all extracted images.
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun imagesContentMetadata(): Optional<ImagesContentMetadata> =
        imagesContentMetadata.getOptional("images_content_metadata")

    /**
     * Structured JSON result (if requested)
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun items(): Optional<Items> = items.getOptional("items")

    /**
     * Job execution metadata (if requested)
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun jobMetadata(): Optional<JobMetadata> = jobMetadata.getOptional("job_metadata")

    /**
     * Markdown result (if requested)
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun markdown(): Optional<Markdown> = markdown.getOptional("markdown")

    /**
     * Full raw markdown content (if requested)
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun markdownFull(): Optional<String> = markdownFull.getOptional("markdown_full")

    /**
     * Result containing metadata (page level and general) for the parsed document.
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun metadata(): Optional<Metadata> = metadata.getOptional("metadata")

    /**
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun rawParameters(): Optional<RawParameters> = rawParameters.getOptional("raw_parameters")

    /**
     * Metadata including size, existence, and presigned URLs for result files
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun resultContentMetadata(): Optional<ResultContentMetadata> =
        resultContentMetadata.getOptional("result_content_metadata")

    /**
     * Plain text result (if requested)
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun text(): Optional<Text> = text.getOptional("text")

    /**
     * Full raw text content (if requested)
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun textFull(): Optional<String> = textFull.getOptional("text_full")

    /**
     * Returns the raw JSON value of [job].
     *
     * Unlike [job], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("job") @ExcludeMissing fun _job(): JsonField<Job> = job

    /**
     * Returns the raw JSON value of [forms].
     *
     * Unlike [forms], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("forms") @ExcludeMissing fun _forms(): JsonField<Forms> = forms

    /**
     * Returns the raw JSON value of [imagesContentMetadata].
     *
     * Unlike [imagesContentMetadata], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("images_content_metadata")
    @ExcludeMissing
    fun _imagesContentMetadata(): JsonField<ImagesContentMetadata> = imagesContentMetadata

    /**
     * Returns the raw JSON value of [items].
     *
     * Unlike [items], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("items") @ExcludeMissing fun _items(): JsonField<Items> = items

    /**
     * Returns the raw JSON value of [jobMetadata].
     *
     * Unlike [jobMetadata], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("job_metadata")
    @ExcludeMissing
    fun _jobMetadata(): JsonField<JobMetadata> = jobMetadata

    /**
     * Returns the raw JSON value of [markdown].
     *
     * Unlike [markdown], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("markdown") @ExcludeMissing fun _markdown(): JsonField<Markdown> = markdown

    /**
     * Returns the raw JSON value of [markdownFull].
     *
     * Unlike [markdownFull], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("markdown_full")
    @ExcludeMissing
    fun _markdownFull(): JsonField<String> = markdownFull

    /**
     * Returns the raw JSON value of [metadata].
     *
     * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("metadata") @ExcludeMissing fun _metadata(): JsonField<Metadata> = metadata

    /**
     * Returns the raw JSON value of [rawParameters].
     *
     * Unlike [rawParameters], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("raw_parameters")
    @ExcludeMissing
    fun _rawParameters(): JsonField<RawParameters> = rawParameters

    /**
     * Returns the raw JSON value of [resultContentMetadata].
     *
     * Unlike [resultContentMetadata], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("result_content_metadata")
    @ExcludeMissing
    fun _resultContentMetadata(): JsonField<ResultContentMetadata> = resultContentMetadata

    /**
     * Returns the raw JSON value of [text].
     *
     * Unlike [text], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("text") @ExcludeMissing fun _text(): JsonField<Text> = text

    /**
     * Returns the raw JSON value of [textFull].
     *
     * Unlike [textFull], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("text_full") @ExcludeMissing fun _textFull(): JsonField<String> = textFull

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
         * Returns a mutable builder for constructing an instance of [ParsingGetCompletionResponse].
         *
         * The following fields are required:
         * ```java
         * .job()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ParsingGetCompletionResponse]. */
    class Builder internal constructor() {

        private var job: JsonField<Job>? = null
        private var forms: JsonField<Forms> = JsonMissing.of()
        private var imagesContentMetadata: JsonField<ImagesContentMetadata> = JsonMissing.of()
        private var items: JsonField<Items> = JsonMissing.of()
        private var jobMetadata: JsonField<JobMetadata> = JsonMissing.of()
        private var markdown: JsonField<Markdown> = JsonMissing.of()
        private var markdownFull: JsonField<String> = JsonMissing.of()
        private var metadata: JsonField<Metadata> = JsonMissing.of()
        private var rawParameters: JsonField<RawParameters> = JsonMissing.of()
        private var resultContentMetadata: JsonField<ResultContentMetadata> = JsonMissing.of()
        private var text: JsonField<Text> = JsonMissing.of()
        private var textFull: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(parsingGetCompletionResponse: ParsingGetCompletionResponse) = apply {
            job = parsingGetCompletionResponse.job
            forms = parsingGetCompletionResponse.forms
            imagesContentMetadata = parsingGetCompletionResponse.imagesContentMetadata
            items = parsingGetCompletionResponse.items
            jobMetadata = parsingGetCompletionResponse.jobMetadata
            markdown = parsingGetCompletionResponse.markdown
            markdownFull = parsingGetCompletionResponse.markdownFull
            metadata = parsingGetCompletionResponse.metadata
            rawParameters = parsingGetCompletionResponse.rawParameters
            resultContentMetadata = parsingGetCompletionResponse.resultContentMetadata
            text = parsingGetCompletionResponse.text
            textFull = parsingGetCompletionResponse.textFull
            additionalProperties = parsingGetCompletionResponse.additionalProperties.toMutableMap()
        }

        /** Parse job status and metadata */
        fun job(job: Job) = job(JsonField.of(job))

        /**
         * Sets [Builder.job] to an arbitrary JSON value.
         *
         * You should usually call [Builder.job] with a well-typed [Job] value instead. This method
         * is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun job(job: JsonField<Job>) = apply { this.job = job }

        /**
         * Beta: per-page form analysis results; node types the calling SDK predates are left out.
         */
        fun forms(forms: Forms?) = forms(JsonField.ofNullable(forms))

        /** Alias for calling [Builder.forms] with `forms.orElse(null)`. */
        fun forms(forms: Optional<Forms>) = forms(forms.getOrNull())

        /**
         * Sets [Builder.forms] to an arbitrary JSON value.
         *
         * You should usually call [Builder.forms] with a well-typed [Forms] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun forms(forms: JsonField<Forms>) = apply { this.forms = forms }

        /** Metadata for all extracted images. */
        fun imagesContentMetadata(imagesContentMetadata: ImagesContentMetadata?) =
            imagesContentMetadata(JsonField.ofNullable(imagesContentMetadata))

        /**
         * Alias for calling [Builder.imagesContentMetadata] with
         * `imagesContentMetadata.orElse(null)`.
         */
        fun imagesContentMetadata(imagesContentMetadata: Optional<ImagesContentMetadata>) =
            imagesContentMetadata(imagesContentMetadata.getOrNull())

        /**
         * Sets [Builder.imagesContentMetadata] to an arbitrary JSON value.
         *
         * You should usually call [Builder.imagesContentMetadata] with a well-typed
         * [ImagesContentMetadata] value instead. This method is primarily for setting the field to
         * an undocumented or not yet supported value.
         */
        fun imagesContentMetadata(imagesContentMetadata: JsonField<ImagesContentMetadata>) = apply {
            this.imagesContentMetadata = imagesContentMetadata
        }

        /** Structured JSON result (if requested) */
        fun items(items: Items?) = items(JsonField.ofNullable(items))

        /** Alias for calling [Builder.items] with `items.orElse(null)`. */
        fun items(items: Optional<Items>) = items(items.getOrNull())

        /**
         * Sets [Builder.items] to an arbitrary JSON value.
         *
         * You should usually call [Builder.items] with a well-typed [Items] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun items(items: JsonField<Items>) = apply { this.items = items }

        /** Job execution metadata (if requested) */
        fun jobMetadata(jobMetadata: JobMetadata?) = jobMetadata(JsonField.ofNullable(jobMetadata))

        /** Alias for calling [Builder.jobMetadata] with `jobMetadata.orElse(null)`. */
        fun jobMetadata(jobMetadata: Optional<JobMetadata>) = jobMetadata(jobMetadata.getOrNull())

        /**
         * Sets [Builder.jobMetadata] to an arbitrary JSON value.
         *
         * You should usually call [Builder.jobMetadata] with a well-typed [JobMetadata] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun jobMetadata(jobMetadata: JsonField<JobMetadata>) = apply {
            this.jobMetadata = jobMetadata
        }

        /** Markdown result (if requested) */
        fun markdown(markdown: Markdown?) = markdown(JsonField.ofNullable(markdown))

        /** Alias for calling [Builder.markdown] with `markdown.orElse(null)`. */
        fun markdown(markdown: Optional<Markdown>) = markdown(markdown.getOrNull())

        /**
         * Sets [Builder.markdown] to an arbitrary JSON value.
         *
         * You should usually call [Builder.markdown] with a well-typed [Markdown] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun markdown(markdown: JsonField<Markdown>) = apply { this.markdown = markdown }

        /** Full raw markdown content (if requested) */
        fun markdownFull(markdownFull: String?) = markdownFull(JsonField.ofNullable(markdownFull))

        /** Alias for calling [Builder.markdownFull] with `markdownFull.orElse(null)`. */
        fun markdownFull(markdownFull: Optional<String>) = markdownFull(markdownFull.getOrNull())

        /**
         * Sets [Builder.markdownFull] to an arbitrary JSON value.
         *
         * You should usually call [Builder.markdownFull] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun markdownFull(markdownFull: JsonField<String>) = apply {
            this.markdownFull = markdownFull
        }

        /** Result containing metadata (page level and general) for the parsed document. */
        fun metadata(metadata: Metadata?) = metadata(JsonField.ofNullable(metadata))

        /** Alias for calling [Builder.metadata] with `metadata.orElse(null)`. */
        fun metadata(metadata: Optional<Metadata>) = metadata(metadata.getOrNull())

        /**
         * Sets [Builder.metadata] to an arbitrary JSON value.
         *
         * You should usually call [Builder.metadata] with a well-typed [Metadata] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun metadata(metadata: JsonField<Metadata>) = apply { this.metadata = metadata }

        fun rawParameters(rawParameters: RawParameters?) =
            rawParameters(JsonField.ofNullable(rawParameters))

        /** Alias for calling [Builder.rawParameters] with `rawParameters.orElse(null)`. */
        fun rawParameters(rawParameters: Optional<RawParameters>) =
            rawParameters(rawParameters.getOrNull())

        /**
         * Sets [Builder.rawParameters] to an arbitrary JSON value.
         *
         * You should usually call [Builder.rawParameters] with a well-typed [RawParameters] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun rawParameters(rawParameters: JsonField<RawParameters>) = apply {
            this.rawParameters = rawParameters
        }

        /** Metadata including size, existence, and presigned URLs for result files */
        fun resultContentMetadata(resultContentMetadata: ResultContentMetadata?) =
            resultContentMetadata(JsonField.ofNullable(resultContentMetadata))

        /**
         * Alias for calling [Builder.resultContentMetadata] with
         * `resultContentMetadata.orElse(null)`.
         */
        fun resultContentMetadata(resultContentMetadata: Optional<ResultContentMetadata>) =
            resultContentMetadata(resultContentMetadata.getOrNull())

        /**
         * Sets [Builder.resultContentMetadata] to an arbitrary JSON value.
         *
         * You should usually call [Builder.resultContentMetadata] with a well-typed
         * [ResultContentMetadata] value instead. This method is primarily for setting the field to
         * an undocumented or not yet supported value.
         */
        fun resultContentMetadata(resultContentMetadata: JsonField<ResultContentMetadata>) = apply {
            this.resultContentMetadata = resultContentMetadata
        }

        /** Plain text result (if requested) */
        fun text(text: Text?) = text(JsonField.ofNullable(text))

        /** Alias for calling [Builder.text] with `text.orElse(null)`. */
        fun text(text: Optional<Text>) = text(text.getOrNull())

        /**
         * Sets [Builder.text] to an arbitrary JSON value.
         *
         * You should usually call [Builder.text] with a well-typed [Text] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun text(text: JsonField<Text>) = apply { this.text = text }

        /** Full raw text content (if requested) */
        fun textFull(textFull: String?) = textFull(JsonField.ofNullable(textFull))

        /** Alias for calling [Builder.textFull] with `textFull.orElse(null)`. */
        fun textFull(textFull: Optional<String>) = textFull(textFull.getOrNull())

        /**
         * Sets [Builder.textFull] to an arbitrary JSON value.
         *
         * You should usually call [Builder.textFull] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun textFull(textFull: JsonField<String>) = apply { this.textFull = textFull }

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
         * Returns an immutable instance of [ParsingGetCompletionResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .job()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ParsingGetCompletionResponse =
            ParsingGetCompletionResponse(
                checkRequired("job", job),
                forms,
                imagesContentMetadata,
                items,
                jobMetadata,
                markdown,
                markdownFull,
                metadata,
                rawParameters,
                resultContentMetadata,
                text,
                textFull,
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws LlamaCloudInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): ParsingGetCompletionResponse = apply {
        if (validated) {
            return@apply
        }

        job().validate()
        forms().ifPresent { it.validate() }
        imagesContentMetadata().ifPresent { it.validate() }
        items().ifPresent { it.validate() }
        jobMetadata().ifPresent { it.validate() }
        markdown().ifPresent { it.validate() }
        markdownFull()
        metadata().ifPresent { it.validate() }
        rawParameters().ifPresent { it.validate() }
        resultContentMetadata().ifPresent { it.validate() }
        text().ifPresent { it.validate() }
        textFull()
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
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        (job.asKnown().getOrNull()?.validity() ?: 0) +
            (forms.asKnown().getOrNull()?.validity() ?: 0) +
            (imagesContentMetadata.asKnown().getOrNull()?.validity() ?: 0) +
            (items.asKnown().getOrNull()?.validity() ?: 0) +
            (jobMetadata.asKnown().getOrNull()?.validity() ?: 0) +
            (markdown.asKnown().getOrNull()?.validity() ?: 0) +
            (if (markdownFull.asKnown().isPresent) 1 else 0) +
            (metadata.asKnown().getOrNull()?.validity() ?: 0) +
            (rawParameters.asKnown().getOrNull()?.validity() ?: 0) +
            (resultContentMetadata.asKnown().getOrNull()?.validity() ?: 0) +
            (text.asKnown().getOrNull()?.validity() ?: 0) +
            (if (textFull.asKnown().isPresent) 1 else 0)

    /** Parse job status and metadata */
    class Job
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val id: JsonField<String>,
        private val projectId: JsonField<String>,
        private val status: JsonField<Status>,
        private val createdAt: JsonField<OffsetDateTime>,
        private val errorCode: JsonField<ErrorCode>,
        private val errorMessage: JsonField<String>,
        private val name: JsonField<String>,
        private val tier: JsonField<String>,
        private val updatedAt: JsonField<OffsetDateTime>,
        private val usage: JsonField<Usage>,
        private val userMetadata: JsonField<UserMetadata>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
            @JsonProperty("project_id")
            @ExcludeMissing
            projectId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("status") @ExcludeMissing status: JsonField<Status> = JsonMissing.of(),
            @JsonProperty("created_at")
            @ExcludeMissing
            createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("error_code")
            @ExcludeMissing
            errorCode: JsonField<ErrorCode> = JsonMissing.of(),
            @JsonProperty("error_message")
            @ExcludeMissing
            errorMessage: JsonField<String> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
            @JsonProperty("tier") @ExcludeMissing tier: JsonField<String> = JsonMissing.of(),
            @JsonProperty("updated_at")
            @ExcludeMissing
            updatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("usage") @ExcludeMissing usage: JsonField<Usage> = JsonMissing.of(),
            @JsonProperty("user_metadata")
            @ExcludeMissing
            userMetadata: JsonField<UserMetadata> = JsonMissing.of(),
        ) : this(
            id,
            projectId,
            status,
            createdAt,
            errorCode,
            errorMessage,
            name,
            tier,
            updatedAt,
            usage,
            userMetadata,
            mutableMapOf(),
        )

        /**
         * Unique parse job identifier
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun id(): String = id.getRequired("id")

        /**
         * Project this job belongs to
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun projectId(): String = projectId.getRequired("project_id")

        /**
         * Current job status: PENDING, RUNNING, COMPLETED, FAILED, or CANCELLED
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun status(): Status = status.getRequired("status")

        /**
         * Creation datetime
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun createdAt(): Optional<OffsetDateTime> = createdAt.getOptional("created_at")

        /**
         * Machine-readable failure reason when status is FAILED; null if it has no code
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun errorCode(): Optional<ErrorCode> = errorCode.getOptional("error_code")

        /**
         * Error details when status is FAILED
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun errorMessage(): Optional<String> = errorMessage.getOptional("error_message")

        /**
         * Optional display name for this parse job
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun name(): Optional<String> = name.getOptional("name")

        /**
         * Parsing tier used for this job
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun tier(): Optional<String> = tier.getOptional("tier")

        /**
         * Update datetime
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun updatedAt(): Optional<OffsetDateTime> = updatedAt.getOptional("updated_at")

        /**
         * Usage recorded against a job.
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun usage(): Optional<Usage> = usage.getOptional("usage")

        /**
         * Key/value tags associated with this job.
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun userMetadata(): Optional<UserMetadata> = userMetadata.getOptional("user_metadata")

        /**
         * Returns the raw JSON value of [id].
         *
         * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

        /**
         * Returns the raw JSON value of [projectId].
         *
         * Unlike [projectId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("project_id") @ExcludeMissing fun _projectId(): JsonField<String> = projectId

        /**
         * Returns the raw JSON value of [status].
         *
         * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<Status> = status

        /**
         * Returns the raw JSON value of [createdAt].
         *
         * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("created_at")
        @ExcludeMissing
        fun _createdAt(): JsonField<OffsetDateTime> = createdAt

        /**
         * Returns the raw JSON value of [errorCode].
         *
         * Unlike [errorCode], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("error_code")
        @ExcludeMissing
        fun _errorCode(): JsonField<ErrorCode> = errorCode

        /**
         * Returns the raw JSON value of [errorMessage].
         *
         * Unlike [errorMessage], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("error_message")
        @ExcludeMissing
        fun _errorMessage(): JsonField<String> = errorMessage

        /**
         * Returns the raw JSON value of [name].
         *
         * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

        /**
         * Returns the raw JSON value of [tier].
         *
         * Unlike [tier], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("tier") @ExcludeMissing fun _tier(): JsonField<String> = tier

        /**
         * Returns the raw JSON value of [updatedAt].
         *
         * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("updated_at")
        @ExcludeMissing
        fun _updatedAt(): JsonField<OffsetDateTime> = updatedAt

        /**
         * Returns the raw JSON value of [usage].
         *
         * Unlike [usage], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("usage") @ExcludeMissing fun _usage(): JsonField<Usage> = usage

        /**
         * Returns the raw JSON value of [userMetadata].
         *
         * Unlike [userMetadata], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("user_metadata")
        @ExcludeMissing
        fun _userMetadata(): JsonField<UserMetadata> = userMetadata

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
             * Returns a mutable builder for constructing an instance of [Job].
             *
             * The following fields are required:
             * ```java
             * .id()
             * .projectId()
             * .status()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Job]. */
        class Builder internal constructor() {

            private var id: JsonField<String>? = null
            private var projectId: JsonField<String>? = null
            private var status: JsonField<Status>? = null
            private var createdAt: JsonField<OffsetDateTime> = JsonMissing.of()
            private var errorCode: JsonField<ErrorCode> = JsonMissing.of()
            private var errorMessage: JsonField<String> = JsonMissing.of()
            private var name: JsonField<String> = JsonMissing.of()
            private var tier: JsonField<String> = JsonMissing.of()
            private var updatedAt: JsonField<OffsetDateTime> = JsonMissing.of()
            private var usage: JsonField<Usage> = JsonMissing.of()
            private var userMetadata: JsonField<UserMetadata> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(job: Job) = apply {
                id = job.id
                projectId = job.projectId
                status = job.status
                createdAt = job.createdAt
                errorCode = job.errorCode
                errorMessage = job.errorMessage
                name = job.name
                tier = job.tier
                updatedAt = job.updatedAt
                usage = job.usage
                userMetadata = job.userMetadata
                additionalProperties = job.additionalProperties.toMutableMap()
            }

            /** Unique parse job identifier */
            fun id(id: String) = id(JsonField.of(id))

            /**
             * Sets [Builder.id] to an arbitrary JSON value.
             *
             * You should usually call [Builder.id] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun id(id: JsonField<String>) = apply { this.id = id }

            /** Project this job belongs to */
            fun projectId(projectId: String) = projectId(JsonField.of(projectId))

            /**
             * Sets [Builder.projectId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.projectId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun projectId(projectId: JsonField<String>) = apply { this.projectId = projectId }

            /** Current job status: PENDING, RUNNING, COMPLETED, FAILED, or CANCELLED */
            fun status(status: Status) = status(JsonField.of(status))

            /**
             * Sets [Builder.status] to an arbitrary JSON value.
             *
             * You should usually call [Builder.status] with a well-typed [Status] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun status(status: JsonField<Status>) = apply { this.status = status }

            /** Creation datetime */
            fun createdAt(createdAt: OffsetDateTime?) = createdAt(JsonField.ofNullable(createdAt))

            /** Alias for calling [Builder.createdAt] with `createdAt.orElse(null)`. */
            fun createdAt(createdAt: Optional<OffsetDateTime>) = createdAt(createdAt.getOrNull())

            /**
             * Sets [Builder.createdAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply {
                this.createdAt = createdAt
            }

            /** Machine-readable failure reason when status is FAILED; null if it has no code */
            fun errorCode(errorCode: ErrorCode?) = errorCode(JsonField.ofNullable(errorCode))

            /** Alias for calling [Builder.errorCode] with `errorCode.orElse(null)`. */
            fun errorCode(errorCode: Optional<ErrorCode>) = errorCode(errorCode.getOrNull())

            /**
             * Sets [Builder.errorCode] to an arbitrary JSON value.
             *
             * You should usually call [Builder.errorCode] with a well-typed [ErrorCode] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun errorCode(errorCode: JsonField<ErrorCode>) = apply { this.errorCode = errorCode }

            /**
             * Sets [errorCode] to an arbitrary [String].
             *
             * You should usually call [errorCode] with a well-typed [ErrorCode] constant instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun errorCode(value: String) = errorCode(ErrorCode.of(value))

            /** Error details when status is FAILED */
            fun errorMessage(errorMessage: String?) =
                errorMessage(JsonField.ofNullable(errorMessage))

            /** Alias for calling [Builder.errorMessage] with `errorMessage.orElse(null)`. */
            fun errorMessage(errorMessage: Optional<String>) =
                errorMessage(errorMessage.getOrNull())

            /**
             * Sets [Builder.errorMessage] to an arbitrary JSON value.
             *
             * You should usually call [Builder.errorMessage] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun errorMessage(errorMessage: JsonField<String>) = apply {
                this.errorMessage = errorMessage
            }

            /** Optional display name for this parse job */
            fun name(name: String?) = name(JsonField.ofNullable(name))

            /** Alias for calling [Builder.name] with `name.orElse(null)`. */
            fun name(name: Optional<String>) = name(name.getOrNull())

            /**
             * Sets [Builder.name] to an arbitrary JSON value.
             *
             * You should usually call [Builder.name] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun name(name: JsonField<String>) = apply { this.name = name }

            /** Parsing tier used for this job */
            fun tier(tier: String?) = tier(JsonField.ofNullable(tier))

            /** Alias for calling [Builder.tier] with `tier.orElse(null)`. */
            fun tier(tier: Optional<String>) = tier(tier.getOrNull())

            /**
             * Sets [Builder.tier] to an arbitrary JSON value.
             *
             * You should usually call [Builder.tier] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun tier(tier: JsonField<String>) = apply { this.tier = tier }

            /** Update datetime */
            fun updatedAt(updatedAt: OffsetDateTime?) = updatedAt(JsonField.ofNullable(updatedAt))

            /** Alias for calling [Builder.updatedAt] with `updatedAt.orElse(null)`. */
            fun updatedAt(updatedAt: Optional<OffsetDateTime>) = updatedAt(updatedAt.getOrNull())

            /**
             * Sets [Builder.updatedAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.updatedAt] with a well-typed [OffsetDateTime] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun updatedAt(updatedAt: JsonField<OffsetDateTime>) = apply {
                this.updatedAt = updatedAt
            }

            /** Usage recorded against a job. */
            fun usage(usage: Usage?) = usage(JsonField.ofNullable(usage))

            /** Alias for calling [Builder.usage] with `usage.orElse(null)`. */
            fun usage(usage: Optional<Usage>) = usage(usage.getOrNull())

            /**
             * Sets [Builder.usage] to an arbitrary JSON value.
             *
             * You should usually call [Builder.usage] with a well-typed [Usage] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun usage(usage: JsonField<Usage>) = apply { this.usage = usage }

            /** Key/value tags associated with this job. */
            fun userMetadata(userMetadata: UserMetadata?) =
                userMetadata(JsonField.ofNullable(userMetadata))

            /** Alias for calling [Builder.userMetadata] with `userMetadata.orElse(null)`. */
            fun userMetadata(userMetadata: Optional<UserMetadata>) =
                userMetadata(userMetadata.getOrNull())

            /**
             * Sets [Builder.userMetadata] to an arbitrary JSON value.
             *
             * You should usually call [Builder.userMetadata] with a well-typed [UserMetadata] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun userMetadata(userMetadata: JsonField<UserMetadata>) = apply {
                this.userMetadata = userMetadata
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
             * Returns an immutable instance of [Job].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .id()
             * .projectId()
             * .status()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Job =
                Job(
                    checkRequired("id", id),
                    checkRequired("projectId", projectId),
                    checkRequired("status", status),
                    createdAt,
                    errorCode,
                    errorMessage,
                    name,
                    tier,
                    updatedAt,
                    usage,
                    userMetadata,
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
        fun validate(): Job = apply {
            if (validated) {
                return@apply
            }

            id()
            projectId()
            status().validate()
            createdAt()
            errorCode()
            errorMessage()
            name()
            tier()
            updatedAt()
            usage().ifPresent { it.validate() }
            userMetadata().ifPresent { it.validate() }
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
            (if (id.asKnown().isPresent) 1 else 0) +
                (if (projectId.asKnown().isPresent) 1 else 0) +
                (status.asKnown().getOrNull()?.validity() ?: 0) +
                (if (createdAt.asKnown().isPresent) 1 else 0) +
                (if (errorCode.asKnown().isPresent) 1 else 0) +
                (if (errorMessage.asKnown().isPresent) 1 else 0) +
                (if (name.asKnown().isPresent) 1 else 0) +
                (if (tier.asKnown().isPresent) 1 else 0) +
                (if (updatedAt.asKnown().isPresent) 1 else 0) +
                (usage.asKnown().getOrNull()?.validity() ?: 0) +
                (userMetadata.asKnown().getOrNull()?.validity() ?: 0)

        /** Current job status: PENDING, RUNNING, COMPLETED, FAILED, or CANCELLED */
        class Status @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

                @JvmField val CANCELLED = of("CANCELLED")

                @JvmField val COMPLETED = of("COMPLETED")

                @JvmField val FAILED = of("FAILED")

                @JvmField val PENDING = of("PENDING")

                @JvmField val RUNNING = of("RUNNING")

                @JvmStatic fun of(value: String) = Status(JsonField.of(value))
            }

            /** An enum containing [Status]'s known values. */
            enum class Known {
                CANCELLED,
                COMPLETED,
                FAILED,
                PENDING,
                RUNNING,
            }

            /**
             * An enum containing [Status]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Status] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                CANCELLED,
                COMPLETED,
                FAILED,
                PENDING,
                RUNNING,
                /**
                 * An enum member indicating that [Status] was instantiated with an unknown value.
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
                    CANCELLED -> Value.CANCELLED
                    COMPLETED -> Value.COMPLETED
                    FAILED -> Value.FAILED
                    PENDING -> Value.PENDING
                    RUNNING -> Value.RUNNING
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
                    CANCELLED -> Known.CANCELLED
                    COMPLETED -> Known.COMPLETED
                    FAILED -> Known.FAILED
                    PENDING -> Known.PENDING
                    RUNNING -> Known.RUNNING
                    else -> throw LlamaCloudInvalidDataException("Unknown Status: $value")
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
            fun validate(): Status = apply {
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

                return other is Status && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        /** Machine-readable failure reason when status is FAILED; null if it has no code */
        class ErrorCode @JsonCreator private constructor(private val value: JsonField<String>) :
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

                @JvmField
                val AUTO_MODE_AND_COST_OPTIMIZER_CONFLICT =
                    of("AUTO_MODE_AND_COST_OPTIMIZER_CONFLICT")

                @JvmField val CONTENT_POLICY_REFUSAL = of("CONTENT_POLICY_REFUSAL")

                @JvmField val DOCUMENT_CONVERSION_ERROR = of("DOCUMENT_CONVERSION_ERROR")

                @JvmField val DOCUMENT_CONVERSION_TIMEOUT = of("DOCUMENT_CONVERSION_TIMEOUT")

                @JvmField val DOCUMENT_TOO_LARGE = of("DOCUMENT_TOO_LARGE")

                @JvmField val FILE_IS_CORRUPT = of("FILE_IS_CORRUPT")

                @JvmField val FILE_IS_EMPTY = of("FILE_IS_EMPTY")

                @JvmField val INPUT_FILE_NOT_FOUND = of("INPUT_FILE_NOT_FOUND")

                @JvmField val INTERNAL_ERROR = of("INTERNAL_ERROR")

                @JvmField val INVALID_PAGE_RANGE = of("INVALID_PAGE_RANGE")

                @JvmField
                val INVALID_TIER_VERSION_COMBINATION = of("INVALID_TIER_VERSION_COMBINATION")

                @JvmField val JOB_EXPIRE = of("JOB_EXPIRE")

                @JvmField val NO_DATA_FOUND_IN_FILE = of("NO_DATA_FOUND_IN_FILE")

                @JvmField val OFFICE_FILE_IS_BROKEN = of("OFFICE_FILE_IS_BROKEN")

                @JvmField
                val PAGE_FAILURE_TOLERANCE_EXCEEDED = of("PAGE_FAILURE_TOLERANCE_EXCEEDED")

                @JvmField val PDF_IS_BROKEN = of("PDF_IS_BROKEN")

                @JvmField val PDF_IS_PROTECTED = of("PDF_IS_PROTECTED")

                @JvmField val PROCESSING_SIZE_LIMIT_EXCEEDED = of("PROCESSING_SIZE_LIMIT_EXCEEDED")

                @JvmField val SPREADSHEET_PROCESSING_ERROR = of("SPREADSHEET_PROCESSING_ERROR")

                @JvmField val TIMEOUT = of("TIMEOUT")

                @JvmField val UNSUPPORTED_FILE_TYPE = of("UNSUPPORTED_FILE_TYPE")

                @JvmField val UNSUPPORTED_IMAGE_FORMAT = of("UNSUPPORTED_IMAGE_FORMAT")

                @JvmField val URL_ACCESS_FORBIDDEN = of("URL_ACCESS_FORBIDDEN")

                @JvmField val URL_BAD_REQUEST = of("URL_BAD_REQUEST")

                @JvmField val URL_CLIENT_ERROR = of("URL_CLIENT_ERROR")

                @JvmField val URL_CONNECTION_ERROR = of("URL_CONNECTION_ERROR")

                @JvmField val URL_DNS_ERROR = of("URL_DNS_ERROR")

                @JvmField val URL_FETCH_TIMEOUT = of("URL_FETCH_TIMEOUT")

                @JvmField val URL_GONE = of("URL_GONE")

                @JvmField val URL_NOT_FOUND = of("URL_NOT_FOUND")

                @JvmField val URL_RATE_LIMITED = of("URL_RATE_LIMITED")

                @JvmField val URL_REQUIRES_AUTH = of("URL_REQUIRES_AUTH")

                @JvmField val URL_SERVER_ERROR = of("URL_SERVER_ERROR")

                @JvmField val URL_TLS_ERROR = of("URL_TLS_ERROR")

                @JvmField val WORKER_CRASH = of("WORKER_CRASH")

                @JvmStatic fun of(value: String) = ErrorCode(JsonField.of(value))
            }

            /** An enum containing [ErrorCode]'s known values. */
            enum class Known {
                AUTO_MODE_AND_COST_OPTIMIZER_CONFLICT,
                CONTENT_POLICY_REFUSAL,
                DOCUMENT_CONVERSION_ERROR,
                DOCUMENT_CONVERSION_TIMEOUT,
                DOCUMENT_TOO_LARGE,
                FILE_IS_CORRUPT,
                FILE_IS_EMPTY,
                INPUT_FILE_NOT_FOUND,
                INTERNAL_ERROR,
                INVALID_PAGE_RANGE,
                INVALID_TIER_VERSION_COMBINATION,
                JOB_EXPIRE,
                NO_DATA_FOUND_IN_FILE,
                OFFICE_FILE_IS_BROKEN,
                PAGE_FAILURE_TOLERANCE_EXCEEDED,
                PDF_IS_BROKEN,
                PDF_IS_PROTECTED,
                PROCESSING_SIZE_LIMIT_EXCEEDED,
                SPREADSHEET_PROCESSING_ERROR,
                TIMEOUT,
                UNSUPPORTED_FILE_TYPE,
                UNSUPPORTED_IMAGE_FORMAT,
                URL_ACCESS_FORBIDDEN,
                URL_BAD_REQUEST,
                URL_CLIENT_ERROR,
                URL_CONNECTION_ERROR,
                URL_DNS_ERROR,
                URL_FETCH_TIMEOUT,
                URL_GONE,
                URL_NOT_FOUND,
                URL_RATE_LIMITED,
                URL_REQUIRES_AUTH,
                URL_SERVER_ERROR,
                URL_TLS_ERROR,
                WORKER_CRASH,
            }

            /**
             * An enum containing [ErrorCode]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [ErrorCode] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                AUTO_MODE_AND_COST_OPTIMIZER_CONFLICT,
                CONTENT_POLICY_REFUSAL,
                DOCUMENT_CONVERSION_ERROR,
                DOCUMENT_CONVERSION_TIMEOUT,
                DOCUMENT_TOO_LARGE,
                FILE_IS_CORRUPT,
                FILE_IS_EMPTY,
                INPUT_FILE_NOT_FOUND,
                INTERNAL_ERROR,
                INVALID_PAGE_RANGE,
                INVALID_TIER_VERSION_COMBINATION,
                JOB_EXPIRE,
                NO_DATA_FOUND_IN_FILE,
                OFFICE_FILE_IS_BROKEN,
                PAGE_FAILURE_TOLERANCE_EXCEEDED,
                PDF_IS_BROKEN,
                PDF_IS_PROTECTED,
                PROCESSING_SIZE_LIMIT_EXCEEDED,
                SPREADSHEET_PROCESSING_ERROR,
                TIMEOUT,
                UNSUPPORTED_FILE_TYPE,
                UNSUPPORTED_IMAGE_FORMAT,
                URL_ACCESS_FORBIDDEN,
                URL_BAD_REQUEST,
                URL_CLIENT_ERROR,
                URL_CONNECTION_ERROR,
                URL_DNS_ERROR,
                URL_FETCH_TIMEOUT,
                URL_GONE,
                URL_NOT_FOUND,
                URL_RATE_LIMITED,
                URL_REQUIRES_AUTH,
                URL_SERVER_ERROR,
                URL_TLS_ERROR,
                WORKER_CRASH,
                /**
                 * An enum member indicating that [ErrorCode] was instantiated with an unknown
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
                    AUTO_MODE_AND_COST_OPTIMIZER_CONFLICT ->
                        Value.AUTO_MODE_AND_COST_OPTIMIZER_CONFLICT
                    CONTENT_POLICY_REFUSAL -> Value.CONTENT_POLICY_REFUSAL
                    DOCUMENT_CONVERSION_ERROR -> Value.DOCUMENT_CONVERSION_ERROR
                    DOCUMENT_CONVERSION_TIMEOUT -> Value.DOCUMENT_CONVERSION_TIMEOUT
                    DOCUMENT_TOO_LARGE -> Value.DOCUMENT_TOO_LARGE
                    FILE_IS_CORRUPT -> Value.FILE_IS_CORRUPT
                    FILE_IS_EMPTY -> Value.FILE_IS_EMPTY
                    INPUT_FILE_NOT_FOUND -> Value.INPUT_FILE_NOT_FOUND
                    INTERNAL_ERROR -> Value.INTERNAL_ERROR
                    INVALID_PAGE_RANGE -> Value.INVALID_PAGE_RANGE
                    INVALID_TIER_VERSION_COMBINATION -> Value.INVALID_TIER_VERSION_COMBINATION
                    JOB_EXPIRE -> Value.JOB_EXPIRE
                    NO_DATA_FOUND_IN_FILE -> Value.NO_DATA_FOUND_IN_FILE
                    OFFICE_FILE_IS_BROKEN -> Value.OFFICE_FILE_IS_BROKEN
                    PAGE_FAILURE_TOLERANCE_EXCEEDED -> Value.PAGE_FAILURE_TOLERANCE_EXCEEDED
                    PDF_IS_BROKEN -> Value.PDF_IS_BROKEN
                    PDF_IS_PROTECTED -> Value.PDF_IS_PROTECTED
                    PROCESSING_SIZE_LIMIT_EXCEEDED -> Value.PROCESSING_SIZE_LIMIT_EXCEEDED
                    SPREADSHEET_PROCESSING_ERROR -> Value.SPREADSHEET_PROCESSING_ERROR
                    TIMEOUT -> Value.TIMEOUT
                    UNSUPPORTED_FILE_TYPE -> Value.UNSUPPORTED_FILE_TYPE
                    UNSUPPORTED_IMAGE_FORMAT -> Value.UNSUPPORTED_IMAGE_FORMAT
                    URL_ACCESS_FORBIDDEN -> Value.URL_ACCESS_FORBIDDEN
                    URL_BAD_REQUEST -> Value.URL_BAD_REQUEST
                    URL_CLIENT_ERROR -> Value.URL_CLIENT_ERROR
                    URL_CONNECTION_ERROR -> Value.URL_CONNECTION_ERROR
                    URL_DNS_ERROR -> Value.URL_DNS_ERROR
                    URL_FETCH_TIMEOUT -> Value.URL_FETCH_TIMEOUT
                    URL_GONE -> Value.URL_GONE
                    URL_NOT_FOUND -> Value.URL_NOT_FOUND
                    URL_RATE_LIMITED -> Value.URL_RATE_LIMITED
                    URL_REQUIRES_AUTH -> Value.URL_REQUIRES_AUTH
                    URL_SERVER_ERROR -> Value.URL_SERVER_ERROR
                    URL_TLS_ERROR -> Value.URL_TLS_ERROR
                    WORKER_CRASH -> Value.WORKER_CRASH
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
                    AUTO_MODE_AND_COST_OPTIMIZER_CONFLICT ->
                        Known.AUTO_MODE_AND_COST_OPTIMIZER_CONFLICT
                    CONTENT_POLICY_REFUSAL -> Known.CONTENT_POLICY_REFUSAL
                    DOCUMENT_CONVERSION_ERROR -> Known.DOCUMENT_CONVERSION_ERROR
                    DOCUMENT_CONVERSION_TIMEOUT -> Known.DOCUMENT_CONVERSION_TIMEOUT
                    DOCUMENT_TOO_LARGE -> Known.DOCUMENT_TOO_LARGE
                    FILE_IS_CORRUPT -> Known.FILE_IS_CORRUPT
                    FILE_IS_EMPTY -> Known.FILE_IS_EMPTY
                    INPUT_FILE_NOT_FOUND -> Known.INPUT_FILE_NOT_FOUND
                    INTERNAL_ERROR -> Known.INTERNAL_ERROR
                    INVALID_PAGE_RANGE -> Known.INVALID_PAGE_RANGE
                    INVALID_TIER_VERSION_COMBINATION -> Known.INVALID_TIER_VERSION_COMBINATION
                    JOB_EXPIRE -> Known.JOB_EXPIRE
                    NO_DATA_FOUND_IN_FILE -> Known.NO_DATA_FOUND_IN_FILE
                    OFFICE_FILE_IS_BROKEN -> Known.OFFICE_FILE_IS_BROKEN
                    PAGE_FAILURE_TOLERANCE_EXCEEDED -> Known.PAGE_FAILURE_TOLERANCE_EXCEEDED
                    PDF_IS_BROKEN -> Known.PDF_IS_BROKEN
                    PDF_IS_PROTECTED -> Known.PDF_IS_PROTECTED
                    PROCESSING_SIZE_LIMIT_EXCEEDED -> Known.PROCESSING_SIZE_LIMIT_EXCEEDED
                    SPREADSHEET_PROCESSING_ERROR -> Known.SPREADSHEET_PROCESSING_ERROR
                    TIMEOUT -> Known.TIMEOUT
                    UNSUPPORTED_FILE_TYPE -> Known.UNSUPPORTED_FILE_TYPE
                    UNSUPPORTED_IMAGE_FORMAT -> Known.UNSUPPORTED_IMAGE_FORMAT
                    URL_ACCESS_FORBIDDEN -> Known.URL_ACCESS_FORBIDDEN
                    URL_BAD_REQUEST -> Known.URL_BAD_REQUEST
                    URL_CLIENT_ERROR -> Known.URL_CLIENT_ERROR
                    URL_CONNECTION_ERROR -> Known.URL_CONNECTION_ERROR
                    URL_DNS_ERROR -> Known.URL_DNS_ERROR
                    URL_FETCH_TIMEOUT -> Known.URL_FETCH_TIMEOUT
                    URL_GONE -> Known.URL_GONE
                    URL_NOT_FOUND -> Known.URL_NOT_FOUND
                    URL_RATE_LIMITED -> Known.URL_RATE_LIMITED
                    URL_REQUIRES_AUTH -> Known.URL_REQUIRES_AUTH
                    URL_SERVER_ERROR -> Known.URL_SERVER_ERROR
                    URL_TLS_ERROR -> Known.URL_TLS_ERROR
                    WORKER_CRASH -> Known.WORKER_CRASH
                    else -> throw LlamaCloudInvalidDataException("Unknown ErrorCode: $value")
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
            fun validate(): ErrorCode = apply {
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

                return other is ErrorCode && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        /** Usage recorded against a job. */
        class Usage
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val credits: JsonField<Double>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("credits")
                @ExcludeMissing
                credits: JsonField<Double> = JsonMissing.of()
            ) : this(credits, mutableMapOf())

            /**
             * Total credits billed against this job. Null until billing has recorded it.
             *
             * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun credits(): Optional<Double> = credits.getOptional("credits")

            /**
             * Returns the raw JSON value of [credits].
             *
             * Unlike [credits], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("credits") @ExcludeMissing fun _credits(): JsonField<Double> = credits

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

                /** Returns a mutable builder for constructing an instance of [Usage]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Usage]. */
            class Builder internal constructor() {

                private var credits: JsonField<Double> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(usage: Usage) = apply {
                    credits = usage.credits
                    additionalProperties = usage.additionalProperties.toMutableMap()
                }

                /** Total credits billed against this job. Null until billing has recorded it. */
                fun credits(credits: Double?) = credits(JsonField.ofNullable(credits))

                /**
                 * Alias for [Builder.credits].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun credits(credits: Double) = credits(credits as Double?)

                /** Alias for calling [Builder.credits] with `credits.orElse(null)`. */
                fun credits(credits: Optional<Double>) = credits(credits.getOrNull())

                /**
                 * Sets [Builder.credits] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.credits] with a well-typed [Double] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun credits(credits: JsonField<Double>) = apply { this.credits = credits }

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
                 * Returns an immutable instance of [Usage].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Usage = Usage(credits, additionalProperties.toMutableMap())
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
            fun validate(): Usage = apply {
                if (validated) {
                    return@apply
                }

                credits()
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
            @JvmSynthetic internal fun validity(): Int = (if (credits.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Usage &&
                    credits == other.credits &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(credits, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Usage{credits=$credits, additionalProperties=$additionalProperties}"
        }

        /** Key/value tags associated with this job. */
        class UserMetadata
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

                /** Returns a mutable builder for constructing an instance of [UserMetadata]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [UserMetadata]. */
            class Builder internal constructor() {

                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(userMetadata: UserMetadata) = apply {
                    additionalProperties = userMetadata.additionalProperties.toMutableMap()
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
                 * Returns an immutable instance of [UserMetadata].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): UserMetadata = UserMetadata(additionalProperties.toImmutable())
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
            fun validate(): UserMetadata = apply {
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

                return other is UserMetadata && additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "UserMetadata{additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Job &&
                id == other.id &&
                projectId == other.projectId &&
                status == other.status &&
                createdAt == other.createdAt &&
                errorCode == other.errorCode &&
                errorMessage == other.errorMessage &&
                name == other.name &&
                tier == other.tier &&
                updatedAt == other.updatedAt &&
                usage == other.usage &&
                userMetadata == other.userMetadata &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                id,
                projectId,
                status,
                createdAt,
                errorCode,
                errorMessage,
                name,
                tier,
                updatedAt,
                usage,
                userMetadata,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Job{id=$id, projectId=$projectId, status=$status, createdAt=$createdAt, errorCode=$errorCode, errorMessage=$errorMessage, name=$name, tier=$tier, updatedAt=$updatedAt, usage=$usage, userMetadata=$userMetadata, additionalProperties=$additionalProperties}"
    }

    /** Beta: per-page form analysis results; node types the calling SDK predates are left out. */
    class Forms
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val pages: JsonField<List<Page>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("pages") @ExcludeMissing pages: JsonField<List<Page>> = JsonMissing.of()
        ) : this(pages, mutableMapOf())

        /**
         * List of form pages or failed page entries
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun pages(): List<Page> = pages.getRequired("pages")

        /**
         * Returns the raw JSON value of [pages].
         *
         * Unlike [pages], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("pages") @ExcludeMissing fun _pages(): JsonField<List<Page>> = pages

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
             * Returns a mutable builder for constructing an instance of [Forms].
             *
             * The following fields are required:
             * ```java
             * .pages()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Forms]. */
        class Builder internal constructor() {

            private var pages: JsonField<MutableList<Page>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(forms: Forms) = apply {
                pages = forms.pages.map { it.toMutableList() }
                additionalProperties = forms.additionalProperties.toMutableMap()
            }

            /** List of form pages or failed page entries */
            fun pages(pages: List<Page>) = pages(JsonField.of(pages))

            /**
             * Sets [Builder.pages] to an arbitrary JSON value.
             *
             * You should usually call [Builder.pages] with a well-typed `List<Page>` value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun pages(pages: JsonField<List<Page>>) = apply {
                this.pages = pages.map { it.toMutableList() }
            }

            /**
             * Adds a single [Page] to [pages].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addPage(page: Page) = apply {
                pages =
                    (pages ?: JsonField.of(mutableListOf())).also {
                        checkKnown("pages", it).add(page)
                    }
            }

            /** Alias for calling [addPage] with `Page.ofFormsResult(formsResult)`. */
            fun addPage(formsResult: Page.FormsResultPage) =
                addPage(Page.ofFormsResult(formsResult))

            /** Alias for calling [addPage] with `Page.ofFailedForms(failedForms)`. */
            fun addPage(failedForms: Page.FailedFormsPage) =
                addPage(Page.ofFailedForms(failedForms))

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
             * Returns an immutable instance of [Forms].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .pages()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Forms =
                Forms(
                    checkRequired("pages", pages).map { it.toImmutable() },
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
        fun validate(): Forms = apply {
            if (validated) {
                return@apply
            }

            pages().forEach { it.validate() }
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
            (pages.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

        /** Forms found on one page. Pages without form content have an empty forms list. */
        @JsonDeserialize(using = Page.Deserializer::class)
        @JsonSerialize(using = Page.Serializer::class)
        class Page
        private constructor(
            private val formsResult: FormsResultPage? = null,
            private val failedForms: FailedFormsPage? = null,
            private val _json: JsonValue? = null,
        ) {

            /** Forms found on one page. Pages without form content have an empty forms list. */
            fun formsResult(): Optional<FormsResultPage> = Optional.ofNullable(formsResult)

            /** A page whose processing failed. */
            fun failedForms(): Optional<FailedFormsPage> = Optional.ofNullable(failedForms)

            fun isFormsResult(): Boolean = formsResult != null

            fun isFailedForms(): Boolean = failedForms != null

            /** Forms found on one page. Pages without form content have an empty forms list. */
            fun asFormsResult(): FormsResultPage = formsResult.getOrThrow("formsResult")

            /** A page whose processing failed. */
            fun asFailedForms(): FailedFormsPage = failedForms.getOrThrow("failedForms")

            fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

            /**
             * Maps this instance's current variant to a value of type [T] using the given
             * [visitor].
             *
             * Note that this method is _not_ forwards compatible with new variants from the API,
             * unless [visitor] overrides [Visitor.unknown]. To handle variants not known to this
             * version of the SDK gracefully, consider overriding [Visitor.unknown]:
             * ```java
             * import ai.llamaindex.llamacloud.core.JsonValue;
             * import java.util.Optional;
             *
             * Optional<String> result = page.accept(new Page.Visitor<Optional<String>>() {
             *     @Override
             *     public Optional<String> visitFormsResult(FormsResultPage formsResult) {
             *         return Optional.of(formsResult.toString());
             *     }
             *
             *     // ...
             *
             *     @Override
             *     public Optional<String> unknown(JsonValue json) {
             *         // Or inspect the `json`.
             *         return Optional.empty();
             *     }
             * });
             * ```
             *
             * @throws LlamaCloudInvalidDataException if [Visitor.unknown] is not overridden in
             *   [visitor] and the current variant is unknown.
             */
            fun <T> accept(visitor: Visitor<T>): T =
                when {
                    formsResult != null -> visitor.visitFormsResult(formsResult)
                    failedForms != null -> visitor.visitFailedForms(failedForms)
                    else -> visitor.unknown(_json)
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
            fun validate(): Page = apply {
                if (validated) {
                    return@apply
                }

                accept(
                    object : Visitor<Unit> {
                        override fun visitFormsResult(formsResult: FormsResultPage) {
                            formsResult.validate()
                        }

                        override fun visitFailedForms(failedForms: FailedFormsPage) {
                            failedForms.validate()
                        }
                    }
                )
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
                accept(
                    object : Visitor<Int> {
                        override fun visitFormsResult(formsResult: FormsResultPage) =
                            formsResult.validity()

                        override fun visitFailedForms(failedForms: FailedFormsPage) =
                            failedForms.validity()

                        override fun unknown(json: JsonValue?) = 0
                    }
                )

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Page &&
                    formsResult == other.formsResult &&
                    failedForms == other.failedForms
            }

            override fun hashCode(): Int = Objects.hash(formsResult, failedForms)

            override fun toString(): String =
                when {
                    formsResult != null -> "Page{formsResult=$formsResult}"
                    failedForms != null -> "Page{failedForms=$failedForms}"
                    _json != null -> "Page{_unknown=$_json}"
                    else -> throw IllegalStateException("Invalid Page")
                }

            companion object {

                /** Forms found on one page. Pages without form content have an empty forms list. */
                @JvmStatic
                fun ofFormsResult(formsResult: FormsResultPage) = Page(formsResult = formsResult)

                /** A page whose processing failed. */
                @JvmStatic
                fun ofFailedForms(failedForms: FailedFormsPage) = Page(failedForms = failedForms)
            }

            /**
             * An interface that defines how to map each variant of [Page] to a value of type [T].
             */
            interface Visitor<out T> {

                /** Forms found on one page. Pages without form content have an empty forms list. */
                fun visitFormsResult(formsResult: FormsResultPage): T

                /** A page whose processing failed. */
                fun visitFailedForms(failedForms: FailedFormsPage): T

                /**
                 * Maps an unknown variant of [Page] to a value of type [T].
                 *
                 * An instance of [Page] can contain an unknown variant if it was deserialized from
                 * data that doesn't match any known variant. For example, if the SDK is on an older
                 * version than the API, then the API may respond with new variants that the SDK is
                 * unaware of.
                 *
                 * @throws LlamaCloudInvalidDataException in the default implementation.
                 */
                fun unknown(json: JsonValue?): T {
                    throw LlamaCloudInvalidDataException("Unknown Page: $json")
                }
            }

            internal class Deserializer : BaseDeserializer<Page>(Page::class) {

                override fun ObjectCodec.deserialize(node: JsonNode): Page {
                    val json = JsonValue.fromJsonNode(node)

                    val bestMatches =
                        sequenceOf(
                                tryDeserialize(node, jacksonTypeRef<FormsResultPage>())?.let {
                                    Page(formsResult = it, _json = json)
                                },
                                tryDeserialize(node, jacksonTypeRef<FailedFormsPage>())?.let {
                                    Page(failedForms = it, _json = json)
                                },
                            )
                            .filterNotNull()
                            .allMaxBy { it.validity() }
                            .toList()
                    return when (bestMatches.size) {
                        // This can happen if what we're deserializing is completely incompatible
                        // with all the possible variants (e.g. deserializing from boolean).
                        0 -> Page(_json = json)
                        1 -> bestMatches.single()
                        // If there's more than one match with the highest validity, then use the
                        // first completely valid match, or simply the first match if none are
                        // completely valid.
                        else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                    }
                }
            }

            internal class Serializer : BaseSerializer<Page>(Page::class) {

                override fun serialize(
                    value: Page,
                    generator: JsonGenerator,
                    provider: SerializerProvider,
                ) {
                    when {
                        value.formsResult != null -> generator.writeObject(value.formsResult)
                        value.failedForms != null -> generator.writeObject(value.failedForms)
                        value._json != null -> generator.writeObject(value._json)
                        else -> throw IllegalStateException("Invalid Page")
                    }
                }
            }

            /** Forms found on one page. Pages without form content have an empty forms list. */
            class FormsResultPage
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val forms: JsonField<List<Form>>,
                private val pageNumber: JsonField<Long>,
                private val success: JsonValue,
                private val detectedFormTypes: JsonField<List<String>>,
                private val pageHeight: JsonField<Double>,
                private val pageWidth: JsonField<Double>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("forms")
                    @ExcludeMissing
                    forms: JsonField<List<Form>> = JsonMissing.of(),
                    @JsonProperty("page_number")
                    @ExcludeMissing
                    pageNumber: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("success") @ExcludeMissing success: JsonValue = JsonMissing.of(),
                    @JsonProperty("detected_form_types")
                    @ExcludeMissing
                    detectedFormTypes: JsonField<List<String>> = JsonMissing.of(),
                    @JsonProperty("page_height")
                    @ExcludeMissing
                    pageHeight: JsonField<Double> = JsonMissing.of(),
                    @JsonProperty("page_width")
                    @ExcludeMissing
                    pageWidth: JsonField<Double> = JsonMissing.of(),
                ) : this(
                    forms,
                    pageNumber,
                    success,
                    detectedFormTypes,
                    pageHeight,
                    pageWidth,
                    mutableMapOf(),
                )

                /**
                 * Forms detected on the page
                 *
                 * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type
                 *   or is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun forms(): List<Form> = forms.getRequired("forms")

                /**
                 * Page number of the document
                 *
                 * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type
                 *   or is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun pageNumber(): Long = pageNumber.getRequired("page_number")

                /**
                 * Success indicator
                 *
                 * Expected to always return the following:
                 * ```java
                 * JsonValue.from(true)
                 * ```
                 *
                 * However, this method can be useful for debugging and logging (e.g. if the server
                 * responded with an unexpected value).
                 */
                @JsonProperty("success") @ExcludeMissing fun _success(): JsonValue = success

                /**
                 * Form types detected on the page (e.g. 'w2', 'other'), or null if not a form
                 *
                 * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun detectedFormTypes(): Optional<List<String>> =
                    detectedFormTypes.getOptional("detected_form_types")

                /**
                 * Height of the page in points
                 *
                 * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun pageHeight(): Optional<Double> = pageHeight.getOptional("page_height")

                /**
                 * Width of the page in points
                 *
                 * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun pageWidth(): Optional<Double> = pageWidth.getOptional("page_width")

                /**
                 * Returns the raw JSON value of [forms].
                 *
                 * Unlike [forms], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("forms") @ExcludeMissing fun _forms(): JsonField<List<Form>> = forms

                /**
                 * Returns the raw JSON value of [pageNumber].
                 *
                 * Unlike [pageNumber], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("page_number")
                @ExcludeMissing
                fun _pageNumber(): JsonField<Long> = pageNumber

                /**
                 * Returns the raw JSON value of [detectedFormTypes].
                 *
                 * Unlike [detectedFormTypes], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("detected_form_types")
                @ExcludeMissing
                fun _detectedFormTypes(): JsonField<List<String>> = detectedFormTypes

                /**
                 * Returns the raw JSON value of [pageHeight].
                 *
                 * Unlike [pageHeight], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("page_height")
                @ExcludeMissing
                fun _pageHeight(): JsonField<Double> = pageHeight

                /**
                 * Returns the raw JSON value of [pageWidth].
                 *
                 * Unlike [pageWidth], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("page_width")
                @ExcludeMissing
                fun _pageWidth(): JsonField<Double> = pageWidth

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
                     * Returns a mutable builder for constructing an instance of [FormsResultPage].
                     *
                     * The following fields are required:
                     * ```java
                     * .forms()
                     * .pageNumber()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [FormsResultPage]. */
                class Builder internal constructor() {

                    private var forms: JsonField<MutableList<Form>>? = null
                    private var pageNumber: JsonField<Long>? = null
                    private var success: JsonValue = JsonValue.from(true)
                    private var detectedFormTypes: JsonField<MutableList<String>>? = null
                    private var pageHeight: JsonField<Double> = JsonMissing.of()
                    private var pageWidth: JsonField<Double> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(formsResultPage: FormsResultPage) = apply {
                        forms = formsResultPage.forms.map { it.toMutableList() }
                        pageNumber = formsResultPage.pageNumber
                        success = formsResultPage.success
                        detectedFormTypes =
                            formsResultPage.detectedFormTypes.map { it.toMutableList() }
                        pageHeight = formsResultPage.pageHeight
                        pageWidth = formsResultPage.pageWidth
                        additionalProperties = formsResultPage.additionalProperties.toMutableMap()
                    }

                    /** Forms detected on the page */
                    fun forms(forms: List<Form>) = forms(JsonField.of(forms))

                    /**
                     * Sets [Builder.forms] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.forms] with a well-typed `List<Form>` value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun forms(forms: JsonField<List<Form>>) = apply {
                        this.forms = forms.map { it.toMutableList() }
                    }

                    /**
                     * Adds a single [Form] to [forms].
                     *
                     * @throws IllegalStateException if the field was previously set to a non-list.
                     */
                    fun addForm(form: Form) = apply {
                        forms =
                            (forms ?: JsonField.of(mutableListOf())).also {
                                checkKnown("forms", it).add(form)
                            }
                    }

                    /** Page number of the document */
                    fun pageNumber(pageNumber: Long) = pageNumber(JsonField.of(pageNumber))

                    /**
                     * Sets [Builder.pageNumber] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.pageNumber] with a well-typed [Long] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun pageNumber(pageNumber: JsonField<Long>) = apply {
                        this.pageNumber = pageNumber
                    }

                    /**
                     * Sets the field to an arbitrary JSON value.
                     *
                     * It is usually unnecessary to call this method because the field defaults to
                     * the following:
                     * ```java
                     * JsonValue.from(true)
                     * ```
                     *
                     * This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun success(success: JsonValue) = apply { this.success = success }

                    /**
                     * Form types detected on the page (e.g. 'w2', 'other'), or null if not a form
                     */
                    fun detectedFormTypes(detectedFormTypes: List<String>?) =
                        detectedFormTypes(JsonField.ofNullable(detectedFormTypes))

                    /**
                     * Alias for calling [Builder.detectedFormTypes] with
                     * `detectedFormTypes.orElse(null)`.
                     */
                    fun detectedFormTypes(detectedFormTypes: Optional<List<String>>) =
                        detectedFormTypes(detectedFormTypes.getOrNull())

                    /**
                     * Sets [Builder.detectedFormTypes] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.detectedFormTypes] with a well-typed
                     * `List<String>` value instead. This method is primarily for setting the field
                     * to an undocumented or not yet supported value.
                     */
                    fun detectedFormTypes(detectedFormTypes: JsonField<List<String>>) = apply {
                        this.detectedFormTypes = detectedFormTypes.map { it.toMutableList() }
                    }

                    /**
                     * Adds a single [String] to [detectedFormTypes].
                     *
                     * @throws IllegalStateException if the field was previously set to a non-list.
                     */
                    fun addDetectedFormType(detectedFormType: String) = apply {
                        detectedFormTypes =
                            (detectedFormTypes ?: JsonField.of(mutableListOf())).also {
                                checkKnown("detectedFormTypes", it).add(detectedFormType)
                            }
                    }

                    /** Height of the page in points */
                    fun pageHeight(pageHeight: Double?) =
                        pageHeight(JsonField.ofNullable(pageHeight))

                    /**
                     * Alias for [Builder.pageHeight].
                     *
                     * This unboxed primitive overload exists for backwards compatibility.
                     */
                    fun pageHeight(pageHeight: Double) = pageHeight(pageHeight as Double?)

                    /** Alias for calling [Builder.pageHeight] with `pageHeight.orElse(null)`. */
                    fun pageHeight(pageHeight: Optional<Double>) =
                        pageHeight(pageHeight.getOrNull())

                    /**
                     * Sets [Builder.pageHeight] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.pageHeight] with a well-typed [Double] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun pageHeight(pageHeight: JsonField<Double>) = apply {
                        this.pageHeight = pageHeight
                    }

                    /** Width of the page in points */
                    fun pageWidth(pageWidth: Double?) = pageWidth(JsonField.ofNullable(pageWidth))

                    /**
                     * Alias for [Builder.pageWidth].
                     *
                     * This unboxed primitive overload exists for backwards compatibility.
                     */
                    fun pageWidth(pageWidth: Double) = pageWidth(pageWidth as Double?)

                    /** Alias for calling [Builder.pageWidth] with `pageWidth.orElse(null)`. */
                    fun pageWidth(pageWidth: Optional<Double>) = pageWidth(pageWidth.getOrNull())

                    /**
                     * Sets [Builder.pageWidth] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.pageWidth] with a well-typed [Double] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun pageWidth(pageWidth: JsonField<Double>) = apply {
                        this.pageWidth = pageWidth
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
                     * Returns an immutable instance of [FormsResultPage].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .forms()
                     * .pageNumber()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): FormsResultPage =
                        FormsResultPage(
                            checkRequired("forms", forms).map { it.toImmutable() },
                            checkRequired("pageNumber", pageNumber),
                            success,
                            (detectedFormTypes ?: JsonMissing.of()).map { it.toImmutable() },
                            pageHeight,
                            pageWidth,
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
                 * @throws LlamaCloudInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): FormsResultPage = apply {
                    if (validated) {
                        return@apply
                    }

                    forms().forEach { it.validate() }
                    pageNumber()
                    _success().let {
                        if (it != JsonValue.from(true)) {
                            throw LlamaCloudInvalidDataException(
                                "'success' is invalid, received $it"
                            )
                        }
                    }
                    detectedFormTypes()
                    pageHeight()
                    pageWidth()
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
                    (forms.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                        (if (pageNumber.asKnown().isPresent) 1 else 0) +
                        success.let { if (it == JsonValue.from(true)) 1 else 0 } +
                        (detectedFormTypes.asKnown().getOrNull()?.size ?: 0) +
                        (if (pageHeight.asKnown().isPresent) 1 else 0) +
                        (if (pageWidth.asKnown().isPresent) 1 else 0)

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is FormsResultPage &&
                        forms == other.forms &&
                        pageNumber == other.pageNumber &&
                        success == other.success &&
                        detectedFormTypes == other.detectedFormTypes &&
                        pageHeight == other.pageHeight &&
                        pageWidth == other.pageWidth &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(
                        forms,
                        pageNumber,
                        success,
                        detectedFormTypes,
                        pageHeight,
                        pageWidth,
                        additionalProperties,
                    )
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "FormsResultPage{forms=$forms, pageNumber=$pageNumber, success=$success, detectedFormTypes=$detectedFormTypes, pageHeight=$pageHeight, pageWidth=$pageWidth, additionalProperties=$additionalProperties}"
            }

            /** A page whose processing failed. */
            class FailedFormsPage
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val error: JsonField<String>,
                private val pageNumber: JsonField<Long>,
                private val success: JsonValue,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("error")
                    @ExcludeMissing
                    error: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("page_number")
                    @ExcludeMissing
                    pageNumber: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("success") @ExcludeMissing success: JsonValue = JsonMissing.of(),
                ) : this(error, pageNumber, success, mutableMapOf())

                /**
                 * Error message describing the failure
                 *
                 * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type
                 *   or is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun error(): String = error.getRequired("error")

                /**
                 * Page number of the document
                 *
                 * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type
                 *   or is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun pageNumber(): Long = pageNumber.getRequired("page_number")

                /**
                 * Failure indicator
                 *
                 * Expected to always return the following:
                 * ```java
                 * JsonValue.from(false)
                 * ```
                 *
                 * However, this method can be useful for debugging and logging (e.g. if the server
                 * responded with an unexpected value).
                 */
                @JsonProperty("success") @ExcludeMissing fun _success(): JsonValue = success

                /**
                 * Returns the raw JSON value of [error].
                 *
                 * Unlike [error], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("error") @ExcludeMissing fun _error(): JsonField<String> = error

                /**
                 * Returns the raw JSON value of [pageNumber].
                 *
                 * Unlike [pageNumber], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("page_number")
                @ExcludeMissing
                fun _pageNumber(): JsonField<Long> = pageNumber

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
                     * Returns a mutable builder for constructing an instance of [FailedFormsPage].
                     *
                     * The following fields are required:
                     * ```java
                     * .error()
                     * .pageNumber()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [FailedFormsPage]. */
                class Builder internal constructor() {

                    private var error: JsonField<String>? = null
                    private var pageNumber: JsonField<Long>? = null
                    private var success: JsonValue = JsonValue.from(false)
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(failedFormsPage: FailedFormsPage) = apply {
                        error = failedFormsPage.error
                        pageNumber = failedFormsPage.pageNumber
                        success = failedFormsPage.success
                        additionalProperties = failedFormsPage.additionalProperties.toMutableMap()
                    }

                    /** Error message describing the failure */
                    fun error(error: String) = error(JsonField.of(error))

                    /**
                     * Sets [Builder.error] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.error] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun error(error: JsonField<String>) = apply { this.error = error }

                    /** Page number of the document */
                    fun pageNumber(pageNumber: Long) = pageNumber(JsonField.of(pageNumber))

                    /**
                     * Sets [Builder.pageNumber] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.pageNumber] with a well-typed [Long] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun pageNumber(pageNumber: JsonField<Long>) = apply {
                        this.pageNumber = pageNumber
                    }

                    /**
                     * Sets the field to an arbitrary JSON value.
                     *
                     * It is usually unnecessary to call this method because the field defaults to
                     * the following:
                     * ```java
                     * JsonValue.from(false)
                     * ```
                     *
                     * This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun success(success: JsonValue) = apply { this.success = success }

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
                     * Returns an immutable instance of [FailedFormsPage].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .error()
                     * .pageNumber()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): FailedFormsPage =
                        FailedFormsPage(
                            checkRequired("error", error),
                            checkRequired("pageNumber", pageNumber),
                            success,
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
                 * @throws LlamaCloudInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): FailedFormsPage = apply {
                    if (validated) {
                        return@apply
                    }

                    error()
                    pageNumber()
                    _success().let {
                        if (it != JsonValue.from(false)) {
                            throw LlamaCloudInvalidDataException(
                                "'success' is invalid, received $it"
                            )
                        }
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
                    (if (error.asKnown().isPresent) 1 else 0) +
                        (if (pageNumber.asKnown().isPresent) 1 else 0) +
                        success.let { if (it == JsonValue.from(false)) 1 else 0 }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is FailedFormsPage &&
                        error == other.error &&
                        pageNumber == other.pageNumber &&
                        success == other.success &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(error, pageNumber, success, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "FailedFormsPage{error=$error, pageNumber=$pageNumber, success=$success, additionalProperties=$additionalProperties}"
            }
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Forms &&
                pages == other.pages &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(pages, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Forms{pages=$pages, additionalProperties=$additionalProperties}"
    }

    /** Metadata for all extracted images. */
    class ImagesContentMetadata
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val images: JsonField<List<Image>>,
        private val totalCount: JsonField<Long>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("images")
            @ExcludeMissing
            images: JsonField<List<Image>> = JsonMissing.of(),
            @JsonProperty("total_count")
            @ExcludeMissing
            totalCount: JsonField<Long> = JsonMissing.of(),
        ) : this(images, totalCount, mutableMapOf())

        /**
         * List of image metadata with presigned URLs
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun images(): List<Image> = images.getRequired("images")

        /**
         * Total number of extracted images
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun totalCount(): Long = totalCount.getRequired("total_count")

        /**
         * Returns the raw JSON value of [images].
         *
         * Unlike [images], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("images") @ExcludeMissing fun _images(): JsonField<List<Image>> = images

        /**
         * Returns the raw JSON value of [totalCount].
         *
         * Unlike [totalCount], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("total_count") @ExcludeMissing fun _totalCount(): JsonField<Long> = totalCount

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
             * Returns a mutable builder for constructing an instance of [ImagesContentMetadata].
             *
             * The following fields are required:
             * ```java
             * .images()
             * .totalCount()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [ImagesContentMetadata]. */
        class Builder internal constructor() {

            private var images: JsonField<MutableList<Image>>? = null
            private var totalCount: JsonField<Long>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(imagesContentMetadata: ImagesContentMetadata) = apply {
                images = imagesContentMetadata.images.map { it.toMutableList() }
                totalCount = imagesContentMetadata.totalCount
                additionalProperties = imagesContentMetadata.additionalProperties.toMutableMap()
            }

            /** List of image metadata with presigned URLs */
            fun images(images: List<Image>) = images(JsonField.of(images))

            /**
             * Sets [Builder.images] to an arbitrary JSON value.
             *
             * You should usually call [Builder.images] with a well-typed `List<Image>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun images(images: JsonField<List<Image>>) = apply {
                this.images = images.map { it.toMutableList() }
            }

            /**
             * Adds a single [Image] to [images].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addImage(image: Image) = apply {
                images =
                    (images ?: JsonField.of(mutableListOf())).also {
                        checkKnown("images", it).add(image)
                    }
            }

            /** Total number of extracted images */
            fun totalCount(totalCount: Long) = totalCount(JsonField.of(totalCount))

            /**
             * Sets [Builder.totalCount] to an arbitrary JSON value.
             *
             * You should usually call [Builder.totalCount] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun totalCount(totalCount: JsonField<Long>) = apply { this.totalCount = totalCount }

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
             * Returns an immutable instance of [ImagesContentMetadata].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .images()
             * .totalCount()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): ImagesContentMetadata =
                ImagesContentMetadata(
                    checkRequired("images", images).map { it.toImmutable() },
                    checkRequired("totalCount", totalCount),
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
        fun validate(): ImagesContentMetadata = apply {
            if (validated) {
                return@apply
            }

            images().forEach { it.validate() }
            totalCount()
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
            (images.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (totalCount.asKnown().isPresent) 1 else 0)

        /** Metadata for a single extracted image. */
        class Image
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val filename: JsonField<String>,
            private val index: JsonField<Long>,
            private val bbox: JsonField<Bbox>,
            private val category: JsonField<Category>,
            private val contentType: JsonField<String>,
            private val label: JsonField<String>,
            private val presignedUrl: JsonField<String>,
            private val sizeBytes: JsonField<Long>,
            private val sublabels: JsonField<List<String>>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("filename")
                @ExcludeMissing
                filename: JsonField<String> = JsonMissing.of(),
                @JsonProperty("index") @ExcludeMissing index: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("bbox") @ExcludeMissing bbox: JsonField<Bbox> = JsonMissing.of(),
                @JsonProperty("category")
                @ExcludeMissing
                category: JsonField<Category> = JsonMissing.of(),
                @JsonProperty("content_type")
                @ExcludeMissing
                contentType: JsonField<String> = JsonMissing.of(),
                @JsonProperty("label") @ExcludeMissing label: JsonField<String> = JsonMissing.of(),
                @JsonProperty("presigned_url")
                @ExcludeMissing
                presignedUrl: JsonField<String> = JsonMissing.of(),
                @JsonProperty("size_bytes")
                @ExcludeMissing
                sizeBytes: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("sublabels")
                @ExcludeMissing
                sublabels: JsonField<List<String>> = JsonMissing.of(),
            ) : this(
                filename,
                index,
                bbox,
                category,
                contentType,
                label,
                presignedUrl,
                sizeBytes,
                sublabels,
                mutableMapOf(),
            )

            /**
             * Image filename (e.g., 'image_0.png')
             *
             * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun filename(): String = filename.getRequired("filename")

            /**
             * Index of the image in the extraction order
             *
             * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun index(): Long = index.getRequired("index")

            /**
             * Bounding box for an image on its page.
             *
             * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun bbox(): Optional<Bbox> = bbox.getOptional("bbox")

            /**
             * Image category: 'screenshot' (full page), 'embedded' (images in document), or
             * 'layout' (cropped from layout detection)
             *
             * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun category(): Optional<Category> = category.getOptional("category")

            /**
             * MIME type of the image
             *
             * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun contentType(): Optional<String> = contentType.getOptional("content_type")

            /**
             * Layout class of the region a layout image was cut from: 'chart', 'table', 'image' or
             * 'seal'. Null for other images.
             *
             * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun label(): Optional<String> = label.getOptional("label")

            /**
             * Presigned URL to download the image
             *
             * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun presignedUrl(): Optional<String> = presignedUrl.getOptional("presigned_url")

            /**
             * Deprecated: always returns None. Will be removed in a future release.
             *
             * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            @Deprecated("deprecated")
            fun sizeBytes(): Optional<Long> = sizeBytes.getOptional("size_bytes")

            /**
             * Figure classes of the region a layout image was cut from, e.g. ['line_chart'] or
             * ['logo']; empty when the region has no figure classification. Null for other images.
             *
             * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun sublabels(): Optional<List<String>> = sublabels.getOptional("sublabels")

            /**
             * Returns the raw JSON value of [filename].
             *
             * Unlike [filename], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("filename") @ExcludeMissing fun _filename(): JsonField<String> = filename

            /**
             * Returns the raw JSON value of [index].
             *
             * Unlike [index], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("index") @ExcludeMissing fun _index(): JsonField<Long> = index

            /**
             * Returns the raw JSON value of [bbox].
             *
             * Unlike [bbox], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("bbox") @ExcludeMissing fun _bbox(): JsonField<Bbox> = bbox

            /**
             * Returns the raw JSON value of [category].
             *
             * Unlike [category], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("category")
            @ExcludeMissing
            fun _category(): JsonField<Category> = category

            /**
             * Returns the raw JSON value of [contentType].
             *
             * Unlike [contentType], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("content_type")
            @ExcludeMissing
            fun _contentType(): JsonField<String> = contentType

            /**
             * Returns the raw JSON value of [label].
             *
             * Unlike [label], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("label") @ExcludeMissing fun _label(): JsonField<String> = label

            /**
             * Returns the raw JSON value of [presignedUrl].
             *
             * Unlike [presignedUrl], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("presigned_url")
            @ExcludeMissing
            fun _presignedUrl(): JsonField<String> = presignedUrl

            /**
             * Returns the raw JSON value of [sizeBytes].
             *
             * Unlike [sizeBytes], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @Deprecated("deprecated")
            @JsonProperty("size_bytes")
            @ExcludeMissing
            fun _sizeBytes(): JsonField<Long> = sizeBytes

            /**
             * Returns the raw JSON value of [sublabels].
             *
             * Unlike [sublabels], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("sublabels")
            @ExcludeMissing
            fun _sublabels(): JsonField<List<String>> = sublabels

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
                 * Returns a mutable builder for constructing an instance of [Image].
                 *
                 * The following fields are required:
                 * ```java
                 * .filename()
                 * .index()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Image]. */
            class Builder internal constructor() {

                private var filename: JsonField<String>? = null
                private var index: JsonField<Long>? = null
                private var bbox: JsonField<Bbox> = JsonMissing.of()
                private var category: JsonField<Category> = JsonMissing.of()
                private var contentType: JsonField<String> = JsonMissing.of()
                private var label: JsonField<String> = JsonMissing.of()
                private var presignedUrl: JsonField<String> = JsonMissing.of()
                private var sizeBytes: JsonField<Long> = JsonMissing.of()
                private var sublabels: JsonField<MutableList<String>>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(image: Image) = apply {
                    filename = image.filename
                    index = image.index
                    bbox = image.bbox
                    category = image.category
                    contentType = image.contentType
                    label = image.label
                    presignedUrl = image.presignedUrl
                    sizeBytes = image.sizeBytes
                    sublabels = image.sublabels.map { it.toMutableList() }
                    additionalProperties = image.additionalProperties.toMutableMap()
                }

                /** Image filename (e.g., 'image_0.png') */
                fun filename(filename: String) = filename(JsonField.of(filename))

                /**
                 * Sets [Builder.filename] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.filename] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun filename(filename: JsonField<String>) = apply { this.filename = filename }

                /** Index of the image in the extraction order */
                fun index(index: Long) = index(JsonField.of(index))

                /**
                 * Sets [Builder.index] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.index] with a well-typed [Long] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun index(index: JsonField<Long>) = apply { this.index = index }

                /** Bounding box for an image on its page. */
                fun bbox(bbox: Bbox?) = bbox(JsonField.ofNullable(bbox))

                /** Alias for calling [Builder.bbox] with `bbox.orElse(null)`. */
                fun bbox(bbox: Optional<Bbox>) = bbox(bbox.getOrNull())

                /**
                 * Sets [Builder.bbox] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.bbox] with a well-typed [Bbox] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun bbox(bbox: JsonField<Bbox>) = apply { this.bbox = bbox }

                /**
                 * Image category: 'screenshot' (full page), 'embedded' (images in document), or
                 * 'layout' (cropped from layout detection)
                 */
                fun category(category: Category?) = category(JsonField.ofNullable(category))

                /** Alias for calling [Builder.category] with `category.orElse(null)`. */
                fun category(category: Optional<Category>) = category(category.getOrNull())

                /**
                 * Sets [Builder.category] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.category] with a well-typed [Category] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun category(category: JsonField<Category>) = apply { this.category = category }

                /** MIME type of the image */
                fun contentType(contentType: String?) =
                    contentType(JsonField.ofNullable(contentType))

                /** Alias for calling [Builder.contentType] with `contentType.orElse(null)`. */
                fun contentType(contentType: Optional<String>) =
                    contentType(contentType.getOrNull())

                /**
                 * Sets [Builder.contentType] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.contentType] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun contentType(contentType: JsonField<String>) = apply {
                    this.contentType = contentType
                }

                /**
                 * Layout class of the region a layout image was cut from: 'chart', 'table', 'image'
                 * or 'seal'. Null for other images.
                 */
                fun label(label: String?) = label(JsonField.ofNullable(label))

                /** Alias for calling [Builder.label] with `label.orElse(null)`. */
                fun label(label: Optional<String>) = label(label.getOrNull())

                /**
                 * Sets [Builder.label] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.label] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun label(label: JsonField<String>) = apply { this.label = label }

                /** Presigned URL to download the image */
                fun presignedUrl(presignedUrl: String?) =
                    presignedUrl(JsonField.ofNullable(presignedUrl))

                /** Alias for calling [Builder.presignedUrl] with `presignedUrl.orElse(null)`. */
                fun presignedUrl(presignedUrl: Optional<String>) =
                    presignedUrl(presignedUrl.getOrNull())

                /**
                 * Sets [Builder.presignedUrl] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.presignedUrl] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun presignedUrl(presignedUrl: JsonField<String>) = apply {
                    this.presignedUrl = presignedUrl
                }

                /** Deprecated: always returns None. Will be removed in a future release. */
                @Deprecated("deprecated")
                fun sizeBytes(sizeBytes: Long?) = sizeBytes(JsonField.ofNullable(sizeBytes))

                /**
                 * Alias for [Builder.sizeBytes].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                @Deprecated("deprecated")
                fun sizeBytes(sizeBytes: Long) = sizeBytes(sizeBytes as Long?)

                /** Alias for calling [Builder.sizeBytes] with `sizeBytes.orElse(null)`. */
                @Deprecated("deprecated")
                fun sizeBytes(sizeBytes: Optional<Long>) = sizeBytes(sizeBytes.getOrNull())

                /**
                 * Sets [Builder.sizeBytes] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.sizeBytes] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                @Deprecated("deprecated")
                fun sizeBytes(sizeBytes: JsonField<Long>) = apply { this.sizeBytes = sizeBytes }

                /**
                 * Figure classes of the region a layout image was cut from, e.g. ['line_chart'] or
                 * ['logo']; empty when the region has no figure classification. Null for other
                 * images.
                 */
                fun sublabels(sublabels: List<String>?) = sublabels(JsonField.ofNullable(sublabels))

                /** Alias for calling [Builder.sublabels] with `sublabels.orElse(null)`. */
                fun sublabels(sublabels: Optional<List<String>>) = sublabels(sublabels.getOrNull())

                /**
                 * Sets [Builder.sublabels] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.sublabels] with a well-typed `List<String>`
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun sublabels(sublabels: JsonField<List<String>>) = apply {
                    this.sublabels = sublabels.map { it.toMutableList() }
                }

                /**
                 * Adds a single [String] to [sublabels].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addSublabel(sublabel: String) = apply {
                    sublabels =
                        (sublabels ?: JsonField.of(mutableListOf())).also {
                            checkKnown("sublabels", it).add(sublabel)
                        }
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
                 * Returns an immutable instance of [Image].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .filename()
                 * .index()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Image =
                    Image(
                        checkRequired("filename", filename),
                        checkRequired("index", index),
                        bbox,
                        category,
                        contentType,
                        label,
                        presignedUrl,
                        sizeBytes,
                        (sublabels ?: JsonMissing.of()).map { it.toImmutable() },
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
            fun validate(): Image = apply {
                if (validated) {
                    return@apply
                }

                filename()
                index()
                bbox().ifPresent { it.validate() }
                category().ifPresent { it.validate() }
                contentType()
                label()
                presignedUrl()
                sizeBytes()
                sublabels()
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
                (if (filename.asKnown().isPresent) 1 else 0) +
                    (if (index.asKnown().isPresent) 1 else 0) +
                    (bbox.asKnown().getOrNull()?.validity() ?: 0) +
                    (category.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (contentType.asKnown().isPresent) 1 else 0) +
                    (if (label.asKnown().isPresent) 1 else 0) +
                    (if (presignedUrl.asKnown().isPresent) 1 else 0) +
                    (if (sizeBytes.asKnown().isPresent) 1 else 0) +
                    (sublabels.asKnown().getOrNull()?.size ?: 0)

            /** Bounding box for an image on its page. */
            class Bbox
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val h: JsonField<Long>,
                private val w: JsonField<Long>,
                private val x: JsonField<Long>,
                private val y: JsonField<Long>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("h") @ExcludeMissing h: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("w") @ExcludeMissing w: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("x") @ExcludeMissing x: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("y") @ExcludeMissing y: JsonField<Long> = JsonMissing.of(),
                ) : this(h, w, x, y, mutableMapOf())

                /**
                 * Height of the bounding box
                 *
                 * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type
                 *   or is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun h(): Long = h.getRequired("h")

                /**
                 * Width of the bounding box
                 *
                 * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type
                 *   or is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun w(): Long = w.getRequired("w")

                /**
                 * X coordinate of the bounding box
                 *
                 * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type
                 *   or is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun x(): Long = x.getRequired("x")

                /**
                 * Y coordinate of the bounding box
                 *
                 * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type
                 *   or is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun y(): Long = y.getRequired("y")

                /**
                 * Returns the raw JSON value of [h].
                 *
                 * Unlike [h], this method doesn't throw if the JSON field has an unexpected type.
                 */
                @JsonProperty("h") @ExcludeMissing fun _h(): JsonField<Long> = h

                /**
                 * Returns the raw JSON value of [w].
                 *
                 * Unlike [w], this method doesn't throw if the JSON field has an unexpected type.
                 */
                @JsonProperty("w") @ExcludeMissing fun _w(): JsonField<Long> = w

                /**
                 * Returns the raw JSON value of [x].
                 *
                 * Unlike [x], this method doesn't throw if the JSON field has an unexpected type.
                 */
                @JsonProperty("x") @ExcludeMissing fun _x(): JsonField<Long> = x

                /**
                 * Returns the raw JSON value of [y].
                 *
                 * Unlike [y], this method doesn't throw if the JSON field has an unexpected type.
                 */
                @JsonProperty("y") @ExcludeMissing fun _y(): JsonField<Long> = y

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
                     * Returns a mutable builder for constructing an instance of [Bbox].
                     *
                     * The following fields are required:
                     * ```java
                     * .h()
                     * .w()
                     * .x()
                     * .y()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Bbox]. */
                class Builder internal constructor() {

                    private var h: JsonField<Long>? = null
                    private var w: JsonField<Long>? = null
                    private var x: JsonField<Long>? = null
                    private var y: JsonField<Long>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(bbox: Bbox) = apply {
                        h = bbox.h
                        w = bbox.w
                        x = bbox.x
                        y = bbox.y
                        additionalProperties = bbox.additionalProperties.toMutableMap()
                    }

                    /** Height of the bounding box */
                    fun h(h: Long) = h(JsonField.of(h))

                    /**
                     * Sets [Builder.h] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.h] with a well-typed [Long] value instead.
                     * This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun h(h: JsonField<Long>) = apply { this.h = h }

                    /** Width of the bounding box */
                    fun w(w: Long) = w(JsonField.of(w))

                    /**
                     * Sets [Builder.w] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.w] with a well-typed [Long] value instead.
                     * This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun w(w: JsonField<Long>) = apply { this.w = w }

                    /** X coordinate of the bounding box */
                    fun x(x: Long) = x(JsonField.of(x))

                    /**
                     * Sets [Builder.x] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.x] with a well-typed [Long] value instead.
                     * This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun x(x: JsonField<Long>) = apply { this.x = x }

                    /** Y coordinate of the bounding box */
                    fun y(y: Long) = y(JsonField.of(y))

                    /**
                     * Sets [Builder.y] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.y] with a well-typed [Long] value instead.
                     * This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun y(y: JsonField<Long>) = apply { this.y = y }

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
                     * Returns an immutable instance of [Bbox].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .h()
                     * .w()
                     * .x()
                     * .y()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): Bbox =
                        Bbox(
                            checkRequired("h", h),
                            checkRequired("w", w),
                            checkRequired("x", x),
                            checkRequired("y", y),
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
                 * @throws LlamaCloudInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): Bbox = apply {
                    if (validated) {
                        return@apply
                    }

                    h()
                    w()
                    x()
                    y()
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
                    (if (h.asKnown().isPresent) 1 else 0) +
                        (if (w.asKnown().isPresent) 1 else 0) +
                        (if (x.asKnown().isPresent) 1 else 0) +
                        (if (y.asKnown().isPresent) 1 else 0)

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Bbox &&
                        h == other.h &&
                        w == other.w &&
                        x == other.x &&
                        y == other.y &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(h, w, x, y, additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Bbox{h=$h, w=$w, x=$x, y=$y, additionalProperties=$additionalProperties}"
            }

            /**
             * Image category: 'screenshot' (full page), 'embedded' (images in document), or
             * 'layout' (cropped from layout detection)
             */
            class Category @JsonCreator private constructor(private val value: JsonField<String>) :
                Enum {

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

                    @JvmField val EMBEDDED = of("embedded")

                    @JvmField val LAYOUT = of("layout")

                    @JvmField val SCREENSHOT = of("screenshot")

                    @JvmStatic fun of(value: String) = Category(JsonField.of(value))
                }

                /** An enum containing [Category]'s known values. */
                enum class Known {
                    EMBEDDED,
                    LAYOUT,
                    SCREENSHOT,
                }

                /**
                 * An enum containing [Category]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [Category] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    EMBEDDED,
                    LAYOUT,
                    SCREENSHOT,
                    /**
                     * An enum member indicating that [Category] was instantiated with an unknown
                     * value.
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
                        EMBEDDED -> Value.EMBEDDED
                        LAYOUT -> Value.LAYOUT
                        SCREENSHOT -> Value.SCREENSHOT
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
                        EMBEDDED -> Known.EMBEDDED
                        LAYOUT -> Known.LAYOUT
                        SCREENSHOT -> Known.SCREENSHOT
                        else -> throw LlamaCloudInvalidDataException("Unknown Category: $value")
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
                fun validate(): Category = apply {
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

                    return other is Category && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Image &&
                    filename == other.filename &&
                    index == other.index &&
                    bbox == other.bbox &&
                    category == other.category &&
                    contentType == other.contentType &&
                    label == other.label &&
                    presignedUrl == other.presignedUrl &&
                    sizeBytes == other.sizeBytes &&
                    sublabels == other.sublabels &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    filename,
                    index,
                    bbox,
                    category,
                    contentType,
                    label,
                    presignedUrl,
                    sizeBytes,
                    sublabels,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Image{filename=$filename, index=$index, bbox=$bbox, category=$category, contentType=$contentType, label=$label, presignedUrl=$presignedUrl, sizeBytes=$sizeBytes, sublabels=$sublabels, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is ImagesContentMetadata &&
                images == other.images &&
                totalCount == other.totalCount &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(images, totalCount, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "ImagesContentMetadata{images=$images, totalCount=$totalCount, additionalProperties=$additionalProperties}"
    }

    /** Structured JSON result (if requested) */
    class Items
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val pages: JsonField<List<Page>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("pages") @ExcludeMissing pages: JsonField<List<Page>> = JsonMissing.of()
        ) : this(pages, mutableMapOf())

        /**
         * List of structured pages or failed page entries
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun pages(): List<Page> = pages.getRequired("pages")

        /**
         * Returns the raw JSON value of [pages].
         *
         * Unlike [pages], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("pages") @ExcludeMissing fun _pages(): JsonField<List<Page>> = pages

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
             * Returns a mutable builder for constructing an instance of [Items].
             *
             * The following fields are required:
             * ```java
             * .pages()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Items]. */
        class Builder internal constructor() {

            private var pages: JsonField<MutableList<Page>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(items: Items) = apply {
                pages = items.pages.map { it.toMutableList() }
                additionalProperties = items.additionalProperties.toMutableMap()
            }

            /** List of structured pages or failed page entries */
            fun pages(pages: List<Page>) = pages(JsonField.of(pages))

            /**
             * Sets [Builder.pages] to an arbitrary JSON value.
             *
             * You should usually call [Builder.pages] with a well-typed `List<Page>` value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun pages(pages: JsonField<List<Page>>) = apply {
                this.pages = pages.map { it.toMutableList() }
            }

            /**
             * Adds a single [Page] to [pages].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addPage(page: Page) = apply {
                pages =
                    (pages ?: JsonField.of(mutableListOf())).also {
                        checkKnown("pages", it).add(page)
                    }
            }

            /** Alias for calling [addPage] with `Page.ofStructuredResult(structuredResult)`. */
            fun addPage(structuredResult: Page.StructuredResultPage) =
                addPage(Page.ofStructuredResult(structuredResult))

            /** Alias for calling [addPage] with `Page.ofFailedStructured(failedStructured)`. */
            fun addPage(failedStructured: Page.FailedStructuredPage) =
                addPage(Page.ofFailedStructured(failedStructured))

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
             * Returns an immutable instance of [Items].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .pages()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Items =
                Items(
                    checkRequired("pages", pages).map { it.toImmutable() },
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
        fun validate(): Items = apply {
            if (validated) {
                return@apply
            }

            pages().forEach { it.validate() }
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
            (pages.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

        /** Successfully parsed page in structured items output. */
        @JsonDeserialize(using = Page.Deserializer::class)
        @JsonSerialize(using = Page.Serializer::class)
        class Page
        private constructor(
            private val structuredResult: StructuredResultPage? = null,
            private val failedStructured: FailedStructuredPage? = null,
            private val _json: JsonValue? = null,
        ) {

            /** Successfully parsed page in structured items output. */
            fun structuredResult(): Optional<StructuredResultPage> =
                Optional.ofNullable(structuredResult)

            fun failedStructured(): Optional<FailedStructuredPage> =
                Optional.ofNullable(failedStructured)

            fun isStructuredResult(): Boolean = structuredResult != null

            fun isFailedStructured(): Boolean = failedStructured != null

            /** Successfully parsed page in structured items output. */
            fun asStructuredResult(): StructuredResultPage =
                structuredResult.getOrThrow("structuredResult")

            fun asFailedStructured(): FailedStructuredPage =
                failedStructured.getOrThrow("failedStructured")

            fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

            /**
             * Maps this instance's current variant to a value of type [T] using the given
             * [visitor].
             *
             * Note that this method is _not_ forwards compatible with new variants from the API,
             * unless [visitor] overrides [Visitor.unknown]. To handle variants not known to this
             * version of the SDK gracefully, consider overriding [Visitor.unknown]:
             * ```java
             * import ai.llamaindex.llamacloud.core.JsonValue;
             * import java.util.Optional;
             *
             * Optional<String> result = page.accept(new Page.Visitor<Optional<String>>() {
             *     @Override
             *     public Optional<String> visitStructuredResult(StructuredResultPage structuredResult) {
             *         return Optional.of(structuredResult.toString());
             *     }
             *
             *     // ...
             *
             *     @Override
             *     public Optional<String> unknown(JsonValue json) {
             *         // Or inspect the `json`.
             *         return Optional.empty();
             *     }
             * });
             * ```
             *
             * @throws LlamaCloudInvalidDataException if [Visitor.unknown] is not overridden in
             *   [visitor] and the current variant is unknown.
             */
            fun <T> accept(visitor: Visitor<T>): T =
                when {
                    structuredResult != null -> visitor.visitStructuredResult(structuredResult)
                    failedStructured != null -> visitor.visitFailedStructured(failedStructured)
                    else -> visitor.unknown(_json)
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
            fun validate(): Page = apply {
                if (validated) {
                    return@apply
                }

                accept(
                    object : Visitor<Unit> {
                        override fun visitStructuredResult(structuredResult: StructuredResultPage) {
                            structuredResult.validate()
                        }

                        override fun visitFailedStructured(failedStructured: FailedStructuredPage) {
                            failedStructured.validate()
                        }
                    }
                )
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
                accept(
                    object : Visitor<Int> {
                        override fun visitStructuredResult(structuredResult: StructuredResultPage) =
                            structuredResult.validity()

                        override fun visitFailedStructured(failedStructured: FailedStructuredPage) =
                            failedStructured.validity()

                        override fun unknown(json: JsonValue?) = 0
                    }
                )

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Page &&
                    structuredResult == other.structuredResult &&
                    failedStructured == other.failedStructured
            }

            override fun hashCode(): Int = Objects.hash(structuredResult, failedStructured)

            override fun toString(): String =
                when {
                    structuredResult != null -> "Page{structuredResult=$structuredResult}"
                    failedStructured != null -> "Page{failedStructured=$failedStructured}"
                    _json != null -> "Page{_unknown=$_json}"
                    else -> throw IllegalStateException("Invalid Page")
                }

            companion object {

                /** Successfully parsed page in structured items output. */
                @JvmStatic
                fun ofStructuredResult(structuredResult: StructuredResultPage) =
                    Page(structuredResult = structuredResult)

                @JvmStatic
                fun ofFailedStructured(failedStructured: FailedStructuredPage) =
                    Page(failedStructured = failedStructured)
            }

            /**
             * An interface that defines how to map each variant of [Page] to a value of type [T].
             */
            interface Visitor<out T> {

                /** Successfully parsed page in structured items output. */
                fun visitStructuredResult(structuredResult: StructuredResultPage): T

                fun visitFailedStructured(failedStructured: FailedStructuredPage): T

                /**
                 * Maps an unknown variant of [Page] to a value of type [T].
                 *
                 * An instance of [Page] can contain an unknown variant if it was deserialized from
                 * data that doesn't match any known variant. For example, if the SDK is on an older
                 * version than the API, then the API may respond with new variants that the SDK is
                 * unaware of.
                 *
                 * @throws LlamaCloudInvalidDataException in the default implementation.
                 */
                fun unknown(json: JsonValue?): T {
                    throw LlamaCloudInvalidDataException("Unknown Page: $json")
                }
            }

            internal class Deserializer : BaseDeserializer<Page>(Page::class) {

                override fun ObjectCodec.deserialize(node: JsonNode): Page {
                    val json = JsonValue.fromJsonNode(node)

                    val bestMatches =
                        sequenceOf(
                                tryDeserialize(node, jacksonTypeRef<StructuredResultPage>())?.let {
                                    Page(structuredResult = it, _json = json)
                                },
                                tryDeserialize(node, jacksonTypeRef<FailedStructuredPage>())?.let {
                                    Page(failedStructured = it, _json = json)
                                },
                            )
                            .filterNotNull()
                            .allMaxBy { it.validity() }
                            .toList()
                    return when (bestMatches.size) {
                        // This can happen if what we're deserializing is completely incompatible
                        // with all the possible variants (e.g. deserializing from boolean).
                        0 -> Page(_json = json)
                        1 -> bestMatches.single()
                        // If there's more than one match with the highest validity, then use the
                        // first completely valid match, or simply the first match if none are
                        // completely valid.
                        else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                    }
                }
            }

            internal class Serializer : BaseSerializer<Page>(Page::class) {

                override fun serialize(
                    value: Page,
                    generator: JsonGenerator,
                    provider: SerializerProvider,
                ) {
                    when {
                        value.structuredResult != null ->
                            generator.writeObject(value.structuredResult)
                        value.failedStructured != null ->
                            generator.writeObject(value.failedStructured)
                        value._json != null -> generator.writeObject(value._json)
                        else -> throw IllegalStateException("Invalid Page")
                    }
                }
            }

            /** Successfully parsed page in structured items output. */
            class StructuredResultPage
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val items: JsonField<List<Item>>,
                private val pageHeight: JsonField<Double>,
                private val pageNumber: JsonField<Long>,
                private val pageWidth: JsonField<Double>,
                private val success: JsonValue,
                private val parseConcerns: JsonField<List<ParseConcern>>,
                private val revisions: JsonField<List<Revision>>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("items")
                    @ExcludeMissing
                    items: JsonField<List<Item>> = JsonMissing.of(),
                    @JsonProperty("page_height")
                    @ExcludeMissing
                    pageHeight: JsonField<Double> = JsonMissing.of(),
                    @JsonProperty("page_number")
                    @ExcludeMissing
                    pageNumber: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("page_width")
                    @ExcludeMissing
                    pageWidth: JsonField<Double> = JsonMissing.of(),
                    @JsonProperty("success") @ExcludeMissing success: JsonValue = JsonMissing.of(),
                    @JsonProperty("parse_concerns")
                    @ExcludeMissing
                    parseConcerns: JsonField<List<ParseConcern>> = JsonMissing.of(),
                    @JsonProperty("revisions")
                    @ExcludeMissing
                    revisions: JsonField<List<Revision>> = JsonMissing.of(),
                ) : this(
                    items,
                    pageHeight,
                    pageNumber,
                    pageWidth,
                    success,
                    parseConcerns,
                    revisions,
                    mutableMapOf(),
                )

                /**
                 * List of structured items on the page
                 *
                 * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type
                 *   or is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun items(): List<Item> = items.getRequired("items")

                /**
                 * Height of the page in points
                 *
                 * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type
                 *   or is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun pageHeight(): Double = pageHeight.getRequired("page_height")

                /**
                 * Page number of the document
                 *
                 * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type
                 *   or is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun pageNumber(): Long = pageNumber.getRequired("page_number")

                /**
                 * Width of the page in points
                 *
                 * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type
                 *   or is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun pageWidth(): Double = pageWidth.getRequired("page_width")

                /**
                 * Success indicator
                 *
                 * Expected to always return the following:
                 * ```java
                 * JsonValue.from(true)
                 * ```
                 *
                 * However, this method can be useful for debugging and logging (e.g. if the server
                 * responded with an unexpected value).
                 */
                @JsonProperty("success") @ExcludeMissing fun _success(): JsonValue = success

                /**
                 * Quality concerns about page content outside any table (e.g.
                 * struck_text_not_marked, page_rows_not_in_output); absent when none were found
                 *
                 * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun parseConcerns(): Optional<List<ParseConcern>> =
                    parseConcerns.getOptional("parse_concerns")

                /**
                 * Extracted revisions and comments on the page
                 *
                 * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun revisions(): Optional<List<Revision>> = revisions.getOptional("revisions")

                /**
                 * Returns the raw JSON value of [items].
                 *
                 * Unlike [items], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("items") @ExcludeMissing fun _items(): JsonField<List<Item>> = items

                /**
                 * Returns the raw JSON value of [pageHeight].
                 *
                 * Unlike [pageHeight], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("page_height")
                @ExcludeMissing
                fun _pageHeight(): JsonField<Double> = pageHeight

                /**
                 * Returns the raw JSON value of [pageNumber].
                 *
                 * Unlike [pageNumber], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("page_number")
                @ExcludeMissing
                fun _pageNumber(): JsonField<Long> = pageNumber

                /**
                 * Returns the raw JSON value of [pageWidth].
                 *
                 * Unlike [pageWidth], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("page_width")
                @ExcludeMissing
                fun _pageWidth(): JsonField<Double> = pageWidth

                /**
                 * Returns the raw JSON value of [parseConcerns].
                 *
                 * Unlike [parseConcerns], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("parse_concerns")
                @ExcludeMissing
                fun _parseConcerns(): JsonField<List<ParseConcern>> = parseConcerns

                /**
                 * Returns the raw JSON value of [revisions].
                 *
                 * Unlike [revisions], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("revisions")
                @ExcludeMissing
                fun _revisions(): JsonField<List<Revision>> = revisions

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
                     * Returns a mutable builder for constructing an instance of
                     * [StructuredResultPage].
                     *
                     * The following fields are required:
                     * ```java
                     * .items()
                     * .pageHeight()
                     * .pageNumber()
                     * .pageWidth()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [StructuredResultPage]. */
                class Builder internal constructor() {

                    private var items: JsonField<MutableList<Item>>? = null
                    private var pageHeight: JsonField<Double>? = null
                    private var pageNumber: JsonField<Long>? = null
                    private var pageWidth: JsonField<Double>? = null
                    private var success: JsonValue = JsonValue.from(true)
                    private var parseConcerns: JsonField<MutableList<ParseConcern>>? = null
                    private var revisions: JsonField<MutableList<Revision>>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(structuredResultPage: StructuredResultPage) = apply {
                        items = structuredResultPage.items.map { it.toMutableList() }
                        pageHeight = structuredResultPage.pageHeight
                        pageNumber = structuredResultPage.pageNumber
                        pageWidth = structuredResultPage.pageWidth
                        success = structuredResultPage.success
                        parseConcerns =
                            structuredResultPage.parseConcerns.map { it.toMutableList() }
                        revisions = structuredResultPage.revisions.map { it.toMutableList() }
                        additionalProperties =
                            structuredResultPage.additionalProperties.toMutableMap()
                    }

                    /** List of structured items on the page */
                    fun items(items: List<Item>) = items(JsonField.of(items))

                    /**
                     * Sets [Builder.items] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.items] with a well-typed `List<Item>` value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun items(items: JsonField<List<Item>>) = apply {
                        this.items = items.map { it.toMutableList() }
                    }

                    /**
                     * Adds a single [Item] to [items].
                     *
                     * @throws IllegalStateException if the field was previously set to a non-list.
                     */
                    fun addItem(item: Item) = apply {
                        items =
                            (items ?: JsonField.of(mutableListOf())).also {
                                checkKnown("items", it).add(item)
                            }
                    }

                    /** Alias for calling [addItem] with `Item.ofCode(code)`. */
                    fun addItem(code: CodeItem) = addItem(Item.ofCode(code))

                    /** Alias for calling [addItem] with `Item.ofFooter(footer)`. */
                    fun addItem(footer: FooterItem) = addItem(Item.ofFooter(footer))

                    /** Alias for calling [addItem] with `Item.ofHeader(header)`. */
                    fun addItem(header: HeaderItem) = addItem(Item.ofHeader(header))

                    /** Alias for calling [addItem] with `Item.ofHeading(heading)`. */
                    fun addItem(heading: HeadingItem) = addItem(Item.ofHeading(heading))

                    /** Alias for calling [addItem] with `Item.ofImage(image)`. */
                    fun addItem(image: ImageItem) = addItem(Item.ofImage(image))

                    /** Alias for calling [addItem] with `Item.ofLink(link)`. */
                    fun addItem(link: LinkItem) = addItem(Item.ofLink(link))

                    /** Alias for calling [addItem] with `Item.ofList(list)`. */
                    fun addItem(list: ListItem) = addItem(Item.ofList(list))

                    /** Alias for calling [addItem] with `Item.ofTable(table)`. */
                    fun addItem(table: TableItem) = addItem(Item.ofTable(table))

                    /** Alias for calling [addItem] with `Item.ofText(text)`. */
                    fun addItem(text: TextItem) = addItem(Item.ofText(text))

                    /** Height of the page in points */
                    fun pageHeight(pageHeight: Double) = pageHeight(JsonField.of(pageHeight))

                    /**
                     * Sets [Builder.pageHeight] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.pageHeight] with a well-typed [Double] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun pageHeight(pageHeight: JsonField<Double>) = apply {
                        this.pageHeight = pageHeight
                    }

                    /** Page number of the document */
                    fun pageNumber(pageNumber: Long) = pageNumber(JsonField.of(pageNumber))

                    /**
                     * Sets [Builder.pageNumber] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.pageNumber] with a well-typed [Long] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun pageNumber(pageNumber: JsonField<Long>) = apply {
                        this.pageNumber = pageNumber
                    }

                    /** Width of the page in points */
                    fun pageWidth(pageWidth: Double) = pageWidth(JsonField.of(pageWidth))

                    /**
                     * Sets [Builder.pageWidth] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.pageWidth] with a well-typed [Double] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun pageWidth(pageWidth: JsonField<Double>) = apply {
                        this.pageWidth = pageWidth
                    }

                    /**
                     * Sets the field to an arbitrary JSON value.
                     *
                     * It is usually unnecessary to call this method because the field defaults to
                     * the following:
                     * ```java
                     * JsonValue.from(true)
                     * ```
                     *
                     * This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun success(success: JsonValue) = apply { this.success = success }

                    /**
                     * Quality concerns about page content outside any table (e.g.
                     * struck_text_not_marked, page_rows_not_in_output); absent when none were found
                     */
                    fun parseConcerns(parseConcerns: List<ParseConcern>?) =
                        parseConcerns(JsonField.ofNullable(parseConcerns))

                    /**
                     * Alias for calling [Builder.parseConcerns] with `parseConcerns.orElse(null)`.
                     */
                    fun parseConcerns(parseConcerns: Optional<List<ParseConcern>>) =
                        parseConcerns(parseConcerns.getOrNull())

                    /**
                     * Sets [Builder.parseConcerns] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.parseConcerns] with a well-typed
                     * `List<ParseConcern>` value instead. This method is primarily for setting the
                     * field to an undocumented or not yet supported value.
                     */
                    fun parseConcerns(parseConcerns: JsonField<List<ParseConcern>>) = apply {
                        this.parseConcerns = parseConcerns.map { it.toMutableList() }
                    }

                    /**
                     * Adds a single [ParseConcern] to [parseConcerns].
                     *
                     * @throws IllegalStateException if the field was previously set to a non-list.
                     */
                    fun addParseConcern(parseConcern: ParseConcern) = apply {
                        parseConcerns =
                            (parseConcerns ?: JsonField.of(mutableListOf())).also {
                                checkKnown("parseConcerns", it).add(parseConcern)
                            }
                    }

                    /** Extracted revisions and comments on the page */
                    fun revisions(revisions: List<Revision>?) =
                        revisions(JsonField.ofNullable(revisions))

                    /** Alias for calling [Builder.revisions] with `revisions.orElse(null)`. */
                    fun revisions(revisions: Optional<List<Revision>>) =
                        revisions(revisions.getOrNull())

                    /**
                     * Sets [Builder.revisions] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.revisions] with a well-typed
                     * `List<Revision>` value instead. This method is primarily for setting the
                     * field to an undocumented or not yet supported value.
                     */
                    fun revisions(revisions: JsonField<List<Revision>>) = apply {
                        this.revisions = revisions.map { it.toMutableList() }
                    }

                    /**
                     * Adds a single [Revision] to [revisions].
                     *
                     * @throws IllegalStateException if the field was previously set to a non-list.
                     */
                    fun addRevision(revision: Revision) = apply {
                        revisions =
                            (revisions ?: JsonField.of(mutableListOf())).also {
                                checkKnown("revisions", it).add(revision)
                            }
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
                     * Returns an immutable instance of [StructuredResultPage].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .items()
                     * .pageHeight()
                     * .pageNumber()
                     * .pageWidth()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): StructuredResultPage =
                        StructuredResultPage(
                            checkRequired("items", items).map { it.toImmutable() },
                            checkRequired("pageHeight", pageHeight),
                            checkRequired("pageNumber", pageNumber),
                            checkRequired("pageWidth", pageWidth),
                            success,
                            (parseConcerns ?: JsonMissing.of()).map { it.toImmutable() },
                            (revisions ?: JsonMissing.of()).map { it.toImmutable() },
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
                 * @throws LlamaCloudInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): StructuredResultPage = apply {
                    if (validated) {
                        return@apply
                    }

                    items().forEach { it.validate() }
                    pageHeight()
                    pageNumber()
                    pageWidth()
                    _success().let {
                        if (it != JsonValue.from(true)) {
                            throw LlamaCloudInvalidDataException(
                                "'success' is invalid, received $it"
                            )
                        }
                    }
                    parseConcerns().ifPresent { it.forEach { it.validate() } }
                    revisions().ifPresent { it.forEach { it.validate() } }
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
                    (items.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                        (if (pageHeight.asKnown().isPresent) 1 else 0) +
                        (if (pageNumber.asKnown().isPresent) 1 else 0) +
                        (if (pageWidth.asKnown().isPresent) 1 else 0) +
                        success.let { if (it == JsonValue.from(true)) 1 else 0 } +
                        (parseConcerns.asKnown().getOrNull()?.sumOf { it.validity().toInt() }
                            ?: 0) +
                        (revisions.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

                @JsonDeserialize(using = Item.Deserializer::class)
                @JsonSerialize(using = Item.Serializer::class)
                class Item
                private constructor(
                    private val code: CodeItem? = null,
                    private val footer: FooterItem? = null,
                    private val header: HeaderItem? = null,
                    private val heading: HeadingItem? = null,
                    private val image: ImageItem? = null,
                    private val link: LinkItem? = null,
                    private val list: ListItem? = null,
                    private val table: TableItem? = null,
                    private val text: TextItem? = null,
                    private val _json: JsonValue? = null,
                ) {

                    fun code(): Optional<CodeItem> = Optional.ofNullable(code)

                    fun footer(): Optional<FooterItem> = Optional.ofNullable(footer)

                    fun header(): Optional<HeaderItem> = Optional.ofNullable(header)

                    fun heading(): Optional<HeadingItem> = Optional.ofNullable(heading)

                    fun image(): Optional<ImageItem> = Optional.ofNullable(image)

                    fun link(): Optional<LinkItem> = Optional.ofNullable(link)

                    fun list(): Optional<ListItem> = Optional.ofNullable(list)

                    fun table(): Optional<TableItem> = Optional.ofNullable(table)

                    fun text(): Optional<TextItem> = Optional.ofNullable(text)

                    fun isCode(): Boolean = code != null

                    fun isFooter(): Boolean = footer != null

                    fun isHeader(): Boolean = header != null

                    fun isHeading(): Boolean = heading != null

                    fun isImage(): Boolean = image != null

                    fun isLink(): Boolean = link != null

                    fun isList(): Boolean = list != null

                    fun isTable(): Boolean = table != null

                    fun isText(): Boolean = text != null

                    fun asCode(): CodeItem = code.getOrThrow("code")

                    fun asFooter(): FooterItem = footer.getOrThrow("footer")

                    fun asHeader(): HeaderItem = header.getOrThrow("header")

                    fun asHeading(): HeadingItem = heading.getOrThrow("heading")

                    fun asImage(): ImageItem = image.getOrThrow("image")

                    fun asLink(): LinkItem = link.getOrThrow("link")

                    fun asList(): ListItem = list.getOrThrow("list")

                    fun asTable(): TableItem = table.getOrThrow("table")

                    fun asText(): TextItem = text.getOrThrow("text")

                    fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

                    /**
                     * Maps this instance's current variant to a value of type [T] using the given
                     * [visitor].
                     *
                     * Note that this method is _not_ forwards compatible with new variants from the
                     * API, unless [visitor] overrides [Visitor.unknown]. To handle variants not
                     * known to this version of the SDK gracefully, consider overriding
                     * [Visitor.unknown]:
                     * ```java
                     * import ai.llamaindex.llamacloud.core.JsonValue;
                     * import java.util.Optional;
                     *
                     * Optional<String> result = item.accept(new Item.Visitor<Optional<String>>() {
                     *     @Override
                     *     public Optional<String> visitCode(CodeItem code) {
                     *         return Optional.of(code.toString());
                     *     }
                     *
                     *     // ...
                     *
                     *     @Override
                     *     public Optional<String> unknown(JsonValue json) {
                     *         // Or inspect the `json`.
                     *         return Optional.empty();
                     *     }
                     * });
                     * ```
                     *
                     * @throws LlamaCloudInvalidDataException if [Visitor.unknown] is not overridden
                     *   in [visitor] and the current variant is unknown.
                     */
                    fun <T> accept(visitor: Visitor<T>): T =
                        when {
                            code != null -> visitor.visitCode(code)
                            footer != null -> visitor.visitFooter(footer)
                            header != null -> visitor.visitHeader(header)
                            heading != null -> visitor.visitHeading(heading)
                            image != null -> visitor.visitImage(image)
                            link != null -> visitor.visitLink(link)
                            list != null -> visitor.visitList(list)
                            table != null -> visitor.visitTable(table)
                            text != null -> visitor.visitText(text)
                            else -> visitor.unknown(_json)
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LlamaCloudInvalidDataException if any value type in this object
                     *   doesn't match its expected type.
                     */
                    fun validate(): Item = apply {
                        if (validated) {
                            return@apply
                        }

                        accept(
                            object : Visitor<Unit> {
                                override fun visitCode(code: CodeItem) {
                                    code.validate()
                                }

                                override fun visitFooter(footer: FooterItem) {
                                    footer.validate()
                                }

                                override fun visitHeader(header: HeaderItem) {
                                    header.validate()
                                }

                                override fun visitHeading(heading: HeadingItem) {
                                    heading.validate()
                                }

                                override fun visitImage(image: ImageItem) {
                                    image.validate()
                                }

                                override fun visitLink(link: LinkItem) {
                                    link.validate()
                                }

                                override fun visitList(list: ListItem) {
                                    list.validate()
                                }

                                override fun visitTable(table: TableItem) {
                                    table.validate()
                                }

                                override fun visitText(text: TextItem) {
                                    text.validate()
                                }
                            }
                        )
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
                        accept(
                            object : Visitor<Int> {
                                override fun visitCode(code: CodeItem) = code.validity()

                                override fun visitFooter(footer: FooterItem) = footer.validity()

                                override fun visitHeader(header: HeaderItem) = header.validity()

                                override fun visitHeading(heading: HeadingItem) = heading.validity()

                                override fun visitImage(image: ImageItem) = image.validity()

                                override fun visitLink(link: LinkItem) = link.validity()

                                override fun visitList(list: ListItem) = list.validity()

                                override fun visitTable(table: TableItem) = table.validity()

                                override fun visitText(text: TextItem) = text.validity()

                                override fun unknown(json: JsonValue?) = 0
                            }
                        )

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Item &&
                            code == other.code &&
                            footer == other.footer &&
                            header == other.header &&
                            heading == other.heading &&
                            image == other.image &&
                            link == other.link &&
                            list == other.list &&
                            table == other.table &&
                            text == other.text
                    }

                    override fun hashCode(): Int =
                        Objects.hash(code, footer, header, heading, image, link, list, table, text)

                    override fun toString(): String =
                        when {
                            code != null -> "Item{code=$code}"
                            footer != null -> "Item{footer=$footer}"
                            header != null -> "Item{header=$header}"
                            heading != null -> "Item{heading=$heading}"
                            image != null -> "Item{image=$image}"
                            link != null -> "Item{link=$link}"
                            list != null -> "Item{list=$list}"
                            table != null -> "Item{table=$table}"
                            text != null -> "Item{text=$text}"
                            _json != null -> "Item{_unknown=$_json}"
                            else -> throw IllegalStateException("Invalid Item")
                        }

                    companion object {

                        @JvmStatic fun ofCode(code: CodeItem) = Item(code = code)

                        @JvmStatic fun ofFooter(footer: FooterItem) = Item(footer = footer)

                        @JvmStatic fun ofHeader(header: HeaderItem) = Item(header = header)

                        @JvmStatic fun ofHeading(heading: HeadingItem) = Item(heading = heading)

                        @JvmStatic fun ofImage(image: ImageItem) = Item(image = image)

                        @JvmStatic fun ofLink(link: LinkItem) = Item(link = link)

                        @JvmStatic fun ofList(list: ListItem) = Item(list = list)

                        @JvmStatic fun ofTable(table: TableItem) = Item(table = table)

                        @JvmStatic fun ofText(text: TextItem) = Item(text = text)
                    }

                    /**
                     * An interface that defines how to map each variant of [Item] to a value of
                     * type [T].
                     */
                    interface Visitor<out T> {

                        fun visitCode(code: CodeItem): T

                        fun visitFooter(footer: FooterItem): T

                        fun visitHeader(header: HeaderItem): T

                        fun visitHeading(heading: HeadingItem): T

                        fun visitImage(image: ImageItem): T

                        fun visitLink(link: LinkItem): T

                        fun visitList(list: ListItem): T

                        fun visitTable(table: TableItem): T

                        fun visitText(text: TextItem): T

                        /**
                         * Maps an unknown variant of [Item] to a value of type [T].
                         *
                         * An instance of [Item] can contain an unknown variant if it was
                         * deserialized from data that doesn't match any known variant. For example,
                         * if the SDK is on an older version than the API, then the API may respond
                         * with new variants that the SDK is unaware of.
                         *
                         * @throws LlamaCloudInvalidDataException in the default implementation.
                         */
                        fun unknown(json: JsonValue?): T {
                            throw LlamaCloudInvalidDataException("Unknown Item: $json")
                        }
                    }

                    internal class Deserializer : BaseDeserializer<Item>(Item::class) {

                        override fun ObjectCodec.deserialize(node: JsonNode): Item {
                            val json = JsonValue.fromJsonNode(node)
                            val type =
                                json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

                            when (type) {
                                "code" -> {
                                    return tryDeserialize(node, jacksonTypeRef<CodeItem>())?.let {
                                        Item(code = it, _json = json)
                                    } ?: Item(_json = json)
                                }
                                "footer" -> {
                                    return tryDeserialize(node, jacksonTypeRef<FooterItem>())?.let {
                                        Item(footer = it, _json = json)
                                    } ?: Item(_json = json)
                                }
                                "header" -> {
                                    return tryDeserialize(node, jacksonTypeRef<HeaderItem>())?.let {
                                        Item(header = it, _json = json)
                                    } ?: Item(_json = json)
                                }
                                "heading" -> {
                                    return tryDeserialize(node, jacksonTypeRef<HeadingItem>())
                                        ?.let { Item(heading = it, _json = json) }
                                        ?: Item(_json = json)
                                }
                                "image" -> {
                                    return tryDeserialize(node, jacksonTypeRef<ImageItem>())?.let {
                                        Item(image = it, _json = json)
                                    } ?: Item(_json = json)
                                }
                                "link" -> {
                                    return tryDeserialize(node, jacksonTypeRef<LinkItem>())?.let {
                                        Item(link = it, _json = json)
                                    } ?: Item(_json = json)
                                }
                                "list" -> {
                                    return tryDeserialize(node, jacksonTypeRef<ListItem>())?.let {
                                        Item(list = it, _json = json)
                                    } ?: Item(_json = json)
                                }
                                "table" -> {
                                    return tryDeserialize(node, jacksonTypeRef<TableItem>())?.let {
                                        Item(table = it, _json = json)
                                    } ?: Item(_json = json)
                                }
                                "text" -> {
                                    return tryDeserialize(node, jacksonTypeRef<TextItem>())?.let {
                                        Item(text = it, _json = json)
                                    } ?: Item(_json = json)
                                }
                            }

                            return Item(_json = json)
                        }
                    }

                    internal class Serializer : BaseSerializer<Item>(Item::class) {

                        override fun serialize(
                            value: Item,
                            generator: JsonGenerator,
                            provider: SerializerProvider,
                        ) {
                            when {
                                value.code != null -> generator.writeObject(value.code)
                                value.footer != null -> generator.writeObject(value.footer)
                                value.header != null -> generator.writeObject(value.header)
                                value.heading != null -> generator.writeObject(value.heading)
                                value.image != null -> generator.writeObject(value.image)
                                value.link != null -> generator.writeObject(value.link)
                                value.list != null -> generator.writeObject(value.list)
                                value.table != null -> generator.writeObject(value.table)
                                value.text != null -> generator.writeObject(value.text)
                                value._json != null -> generator.writeObject(value._json)
                                else -> throw IllegalStateException("Invalid Item")
                            }
                        }
                    }
                }

                class ParseConcern
                @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                private constructor(
                    private val details: JsonField<String>,
                    private val type: JsonField<String>,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("details")
                        @ExcludeMissing
                        details: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("type")
                        @ExcludeMissing
                        type: JsonField<String> = JsonMissing.of(),
                    ) : this(details, type, mutableMapOf())

                    /**
                     * Human-readable details about the concern
                     *
                     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun details(): String = details.getRequired("details")

                    /**
                     * Type of parse concern (e.g. header_value_type_mismatch,
                     * inconsistent_row_cell_count)
                     *
                     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun type(): String = type.getRequired("type")

                    /**
                     * Returns the raw JSON value of [details].
                     *
                     * Unlike [details], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("details")
                    @ExcludeMissing
                    fun _details(): JsonField<String> = details

                    /**
                     * Returns the raw JSON value of [type].
                     *
                     * Unlike [type], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<String> = type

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
                         * Returns a mutable builder for constructing an instance of [ParseConcern].
                         *
                         * The following fields are required:
                         * ```java
                         * .details()
                         * .type()
                         * ```
                         */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [ParseConcern]. */
                    class Builder internal constructor() {

                        private var details: JsonField<String>? = null
                        private var type: JsonField<String>? = null
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(parseConcern: ParseConcern) = apply {
                            details = parseConcern.details
                            type = parseConcern.type
                            additionalProperties = parseConcern.additionalProperties.toMutableMap()
                        }

                        /** Human-readable details about the concern */
                        fun details(details: String) = details(JsonField.of(details))

                        /**
                         * Sets [Builder.details] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.details] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun details(details: JsonField<String>) = apply { this.details = details }

                        /**
                         * Type of parse concern (e.g. header_value_type_mismatch,
                         * inconsistent_row_cell_count)
                         */
                        fun type(type: String) = type(JsonField.of(type))

                        /**
                         * Sets [Builder.type] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.type] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun type(type: JsonField<String>) = apply { this.type = type }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply { this.additionalProperties.putAll(additionalProperties) }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [ParseConcern].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         *
                         * The following fields are required:
                         * ```java
                         * .details()
                         * .type()
                         * ```
                         *
                         * @throws IllegalStateException if any required field is unset.
                         */
                        fun build(): ParseConcern =
                            ParseConcern(
                                checkRequired("details", details),
                                checkRequired("type", type),
                                additionalProperties.toMutableMap(),
                            )
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LlamaCloudInvalidDataException if any value type in this object
                     *   doesn't match its expected type.
                     */
                    fun validate(): ParseConcern = apply {
                        if (validated) {
                            return@apply
                        }

                        details()
                        type()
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
                        (if (details.asKnown().isPresent) 1 else 0) +
                            (if (type.asKnown().isPresent) 1 else 0)

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is ParseConcern &&
                            details == other.details &&
                            type == other.type &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(details, type, additionalProperties)
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "ParseConcern{details=$details, type=$type, additionalProperties=$additionalProperties}"
                }

                /** One extracted document revision linked to page content. */
                class Revision
                @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                private constructor(
                    private val content: JsonField<String>,
                    private val revisionBbox: JsonField<RevisionBbox>,
                    private val target: JsonField<String>,
                    private val targetBbox: JsonField<TargetBbox>,
                    private val type: JsonField<Type>,
                    private val author: JsonField<String>,
                    private val endIndex: JsonField<Long>,
                    private val startIndex: JsonField<Long>,
                    private val targetSpans: JsonField<List<TargetSpan>>,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("content")
                        @ExcludeMissing
                        content: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("revision_bbox")
                        @ExcludeMissing
                        revisionBbox: JsonField<RevisionBbox> = JsonMissing.of(),
                        @JsonProperty("target")
                        @ExcludeMissing
                        target: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("target_bbox")
                        @ExcludeMissing
                        targetBbox: JsonField<TargetBbox> = JsonMissing.of(),
                        @JsonProperty("type")
                        @ExcludeMissing
                        type: JsonField<Type> = JsonMissing.of(),
                        @JsonProperty("author")
                        @ExcludeMissing
                        author: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("end_index")
                        @ExcludeMissing
                        endIndex: JsonField<Long> = JsonMissing.of(),
                        @JsonProperty("start_index")
                        @ExcludeMissing
                        startIndex: JsonField<Long> = JsonMissing.of(),
                        @JsonProperty("target_spans")
                        @ExcludeMissing
                        targetSpans: JsonField<List<TargetSpan>> = JsonMissing.of(),
                    ) : this(
                        content,
                        revisionBbox,
                        target,
                        targetBbox,
                        type,
                        author,
                        endIndex,
                        startIndex,
                        targetSpans,
                        mutableMapOf(),
                    )

                    /**
                     * Revision or comment content
                     *
                     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun content(): String = content.getRequired("content")

                    /**
                     * Bounding box of the printed revision balloon
                     *
                     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun revisionBbox(): RevisionBbox = revisionBbox.getRequired("revision_bbox")

                    /**
                     * Best available target text in the page content
                     *
                     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun target(): String = target.getRequired("target")

                    /**
                     * Union bounding box of the target spans
                     *
                     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun targetBbox(): TargetBbox = targetBbox.getRequired("target_bbox")

                    /**
                     * Type of revision
                     *
                     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun type(): Type = type.getRequired("type")

                    /**
                     * Revision author, when available
                     *
                     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun author(): Optional<String> = author.getOptional("author")

                    /**
                     * Exclusive end offset in final page markdown
                     *
                     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun endIndex(): Optional<Long> = endIndex.getOptional("end_index")

                    /**
                     * Inclusive start offset in final page markdown
                     *
                     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun startIndex(): Optional<Long> = startIndex.getOptional("start_index")

                    /**
                     * Disconnected target spans, when present
                     *
                     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun targetSpans(): Optional<List<TargetSpan>> =
                        targetSpans.getOptional("target_spans")

                    /**
                     * Returns the raw JSON value of [content].
                     *
                     * Unlike [content], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("content")
                    @ExcludeMissing
                    fun _content(): JsonField<String> = content

                    /**
                     * Returns the raw JSON value of [revisionBbox].
                     *
                     * Unlike [revisionBbox], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("revision_bbox")
                    @ExcludeMissing
                    fun _revisionBbox(): JsonField<RevisionBbox> = revisionBbox

                    /**
                     * Returns the raw JSON value of [target].
                     *
                     * Unlike [target], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("target")
                    @ExcludeMissing
                    fun _target(): JsonField<String> = target

                    /**
                     * Returns the raw JSON value of [targetBbox].
                     *
                     * Unlike [targetBbox], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("target_bbox")
                    @ExcludeMissing
                    fun _targetBbox(): JsonField<TargetBbox> = targetBbox

                    /**
                     * Returns the raw JSON value of [type].
                     *
                     * Unlike [type], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

                    /**
                     * Returns the raw JSON value of [author].
                     *
                     * Unlike [author], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("author")
                    @ExcludeMissing
                    fun _author(): JsonField<String> = author

                    /**
                     * Returns the raw JSON value of [endIndex].
                     *
                     * Unlike [endIndex], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("end_index")
                    @ExcludeMissing
                    fun _endIndex(): JsonField<Long> = endIndex

                    /**
                     * Returns the raw JSON value of [startIndex].
                     *
                     * Unlike [startIndex], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("start_index")
                    @ExcludeMissing
                    fun _startIndex(): JsonField<Long> = startIndex

                    /**
                     * Returns the raw JSON value of [targetSpans].
                     *
                     * Unlike [targetSpans], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("target_spans")
                    @ExcludeMissing
                    fun _targetSpans(): JsonField<List<TargetSpan>> = targetSpans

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
                         * Returns a mutable builder for constructing an instance of [Revision].
                         *
                         * The following fields are required:
                         * ```java
                         * .content()
                         * .revisionBbox()
                         * .target()
                         * .targetBbox()
                         * .type()
                         * ```
                         */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [Revision]. */
                    class Builder internal constructor() {

                        private var content: JsonField<String>? = null
                        private var revisionBbox: JsonField<RevisionBbox>? = null
                        private var target: JsonField<String>? = null
                        private var targetBbox: JsonField<TargetBbox>? = null
                        private var type: JsonField<Type>? = null
                        private var author: JsonField<String> = JsonMissing.of()
                        private var endIndex: JsonField<Long> = JsonMissing.of()
                        private var startIndex: JsonField<Long> = JsonMissing.of()
                        private var targetSpans: JsonField<MutableList<TargetSpan>>? = null
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(revision: Revision) = apply {
                            content = revision.content
                            revisionBbox = revision.revisionBbox
                            target = revision.target
                            targetBbox = revision.targetBbox
                            type = revision.type
                            author = revision.author
                            endIndex = revision.endIndex
                            startIndex = revision.startIndex
                            targetSpans = revision.targetSpans.map { it.toMutableList() }
                            additionalProperties = revision.additionalProperties.toMutableMap()
                        }

                        /** Revision or comment content */
                        fun content(content: String) = content(JsonField.of(content))

                        /**
                         * Sets [Builder.content] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.content] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun content(content: JsonField<String>) = apply { this.content = content }

                        /** Bounding box of the printed revision balloon */
                        fun revisionBbox(revisionBbox: RevisionBbox) =
                            revisionBbox(JsonField.of(revisionBbox))

                        /**
                         * Sets [Builder.revisionBbox] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.revisionBbox] with a well-typed
                         * [RevisionBbox] value instead. This method is primarily for setting the
                         * field to an undocumented or not yet supported value.
                         */
                        fun revisionBbox(revisionBbox: JsonField<RevisionBbox>) = apply {
                            this.revisionBbox = revisionBbox
                        }

                        /** Best available target text in the page content */
                        fun target(target: String) = target(JsonField.of(target))

                        /**
                         * Sets [Builder.target] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.target] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun target(target: JsonField<String>) = apply { this.target = target }

                        /** Union bounding box of the target spans */
                        fun targetBbox(targetBbox: TargetBbox) =
                            targetBbox(JsonField.of(targetBbox))

                        /**
                         * Sets [Builder.targetBbox] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.targetBbox] with a well-typed
                         * [TargetBbox] value instead. This method is primarily for setting the
                         * field to an undocumented or not yet supported value.
                         */
                        fun targetBbox(targetBbox: JsonField<TargetBbox>) = apply {
                            this.targetBbox = targetBbox
                        }

                        /** Type of revision */
                        fun type(type: Type) = type(JsonField.of(type))

                        /**
                         * Sets [Builder.type] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.type] with a well-typed [Type] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun type(type: JsonField<Type>) = apply { this.type = type }

                        /** Revision author, when available */
                        fun author(author: String?) = author(JsonField.ofNullable(author))

                        /** Alias for calling [Builder.author] with `author.orElse(null)`. */
                        fun author(author: Optional<String>) = author(author.getOrNull())

                        /**
                         * Sets [Builder.author] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.author] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun author(author: JsonField<String>) = apply { this.author = author }

                        /** Exclusive end offset in final page markdown */
                        fun endIndex(endIndex: Long?) = endIndex(JsonField.ofNullable(endIndex))

                        /**
                         * Alias for [Builder.endIndex].
                         *
                         * This unboxed primitive overload exists for backwards compatibility.
                         */
                        fun endIndex(endIndex: Long) = endIndex(endIndex as Long?)

                        /** Alias for calling [Builder.endIndex] with `endIndex.orElse(null)`. */
                        fun endIndex(endIndex: Optional<Long>) = endIndex(endIndex.getOrNull())

                        /**
                         * Sets [Builder.endIndex] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.endIndex] with a well-typed [Long] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun endIndex(endIndex: JsonField<Long>) = apply { this.endIndex = endIndex }

                        /** Inclusive start offset in final page markdown */
                        fun startIndex(startIndex: Long?) =
                            startIndex(JsonField.ofNullable(startIndex))

                        /**
                         * Alias for [Builder.startIndex].
                         *
                         * This unboxed primitive overload exists for backwards compatibility.
                         */
                        fun startIndex(startIndex: Long) = startIndex(startIndex as Long?)

                        /**
                         * Alias for calling [Builder.startIndex] with `startIndex.orElse(null)`.
                         */
                        fun startIndex(startIndex: Optional<Long>) =
                            startIndex(startIndex.getOrNull())

                        /**
                         * Sets [Builder.startIndex] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.startIndex] with a well-typed [Long]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun startIndex(startIndex: JsonField<Long>) = apply {
                            this.startIndex = startIndex
                        }

                        /** Disconnected target spans, when present */
                        fun targetSpans(targetSpans: List<TargetSpan>?) =
                            targetSpans(JsonField.ofNullable(targetSpans))

                        /**
                         * Alias for calling [Builder.targetSpans] with `targetSpans.orElse(null)`.
                         */
                        fun targetSpans(targetSpans: Optional<List<TargetSpan>>) =
                            targetSpans(targetSpans.getOrNull())

                        /**
                         * Sets [Builder.targetSpans] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.targetSpans] with a well-typed
                         * `List<TargetSpan>` value instead. This method is primarily for setting
                         * the field to an undocumented or not yet supported value.
                         */
                        fun targetSpans(targetSpans: JsonField<List<TargetSpan>>) = apply {
                            this.targetSpans = targetSpans.map { it.toMutableList() }
                        }

                        /**
                         * Adds a single [TargetSpan] to [targetSpans].
                         *
                         * @throws IllegalStateException if the field was previously set to a
                         *   non-list.
                         */
                        fun addTargetSpan(targetSpan: TargetSpan) = apply {
                            targetSpans =
                                (targetSpans ?: JsonField.of(mutableListOf())).also {
                                    checkKnown("targetSpans", it).add(targetSpan)
                                }
                        }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply { this.additionalProperties.putAll(additionalProperties) }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [Revision].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         *
                         * The following fields are required:
                         * ```java
                         * .content()
                         * .revisionBbox()
                         * .target()
                         * .targetBbox()
                         * .type()
                         * ```
                         *
                         * @throws IllegalStateException if any required field is unset.
                         */
                        fun build(): Revision =
                            Revision(
                                checkRequired("content", content),
                                checkRequired("revisionBbox", revisionBbox),
                                checkRequired("target", target),
                                checkRequired("targetBbox", targetBbox),
                                checkRequired("type", type),
                                author,
                                endIndex,
                                startIndex,
                                (targetSpans ?: JsonMissing.of()).map { it.toImmutable() },
                                additionalProperties.toMutableMap(),
                            )
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LlamaCloudInvalidDataException if any value type in this object
                     *   doesn't match its expected type.
                     */
                    fun validate(): Revision = apply {
                        if (validated) {
                            return@apply
                        }

                        content()
                        revisionBbox().validate()
                        target()
                        targetBbox().validate()
                        type().validate()
                        author()
                        endIndex()
                        startIndex()
                        targetSpans().ifPresent { it.forEach { it.validate() } }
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
                        (if (content.asKnown().isPresent) 1 else 0) +
                            (revisionBbox.asKnown().getOrNull()?.validity() ?: 0) +
                            (if (target.asKnown().isPresent) 1 else 0) +
                            (targetBbox.asKnown().getOrNull()?.validity() ?: 0) +
                            (type.asKnown().getOrNull()?.validity() ?: 0) +
                            (if (author.asKnown().isPresent) 1 else 0) +
                            (if (endIndex.asKnown().isPresent) 1 else 0) +
                            (if (startIndex.asKnown().isPresent) 1 else 0) +
                            (targetSpans.asKnown().getOrNull()?.sumOf { it.validity().toInt() }
                                ?: 0)

                    /** Bounding box of the printed revision balloon */
                    class RevisionBbox
                    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                    private constructor(
                        private val h: JsonField<Double>,
                        private val w: JsonField<Double>,
                        private val x: JsonField<Double>,
                        private val y: JsonField<Double>,
                        private val additionalProperties: MutableMap<String, JsonValue>,
                    ) {

                        @JsonCreator
                        private constructor(
                            @JsonProperty("h")
                            @ExcludeMissing
                            h: JsonField<Double> = JsonMissing.of(),
                            @JsonProperty("w")
                            @ExcludeMissing
                            w: JsonField<Double> = JsonMissing.of(),
                            @JsonProperty("x")
                            @ExcludeMissing
                            x: JsonField<Double> = JsonMissing.of(),
                            @JsonProperty("y")
                            @ExcludeMissing
                            y: JsonField<Double> = JsonMissing.of(),
                        ) : this(h, w, x, y, mutableMapOf())

                        /**
                         * Height of the bounding box
                         *
                         * @throws LlamaCloudInvalidDataException if the JSON field has an
                         *   unexpected type or is unexpectedly missing or null (e.g. if the server
                         *   responded with an unexpected value).
                         */
                        fun h(): Double = h.getRequired("h")

                        /**
                         * Width of the bounding box
                         *
                         * @throws LlamaCloudInvalidDataException if the JSON field has an
                         *   unexpected type or is unexpectedly missing or null (e.g. if the server
                         *   responded with an unexpected value).
                         */
                        fun w(): Double = w.getRequired("w")

                        /**
                         * X coordinate of the bounding box
                         *
                         * @throws LlamaCloudInvalidDataException if the JSON field has an
                         *   unexpected type or is unexpectedly missing or null (e.g. if the server
                         *   responded with an unexpected value).
                         */
                        fun x(): Double = x.getRequired("x")

                        /**
                         * Y coordinate of the bounding box
                         *
                         * @throws LlamaCloudInvalidDataException if the JSON field has an
                         *   unexpected type or is unexpectedly missing or null (e.g. if the server
                         *   responded with an unexpected value).
                         */
                        fun y(): Double = y.getRequired("y")

                        /**
                         * Returns the raw JSON value of [h].
                         *
                         * Unlike [h], this method doesn't throw if the JSON field has an unexpected
                         * type.
                         */
                        @JsonProperty("h") @ExcludeMissing fun _h(): JsonField<Double> = h

                        /**
                         * Returns the raw JSON value of [w].
                         *
                         * Unlike [w], this method doesn't throw if the JSON field has an unexpected
                         * type.
                         */
                        @JsonProperty("w") @ExcludeMissing fun _w(): JsonField<Double> = w

                        /**
                         * Returns the raw JSON value of [x].
                         *
                         * Unlike [x], this method doesn't throw if the JSON field has an unexpected
                         * type.
                         */
                        @JsonProperty("x") @ExcludeMissing fun _x(): JsonField<Double> = x

                        /**
                         * Returns the raw JSON value of [y].
                         *
                         * Unlike [y], this method doesn't throw if the JSON field has an unexpected
                         * type.
                         */
                        @JsonProperty("y") @ExcludeMissing fun _y(): JsonField<Double> = y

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
                             * Returns a mutable builder for constructing an instance of
                             * [RevisionBbox].
                             *
                             * The following fields are required:
                             * ```java
                             * .h()
                             * .w()
                             * .x()
                             * .y()
                             * ```
                             */
                            @JvmStatic fun builder() = Builder()
                        }

                        /** A builder for [RevisionBbox]. */
                        class Builder internal constructor() {

                            private var h: JsonField<Double>? = null
                            private var w: JsonField<Double>? = null
                            private var x: JsonField<Double>? = null
                            private var y: JsonField<Double>? = null
                            private var additionalProperties: MutableMap<String, JsonValue> =
                                mutableMapOf()

                            @JvmSynthetic
                            internal fun from(revisionBbox: RevisionBbox) = apply {
                                h = revisionBbox.h
                                w = revisionBbox.w
                                x = revisionBbox.x
                                y = revisionBbox.y
                                additionalProperties =
                                    revisionBbox.additionalProperties.toMutableMap()
                            }

                            /** Height of the bounding box */
                            fun h(h: Double) = h(JsonField.of(h))

                            /**
                             * Sets [Builder.h] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.h] with a well-typed [Double] value
                             * instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun h(h: JsonField<Double>) = apply { this.h = h }

                            /** Width of the bounding box */
                            fun w(w: Double) = w(JsonField.of(w))

                            /**
                             * Sets [Builder.w] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.w] with a well-typed [Double] value
                             * instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun w(w: JsonField<Double>) = apply { this.w = w }

                            /** X coordinate of the bounding box */
                            fun x(x: Double) = x(JsonField.of(x))

                            /**
                             * Sets [Builder.x] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.x] with a well-typed [Double] value
                             * instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun x(x: JsonField<Double>) = apply { this.x = x }

                            /** Y coordinate of the bounding box */
                            fun y(y: Double) = y(JsonField.of(y))

                            /**
                             * Sets [Builder.y] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.y] with a well-typed [Double] value
                             * instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun y(y: JsonField<Double>) = apply { this.y = y }

                            fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                                apply {
                                    this.additionalProperties.clear()
                                    putAllAdditionalProperties(additionalProperties)
                                }

                            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                                additionalProperties.put(key, value)
                            }

                            fun putAllAdditionalProperties(
                                additionalProperties: Map<String, JsonValue>
                            ) = apply { this.additionalProperties.putAll(additionalProperties) }

                            fun removeAdditionalProperty(key: String) = apply {
                                additionalProperties.remove(key)
                            }

                            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                                keys.forEach(::removeAdditionalProperty)
                            }

                            /**
                             * Returns an immutable instance of [RevisionBbox].
                             *
                             * Further updates to this [Builder] will not mutate the returned
                             * instance.
                             *
                             * The following fields are required:
                             * ```java
                             * .h()
                             * .w()
                             * .x()
                             * .y()
                             * ```
                             *
                             * @throws IllegalStateException if any required field is unset.
                             */
                            fun build(): RevisionBbox =
                                RevisionBbox(
                                    checkRequired("h", h),
                                    checkRequired("w", w),
                                    checkRequired("x", x),
                                    checkRequired("y", y),
                                    additionalProperties.toMutableMap(),
                                )
                        }

                        private var validated: Boolean = false

                        /**
                         * Validates that the types of all values in this object match their
                         * expected types recursively.
                         *
                         * This method is _not_ forwards compatible with new types from the API for
                         * existing fields.
                         *
                         * @throws LlamaCloudInvalidDataException if any value type in this object
                         *   doesn't match its expected type.
                         */
                        fun validate(): RevisionBbox = apply {
                            if (validated) {
                                return@apply
                            }

                            h()
                            w()
                            x()
                            y()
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
                         * Returns a score indicating how many valid values are contained in this
                         * object recursively.
                         *
                         * Used for best match union deserialization.
                         */
                        @JvmSynthetic
                        internal fun validity(): Int =
                            (if (h.asKnown().isPresent) 1 else 0) +
                                (if (w.asKnown().isPresent) 1 else 0) +
                                (if (x.asKnown().isPresent) 1 else 0) +
                                (if (y.asKnown().isPresent) 1 else 0)

                        override fun equals(other: Any?): Boolean {
                            if (this === other) {
                                return true
                            }

                            return other is RevisionBbox &&
                                h == other.h &&
                                w == other.w &&
                                x == other.x &&
                                y == other.y &&
                                additionalProperties == other.additionalProperties
                        }

                        private val hashCode: Int by lazy {
                            Objects.hash(h, w, x, y, additionalProperties)
                        }

                        override fun hashCode(): Int = hashCode

                        override fun toString() =
                            "RevisionBbox{h=$h, w=$w, x=$x, y=$y, additionalProperties=$additionalProperties}"
                    }

                    /** Union bounding box of the target spans */
                    class TargetBbox
                    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                    private constructor(
                        private val h: JsonField<Double>,
                        private val w: JsonField<Double>,
                        private val x: JsonField<Double>,
                        private val y: JsonField<Double>,
                        private val additionalProperties: MutableMap<String, JsonValue>,
                    ) {

                        @JsonCreator
                        private constructor(
                            @JsonProperty("h")
                            @ExcludeMissing
                            h: JsonField<Double> = JsonMissing.of(),
                            @JsonProperty("w")
                            @ExcludeMissing
                            w: JsonField<Double> = JsonMissing.of(),
                            @JsonProperty("x")
                            @ExcludeMissing
                            x: JsonField<Double> = JsonMissing.of(),
                            @JsonProperty("y")
                            @ExcludeMissing
                            y: JsonField<Double> = JsonMissing.of(),
                        ) : this(h, w, x, y, mutableMapOf())

                        /**
                         * Height of the bounding box
                         *
                         * @throws LlamaCloudInvalidDataException if the JSON field has an
                         *   unexpected type or is unexpectedly missing or null (e.g. if the server
                         *   responded with an unexpected value).
                         */
                        fun h(): Double = h.getRequired("h")

                        /**
                         * Width of the bounding box
                         *
                         * @throws LlamaCloudInvalidDataException if the JSON field has an
                         *   unexpected type or is unexpectedly missing or null (e.g. if the server
                         *   responded with an unexpected value).
                         */
                        fun w(): Double = w.getRequired("w")

                        /**
                         * X coordinate of the bounding box
                         *
                         * @throws LlamaCloudInvalidDataException if the JSON field has an
                         *   unexpected type or is unexpectedly missing or null (e.g. if the server
                         *   responded with an unexpected value).
                         */
                        fun x(): Double = x.getRequired("x")

                        /**
                         * Y coordinate of the bounding box
                         *
                         * @throws LlamaCloudInvalidDataException if the JSON field has an
                         *   unexpected type or is unexpectedly missing or null (e.g. if the server
                         *   responded with an unexpected value).
                         */
                        fun y(): Double = y.getRequired("y")

                        /**
                         * Returns the raw JSON value of [h].
                         *
                         * Unlike [h], this method doesn't throw if the JSON field has an unexpected
                         * type.
                         */
                        @JsonProperty("h") @ExcludeMissing fun _h(): JsonField<Double> = h

                        /**
                         * Returns the raw JSON value of [w].
                         *
                         * Unlike [w], this method doesn't throw if the JSON field has an unexpected
                         * type.
                         */
                        @JsonProperty("w") @ExcludeMissing fun _w(): JsonField<Double> = w

                        /**
                         * Returns the raw JSON value of [x].
                         *
                         * Unlike [x], this method doesn't throw if the JSON field has an unexpected
                         * type.
                         */
                        @JsonProperty("x") @ExcludeMissing fun _x(): JsonField<Double> = x

                        /**
                         * Returns the raw JSON value of [y].
                         *
                         * Unlike [y], this method doesn't throw if the JSON field has an unexpected
                         * type.
                         */
                        @JsonProperty("y") @ExcludeMissing fun _y(): JsonField<Double> = y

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
                             * Returns a mutable builder for constructing an instance of
                             * [TargetBbox].
                             *
                             * The following fields are required:
                             * ```java
                             * .h()
                             * .w()
                             * .x()
                             * .y()
                             * ```
                             */
                            @JvmStatic fun builder() = Builder()
                        }

                        /** A builder for [TargetBbox]. */
                        class Builder internal constructor() {

                            private var h: JsonField<Double>? = null
                            private var w: JsonField<Double>? = null
                            private var x: JsonField<Double>? = null
                            private var y: JsonField<Double>? = null
                            private var additionalProperties: MutableMap<String, JsonValue> =
                                mutableMapOf()

                            @JvmSynthetic
                            internal fun from(targetBbox: TargetBbox) = apply {
                                h = targetBbox.h
                                w = targetBbox.w
                                x = targetBbox.x
                                y = targetBbox.y
                                additionalProperties =
                                    targetBbox.additionalProperties.toMutableMap()
                            }

                            /** Height of the bounding box */
                            fun h(h: Double) = h(JsonField.of(h))

                            /**
                             * Sets [Builder.h] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.h] with a well-typed [Double] value
                             * instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun h(h: JsonField<Double>) = apply { this.h = h }

                            /** Width of the bounding box */
                            fun w(w: Double) = w(JsonField.of(w))

                            /**
                             * Sets [Builder.w] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.w] with a well-typed [Double] value
                             * instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun w(w: JsonField<Double>) = apply { this.w = w }

                            /** X coordinate of the bounding box */
                            fun x(x: Double) = x(JsonField.of(x))

                            /**
                             * Sets [Builder.x] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.x] with a well-typed [Double] value
                             * instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun x(x: JsonField<Double>) = apply { this.x = x }

                            /** Y coordinate of the bounding box */
                            fun y(y: Double) = y(JsonField.of(y))

                            /**
                             * Sets [Builder.y] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.y] with a well-typed [Double] value
                             * instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun y(y: JsonField<Double>) = apply { this.y = y }

                            fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                                apply {
                                    this.additionalProperties.clear()
                                    putAllAdditionalProperties(additionalProperties)
                                }

                            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                                additionalProperties.put(key, value)
                            }

                            fun putAllAdditionalProperties(
                                additionalProperties: Map<String, JsonValue>
                            ) = apply { this.additionalProperties.putAll(additionalProperties) }

                            fun removeAdditionalProperty(key: String) = apply {
                                additionalProperties.remove(key)
                            }

                            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                                keys.forEach(::removeAdditionalProperty)
                            }

                            /**
                             * Returns an immutable instance of [TargetBbox].
                             *
                             * Further updates to this [Builder] will not mutate the returned
                             * instance.
                             *
                             * The following fields are required:
                             * ```java
                             * .h()
                             * .w()
                             * .x()
                             * .y()
                             * ```
                             *
                             * @throws IllegalStateException if any required field is unset.
                             */
                            fun build(): TargetBbox =
                                TargetBbox(
                                    checkRequired("h", h),
                                    checkRequired("w", w),
                                    checkRequired("x", x),
                                    checkRequired("y", y),
                                    additionalProperties.toMutableMap(),
                                )
                        }

                        private var validated: Boolean = false

                        /**
                         * Validates that the types of all values in this object match their
                         * expected types recursively.
                         *
                         * This method is _not_ forwards compatible with new types from the API for
                         * existing fields.
                         *
                         * @throws LlamaCloudInvalidDataException if any value type in this object
                         *   doesn't match its expected type.
                         */
                        fun validate(): TargetBbox = apply {
                            if (validated) {
                                return@apply
                            }

                            h()
                            w()
                            x()
                            y()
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
                         * Returns a score indicating how many valid values are contained in this
                         * object recursively.
                         *
                         * Used for best match union deserialization.
                         */
                        @JvmSynthetic
                        internal fun validity(): Int =
                            (if (h.asKnown().isPresent) 1 else 0) +
                                (if (w.asKnown().isPresent) 1 else 0) +
                                (if (x.asKnown().isPresent) 1 else 0) +
                                (if (y.asKnown().isPresent) 1 else 0)

                        override fun equals(other: Any?): Boolean {
                            if (this === other) {
                                return true
                            }

                            return other is TargetBbox &&
                                h == other.h &&
                                w == other.w &&
                                x == other.x &&
                                y == other.y &&
                                additionalProperties == other.additionalProperties
                        }

                        private val hashCode: Int by lazy {
                            Objects.hash(h, w, x, y, additionalProperties)
                        }

                        override fun hashCode(): Int = hashCode

                        override fun toString() =
                            "TargetBbox{h=$h, w=$w, x=$x, y=$y, additionalProperties=$additionalProperties}"
                    }

                    /** Type of revision */
                    class Type
                    @JsonCreator
                    private constructor(private val value: JsonField<String>) : Enum {

                        /**
                         * Returns this class instance's raw value.
                         *
                         * This is usually only useful if this instance was deserialized from data
                         * that doesn't match any known member, and you want to know that value. For
                         * example, if the SDK is on an older version than the API, then the API may
                         * respond with new members that the SDK is unaware of.
                         */
                        @com.fasterxml.jackson.annotation.JsonValue
                        fun _value(): JsonField<String> = value

                        companion object {

                            @JvmField val COMMENT = of("comment")

                            @JvmField val DELETED = of("deleted")

                            @JvmField val FORMATTED = of("formatted")

                            @JvmField val INSERTED = of("inserted")

                            @JvmField val MOVED_FROM = of("moved_from")

                            @JvmField val MOVED_TO = of("moved_to")

                            @JvmStatic fun of(value: String) = Type(JsonField.of(value))
                        }

                        /** An enum containing [Type]'s known values. */
                        enum class Known {
                            COMMENT,
                            DELETED,
                            FORMATTED,
                            INSERTED,
                            MOVED_FROM,
                            MOVED_TO,
                        }

                        /**
                         * An enum containing [Type]'s known values, as well as an [_UNKNOWN]
                         * member.
                         *
                         * An instance of [Type] can contain an unknown value in a couple of cases:
                         * - It was deserialized from data that doesn't match any known member. For
                         *   example, if the SDK is on an older version than the API, then the API
                         *   may respond with new members that the SDK is unaware of.
                         * - It was constructed with an arbitrary value using the [of] method.
                         */
                        enum class Value {
                            COMMENT,
                            DELETED,
                            FORMATTED,
                            INSERTED,
                            MOVED_FROM,
                            MOVED_TO,
                            /**
                             * An enum member indicating that [Type] was instantiated with an
                             * unknown value.
                             */
                            _UNKNOWN,
                        }

                        /**
                         * Returns an enum member corresponding to this class instance's value, or
                         * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                         *
                         * Use the [known] method instead if you're certain the value is always
                         * known or if you want to throw for the unknown case.
                         */
                        fun value(): Value =
                            when (this) {
                                COMMENT -> Value.COMMENT
                                DELETED -> Value.DELETED
                                FORMATTED -> Value.FORMATTED
                                INSERTED -> Value.INSERTED
                                MOVED_FROM -> Value.MOVED_FROM
                                MOVED_TO -> Value.MOVED_TO
                                else -> Value._UNKNOWN
                            }

                        /**
                         * Returns an enum member corresponding to this class instance's value.
                         *
                         * Use the [value] method instead if you're uncertain the value is always
                         * known and don't want to throw for the unknown case.
                         *
                         * @throws LlamaCloudInvalidDataException if this class instance's value is
                         *   a not a known member.
                         */
                        fun known(): Known =
                            when (this) {
                                COMMENT -> Known.COMMENT
                                DELETED -> Known.DELETED
                                FORMATTED -> Known.FORMATTED
                                INSERTED -> Known.INSERTED
                                MOVED_FROM -> Known.MOVED_FROM
                                MOVED_TO -> Known.MOVED_TO
                                else -> throw LlamaCloudInvalidDataException("Unknown Type: $value")
                            }

                        /**
                         * Returns this class instance's primitive wire representation.
                         *
                         * This differs from the [toString] method because that method is primarily
                         * for debugging and generally doesn't throw.
                         *
                         * @throws LlamaCloudInvalidDataException if this class instance's value
                         *   does not have the expected primitive type.
                         */
                        fun asString(): String =
                            _value().asString().orElseThrow {
                                LlamaCloudInvalidDataException("Value is not a String")
                            }

                        private var validated: Boolean = false

                        /**
                         * Validates that the types of all values in this object match their
                         * expected types recursively.
                         *
                         * This method is _not_ forwards compatible with new types from the API for
                         * existing fields.
                         *
                         * @throws LlamaCloudInvalidDataException if any value type in this object
                         *   doesn't match its expected type.
                         */
                        fun validate(): Type = apply {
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
                         * Returns a score indicating how many valid values are contained in this
                         * object recursively.
                         *
                         * Used for best match union deserialization.
                         */
                        @JvmSynthetic
                        internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                        override fun equals(other: Any?): Boolean {
                            if (this === other) {
                                return true
                            }

                            return other is Type && value == other.value
                        }

                        override fun hashCode() = value.hashCode()

                        override fun toString() = value.toString()
                    }

                    /** One contiguous target span linked to a document revision. */
                    class TargetSpan
                    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                    private constructor(
                        private val target: JsonField<String>,
                        private val targetBbox: JsonField<TargetBbox>,
                        private val endIndex: JsonField<Long>,
                        private val startIndex: JsonField<Long>,
                        private val additionalProperties: MutableMap<String, JsonValue>,
                    ) {

                        @JsonCreator
                        private constructor(
                            @JsonProperty("target")
                            @ExcludeMissing
                            target: JsonField<String> = JsonMissing.of(),
                            @JsonProperty("target_bbox")
                            @ExcludeMissing
                            targetBbox: JsonField<TargetBbox> = JsonMissing.of(),
                            @JsonProperty("end_index")
                            @ExcludeMissing
                            endIndex: JsonField<Long> = JsonMissing.of(),
                            @JsonProperty("start_index")
                            @ExcludeMissing
                            startIndex: JsonField<Long> = JsonMissing.of(),
                        ) : this(target, targetBbox, endIndex, startIndex, mutableMapOf())

                        /**
                         * Text covered by this target span
                         *
                         * @throws LlamaCloudInvalidDataException if the JSON field has an
                         *   unexpected type or is unexpectedly missing or null (e.g. if the server
                         *   responded with an unexpected value).
                         */
                        fun target(): String = target.getRequired("target")

                        /**
                         * Bounding box of this target span
                         *
                         * @throws LlamaCloudInvalidDataException if the JSON field has an
                         *   unexpected type or is unexpectedly missing or null (e.g. if the server
                         *   responded with an unexpected value).
                         */
                        fun targetBbox(): TargetBbox = targetBbox.getRequired("target_bbox")

                        /**
                         * Exclusive end offset in final page markdown
                         *
                         * @throws LlamaCloudInvalidDataException if the JSON field has an
                         *   unexpected type (e.g. if the server responded with an unexpected
                         *   value).
                         */
                        fun endIndex(): Optional<Long> = endIndex.getOptional("end_index")

                        /**
                         * Inclusive start offset in final page markdown
                         *
                         * @throws LlamaCloudInvalidDataException if the JSON field has an
                         *   unexpected type (e.g. if the server responded with an unexpected
                         *   value).
                         */
                        fun startIndex(): Optional<Long> = startIndex.getOptional("start_index")

                        /**
                         * Returns the raw JSON value of [target].
                         *
                         * Unlike [target], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("target")
                        @ExcludeMissing
                        fun _target(): JsonField<String> = target

                        /**
                         * Returns the raw JSON value of [targetBbox].
                         *
                         * Unlike [targetBbox], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("target_bbox")
                        @ExcludeMissing
                        fun _targetBbox(): JsonField<TargetBbox> = targetBbox

                        /**
                         * Returns the raw JSON value of [endIndex].
                         *
                         * Unlike [endIndex], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("end_index")
                        @ExcludeMissing
                        fun _endIndex(): JsonField<Long> = endIndex

                        /**
                         * Returns the raw JSON value of [startIndex].
                         *
                         * Unlike [startIndex], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("start_index")
                        @ExcludeMissing
                        fun _startIndex(): JsonField<Long> = startIndex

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
                             * Returns a mutable builder for constructing an instance of
                             * [TargetSpan].
                             *
                             * The following fields are required:
                             * ```java
                             * .target()
                             * .targetBbox()
                             * ```
                             */
                            @JvmStatic fun builder() = Builder()
                        }

                        /** A builder for [TargetSpan]. */
                        class Builder internal constructor() {

                            private var target: JsonField<String>? = null
                            private var targetBbox: JsonField<TargetBbox>? = null
                            private var endIndex: JsonField<Long> = JsonMissing.of()
                            private var startIndex: JsonField<Long> = JsonMissing.of()
                            private var additionalProperties: MutableMap<String, JsonValue> =
                                mutableMapOf()

                            @JvmSynthetic
                            internal fun from(targetSpan: TargetSpan) = apply {
                                target = targetSpan.target
                                targetBbox = targetSpan.targetBbox
                                endIndex = targetSpan.endIndex
                                startIndex = targetSpan.startIndex
                                additionalProperties =
                                    targetSpan.additionalProperties.toMutableMap()
                            }

                            /** Text covered by this target span */
                            fun target(target: String) = target(JsonField.of(target))

                            /**
                             * Sets [Builder.target] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.target] with a well-typed [String]
                             * value instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun target(target: JsonField<String>) = apply { this.target = target }

                            /** Bounding box of this target span */
                            fun targetBbox(targetBbox: TargetBbox) =
                                targetBbox(JsonField.of(targetBbox))

                            /**
                             * Sets [Builder.targetBbox] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.targetBbox] with a well-typed
                             * [TargetBbox] value instead. This method is primarily for setting the
                             * field to an undocumented or not yet supported value.
                             */
                            fun targetBbox(targetBbox: JsonField<TargetBbox>) = apply {
                                this.targetBbox = targetBbox
                            }

                            /** Exclusive end offset in final page markdown */
                            fun endIndex(endIndex: Long?) = endIndex(JsonField.ofNullable(endIndex))

                            /**
                             * Alias for [Builder.endIndex].
                             *
                             * This unboxed primitive overload exists for backwards compatibility.
                             */
                            fun endIndex(endIndex: Long) = endIndex(endIndex as Long?)

                            /**
                             * Alias for calling [Builder.endIndex] with `endIndex.orElse(null)`.
                             */
                            fun endIndex(endIndex: Optional<Long>) = endIndex(endIndex.getOrNull())

                            /**
                             * Sets [Builder.endIndex] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.endIndex] with a well-typed [Long]
                             * value instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun endIndex(endIndex: JsonField<Long>) = apply {
                                this.endIndex = endIndex
                            }

                            /** Inclusive start offset in final page markdown */
                            fun startIndex(startIndex: Long?) =
                                startIndex(JsonField.ofNullable(startIndex))

                            /**
                             * Alias for [Builder.startIndex].
                             *
                             * This unboxed primitive overload exists for backwards compatibility.
                             */
                            fun startIndex(startIndex: Long) = startIndex(startIndex as Long?)

                            /**
                             * Alias for calling [Builder.startIndex] with
                             * `startIndex.orElse(null)`.
                             */
                            fun startIndex(startIndex: Optional<Long>) =
                                startIndex(startIndex.getOrNull())

                            /**
                             * Sets [Builder.startIndex] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.startIndex] with a well-typed [Long]
                             * value instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun startIndex(startIndex: JsonField<Long>) = apply {
                                this.startIndex = startIndex
                            }

                            fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                                apply {
                                    this.additionalProperties.clear()
                                    putAllAdditionalProperties(additionalProperties)
                                }

                            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                                additionalProperties.put(key, value)
                            }

                            fun putAllAdditionalProperties(
                                additionalProperties: Map<String, JsonValue>
                            ) = apply { this.additionalProperties.putAll(additionalProperties) }

                            fun removeAdditionalProperty(key: String) = apply {
                                additionalProperties.remove(key)
                            }

                            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                                keys.forEach(::removeAdditionalProperty)
                            }

                            /**
                             * Returns an immutable instance of [TargetSpan].
                             *
                             * Further updates to this [Builder] will not mutate the returned
                             * instance.
                             *
                             * The following fields are required:
                             * ```java
                             * .target()
                             * .targetBbox()
                             * ```
                             *
                             * @throws IllegalStateException if any required field is unset.
                             */
                            fun build(): TargetSpan =
                                TargetSpan(
                                    checkRequired("target", target),
                                    checkRequired("targetBbox", targetBbox),
                                    endIndex,
                                    startIndex,
                                    additionalProperties.toMutableMap(),
                                )
                        }

                        private var validated: Boolean = false

                        /**
                         * Validates that the types of all values in this object match their
                         * expected types recursively.
                         *
                         * This method is _not_ forwards compatible with new types from the API for
                         * existing fields.
                         *
                         * @throws LlamaCloudInvalidDataException if any value type in this object
                         *   doesn't match its expected type.
                         */
                        fun validate(): TargetSpan = apply {
                            if (validated) {
                                return@apply
                            }

                            target()
                            targetBbox().validate()
                            endIndex()
                            startIndex()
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
                         * Returns a score indicating how many valid values are contained in this
                         * object recursively.
                         *
                         * Used for best match union deserialization.
                         */
                        @JvmSynthetic
                        internal fun validity(): Int =
                            (if (target.asKnown().isPresent) 1 else 0) +
                                (targetBbox.asKnown().getOrNull()?.validity() ?: 0) +
                                (if (endIndex.asKnown().isPresent) 1 else 0) +
                                (if (startIndex.asKnown().isPresent) 1 else 0)

                        /** Bounding box of this target span */
                        class TargetBbox
                        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                        private constructor(
                            private val h: JsonField<Double>,
                            private val w: JsonField<Double>,
                            private val x: JsonField<Double>,
                            private val y: JsonField<Double>,
                            private val additionalProperties: MutableMap<String, JsonValue>,
                        ) {

                            @JsonCreator
                            private constructor(
                                @JsonProperty("h")
                                @ExcludeMissing
                                h: JsonField<Double> = JsonMissing.of(),
                                @JsonProperty("w")
                                @ExcludeMissing
                                w: JsonField<Double> = JsonMissing.of(),
                                @JsonProperty("x")
                                @ExcludeMissing
                                x: JsonField<Double> = JsonMissing.of(),
                                @JsonProperty("y")
                                @ExcludeMissing
                                y: JsonField<Double> = JsonMissing.of(),
                            ) : this(h, w, x, y, mutableMapOf())

                            /**
                             * Height of the bounding box
                             *
                             * @throws LlamaCloudInvalidDataException if the JSON field has an
                             *   unexpected type or is unexpectedly missing or null (e.g. if the
                             *   server responded with an unexpected value).
                             */
                            fun h(): Double = h.getRequired("h")

                            /**
                             * Width of the bounding box
                             *
                             * @throws LlamaCloudInvalidDataException if the JSON field has an
                             *   unexpected type or is unexpectedly missing or null (e.g. if the
                             *   server responded with an unexpected value).
                             */
                            fun w(): Double = w.getRequired("w")

                            /**
                             * X coordinate of the bounding box
                             *
                             * @throws LlamaCloudInvalidDataException if the JSON field has an
                             *   unexpected type or is unexpectedly missing or null (e.g. if the
                             *   server responded with an unexpected value).
                             */
                            fun x(): Double = x.getRequired("x")

                            /**
                             * Y coordinate of the bounding box
                             *
                             * @throws LlamaCloudInvalidDataException if the JSON field has an
                             *   unexpected type or is unexpectedly missing or null (e.g. if the
                             *   server responded with an unexpected value).
                             */
                            fun y(): Double = y.getRequired("y")

                            /**
                             * Returns the raw JSON value of [h].
                             *
                             * Unlike [h], this method doesn't throw if the JSON field has an
                             * unexpected type.
                             */
                            @JsonProperty("h") @ExcludeMissing fun _h(): JsonField<Double> = h

                            /**
                             * Returns the raw JSON value of [w].
                             *
                             * Unlike [w], this method doesn't throw if the JSON field has an
                             * unexpected type.
                             */
                            @JsonProperty("w") @ExcludeMissing fun _w(): JsonField<Double> = w

                            /**
                             * Returns the raw JSON value of [x].
                             *
                             * Unlike [x], this method doesn't throw if the JSON field has an
                             * unexpected type.
                             */
                            @JsonProperty("x") @ExcludeMissing fun _x(): JsonField<Double> = x

                            /**
                             * Returns the raw JSON value of [y].
                             *
                             * Unlike [y], this method doesn't throw if the JSON field has an
                             * unexpected type.
                             */
                            @JsonProperty("y") @ExcludeMissing fun _y(): JsonField<Double> = y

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
                                 * Returns a mutable builder for constructing an instance of
                                 * [TargetBbox].
                                 *
                                 * The following fields are required:
                                 * ```java
                                 * .h()
                                 * .w()
                                 * .x()
                                 * .y()
                                 * ```
                                 */
                                @JvmStatic fun builder() = Builder()
                            }

                            /** A builder for [TargetBbox]. */
                            class Builder internal constructor() {

                                private var h: JsonField<Double>? = null
                                private var w: JsonField<Double>? = null
                                private var x: JsonField<Double>? = null
                                private var y: JsonField<Double>? = null
                                private var additionalProperties: MutableMap<String, JsonValue> =
                                    mutableMapOf()

                                @JvmSynthetic
                                internal fun from(targetBbox: TargetBbox) = apply {
                                    h = targetBbox.h
                                    w = targetBbox.w
                                    x = targetBbox.x
                                    y = targetBbox.y
                                    additionalProperties =
                                        targetBbox.additionalProperties.toMutableMap()
                                }

                                /** Height of the bounding box */
                                fun h(h: Double) = h(JsonField.of(h))

                                /**
                                 * Sets [Builder.h] to an arbitrary JSON value.
                                 *
                                 * You should usually call [Builder.h] with a well-typed [Double]
                                 * value instead. This method is primarily for setting the field to
                                 * an undocumented or not yet supported value.
                                 */
                                fun h(h: JsonField<Double>) = apply { this.h = h }

                                /** Width of the bounding box */
                                fun w(w: Double) = w(JsonField.of(w))

                                /**
                                 * Sets [Builder.w] to an arbitrary JSON value.
                                 *
                                 * You should usually call [Builder.w] with a well-typed [Double]
                                 * value instead. This method is primarily for setting the field to
                                 * an undocumented or not yet supported value.
                                 */
                                fun w(w: JsonField<Double>) = apply { this.w = w }

                                /** X coordinate of the bounding box */
                                fun x(x: Double) = x(JsonField.of(x))

                                /**
                                 * Sets [Builder.x] to an arbitrary JSON value.
                                 *
                                 * You should usually call [Builder.x] with a well-typed [Double]
                                 * value instead. This method is primarily for setting the field to
                                 * an undocumented or not yet supported value.
                                 */
                                fun x(x: JsonField<Double>) = apply { this.x = x }

                                /** Y coordinate of the bounding box */
                                fun y(y: Double) = y(JsonField.of(y))

                                /**
                                 * Sets [Builder.y] to an arbitrary JSON value.
                                 *
                                 * You should usually call [Builder.y] with a well-typed [Double]
                                 * value instead. This method is primarily for setting the field to
                                 * an undocumented or not yet supported value.
                                 */
                                fun y(y: JsonField<Double>) = apply { this.y = y }

                                fun additionalProperties(
                                    additionalProperties: Map<String, JsonValue>
                                ) = apply {
                                    this.additionalProperties.clear()
                                    putAllAdditionalProperties(additionalProperties)
                                }

                                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                                    additionalProperties.put(key, value)
                                }

                                fun putAllAdditionalProperties(
                                    additionalProperties: Map<String, JsonValue>
                                ) = apply { this.additionalProperties.putAll(additionalProperties) }

                                fun removeAdditionalProperty(key: String) = apply {
                                    additionalProperties.remove(key)
                                }

                                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                                    keys.forEach(::removeAdditionalProperty)
                                }

                                /**
                                 * Returns an immutable instance of [TargetBbox].
                                 *
                                 * Further updates to this [Builder] will not mutate the returned
                                 * instance.
                                 *
                                 * The following fields are required:
                                 * ```java
                                 * .h()
                                 * .w()
                                 * .x()
                                 * .y()
                                 * ```
                                 *
                                 * @throws IllegalStateException if any required field is unset.
                                 */
                                fun build(): TargetBbox =
                                    TargetBbox(
                                        checkRequired("h", h),
                                        checkRequired("w", w),
                                        checkRequired("x", x),
                                        checkRequired("y", y),
                                        additionalProperties.toMutableMap(),
                                    )
                            }

                            private var validated: Boolean = false

                            /**
                             * Validates that the types of all values in this object match their
                             * expected types recursively.
                             *
                             * This method is _not_ forwards compatible with new types from the API
                             * for existing fields.
                             *
                             * @throws LlamaCloudInvalidDataException if any value type in this
                             *   object doesn't match its expected type.
                             */
                            fun validate(): TargetBbox = apply {
                                if (validated) {
                                    return@apply
                                }

                                h()
                                w()
                                x()
                                y()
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
                             * Returns a score indicating how many valid values are contained in
                             * this object recursively.
                             *
                             * Used for best match union deserialization.
                             */
                            @JvmSynthetic
                            internal fun validity(): Int =
                                (if (h.asKnown().isPresent) 1 else 0) +
                                    (if (w.asKnown().isPresent) 1 else 0) +
                                    (if (x.asKnown().isPresent) 1 else 0) +
                                    (if (y.asKnown().isPresent) 1 else 0)

                            override fun equals(other: Any?): Boolean {
                                if (this === other) {
                                    return true
                                }

                                return other is TargetBbox &&
                                    h == other.h &&
                                    w == other.w &&
                                    x == other.x &&
                                    y == other.y &&
                                    additionalProperties == other.additionalProperties
                            }

                            private val hashCode: Int by lazy {
                                Objects.hash(h, w, x, y, additionalProperties)
                            }

                            override fun hashCode(): Int = hashCode

                            override fun toString() =
                                "TargetBbox{h=$h, w=$w, x=$x, y=$y, additionalProperties=$additionalProperties}"
                        }

                        override fun equals(other: Any?): Boolean {
                            if (this === other) {
                                return true
                            }

                            return other is TargetSpan &&
                                target == other.target &&
                                targetBbox == other.targetBbox &&
                                endIndex == other.endIndex &&
                                startIndex == other.startIndex &&
                                additionalProperties == other.additionalProperties
                        }

                        private val hashCode: Int by lazy {
                            Objects.hash(
                                target,
                                targetBbox,
                                endIndex,
                                startIndex,
                                additionalProperties,
                            )
                        }

                        override fun hashCode(): Int = hashCode

                        override fun toString() =
                            "TargetSpan{target=$target, targetBbox=$targetBbox, endIndex=$endIndex, startIndex=$startIndex, additionalProperties=$additionalProperties}"
                    }

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Revision &&
                            content == other.content &&
                            revisionBbox == other.revisionBbox &&
                            target == other.target &&
                            targetBbox == other.targetBbox &&
                            type == other.type &&
                            author == other.author &&
                            endIndex == other.endIndex &&
                            startIndex == other.startIndex &&
                            targetSpans == other.targetSpans &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(
                            content,
                            revisionBbox,
                            target,
                            targetBbox,
                            type,
                            author,
                            endIndex,
                            startIndex,
                            targetSpans,
                            additionalProperties,
                        )
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "Revision{content=$content, revisionBbox=$revisionBbox, target=$target, targetBbox=$targetBbox, type=$type, author=$author, endIndex=$endIndex, startIndex=$startIndex, targetSpans=$targetSpans, additionalProperties=$additionalProperties}"
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is StructuredResultPage &&
                        items == other.items &&
                        pageHeight == other.pageHeight &&
                        pageNumber == other.pageNumber &&
                        pageWidth == other.pageWidth &&
                        success == other.success &&
                        parseConcerns == other.parseConcerns &&
                        revisions == other.revisions &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(
                        items,
                        pageHeight,
                        pageNumber,
                        pageWidth,
                        success,
                        parseConcerns,
                        revisions,
                        additionalProperties,
                    )
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "StructuredResultPage{items=$items, pageHeight=$pageHeight, pageNumber=$pageNumber, pageWidth=$pageWidth, success=$success, parseConcerns=$parseConcerns, revisions=$revisions, additionalProperties=$additionalProperties}"
            }

            class FailedStructuredPage
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val error: JsonField<String>,
                private val pageNumber: JsonField<Long>,
                private val success: JsonValue,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("error")
                    @ExcludeMissing
                    error: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("page_number")
                    @ExcludeMissing
                    pageNumber: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("success") @ExcludeMissing success: JsonValue = JsonMissing.of(),
                ) : this(error, pageNumber, success, mutableMapOf())

                /**
                 * Error message describing the failure
                 *
                 * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type
                 *   or is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun error(): String = error.getRequired("error")

                /**
                 * Page number of the document
                 *
                 * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type
                 *   or is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun pageNumber(): Long = pageNumber.getRequired("page_number")

                /**
                 * Failure indicator
                 *
                 * Expected to always return the following:
                 * ```java
                 * JsonValue.from(false)
                 * ```
                 *
                 * However, this method can be useful for debugging and logging (e.g. if the server
                 * responded with an unexpected value).
                 */
                @JsonProperty("success") @ExcludeMissing fun _success(): JsonValue = success

                /**
                 * Returns the raw JSON value of [error].
                 *
                 * Unlike [error], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("error") @ExcludeMissing fun _error(): JsonField<String> = error

                /**
                 * Returns the raw JSON value of [pageNumber].
                 *
                 * Unlike [pageNumber], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("page_number")
                @ExcludeMissing
                fun _pageNumber(): JsonField<Long> = pageNumber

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
                     * Returns a mutable builder for constructing an instance of
                     * [FailedStructuredPage].
                     *
                     * The following fields are required:
                     * ```java
                     * .error()
                     * .pageNumber()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [FailedStructuredPage]. */
                class Builder internal constructor() {

                    private var error: JsonField<String>? = null
                    private var pageNumber: JsonField<Long>? = null
                    private var success: JsonValue = JsonValue.from(false)
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(failedStructuredPage: FailedStructuredPage) = apply {
                        error = failedStructuredPage.error
                        pageNumber = failedStructuredPage.pageNumber
                        success = failedStructuredPage.success
                        additionalProperties =
                            failedStructuredPage.additionalProperties.toMutableMap()
                    }

                    /** Error message describing the failure */
                    fun error(error: String) = error(JsonField.of(error))

                    /**
                     * Sets [Builder.error] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.error] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun error(error: JsonField<String>) = apply { this.error = error }

                    /** Page number of the document */
                    fun pageNumber(pageNumber: Long) = pageNumber(JsonField.of(pageNumber))

                    /**
                     * Sets [Builder.pageNumber] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.pageNumber] with a well-typed [Long] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun pageNumber(pageNumber: JsonField<Long>) = apply {
                        this.pageNumber = pageNumber
                    }

                    /**
                     * Sets the field to an arbitrary JSON value.
                     *
                     * It is usually unnecessary to call this method because the field defaults to
                     * the following:
                     * ```java
                     * JsonValue.from(false)
                     * ```
                     *
                     * This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun success(success: JsonValue) = apply { this.success = success }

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
                     * Returns an immutable instance of [FailedStructuredPage].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .error()
                     * .pageNumber()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): FailedStructuredPage =
                        FailedStructuredPage(
                            checkRequired("error", error),
                            checkRequired("pageNumber", pageNumber),
                            success,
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
                 * @throws LlamaCloudInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): FailedStructuredPage = apply {
                    if (validated) {
                        return@apply
                    }

                    error()
                    pageNumber()
                    _success().let {
                        if (it != JsonValue.from(false)) {
                            throw LlamaCloudInvalidDataException(
                                "'success' is invalid, received $it"
                            )
                        }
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
                    (if (error.asKnown().isPresent) 1 else 0) +
                        (if (pageNumber.asKnown().isPresent) 1 else 0) +
                        success.let { if (it == JsonValue.from(false)) 1 else 0 }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is FailedStructuredPage &&
                        error == other.error &&
                        pageNumber == other.pageNumber &&
                        success == other.success &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(error, pageNumber, success, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "FailedStructuredPage{error=$error, pageNumber=$pageNumber, success=$success, additionalProperties=$additionalProperties}"
            }
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Items &&
                pages == other.pages &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(pages, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Items{pages=$pages, additionalProperties=$additionalProperties}"
    }

    /** Job execution metadata (if requested) */
    class JobMetadata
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

            /** Returns a mutable builder for constructing an instance of [JobMetadata]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [JobMetadata]. */
        class Builder internal constructor() {

            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(jobMetadata: JobMetadata) = apply {
                additionalProperties = jobMetadata.additionalProperties.toMutableMap()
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
             * Returns an immutable instance of [JobMetadata].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): JobMetadata = JobMetadata(additionalProperties.toImmutable())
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
        fun validate(): JobMetadata = apply {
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

            return other is JobMetadata && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "JobMetadata{additionalProperties=$additionalProperties}"
    }

    /** Markdown result (if requested) */
    class Markdown
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val pages: JsonField<List<Page>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("pages") @ExcludeMissing pages: JsonField<List<Page>> = JsonMissing.of()
        ) : this(pages, mutableMapOf())

        /**
         * List of markdown pages or failed page entries
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun pages(): List<Page> = pages.getRequired("pages")

        /**
         * Returns the raw JSON value of [pages].
         *
         * Unlike [pages], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("pages") @ExcludeMissing fun _pages(): JsonField<List<Page>> = pages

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
             * Returns a mutable builder for constructing an instance of [Markdown].
             *
             * The following fields are required:
             * ```java
             * .pages()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Markdown]. */
        class Builder internal constructor() {

            private var pages: JsonField<MutableList<Page>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(markdown: Markdown) = apply {
                pages = markdown.pages.map { it.toMutableList() }
                additionalProperties = markdown.additionalProperties.toMutableMap()
            }

            /** List of markdown pages or failed page entries */
            fun pages(pages: List<Page>) = pages(JsonField.of(pages))

            /**
             * Sets [Builder.pages] to an arbitrary JSON value.
             *
             * You should usually call [Builder.pages] with a well-typed `List<Page>` value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun pages(pages: JsonField<List<Page>>) = apply {
                this.pages = pages.map { it.toMutableList() }
            }

            /**
             * Adds a single [Page] to [pages].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addPage(page: Page) = apply {
                pages =
                    (pages ?: JsonField.of(mutableListOf())).also {
                        checkKnown("pages", it).add(page)
                    }
            }

            /** Alias for calling [addPage] with `Page.ofMarkdownResult(markdownResult)`. */
            fun addPage(markdownResult: Page.MarkdownResultPage) =
                addPage(Page.ofMarkdownResult(markdownResult))

            /** Alias for calling [addPage] with `Page.ofFailedMarkdown(failedMarkdown)`. */
            fun addPage(failedMarkdown: Page.FailedMarkdownPage) =
                addPage(Page.ofFailedMarkdown(failedMarkdown))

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
             * Returns an immutable instance of [Markdown].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .pages()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Markdown =
                Markdown(
                    checkRequired("pages", pages).map { it.toImmutable() },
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
        fun validate(): Markdown = apply {
            if (validated) {
                return@apply
            }

            pages().forEach { it.validate() }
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
            (pages.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

        @JsonDeserialize(using = Page.Deserializer::class)
        @JsonSerialize(using = Page.Serializer::class)
        class Page
        private constructor(
            private val markdownResult: MarkdownResultPage? = null,
            private val failedMarkdown: FailedMarkdownPage? = null,
            private val _json: JsonValue? = null,
        ) {

            fun markdownResult(): Optional<MarkdownResultPage> = Optional.ofNullable(markdownResult)

            fun failedMarkdown(): Optional<FailedMarkdownPage> = Optional.ofNullable(failedMarkdown)

            fun isMarkdownResult(): Boolean = markdownResult != null

            fun isFailedMarkdown(): Boolean = failedMarkdown != null

            fun asMarkdownResult(): MarkdownResultPage = markdownResult.getOrThrow("markdownResult")

            fun asFailedMarkdown(): FailedMarkdownPage = failedMarkdown.getOrThrow("failedMarkdown")

            fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

            /**
             * Maps this instance's current variant to a value of type [T] using the given
             * [visitor].
             *
             * Note that this method is _not_ forwards compatible with new variants from the API,
             * unless [visitor] overrides [Visitor.unknown]. To handle variants not known to this
             * version of the SDK gracefully, consider overriding [Visitor.unknown]:
             * ```java
             * import ai.llamaindex.llamacloud.core.JsonValue;
             * import java.util.Optional;
             *
             * Optional<String> result = page.accept(new Page.Visitor<Optional<String>>() {
             *     @Override
             *     public Optional<String> visitMarkdownResult(MarkdownResultPage markdownResult) {
             *         return Optional.of(markdownResult.toString());
             *     }
             *
             *     // ...
             *
             *     @Override
             *     public Optional<String> unknown(JsonValue json) {
             *         // Or inspect the `json`.
             *         return Optional.empty();
             *     }
             * });
             * ```
             *
             * @throws LlamaCloudInvalidDataException if [Visitor.unknown] is not overridden in
             *   [visitor] and the current variant is unknown.
             */
            fun <T> accept(visitor: Visitor<T>): T =
                when {
                    markdownResult != null -> visitor.visitMarkdownResult(markdownResult)
                    failedMarkdown != null -> visitor.visitFailedMarkdown(failedMarkdown)
                    else -> visitor.unknown(_json)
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
            fun validate(): Page = apply {
                if (validated) {
                    return@apply
                }

                accept(
                    object : Visitor<Unit> {
                        override fun visitMarkdownResult(markdownResult: MarkdownResultPage) {
                            markdownResult.validate()
                        }

                        override fun visitFailedMarkdown(failedMarkdown: FailedMarkdownPage) {
                            failedMarkdown.validate()
                        }
                    }
                )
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
                accept(
                    object : Visitor<Int> {
                        override fun visitMarkdownResult(markdownResult: MarkdownResultPage) =
                            markdownResult.validity()

                        override fun visitFailedMarkdown(failedMarkdown: FailedMarkdownPage) =
                            failedMarkdown.validity()

                        override fun unknown(json: JsonValue?) = 0
                    }
                )

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Page &&
                    markdownResult == other.markdownResult &&
                    failedMarkdown == other.failedMarkdown
            }

            override fun hashCode(): Int = Objects.hash(markdownResult, failedMarkdown)

            override fun toString(): String =
                when {
                    markdownResult != null -> "Page{markdownResult=$markdownResult}"
                    failedMarkdown != null -> "Page{failedMarkdown=$failedMarkdown}"
                    _json != null -> "Page{_unknown=$_json}"
                    else -> throw IllegalStateException("Invalid Page")
                }

            companion object {

                @JvmStatic
                fun ofMarkdownResult(markdownResult: MarkdownResultPage) =
                    Page(markdownResult = markdownResult)

                @JvmStatic
                fun ofFailedMarkdown(failedMarkdown: FailedMarkdownPage) =
                    Page(failedMarkdown = failedMarkdown)
            }

            /**
             * An interface that defines how to map each variant of [Page] to a value of type [T].
             */
            interface Visitor<out T> {

                fun visitMarkdownResult(markdownResult: MarkdownResultPage): T

                fun visitFailedMarkdown(failedMarkdown: FailedMarkdownPage): T

                /**
                 * Maps an unknown variant of [Page] to a value of type [T].
                 *
                 * An instance of [Page] can contain an unknown variant if it was deserialized from
                 * data that doesn't match any known variant. For example, if the SDK is on an older
                 * version than the API, then the API may respond with new variants that the SDK is
                 * unaware of.
                 *
                 * @throws LlamaCloudInvalidDataException in the default implementation.
                 */
                fun unknown(json: JsonValue?): T {
                    throw LlamaCloudInvalidDataException("Unknown Page: $json")
                }
            }

            internal class Deserializer : BaseDeserializer<Page>(Page::class) {

                override fun ObjectCodec.deserialize(node: JsonNode): Page {
                    val json = JsonValue.fromJsonNode(node)

                    val bestMatches =
                        sequenceOf(
                                tryDeserialize(node, jacksonTypeRef<MarkdownResultPage>())?.let {
                                    Page(markdownResult = it, _json = json)
                                },
                                tryDeserialize(node, jacksonTypeRef<FailedMarkdownPage>())?.let {
                                    Page(failedMarkdown = it, _json = json)
                                },
                            )
                            .filterNotNull()
                            .allMaxBy { it.validity() }
                            .toList()
                    return when (bestMatches.size) {
                        // This can happen if what we're deserializing is completely incompatible
                        // with all the possible variants (e.g. deserializing from boolean).
                        0 -> Page(_json = json)
                        1 -> bestMatches.single()
                        // If there's more than one match with the highest validity, then use the
                        // first completely valid match, or simply the first match if none are
                        // completely valid.
                        else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                    }
                }
            }

            internal class Serializer : BaseSerializer<Page>(Page::class) {

                override fun serialize(
                    value: Page,
                    generator: JsonGenerator,
                    provider: SerializerProvider,
                ) {
                    when {
                        value.markdownResult != null -> generator.writeObject(value.markdownResult)
                        value.failedMarkdown != null -> generator.writeObject(value.failedMarkdown)
                        value._json != null -> generator.writeObject(value._json)
                        else -> throw IllegalStateException("Invalid Page")
                    }
                }
            }

            class MarkdownResultPage
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val markdown: JsonField<String>,
                private val pageNumber: JsonField<Long>,
                private val success: JsonValue,
                private val footer: JsonField<String>,
                private val header: JsonField<String>,
                private val lineNumbers: JsonField<List<LineNumber>>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("markdown")
                    @ExcludeMissing
                    markdown: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("page_number")
                    @ExcludeMissing
                    pageNumber: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("success") @ExcludeMissing success: JsonValue = JsonMissing.of(),
                    @JsonProperty("footer")
                    @ExcludeMissing
                    footer: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("header")
                    @ExcludeMissing
                    header: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("line_numbers")
                    @ExcludeMissing
                    lineNumbers: JsonField<List<LineNumber>> = JsonMissing.of(),
                ) : this(markdown, pageNumber, success, footer, header, lineNumbers, mutableMapOf())

                /**
                 * Markdown content of the page
                 *
                 * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type
                 *   or is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun markdown(): String = markdown.getRequired("markdown")

                /**
                 * Page number of the document
                 *
                 * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type
                 *   or is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun pageNumber(): Long = pageNumber.getRequired("page_number")

                /**
                 * Success indicator
                 *
                 * Expected to always return the following:
                 * ```java
                 * JsonValue.from(true)
                 * ```
                 *
                 * However, this method can be useful for debugging and logging (e.g. if the server
                 * responded with an unexpected value).
                 */
                @JsonProperty("success") @ExcludeMissing fun _success(): JsonValue = success

                /**
                 * Footer of the page in markdown
                 *
                 * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun footer(): Optional<String> = footer.getOptional("footer")

                /**
                 * Header of the page in markdown
                 *
                 * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun header(): Optional<String> = header.getOptional("header")

                /**
                 * Printed line numbers linked to final page markdown
                 *
                 * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun lineNumbers(): Optional<List<LineNumber>> =
                    lineNumbers.getOptional("line_numbers")

                /**
                 * Returns the raw JSON value of [markdown].
                 *
                 * Unlike [markdown], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("markdown")
                @ExcludeMissing
                fun _markdown(): JsonField<String> = markdown

                /**
                 * Returns the raw JSON value of [pageNumber].
                 *
                 * Unlike [pageNumber], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("page_number")
                @ExcludeMissing
                fun _pageNumber(): JsonField<Long> = pageNumber

                /**
                 * Returns the raw JSON value of [footer].
                 *
                 * Unlike [footer], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("footer") @ExcludeMissing fun _footer(): JsonField<String> = footer

                /**
                 * Returns the raw JSON value of [header].
                 *
                 * Unlike [header], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("header") @ExcludeMissing fun _header(): JsonField<String> = header

                /**
                 * Returns the raw JSON value of [lineNumbers].
                 *
                 * Unlike [lineNumbers], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("line_numbers")
                @ExcludeMissing
                fun _lineNumbers(): JsonField<List<LineNumber>> = lineNumbers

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
                     * Returns a mutable builder for constructing an instance of
                     * [MarkdownResultPage].
                     *
                     * The following fields are required:
                     * ```java
                     * .markdown()
                     * .pageNumber()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [MarkdownResultPage]. */
                class Builder internal constructor() {

                    private var markdown: JsonField<String>? = null
                    private var pageNumber: JsonField<Long>? = null
                    private var success: JsonValue = JsonValue.from(true)
                    private var footer: JsonField<String> = JsonMissing.of()
                    private var header: JsonField<String> = JsonMissing.of()
                    private var lineNumbers: JsonField<MutableList<LineNumber>>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(markdownResultPage: MarkdownResultPage) = apply {
                        markdown = markdownResultPage.markdown
                        pageNumber = markdownResultPage.pageNumber
                        success = markdownResultPage.success
                        footer = markdownResultPage.footer
                        header = markdownResultPage.header
                        lineNumbers = markdownResultPage.lineNumbers.map { it.toMutableList() }
                        additionalProperties =
                            markdownResultPage.additionalProperties.toMutableMap()
                    }

                    /** Markdown content of the page */
                    fun markdown(markdown: String) = markdown(JsonField.of(markdown))

                    /**
                     * Sets [Builder.markdown] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.markdown] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun markdown(markdown: JsonField<String>) = apply { this.markdown = markdown }

                    /** Page number of the document */
                    fun pageNumber(pageNumber: Long) = pageNumber(JsonField.of(pageNumber))

                    /**
                     * Sets [Builder.pageNumber] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.pageNumber] with a well-typed [Long] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun pageNumber(pageNumber: JsonField<Long>) = apply {
                        this.pageNumber = pageNumber
                    }

                    /**
                     * Sets the field to an arbitrary JSON value.
                     *
                     * It is usually unnecessary to call this method because the field defaults to
                     * the following:
                     * ```java
                     * JsonValue.from(true)
                     * ```
                     *
                     * This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun success(success: JsonValue) = apply { this.success = success }

                    /** Footer of the page in markdown */
                    fun footer(footer: String?) = footer(JsonField.ofNullable(footer))

                    /** Alias for calling [Builder.footer] with `footer.orElse(null)`. */
                    fun footer(footer: Optional<String>) = footer(footer.getOrNull())

                    /**
                     * Sets [Builder.footer] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.footer] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun footer(footer: JsonField<String>) = apply { this.footer = footer }

                    /** Header of the page in markdown */
                    fun header(header: String?) = header(JsonField.ofNullable(header))

                    /** Alias for calling [Builder.header] with `header.orElse(null)`. */
                    fun header(header: Optional<String>) = header(header.getOrNull())

                    /**
                     * Sets [Builder.header] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.header] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun header(header: JsonField<String>) = apply { this.header = header }

                    /** Printed line numbers linked to final page markdown */
                    fun lineNumbers(lineNumbers: List<LineNumber>?) =
                        lineNumbers(JsonField.ofNullable(lineNumbers))

                    /** Alias for calling [Builder.lineNumbers] with `lineNumbers.orElse(null)`. */
                    fun lineNumbers(lineNumbers: Optional<List<LineNumber>>) =
                        lineNumbers(lineNumbers.getOrNull())

                    /**
                     * Sets [Builder.lineNumbers] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.lineNumbers] with a well-typed
                     * `List<LineNumber>` value instead. This method is primarily for setting the
                     * field to an undocumented or not yet supported value.
                     */
                    fun lineNumbers(lineNumbers: JsonField<List<LineNumber>>) = apply {
                        this.lineNumbers = lineNumbers.map { it.toMutableList() }
                    }

                    /**
                     * Adds a single [LineNumber] to [lineNumbers].
                     *
                     * @throws IllegalStateException if the field was previously set to a non-list.
                     */
                    fun addLineNumber(lineNumber: LineNumber) = apply {
                        lineNumbers =
                            (lineNumbers ?: JsonField.of(mutableListOf())).also {
                                checkKnown("lineNumbers", it).add(lineNumber)
                            }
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
                     * Returns an immutable instance of [MarkdownResultPage].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .markdown()
                     * .pageNumber()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): MarkdownResultPage =
                        MarkdownResultPage(
                            checkRequired("markdown", markdown),
                            checkRequired("pageNumber", pageNumber),
                            success,
                            footer,
                            header,
                            (lineNumbers ?: JsonMissing.of()).map { it.toImmutable() },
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
                 * @throws LlamaCloudInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): MarkdownResultPage = apply {
                    if (validated) {
                        return@apply
                    }

                    markdown()
                    pageNumber()
                    _success().let {
                        if (it != JsonValue.from(true)) {
                            throw LlamaCloudInvalidDataException(
                                "'success' is invalid, received $it"
                            )
                        }
                    }
                    footer()
                    header()
                    lineNumbers().ifPresent { it.forEach { it.validate() } }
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
                    (if (markdown.asKnown().isPresent) 1 else 0) +
                        (if (pageNumber.asKnown().isPresent) 1 else 0) +
                        success.let { if (it == JsonValue.from(true)) 1 else 0 } +
                        (if (footer.asKnown().isPresent) 1 else 0) +
                        (if (header.asKnown().isPresent) 1 else 0) +
                        (lineNumbers.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

                /** Source line number linked to final page markdown. */
                class LineNumber
                @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                private constructor(
                    private val endIndex: JsonField<Long>,
                    private val lineNumber: JsonField<String>,
                    private val startIndex: JsonField<Long>,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("end_index")
                        @ExcludeMissing
                        endIndex: JsonField<Long> = JsonMissing.of(),
                        @JsonProperty("line_number")
                        @ExcludeMissing
                        lineNumber: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("start_index")
                        @ExcludeMissing
                        startIndex: JsonField<Long> = JsonMissing.of(),
                    ) : this(endIndex, lineNumber, startIndex, mutableMapOf())

                    /**
                     * Zero-based exclusive UTF-16 code-unit offset in final page markdown
                     *
                     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun endIndex(): Long = endIndex.getRequired("end_index")

                    /**
                     * Printed source line number
                     *
                     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun lineNumber(): String = lineNumber.getRequired("line_number")

                    /**
                     * Zero-based inclusive UTF-16 code-unit offset in final page markdown
                     *
                     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun startIndex(): Long = startIndex.getRequired("start_index")

                    /**
                     * Returns the raw JSON value of [endIndex].
                     *
                     * Unlike [endIndex], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("end_index")
                    @ExcludeMissing
                    fun _endIndex(): JsonField<Long> = endIndex

                    /**
                     * Returns the raw JSON value of [lineNumber].
                     *
                     * Unlike [lineNumber], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("line_number")
                    @ExcludeMissing
                    fun _lineNumber(): JsonField<String> = lineNumber

                    /**
                     * Returns the raw JSON value of [startIndex].
                     *
                     * Unlike [startIndex], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("start_index")
                    @ExcludeMissing
                    fun _startIndex(): JsonField<Long> = startIndex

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
                         * Returns a mutable builder for constructing an instance of [LineNumber].
                         *
                         * The following fields are required:
                         * ```java
                         * .endIndex()
                         * .lineNumber()
                         * .startIndex()
                         * ```
                         */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [LineNumber]. */
                    class Builder internal constructor() {

                        private var endIndex: JsonField<Long>? = null
                        private var lineNumber: JsonField<String>? = null
                        private var startIndex: JsonField<Long>? = null
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(lineNumber: LineNumber) = apply {
                            endIndex = lineNumber.endIndex
                            this.lineNumber = lineNumber.lineNumber
                            startIndex = lineNumber.startIndex
                            additionalProperties = lineNumber.additionalProperties.toMutableMap()
                        }

                        /** Zero-based exclusive UTF-16 code-unit offset in final page markdown */
                        fun endIndex(endIndex: Long) = endIndex(JsonField.of(endIndex))

                        /**
                         * Sets [Builder.endIndex] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.endIndex] with a well-typed [Long] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun endIndex(endIndex: JsonField<Long>) = apply { this.endIndex = endIndex }

                        /** Printed source line number */
                        fun lineNumber(lineNumber: String) = lineNumber(JsonField.of(lineNumber))

                        /**
                         * Sets [Builder.lineNumber] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.lineNumber] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun lineNumber(lineNumber: JsonField<String>) = apply {
                            this.lineNumber = lineNumber
                        }

                        /** Zero-based inclusive UTF-16 code-unit offset in final page markdown */
                        fun startIndex(startIndex: Long) = startIndex(JsonField.of(startIndex))

                        /**
                         * Sets [Builder.startIndex] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.startIndex] with a well-typed [Long]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun startIndex(startIndex: JsonField<Long>) = apply {
                            this.startIndex = startIndex
                        }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply { this.additionalProperties.putAll(additionalProperties) }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [LineNumber].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         *
                         * The following fields are required:
                         * ```java
                         * .endIndex()
                         * .lineNumber()
                         * .startIndex()
                         * ```
                         *
                         * @throws IllegalStateException if any required field is unset.
                         */
                        fun build(): LineNumber =
                            LineNumber(
                                checkRequired("endIndex", endIndex),
                                checkRequired("lineNumber", lineNumber),
                                checkRequired("startIndex", startIndex),
                                additionalProperties.toMutableMap(),
                            )
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LlamaCloudInvalidDataException if any value type in this object
                     *   doesn't match its expected type.
                     */
                    fun validate(): LineNumber = apply {
                        if (validated) {
                            return@apply
                        }

                        endIndex()
                        lineNumber()
                        startIndex()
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
                        (if (endIndex.asKnown().isPresent) 1 else 0) +
                            (if (lineNumber.asKnown().isPresent) 1 else 0) +
                            (if (startIndex.asKnown().isPresent) 1 else 0)

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is LineNumber &&
                            endIndex == other.endIndex &&
                            lineNumber == other.lineNumber &&
                            startIndex == other.startIndex &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(endIndex, lineNumber, startIndex, additionalProperties)
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "LineNumber{endIndex=$endIndex, lineNumber=$lineNumber, startIndex=$startIndex, additionalProperties=$additionalProperties}"
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is MarkdownResultPage &&
                        markdown == other.markdown &&
                        pageNumber == other.pageNumber &&
                        success == other.success &&
                        footer == other.footer &&
                        header == other.header &&
                        lineNumbers == other.lineNumbers &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(
                        markdown,
                        pageNumber,
                        success,
                        footer,
                        header,
                        lineNumbers,
                        additionalProperties,
                    )
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "MarkdownResultPage{markdown=$markdown, pageNumber=$pageNumber, success=$success, footer=$footer, header=$header, lineNumbers=$lineNumbers, additionalProperties=$additionalProperties}"
            }

            class FailedMarkdownPage
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val error: JsonField<String>,
                private val pageNumber: JsonField<Long>,
                private val success: JsonValue,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("error")
                    @ExcludeMissing
                    error: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("page_number")
                    @ExcludeMissing
                    pageNumber: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("success") @ExcludeMissing success: JsonValue = JsonMissing.of(),
                ) : this(error, pageNumber, success, mutableMapOf())

                /**
                 * Error message describing the failure
                 *
                 * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type
                 *   or is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun error(): String = error.getRequired("error")

                /**
                 * Page number of the document
                 *
                 * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type
                 *   or is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun pageNumber(): Long = pageNumber.getRequired("page_number")

                /**
                 * Failure indicator
                 *
                 * Expected to always return the following:
                 * ```java
                 * JsonValue.from(false)
                 * ```
                 *
                 * However, this method can be useful for debugging and logging (e.g. if the server
                 * responded with an unexpected value).
                 */
                @JsonProperty("success") @ExcludeMissing fun _success(): JsonValue = success

                /**
                 * Returns the raw JSON value of [error].
                 *
                 * Unlike [error], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("error") @ExcludeMissing fun _error(): JsonField<String> = error

                /**
                 * Returns the raw JSON value of [pageNumber].
                 *
                 * Unlike [pageNumber], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("page_number")
                @ExcludeMissing
                fun _pageNumber(): JsonField<Long> = pageNumber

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
                     * Returns a mutable builder for constructing an instance of
                     * [FailedMarkdownPage].
                     *
                     * The following fields are required:
                     * ```java
                     * .error()
                     * .pageNumber()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [FailedMarkdownPage]. */
                class Builder internal constructor() {

                    private var error: JsonField<String>? = null
                    private var pageNumber: JsonField<Long>? = null
                    private var success: JsonValue = JsonValue.from(false)
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(failedMarkdownPage: FailedMarkdownPage) = apply {
                        error = failedMarkdownPage.error
                        pageNumber = failedMarkdownPage.pageNumber
                        success = failedMarkdownPage.success
                        additionalProperties =
                            failedMarkdownPage.additionalProperties.toMutableMap()
                    }

                    /** Error message describing the failure */
                    fun error(error: String) = error(JsonField.of(error))

                    /**
                     * Sets [Builder.error] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.error] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun error(error: JsonField<String>) = apply { this.error = error }

                    /** Page number of the document */
                    fun pageNumber(pageNumber: Long) = pageNumber(JsonField.of(pageNumber))

                    /**
                     * Sets [Builder.pageNumber] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.pageNumber] with a well-typed [Long] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun pageNumber(pageNumber: JsonField<Long>) = apply {
                        this.pageNumber = pageNumber
                    }

                    /**
                     * Sets the field to an arbitrary JSON value.
                     *
                     * It is usually unnecessary to call this method because the field defaults to
                     * the following:
                     * ```java
                     * JsonValue.from(false)
                     * ```
                     *
                     * This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun success(success: JsonValue) = apply { this.success = success }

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
                     * Returns an immutable instance of [FailedMarkdownPage].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .error()
                     * .pageNumber()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): FailedMarkdownPage =
                        FailedMarkdownPage(
                            checkRequired("error", error),
                            checkRequired("pageNumber", pageNumber),
                            success,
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
                 * @throws LlamaCloudInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): FailedMarkdownPage = apply {
                    if (validated) {
                        return@apply
                    }

                    error()
                    pageNumber()
                    _success().let {
                        if (it != JsonValue.from(false)) {
                            throw LlamaCloudInvalidDataException(
                                "'success' is invalid, received $it"
                            )
                        }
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
                    (if (error.asKnown().isPresent) 1 else 0) +
                        (if (pageNumber.asKnown().isPresent) 1 else 0) +
                        success.let { if (it == JsonValue.from(false)) 1 else 0 }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is FailedMarkdownPage &&
                        error == other.error &&
                        pageNumber == other.pageNumber &&
                        success == other.success &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(error, pageNumber, success, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "FailedMarkdownPage{error=$error, pageNumber=$pageNumber, success=$success, additionalProperties=$additionalProperties}"
            }
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Markdown &&
                pages == other.pages &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(pages, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Markdown{pages=$pages, additionalProperties=$additionalProperties}"
    }

    /** Result containing metadata (page level and general) for the parsed document. */
    class Metadata
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val pages: JsonField<List<Page>>,
        private val document: JsonField<Document>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("pages") @ExcludeMissing pages: JsonField<List<Page>> = JsonMissing.of(),
            @JsonProperty("document")
            @ExcludeMissing
            document: JsonField<Document> = JsonMissing.of(),
        ) : this(pages, document, mutableMapOf())

        /**
         * List of page metadata entries
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun pages(): List<Page> = pages.getRequired("pages")

        /**
         * Document-level metadata information.
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun document(): Optional<Document> = document.getOptional("document")

        /**
         * Returns the raw JSON value of [pages].
         *
         * Unlike [pages], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("pages") @ExcludeMissing fun _pages(): JsonField<List<Page>> = pages

        /**
         * Returns the raw JSON value of [document].
         *
         * Unlike [document], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("document") @ExcludeMissing fun _document(): JsonField<Document> = document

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
             * Returns a mutable builder for constructing an instance of [Metadata].
             *
             * The following fields are required:
             * ```java
             * .pages()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Metadata]. */
        class Builder internal constructor() {

            private var pages: JsonField<MutableList<Page>>? = null
            private var document: JsonField<Document> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(metadata: Metadata) = apply {
                pages = metadata.pages.map { it.toMutableList() }
                document = metadata.document
                additionalProperties = metadata.additionalProperties.toMutableMap()
            }

            /** List of page metadata entries */
            fun pages(pages: List<Page>) = pages(JsonField.of(pages))

            /**
             * Sets [Builder.pages] to an arbitrary JSON value.
             *
             * You should usually call [Builder.pages] with a well-typed `List<Page>` value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun pages(pages: JsonField<List<Page>>) = apply {
                this.pages = pages.map { it.toMutableList() }
            }

            /**
             * Adds a single [Page] to [pages].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addPage(page: Page) = apply {
                pages =
                    (pages ?: JsonField.of(mutableListOf())).also {
                        checkKnown("pages", it).add(page)
                    }
            }

            /** Document-level metadata information. */
            fun document(document: Document?) = document(JsonField.ofNullable(document))

            /** Alias for calling [Builder.document] with `document.orElse(null)`. */
            fun document(document: Optional<Document>) = document(document.getOrNull())

            /**
             * Sets [Builder.document] to an arbitrary JSON value.
             *
             * You should usually call [Builder.document] with a well-typed [Document] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun document(document: JsonField<Document>) = apply { this.document = document }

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
             * Returns an immutable instance of [Metadata].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .pages()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Metadata =
                Metadata(
                    checkRequired("pages", pages).map { it.toImmutable() },
                    document,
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
        fun validate(): Metadata = apply {
            if (validated) {
                return@apply
            }

            pages().forEach { it.validate() }
            document().ifPresent { it.validate() }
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
            (pages.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (document.asKnown().getOrNull()?.validity() ?: 0)

        /** Page-level metadata including confidence scores and presentation-specific data. */
        class Page
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val pageNumber: JsonField<Long>,
            private val confidence: JsonField<Double>,
            private val costOptimized: JsonField<Boolean>,
            private val originalOrientationAngle: JsonField<Long>,
            private val printedPageNumber: JsonField<String>,
            private val slideSectionName: JsonField<String>,
            private val speakerNotes: JsonField<String>,
            private val triggeredAutoMode: JsonField<Boolean>,
            private val watermark: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("page_number")
                @ExcludeMissing
                pageNumber: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("confidence")
                @ExcludeMissing
                confidence: JsonField<Double> = JsonMissing.of(),
                @JsonProperty("cost_optimized")
                @ExcludeMissing
                costOptimized: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("original_orientation_angle")
                @ExcludeMissing
                originalOrientationAngle: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("printed_page_number")
                @ExcludeMissing
                printedPageNumber: JsonField<String> = JsonMissing.of(),
                @JsonProperty("slide_section_name")
                @ExcludeMissing
                slideSectionName: JsonField<String> = JsonMissing.of(),
                @JsonProperty("speaker_notes")
                @ExcludeMissing
                speakerNotes: JsonField<String> = JsonMissing.of(),
                @JsonProperty("triggered_auto_mode")
                @ExcludeMissing
                triggeredAutoMode: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("watermark")
                @ExcludeMissing
                watermark: JsonField<String> = JsonMissing.of(),
            ) : this(
                pageNumber,
                confidence,
                costOptimized,
                originalOrientationAngle,
                printedPageNumber,
                slideSectionName,
                speakerNotes,
                triggeredAutoMode,
                watermark,
                mutableMapOf(),
            )

            /**
             * Page number of the document
             *
             * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun pageNumber(): Long = pageNumber.getRequired("page_number")

            /**
             * Confidence score for the page parsing (0-1)
             *
             * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun confidence(): Optional<Double> = confidence.getOptional("confidence")

            /**
             * Whether cost-optimized parsing was used for the page
             *
             * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun costOptimized(): Optional<Boolean> = costOptimized.getOptional("cost_optimized")

            /**
             * Original orientation angle of the page in degrees
             *
             * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun originalOrientationAngle(): Optional<Long> =
                originalOrientationAngle.getOptional("original_orientation_angle")

            /**
             * Printed page number as it appears in the document
             *
             * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun printedPageNumber(): Optional<String> =
                printedPageNumber.getOptional("printed_page_number")

            /**
             * Section name from presentation slides
             *
             * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun slideSectionName(): Optional<String> =
                slideSectionName.getOptional("slide_section_name")

            /**
             * Speaker notes from presentation slides
             *
             * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun speakerNotes(): Optional<String> = speakerNotes.getOptional("speaker_notes")

            /**
             * Whether auto mode was triggered for the page
             *
             * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun triggeredAutoMode(): Optional<Boolean> =
                triggeredAutoMode.getOptional("triggered_auto_mode")

            /**
             * Watermark text detected on the page (e.g., 'CONFIDENTIAL'). Only reported on version
             * 2026-09-28 or later of the cost_effective, agentic, and agentic_plus tiers
             *
             * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun watermark(): Optional<String> = watermark.getOptional("watermark")

            /**
             * Returns the raw JSON value of [pageNumber].
             *
             * Unlike [pageNumber], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("page_number")
            @ExcludeMissing
            fun _pageNumber(): JsonField<Long> = pageNumber

            /**
             * Returns the raw JSON value of [confidence].
             *
             * Unlike [confidence], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("confidence")
            @ExcludeMissing
            fun _confidence(): JsonField<Double> = confidence

            /**
             * Returns the raw JSON value of [costOptimized].
             *
             * Unlike [costOptimized], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("cost_optimized")
            @ExcludeMissing
            fun _costOptimized(): JsonField<Boolean> = costOptimized

            /**
             * Returns the raw JSON value of [originalOrientationAngle].
             *
             * Unlike [originalOrientationAngle], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("original_orientation_angle")
            @ExcludeMissing
            fun _originalOrientationAngle(): JsonField<Long> = originalOrientationAngle

            /**
             * Returns the raw JSON value of [printedPageNumber].
             *
             * Unlike [printedPageNumber], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("printed_page_number")
            @ExcludeMissing
            fun _printedPageNumber(): JsonField<String> = printedPageNumber

            /**
             * Returns the raw JSON value of [slideSectionName].
             *
             * Unlike [slideSectionName], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("slide_section_name")
            @ExcludeMissing
            fun _slideSectionName(): JsonField<String> = slideSectionName

            /**
             * Returns the raw JSON value of [speakerNotes].
             *
             * Unlike [speakerNotes], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("speaker_notes")
            @ExcludeMissing
            fun _speakerNotes(): JsonField<String> = speakerNotes

            /**
             * Returns the raw JSON value of [triggeredAutoMode].
             *
             * Unlike [triggeredAutoMode], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("triggered_auto_mode")
            @ExcludeMissing
            fun _triggeredAutoMode(): JsonField<Boolean> = triggeredAutoMode

            /**
             * Returns the raw JSON value of [watermark].
             *
             * Unlike [watermark], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("watermark")
            @ExcludeMissing
            fun _watermark(): JsonField<String> = watermark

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
                 * Returns a mutable builder for constructing an instance of [Page].
                 *
                 * The following fields are required:
                 * ```java
                 * .pageNumber()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Page]. */
            class Builder internal constructor() {

                private var pageNumber: JsonField<Long>? = null
                private var confidence: JsonField<Double> = JsonMissing.of()
                private var costOptimized: JsonField<Boolean> = JsonMissing.of()
                private var originalOrientationAngle: JsonField<Long> = JsonMissing.of()
                private var printedPageNumber: JsonField<String> = JsonMissing.of()
                private var slideSectionName: JsonField<String> = JsonMissing.of()
                private var speakerNotes: JsonField<String> = JsonMissing.of()
                private var triggeredAutoMode: JsonField<Boolean> = JsonMissing.of()
                private var watermark: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(page: Page) = apply {
                    pageNumber = page.pageNumber
                    confidence = page.confidence
                    costOptimized = page.costOptimized
                    originalOrientationAngle = page.originalOrientationAngle
                    printedPageNumber = page.printedPageNumber
                    slideSectionName = page.slideSectionName
                    speakerNotes = page.speakerNotes
                    triggeredAutoMode = page.triggeredAutoMode
                    watermark = page.watermark
                    additionalProperties = page.additionalProperties.toMutableMap()
                }

                /** Page number of the document */
                fun pageNumber(pageNumber: Long) = pageNumber(JsonField.of(pageNumber))

                /**
                 * Sets [Builder.pageNumber] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.pageNumber] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun pageNumber(pageNumber: JsonField<Long>) = apply { this.pageNumber = pageNumber }

                /** Confidence score for the page parsing (0-1) */
                fun confidence(confidence: Double?) = confidence(JsonField.ofNullable(confidence))

                /**
                 * Alias for [Builder.confidence].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun confidence(confidence: Double) = confidence(confidence as Double?)

                /** Alias for calling [Builder.confidence] with `confidence.orElse(null)`. */
                fun confidence(confidence: Optional<Double>) = confidence(confidence.getOrNull())

                /**
                 * Sets [Builder.confidence] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.confidence] with a well-typed [Double] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun confidence(confidence: JsonField<Double>) = apply {
                    this.confidence = confidence
                }

                /** Whether cost-optimized parsing was used for the page */
                fun costOptimized(costOptimized: Boolean?) =
                    costOptimized(JsonField.ofNullable(costOptimized))

                /**
                 * Alias for [Builder.costOptimized].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun costOptimized(costOptimized: Boolean) = costOptimized(costOptimized as Boolean?)

                /** Alias for calling [Builder.costOptimized] with `costOptimized.orElse(null)`. */
                fun costOptimized(costOptimized: Optional<Boolean>) =
                    costOptimized(costOptimized.getOrNull())

                /**
                 * Sets [Builder.costOptimized] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.costOptimized] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun costOptimized(costOptimized: JsonField<Boolean>) = apply {
                    this.costOptimized = costOptimized
                }

                /** Original orientation angle of the page in degrees */
                fun originalOrientationAngle(originalOrientationAngle: Long?) =
                    originalOrientationAngle(JsonField.ofNullable(originalOrientationAngle))

                /**
                 * Alias for [Builder.originalOrientationAngle].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun originalOrientationAngle(originalOrientationAngle: Long) =
                    originalOrientationAngle(originalOrientationAngle as Long?)

                /**
                 * Alias for calling [Builder.originalOrientationAngle] with
                 * `originalOrientationAngle.orElse(null)`.
                 */
                fun originalOrientationAngle(originalOrientationAngle: Optional<Long>) =
                    originalOrientationAngle(originalOrientationAngle.getOrNull())

                /**
                 * Sets [Builder.originalOrientationAngle] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.originalOrientationAngle] with a well-typed
                 * [Long] value instead. This method is primarily for setting the field to an
                 * undocumented or not yet supported value.
                 */
                fun originalOrientationAngle(originalOrientationAngle: JsonField<Long>) = apply {
                    this.originalOrientationAngle = originalOrientationAngle
                }

                /** Printed page number as it appears in the document */
                fun printedPageNumber(printedPageNumber: String?) =
                    printedPageNumber(JsonField.ofNullable(printedPageNumber))

                /**
                 * Alias for calling [Builder.printedPageNumber] with
                 * `printedPageNumber.orElse(null)`.
                 */
                fun printedPageNumber(printedPageNumber: Optional<String>) =
                    printedPageNumber(printedPageNumber.getOrNull())

                /**
                 * Sets [Builder.printedPageNumber] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.printedPageNumber] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun printedPageNumber(printedPageNumber: JsonField<String>) = apply {
                    this.printedPageNumber = printedPageNumber
                }

                /** Section name from presentation slides */
                fun slideSectionName(slideSectionName: String?) =
                    slideSectionName(JsonField.ofNullable(slideSectionName))

                /**
                 * Alias for calling [Builder.slideSectionName] with
                 * `slideSectionName.orElse(null)`.
                 */
                fun slideSectionName(slideSectionName: Optional<String>) =
                    slideSectionName(slideSectionName.getOrNull())

                /**
                 * Sets [Builder.slideSectionName] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.slideSectionName] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun slideSectionName(slideSectionName: JsonField<String>) = apply {
                    this.slideSectionName = slideSectionName
                }

                /** Speaker notes from presentation slides */
                fun speakerNotes(speakerNotes: String?) =
                    speakerNotes(JsonField.ofNullable(speakerNotes))

                /** Alias for calling [Builder.speakerNotes] with `speakerNotes.orElse(null)`. */
                fun speakerNotes(speakerNotes: Optional<String>) =
                    speakerNotes(speakerNotes.getOrNull())

                /**
                 * Sets [Builder.speakerNotes] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.speakerNotes] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun speakerNotes(speakerNotes: JsonField<String>) = apply {
                    this.speakerNotes = speakerNotes
                }

                /** Whether auto mode was triggered for the page */
                fun triggeredAutoMode(triggeredAutoMode: Boolean?) =
                    triggeredAutoMode(JsonField.ofNullable(triggeredAutoMode))

                /**
                 * Alias for [Builder.triggeredAutoMode].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun triggeredAutoMode(triggeredAutoMode: Boolean) =
                    triggeredAutoMode(triggeredAutoMode as Boolean?)

                /**
                 * Alias for calling [Builder.triggeredAutoMode] with
                 * `triggeredAutoMode.orElse(null)`.
                 */
                fun triggeredAutoMode(triggeredAutoMode: Optional<Boolean>) =
                    triggeredAutoMode(triggeredAutoMode.getOrNull())

                /**
                 * Sets [Builder.triggeredAutoMode] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.triggeredAutoMode] with a well-typed [Boolean]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun triggeredAutoMode(triggeredAutoMode: JsonField<Boolean>) = apply {
                    this.triggeredAutoMode = triggeredAutoMode
                }

                /**
                 * Watermark text detected on the page (e.g., 'CONFIDENTIAL'). Only reported on
                 * version 2026-09-28 or later of the cost_effective, agentic, and agentic_plus
                 * tiers
                 */
                fun watermark(watermark: String?) = watermark(JsonField.ofNullable(watermark))

                /** Alias for calling [Builder.watermark] with `watermark.orElse(null)`. */
                fun watermark(watermark: Optional<String>) = watermark(watermark.getOrNull())

                /**
                 * Sets [Builder.watermark] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.watermark] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun watermark(watermark: JsonField<String>) = apply { this.watermark = watermark }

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
                 * Returns an immutable instance of [Page].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .pageNumber()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Page =
                    Page(
                        checkRequired("pageNumber", pageNumber),
                        confidence,
                        costOptimized,
                        originalOrientationAngle,
                        printedPageNumber,
                        slideSectionName,
                        speakerNotes,
                        triggeredAutoMode,
                        watermark,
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
            fun validate(): Page = apply {
                if (validated) {
                    return@apply
                }

                pageNumber()
                confidence()
                costOptimized()
                originalOrientationAngle()
                printedPageNumber()
                slideSectionName()
                speakerNotes()
                triggeredAutoMode()
                watermark()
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
                (if (pageNumber.asKnown().isPresent) 1 else 0) +
                    (if (confidence.asKnown().isPresent) 1 else 0) +
                    (if (costOptimized.asKnown().isPresent) 1 else 0) +
                    (if (originalOrientationAngle.asKnown().isPresent) 1 else 0) +
                    (if (printedPageNumber.asKnown().isPresent) 1 else 0) +
                    (if (slideSectionName.asKnown().isPresent) 1 else 0) +
                    (if (speakerNotes.asKnown().isPresent) 1 else 0) +
                    (if (triggeredAutoMode.asKnown().isPresent) 1 else 0) +
                    (if (watermark.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Page &&
                    pageNumber == other.pageNumber &&
                    confidence == other.confidence &&
                    costOptimized == other.costOptimized &&
                    originalOrientationAngle == other.originalOrientationAngle &&
                    printedPageNumber == other.printedPageNumber &&
                    slideSectionName == other.slideSectionName &&
                    speakerNotes == other.speakerNotes &&
                    triggeredAutoMode == other.triggeredAutoMode &&
                    watermark == other.watermark &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    pageNumber,
                    confidence,
                    costOptimized,
                    originalOrientationAngle,
                    printedPageNumber,
                    slideSectionName,
                    speakerNotes,
                    triggeredAutoMode,
                    watermark,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Page{pageNumber=$pageNumber, confidence=$confidence, costOptimized=$costOptimized, originalOrientationAngle=$originalOrientationAngle, printedPageNumber=$printedPageNumber, slideSectionName=$slideSectionName, speakerNotes=$speakerNotes, triggeredAutoMode=$triggeredAutoMode, watermark=$watermark, additionalProperties=$additionalProperties}"
        }

        /** Document-level metadata information. */
        class Document
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val confidence: JsonField<Double>,
            private val confidenceBreakdown: JsonField<ConfidenceBreakdown>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("confidence")
                @ExcludeMissing
                confidence: JsonField<Double> = JsonMissing.of(),
                @JsonProperty("confidence_breakdown")
                @ExcludeMissing
                confidenceBreakdown: JsonField<ConfidenceBreakdown> = JsonMissing.of(),
            ) : this(confidence, confidenceBreakdown, mutableMapOf())

            /**
             * Mean confidence score across pages scored by the high-effort confidence judge (0-1)
             *
             * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun confidence(): Optional<Double> = confidence.getOptional("confidence")

            /**
             * Coverage and worst-page details for document confidence.
             *
             * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun confidenceBreakdown(): Optional<ConfidenceBreakdown> =
                confidenceBreakdown.getOptional("confidence_breakdown")

            /**
             * Returns the raw JSON value of [confidence].
             *
             * Unlike [confidence], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("confidence")
            @ExcludeMissing
            fun _confidence(): JsonField<Double> = confidence

            /**
             * Returns the raw JSON value of [confidenceBreakdown].
             *
             * Unlike [confidenceBreakdown], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("confidence_breakdown")
            @ExcludeMissing
            fun _confidenceBreakdown(): JsonField<ConfidenceBreakdown> = confidenceBreakdown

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

                /** Returns a mutable builder for constructing an instance of [Document]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Document]. */
            class Builder internal constructor() {

                private var confidence: JsonField<Double> = JsonMissing.of()
                private var confidenceBreakdown: JsonField<ConfidenceBreakdown> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(document: Document) = apply {
                    confidence = document.confidence
                    confidenceBreakdown = document.confidenceBreakdown
                    additionalProperties = document.additionalProperties.toMutableMap()
                }

                /**
                 * Mean confidence score across pages scored by the high-effort confidence judge
                 * (0-1)
                 */
                fun confidence(confidence: Double?) = confidence(JsonField.ofNullable(confidence))

                /**
                 * Alias for [Builder.confidence].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun confidence(confidence: Double) = confidence(confidence as Double?)

                /** Alias for calling [Builder.confidence] with `confidence.orElse(null)`. */
                fun confidence(confidence: Optional<Double>) = confidence(confidence.getOrNull())

                /**
                 * Sets [Builder.confidence] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.confidence] with a well-typed [Double] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun confidence(confidence: JsonField<Double>) = apply {
                    this.confidence = confidence
                }

                /** Coverage and worst-page details for document confidence. */
                fun confidenceBreakdown(confidenceBreakdown: ConfidenceBreakdown?) =
                    confidenceBreakdown(JsonField.ofNullable(confidenceBreakdown))

                /**
                 * Alias for calling [Builder.confidenceBreakdown] with
                 * `confidenceBreakdown.orElse(null)`.
                 */
                fun confidenceBreakdown(confidenceBreakdown: Optional<ConfidenceBreakdown>) =
                    confidenceBreakdown(confidenceBreakdown.getOrNull())

                /**
                 * Sets [Builder.confidenceBreakdown] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.confidenceBreakdown] with a well-typed
                 * [ConfidenceBreakdown] value instead. This method is primarily for setting the
                 * field to an undocumented or not yet supported value.
                 */
                fun confidenceBreakdown(confidenceBreakdown: JsonField<ConfidenceBreakdown>) =
                    apply {
                        this.confidenceBreakdown = confidenceBreakdown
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
                 * Returns an immutable instance of [Document].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Document =
                    Document(confidence, confidenceBreakdown, additionalProperties.toMutableMap())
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
            fun validate(): Document = apply {
                if (validated) {
                    return@apply
                }

                confidence()
                confidenceBreakdown().ifPresent { it.validate() }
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
                (if (confidence.asKnown().isPresent) 1 else 0) +
                    (confidenceBreakdown.asKnown().getOrNull()?.validity() ?: 0)

            /** Coverage and worst-page details for document confidence. */
            class ConfidenceBreakdown
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val minPageScore: JsonField<Double>,
                private val scoredPages: JsonField<Long>,
                private val totalPages: JsonField<Long>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("min_page_score")
                    @ExcludeMissing
                    minPageScore: JsonField<Double> = JsonMissing.of(),
                    @JsonProperty("scored_pages")
                    @ExcludeMissing
                    scoredPages: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("total_pages")
                    @ExcludeMissing
                    totalPages: JsonField<Long> = JsonMissing.of(),
                ) : this(minPageScore, scoredPages, totalPages, mutableMapOf())

                /**
                 * Lowest confidence score among pages scored by the high-effort confidence judge
                 *
                 * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type
                 *   or is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun minPageScore(): Double = minPageScore.getRequired("min_page_score")

                /**
                 * Number of pages successfully scored by the high-effort confidence judge
                 *
                 * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type
                 *   or is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun scoredPages(): Long = scoredPages.getRequired("scored_pages")

                /**
                 * Total number of pages in the parsed document
                 *
                 * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type
                 *   or is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun totalPages(): Long = totalPages.getRequired("total_pages")

                /**
                 * Returns the raw JSON value of [minPageScore].
                 *
                 * Unlike [minPageScore], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("min_page_score")
                @ExcludeMissing
                fun _minPageScore(): JsonField<Double> = minPageScore

                /**
                 * Returns the raw JSON value of [scoredPages].
                 *
                 * Unlike [scoredPages], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("scored_pages")
                @ExcludeMissing
                fun _scoredPages(): JsonField<Long> = scoredPages

                /**
                 * Returns the raw JSON value of [totalPages].
                 *
                 * Unlike [totalPages], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("total_pages")
                @ExcludeMissing
                fun _totalPages(): JsonField<Long> = totalPages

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
                     * Returns a mutable builder for constructing an instance of
                     * [ConfidenceBreakdown].
                     *
                     * The following fields are required:
                     * ```java
                     * .minPageScore()
                     * .scoredPages()
                     * .totalPages()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [ConfidenceBreakdown]. */
                class Builder internal constructor() {

                    private var minPageScore: JsonField<Double>? = null
                    private var scoredPages: JsonField<Long>? = null
                    private var totalPages: JsonField<Long>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(confidenceBreakdown: ConfidenceBreakdown) = apply {
                        minPageScore = confidenceBreakdown.minPageScore
                        scoredPages = confidenceBreakdown.scoredPages
                        totalPages = confidenceBreakdown.totalPages
                        additionalProperties =
                            confidenceBreakdown.additionalProperties.toMutableMap()
                    }

                    /**
                     * Lowest confidence score among pages scored by the high-effort confidence
                     * judge
                     */
                    fun minPageScore(minPageScore: Double) =
                        minPageScore(JsonField.of(minPageScore))

                    /**
                     * Sets [Builder.minPageScore] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.minPageScore] with a well-typed [Double]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun minPageScore(minPageScore: JsonField<Double>) = apply {
                        this.minPageScore = minPageScore
                    }

                    /** Number of pages successfully scored by the high-effort confidence judge */
                    fun scoredPages(scoredPages: Long) = scoredPages(JsonField.of(scoredPages))

                    /**
                     * Sets [Builder.scoredPages] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.scoredPages] with a well-typed [Long] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun scoredPages(scoredPages: JsonField<Long>) = apply {
                        this.scoredPages = scoredPages
                    }

                    /** Total number of pages in the parsed document */
                    fun totalPages(totalPages: Long) = totalPages(JsonField.of(totalPages))

                    /**
                     * Sets [Builder.totalPages] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.totalPages] with a well-typed [Long] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun totalPages(totalPages: JsonField<Long>) = apply {
                        this.totalPages = totalPages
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
                     * Returns an immutable instance of [ConfidenceBreakdown].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .minPageScore()
                     * .scoredPages()
                     * .totalPages()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): ConfidenceBreakdown =
                        ConfidenceBreakdown(
                            checkRequired("minPageScore", minPageScore),
                            checkRequired("scoredPages", scoredPages),
                            checkRequired("totalPages", totalPages),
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
                 * @throws LlamaCloudInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): ConfidenceBreakdown = apply {
                    if (validated) {
                        return@apply
                    }

                    minPageScore()
                    scoredPages()
                    totalPages()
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
                    (if (minPageScore.asKnown().isPresent) 1 else 0) +
                        (if (scoredPages.asKnown().isPresent) 1 else 0) +
                        (if (totalPages.asKnown().isPresent) 1 else 0)

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is ConfidenceBreakdown &&
                        minPageScore == other.minPageScore &&
                        scoredPages == other.scoredPages &&
                        totalPages == other.totalPages &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(minPageScore, scoredPages, totalPages, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "ConfidenceBreakdown{minPageScore=$minPageScore, scoredPages=$scoredPages, totalPages=$totalPages, additionalProperties=$additionalProperties}"
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Document &&
                    confidence == other.confidence &&
                    confidenceBreakdown == other.confidenceBreakdown &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(confidence, confidenceBreakdown, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Document{confidence=$confidence, confidenceBreakdown=$confidenceBreakdown, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Metadata &&
                pages == other.pages &&
                document == other.document &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(pages, document, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Metadata{pages=$pages, document=$document, additionalProperties=$additionalProperties}"
    }

    class RawParameters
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

            /** Returns a mutable builder for constructing an instance of [RawParameters]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [RawParameters]. */
        class Builder internal constructor() {

            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(rawParameters: RawParameters) = apply {
                additionalProperties = rawParameters.additionalProperties.toMutableMap()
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
             * Returns an immutable instance of [RawParameters].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): RawParameters = RawParameters(additionalProperties.toImmutable())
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
        fun validate(): RawParameters = apply {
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

            return other is RawParameters && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "RawParameters{additionalProperties=$additionalProperties}"
    }

    /** Metadata including size, existence, and presigned URLs for result files */
    class ResultContentMetadata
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

            /**
             * Returns a mutable builder for constructing an instance of [ResultContentMetadata].
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [ResultContentMetadata]. */
        class Builder internal constructor() {

            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(resultContentMetadata: ResultContentMetadata) = apply {
                additionalProperties = resultContentMetadata.additionalProperties.toMutableMap()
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
             * Returns an immutable instance of [ResultContentMetadata].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): ResultContentMetadata =
                ResultContentMetadata(additionalProperties.toImmutable())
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
        fun validate(): ResultContentMetadata = apply {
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

            return other is ResultContentMetadata &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "ResultContentMetadata{additionalProperties=$additionalProperties}"
    }

    /** Plain text result (if requested) */
    class Text
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val pages: JsonField<List<Page>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("pages") @ExcludeMissing pages: JsonField<List<Page>> = JsonMissing.of()
        ) : this(pages, mutableMapOf())

        /**
         * List of text pages
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun pages(): List<Page> = pages.getRequired("pages")

        /**
         * Returns the raw JSON value of [pages].
         *
         * Unlike [pages], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("pages") @ExcludeMissing fun _pages(): JsonField<List<Page>> = pages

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
             * Returns a mutable builder for constructing an instance of [Text].
             *
             * The following fields are required:
             * ```java
             * .pages()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Text]. */
        class Builder internal constructor() {

            private var pages: JsonField<MutableList<Page>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(text: Text) = apply {
                pages = text.pages.map { it.toMutableList() }
                additionalProperties = text.additionalProperties.toMutableMap()
            }

            /** List of text pages */
            fun pages(pages: List<Page>) = pages(JsonField.of(pages))

            /**
             * Sets [Builder.pages] to an arbitrary JSON value.
             *
             * You should usually call [Builder.pages] with a well-typed `List<Page>` value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun pages(pages: JsonField<List<Page>>) = apply {
                this.pages = pages.map { it.toMutableList() }
            }

            /**
             * Adds a single [Page] to [pages].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addPage(page: Page) = apply {
                pages =
                    (pages ?: JsonField.of(mutableListOf())).also {
                        checkKnown("pages", it).add(page)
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
             * Returns an immutable instance of [Text].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .pages()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Text =
                Text(
                    checkRequired("pages", pages).map { it.toImmutable() },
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
        fun validate(): Text = apply {
            if (validated) {
                return@apply
            }

            pages().forEach { it.validate() }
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
            (pages.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

        class Page
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val pageNumber: JsonField<Long>,
            private val text: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("page_number")
                @ExcludeMissing
                pageNumber: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("text") @ExcludeMissing text: JsonField<String> = JsonMissing.of(),
            ) : this(pageNumber, text, mutableMapOf())

            /**
             * Page number of the document
             *
             * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun pageNumber(): Long = pageNumber.getRequired("page_number")

            /**
             * Plain text content of the page
             *
             * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun text(): String = text.getRequired("text")

            /**
             * Returns the raw JSON value of [pageNumber].
             *
             * Unlike [pageNumber], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("page_number")
            @ExcludeMissing
            fun _pageNumber(): JsonField<Long> = pageNumber

            /**
             * Returns the raw JSON value of [text].
             *
             * Unlike [text], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("text") @ExcludeMissing fun _text(): JsonField<String> = text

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
                 * Returns a mutable builder for constructing an instance of [Page].
                 *
                 * The following fields are required:
                 * ```java
                 * .pageNumber()
                 * .text()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Page]. */
            class Builder internal constructor() {

                private var pageNumber: JsonField<Long>? = null
                private var text: JsonField<String>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(page: Page) = apply {
                    pageNumber = page.pageNumber
                    text = page.text
                    additionalProperties = page.additionalProperties.toMutableMap()
                }

                /** Page number of the document */
                fun pageNumber(pageNumber: Long) = pageNumber(JsonField.of(pageNumber))

                /**
                 * Sets [Builder.pageNumber] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.pageNumber] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun pageNumber(pageNumber: JsonField<Long>) = apply { this.pageNumber = pageNumber }

                /** Plain text content of the page */
                fun text(text: String) = text(JsonField.of(text))

                /**
                 * Sets [Builder.text] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.text] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun text(text: JsonField<String>) = apply { this.text = text }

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
                 * Returns an immutable instance of [Page].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .pageNumber()
                 * .text()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Page =
                    Page(
                        checkRequired("pageNumber", pageNumber),
                        checkRequired("text", text),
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
            fun validate(): Page = apply {
                if (validated) {
                    return@apply
                }

                pageNumber()
                text()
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
                (if (pageNumber.asKnown().isPresent) 1 else 0) +
                    (if (text.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Page &&
                    pageNumber == other.pageNumber &&
                    text == other.text &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(pageNumber, text, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Page{pageNumber=$pageNumber, text=$text, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Text &&
                pages == other.pages &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(pages, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Text{pages=$pages, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ParsingGetCompletionResponse &&
            job == other.job &&
            forms == other.forms &&
            imagesContentMetadata == other.imagesContentMetadata &&
            items == other.items &&
            jobMetadata == other.jobMetadata &&
            markdown == other.markdown &&
            markdownFull == other.markdownFull &&
            metadata == other.metadata &&
            rawParameters == other.rawParameters &&
            resultContentMetadata == other.resultContentMetadata &&
            text == other.text &&
            textFull == other.textFull &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            job,
            forms,
            imagesContentMetadata,
            items,
            jobMetadata,
            markdown,
            markdownFull,
            metadata,
            rawParameters,
            resultContentMetadata,
            text,
            textFull,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "ParsingGetCompletionResponse{job=$job, forms=$forms, imagesContentMetadata=$imagesContentMetadata, items=$items, jobMetadata=$jobMetadata, markdown=$markdown, markdownFull=$markdownFull, metadata=$metadata, rawParameters=$rawParameters, resultContentMetadata=$resultContentMetadata, text=$text, textFull=$textFull, additionalProperties=$additionalProperties}"
}
