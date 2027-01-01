// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.models.organizations.users

import ai.llamaindex.llamacloud.core.ExcludeMissing
import ai.llamaindex.llamacloud.core.JsonField
import ai.llamaindex.llamacloud.core.JsonMissing
import ai.llamaindex.llamacloud.core.JsonValue
import ai.llamaindex.llamacloud.core.checkKnown
import ai.llamaindex.llamacloud.core.checkRequired
import ai.llamaindex.llamacloud.core.toImmutable
import ai.llamaindex.llamacloud.errors.LlamaCloudInvalidDataException
import ai.llamaindex.llamacloud.models.organizations.grants.Grant
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.Collections
import java.util.Objects
import kotlin.jvm.optionals.getOrNull

/** The grants a member holds in an organization after their access was set. */
class MemberAccess
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val grants: JsonField<List<Grant>>,
    private val userId: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("grants") @ExcludeMissing grants: JsonField<List<Grant>> = JsonMissing.of(),
        @JsonProperty("user_id") @ExcludeMissing userId: JsonField<String> = JsonMissing.of(),
    ) : this(grants, userId, mutableMapOf())

    /**
     * The member's grants, newest first: one per role in the request, so at most 1001.
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun grants(): List<Grant> = grants.getRequired("grants")

    /**
     * The member's user ID.
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun userId(): String = userId.getRequired("user_id")

    /**
     * Returns the raw JSON value of [grants].
     *
     * Unlike [grants], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("grants") @ExcludeMissing fun _grants(): JsonField<List<Grant>> = grants

    /**
     * Returns the raw JSON value of [userId].
     *
     * Unlike [userId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("user_id") @ExcludeMissing fun _userId(): JsonField<String> = userId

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
         * Returns a mutable builder for constructing an instance of [MemberAccess].
         *
         * The following fields are required:
         * ```java
         * .grants()
         * .userId()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [MemberAccess]. */
    class Builder internal constructor() {

        private var grants: JsonField<MutableList<Grant>>? = null
        private var userId: JsonField<String>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(memberAccess: MemberAccess) = apply {
            grants = memberAccess.grants.map { it.toMutableList() }
            userId = memberAccess.userId
            additionalProperties = memberAccess.additionalProperties.toMutableMap()
        }

        /** The member's grants, newest first: one per role in the request, so at most 1001. */
        fun grants(grants: List<Grant>) = grants(JsonField.of(grants))

        /**
         * Sets [Builder.grants] to an arbitrary JSON value.
         *
         * You should usually call [Builder.grants] with a well-typed `List<Grant>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun grants(grants: JsonField<List<Grant>>) = apply {
            this.grants = grants.map { it.toMutableList() }
        }

        /**
         * Adds a single [Grant] to [grants].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addGrant(grant: Grant) = apply {
            grants =
                (grants ?: JsonField.of(mutableListOf())).also {
                    checkKnown("grants", it).add(grant)
                }
        }

        /** The member's user ID. */
        fun userId(userId: String) = userId(JsonField.of(userId))

        /**
         * Sets [Builder.userId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.userId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun userId(userId: JsonField<String>) = apply { this.userId = userId }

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
         * Returns an immutable instance of [MemberAccess].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .grants()
         * .userId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): MemberAccess =
            MemberAccess(
                checkRequired("grants", grants).map { it.toImmutable() },
                checkRequired("userId", userId),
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
    fun validate(): MemberAccess = apply {
        if (validated) {
            return@apply
        }

        grants().forEach { it.validate() }
        userId()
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
        (grants.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (userId.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is MemberAccess &&
            grants == other.grants &&
            userId == other.userId &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(grants, userId, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "MemberAccess{grants=$grants, userId=$userId, additionalProperties=$additionalProperties}"
}
