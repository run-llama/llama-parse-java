// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.models.parsing

import ai.llamaindex.llamacloud.core.Enum
import ai.llamaindex.llamacloud.core.ExcludeMissing
import ai.llamaindex.llamacloud.core.JsonField
import ai.llamaindex.llamacloud.core.JsonMissing
import ai.llamaindex.llamacloud.core.JsonValue
import ai.llamaindex.llamacloud.core.checkRequired
import ai.llamaindex.llamacloud.core.toImmutable
import ai.llamaindex.llamacloud.errors.LlamaCloudInvalidDataException
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** A parse job. */
class ParsingCreateResponse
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
        @JsonProperty("project_id") @ExcludeMissing projectId: JsonField<String> = JsonMissing.of(),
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
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun createdAt(): Optional<OffsetDateTime> = createdAt.getOptional("created_at")

    /**
     * Machine-readable failure reason when status is FAILED; null if it has no code
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun errorCode(): Optional<ErrorCode> = errorCode.getOptional("error_code")

    /**
     * Error details when status is FAILED
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun errorMessage(): Optional<String> = errorMessage.getOptional("error_message")

    /**
     * Optional display name for this parse job
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun name(): Optional<String> = name.getOptional("name")

    /**
     * Parsing tier used for this job
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun tier(): Optional<String> = tier.getOptional("tier")

    /**
     * Update datetime
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun updatedAt(): Optional<OffsetDateTime> = updatedAt.getOptional("updated_at")

    /**
     * Usage recorded against a job.
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun usage(): Optional<Usage> = usage.getOptional("usage")

    /**
     * Key/value tags associated with this job.
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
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
    @JsonProperty("error_code") @ExcludeMissing fun _errorCode(): JsonField<ErrorCode> = errorCode

    /**
     * Returns the raw JSON value of [errorMessage].
     *
     * Unlike [errorMessage], this method doesn't throw if the JSON field has an unexpected type.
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
     * Unlike [userMetadata], this method doesn't throw if the JSON field has an unexpected type.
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
         * Returns a mutable builder for constructing an instance of [ParsingCreateResponse].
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

    /** A builder for [ParsingCreateResponse]. */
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
        internal fun from(parsingCreateResponse: ParsingCreateResponse) = apply {
            id = parsingCreateResponse.id
            projectId = parsingCreateResponse.projectId
            status = parsingCreateResponse.status
            createdAt = parsingCreateResponse.createdAt
            errorCode = parsingCreateResponse.errorCode
            errorMessage = parsingCreateResponse.errorMessage
            name = parsingCreateResponse.name
            tier = parsingCreateResponse.tier
            updatedAt = parsingCreateResponse.updatedAt
            usage = parsingCreateResponse.usage
            userMetadata = parsingCreateResponse.userMetadata
            additionalProperties = parsingCreateResponse.additionalProperties.toMutableMap()
        }

        /** Unique parse job identifier */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /** Project this job belongs to */
        fun projectId(projectId: String) = projectId(JsonField.of(projectId))

        /**
         * Sets [Builder.projectId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.projectId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun projectId(projectId: JsonField<String>) = apply { this.projectId = projectId }

        /** Current job status: PENDING, RUNNING, COMPLETED, FAILED, or CANCELLED */
        fun status(status: Status) = status(JsonField.of(status))

        /**
         * Sets [Builder.status] to an arbitrary JSON value.
         *
         * You should usually call [Builder.status] with a well-typed [Status] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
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
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        /** Machine-readable failure reason when status is FAILED; null if it has no code */
        fun errorCode(errorCode: ErrorCode?) = errorCode(JsonField.ofNullable(errorCode))

        /** Alias for calling [Builder.errorCode] with `errorCode.orElse(null)`. */
        fun errorCode(errorCode: Optional<ErrorCode>) = errorCode(errorCode.getOrNull())

        /**
         * Sets [Builder.errorCode] to an arbitrary JSON value.
         *
         * You should usually call [Builder.errorCode] with a well-typed [ErrorCode] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun errorCode(errorCode: JsonField<ErrorCode>) = apply { this.errorCode = errorCode }

        /**
         * Sets [errorCode] to an arbitrary [String].
         *
         * You should usually call [errorCode] with a well-typed [ErrorCode] constant instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun errorCode(value: String) = errorCode(ErrorCode.of(value))

        /** Error details when status is FAILED */
        fun errorMessage(errorMessage: String?) = errorMessage(JsonField.ofNullable(errorMessage))

        /** Alias for calling [Builder.errorMessage] with `errorMessage.orElse(null)`. */
        fun errorMessage(errorMessage: Optional<String>) = errorMessage(errorMessage.getOrNull())

        /**
         * Sets [Builder.errorMessage] to an arbitrary JSON value.
         *
         * You should usually call [Builder.errorMessage] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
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
         * method is primarily for setting the field to an undocumented or not yet supported value.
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
         * method is primarily for setting the field to an undocumented or not yet supported value.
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
        fun updatedAt(updatedAt: JsonField<OffsetDateTime>) = apply { this.updatedAt = updatedAt }

        /** Usage recorded against a job. */
        fun usage(usage: Usage?) = usage(JsonField.ofNullable(usage))

        /** Alias for calling [Builder.usage] with `usage.orElse(null)`. */
        fun usage(usage: Optional<Usage>) = usage(usage.getOrNull())

        /**
         * Sets [Builder.usage] to an arbitrary JSON value.
         *
         * You should usually call [Builder.usage] with a well-typed [Usage] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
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
         * Returns an immutable instance of [ParsingCreateResponse].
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
        fun build(): ParsingCreateResponse =
            ParsingCreateResponse(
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
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws LlamaCloudInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): ParsingCreateResponse = apply {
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
     * Returns a score indicating how many valid values are contained in this object recursively.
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
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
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
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            CANCELLED,
            COMPLETED,
            FAILED,
            PENDING,
            RUNNING,
            /** An enum member indicating that [Status] was instantiated with an unknown value. */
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
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws LlamaCloudInvalidDataException if this class instance's value is a not a known
         *   member.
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
    class ErrorCode @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField
            val AUTO_MODE_AND_COST_OPTIMIZER_CONFLICT = of("AUTO_MODE_AND_COST_OPTIMIZER_CONFLICT")

            @JvmField val CONTENT_POLICY_REFUSAL = of("CONTENT_POLICY_REFUSAL")

            @JvmField val DOCUMENT_CONVERSION_ERROR = of("DOCUMENT_CONVERSION_ERROR")

            @JvmField val DOCUMENT_CONVERSION_TIMEOUT = of("DOCUMENT_CONVERSION_TIMEOUT")

            @JvmField val DOCUMENT_TOO_LARGE = of("DOCUMENT_TOO_LARGE")

            @JvmField val FILE_IS_CORRUPT = of("FILE_IS_CORRUPT")

            @JvmField val FILE_IS_EMPTY = of("FILE_IS_EMPTY")

            @JvmField val INPUT_FILE_NOT_FOUND = of("INPUT_FILE_NOT_FOUND")

            @JvmField val INTERNAL_ERROR = of("INTERNAL_ERROR")

            @JvmField val INVALID_PAGE_RANGE = of("INVALID_PAGE_RANGE")

            @JvmField val INVALID_TIER_VERSION_COMBINATION = of("INVALID_TIER_VERSION_COMBINATION")

            @JvmField val JOB_EXPIRE = of("JOB_EXPIRE")

            @JvmField val NO_DATA_FOUND_IN_FILE = of("NO_DATA_FOUND_IN_FILE")

            @JvmField val OFFICE_FILE_IS_BROKEN = of("OFFICE_FILE_IS_BROKEN")

            @JvmField val PAGE_FAILURE_TOLERANCE_EXCEEDED = of("PAGE_FAILURE_TOLERANCE_EXCEEDED")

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
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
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
             * An enum member indicating that [ErrorCode] was instantiated with an unknown value.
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
                AUTO_MODE_AND_COST_OPTIMIZER_CONFLICT -> Value.AUTO_MODE_AND_COST_OPTIMIZER_CONFLICT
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
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws LlamaCloudInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                AUTO_MODE_AND_COST_OPTIMIZER_CONFLICT -> Known.AUTO_MODE_AND_COST_OPTIMIZER_CONFLICT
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
            @JsonProperty("credits") @ExcludeMissing credits: JsonField<Double> = JsonMissing.of()
        ) : this(credits, mutableMapOf())

        /**
         * Total credits billed against this job. Null until billing has recorded it.
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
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
             * You should usually call [Builder.credits] with a well-typed [Double] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun credits(credits: JsonField<Double>) = apply { this.credits = credits }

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
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws LlamaCloudInvalidDataException if any value type in this object doesn't match its
         *   expected type.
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

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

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
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws LlamaCloudInvalidDataException if any value type in this object doesn't match its
         *   expected type.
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

        return other is ParsingCreateResponse &&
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
        "ParsingCreateResponse{id=$id, projectId=$projectId, status=$status, createdAt=$createdAt, errorCode=$errorCode, errorMessage=$errorMessage, name=$name, tier=$tier, updatedAt=$updatedAt, usage=$usage, userMetadata=$userMetadata, additionalProperties=$additionalProperties}"
}
