// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.models.roles

import ai.llamaindex.llamacloud.core.Enum
import ai.llamaindex.llamacloud.core.ExcludeMissing
import ai.llamaindex.llamacloud.core.JsonField
import ai.llamaindex.llamacloud.core.JsonMissing
import ai.llamaindex.llamacloud.core.JsonValue
import ai.llamaindex.llamacloud.core.checkKnown
import ai.llamaindex.llamacloud.core.checkRequired
import ai.llamaindex.llamacloud.core.toImmutable
import ai.llamaindex.llamacloud.errors.LlamaCloudInvalidDataException
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.Collections
import java.util.Objects
import kotlin.jvm.optionals.getOrNull

/** A role a grant can hold at one scope, and what it allows. */
class RoleDefinition
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val assignable: JsonField<Boolean>,
    private val name: JsonField<Name>,
    private val permissions: JsonField<List<Permission>>,
    private val scopeType: JsonField<ScopeType>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("assignable")
        @ExcludeMissing
        assignable: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<Name> = JsonMissing.of(),
        @JsonProperty("permissions")
        @ExcludeMissing
        permissions: JsonField<List<Permission>> = JsonMissing.of(),
        @JsonProperty("scope_type")
        @ExcludeMissing
        scopeType: JsonField<ScopeType> = JsonMissing.of(),
    ) : this(assignable, name, permissions, scopeType, mutableMapOf())

    /**
     * Whether new grants may use this role. Older roles are reported but not assignable.
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun assignable(): Boolean = assignable.getRequired("assignable")

    /**
     * The role's name.
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun name(): Name = name.getRequired("name")

    /**
     * What a holder of this role may do at this scope.
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun permissions(): List<Permission> = permissions.getRequired("permissions")

    /**
     * Whether the role is held on an organization or a project.
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun scopeType(): ScopeType = scopeType.getRequired("scope_type")

    /**
     * Returns the raw JSON value of [assignable].
     *
     * Unlike [assignable], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("assignable") @ExcludeMissing fun _assignable(): JsonField<Boolean> = assignable

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<Name> = name

    /**
     * Returns the raw JSON value of [permissions].
     *
     * Unlike [permissions], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("permissions")
    @ExcludeMissing
    fun _permissions(): JsonField<List<Permission>> = permissions

    /**
     * Returns the raw JSON value of [scopeType].
     *
     * Unlike [scopeType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("scope_type") @ExcludeMissing fun _scopeType(): JsonField<ScopeType> = scopeType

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
         * Returns a mutable builder for constructing an instance of [RoleDefinition].
         *
         * The following fields are required:
         * ```java
         * .assignable()
         * .name()
         * .permissions()
         * .scopeType()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [RoleDefinition]. */
    class Builder internal constructor() {

        private var assignable: JsonField<Boolean>? = null
        private var name: JsonField<Name>? = null
        private var permissions: JsonField<MutableList<Permission>>? = null
        private var scopeType: JsonField<ScopeType>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(roleDefinition: RoleDefinition) = apply {
            assignable = roleDefinition.assignable
            name = roleDefinition.name
            permissions = roleDefinition.permissions.map { it.toMutableList() }
            scopeType = roleDefinition.scopeType
            additionalProperties = roleDefinition.additionalProperties.toMutableMap()
        }

        /** Whether new grants may use this role. Older roles are reported but not assignable. */
        fun assignable(assignable: Boolean) = assignable(JsonField.of(assignable))

        /**
         * Sets [Builder.assignable] to an arbitrary JSON value.
         *
         * You should usually call [Builder.assignable] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun assignable(assignable: JsonField<Boolean>) = apply { this.assignable = assignable }

        /** The role's name. */
        fun name(name: Name) = name(JsonField.of(name))

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [Name] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<Name>) = apply { this.name = name }

        /** What a holder of this role may do at this scope. */
        fun permissions(permissions: List<Permission>) = permissions(JsonField.of(permissions))

        /**
         * Sets [Builder.permissions] to an arbitrary JSON value.
         *
         * You should usually call [Builder.permissions] with a well-typed `List<Permission>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun permissions(permissions: JsonField<List<Permission>>) = apply {
            this.permissions = permissions.map { it.toMutableList() }
        }

        /**
         * Adds a single [Permission] to [permissions].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addPermission(permission: Permission) = apply {
            permissions =
                (permissions ?: JsonField.of(mutableListOf())).also {
                    checkKnown("permissions", it).add(permission)
                }
        }

        /** Whether the role is held on an organization or a project. */
        fun scopeType(scopeType: ScopeType) = scopeType(JsonField.of(scopeType))

        /**
         * Sets [Builder.scopeType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.scopeType] with a well-typed [ScopeType] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun scopeType(scopeType: JsonField<ScopeType>) = apply { this.scopeType = scopeType }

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
         * Returns an immutable instance of [RoleDefinition].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .assignable()
         * .name()
         * .permissions()
         * .scopeType()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): RoleDefinition =
            RoleDefinition(
                checkRequired("assignable", assignable),
                checkRequired("name", name),
                checkRequired("permissions", permissions).map { it.toImmutable() },
                checkRequired("scopeType", scopeType),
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
    fun validate(): RoleDefinition = apply {
        if (validated) {
            return@apply
        }

        assignable()
        name().validate()
        permissions().forEach { it.validate() }
        scopeType().validate()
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
        (if (assignable.asKnown().isPresent) 1 else 0) +
            (name.asKnown().getOrNull()?.validity() ?: 0) +
            (permissions.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (scopeType.asKnown().getOrNull()?.validity() ?: 0)

    /** The role's name. */
    class Name @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val ADMIN = of("admin")

            @JvmField val AGENT_VIEWER = of("agent_viewer")

            @JvmField val VIEWER = of("viewer")

            @JvmField val VIEWER_V2 = of("viewer_v2")

            @JvmStatic fun of(value: String) = Name(JsonField.of(value))
        }

        /** An enum containing [Name]'s known values. */
        enum class Known {
            ADMIN,
            AGENT_VIEWER,
            VIEWER,
            VIEWER_V2,
        }

        /**
         * An enum containing [Name]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Name] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            ADMIN,
            AGENT_VIEWER,
            VIEWER,
            VIEWER_V2,
            /** An enum member indicating that [Name] was instantiated with an unknown value. */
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
                ADMIN -> Value.ADMIN
                AGENT_VIEWER -> Value.AGENT_VIEWER
                VIEWER -> Value.VIEWER
                VIEWER_V2 -> Value.VIEWER_V2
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
                ADMIN -> Known.ADMIN
                AGENT_VIEWER -> Known.AGENT_VIEWER
                VIEWER -> Known.VIEWER
                VIEWER_V2 -> Known.VIEWER_V2
                else -> throw LlamaCloudInvalidDataException("Unknown Name: $value")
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
        fun validate(): Name = apply {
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

            return other is Name && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    class Permission @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val ORG_MEMBER_MANAGE = of("org:member:manage")

            @JvmField val ORG_READ = of("org:read")

            @JvmField val ORG_WRITE = of("org:write")

            @JvmField val PROJECT_API_KEY_MANAGE = of("project:api_key:manage")

            @JvmField val PROJECT_CREATE = of("project:create")

            @JvmField val PROJECT_EXTRACT_MANAGE = of("project:extract:manage")

            @JvmField val PROJECT_JOB_WRITE = of("project:job:write")

            @JvmField val PROJECT_READ = of("project:read")

            @JvmField val PROJECT_WRITE = of("project:write")

            @JvmField val TOKEN_VAULT_APP_MANAGE = of("token_vault_app:manage")

            @JvmStatic fun of(value: String) = Permission(JsonField.of(value))
        }

        /** An enum containing [Permission]'s known values. */
        enum class Known {
            ORG_MEMBER_MANAGE,
            ORG_READ,
            ORG_WRITE,
            PROJECT_API_KEY_MANAGE,
            PROJECT_CREATE,
            PROJECT_EXTRACT_MANAGE,
            PROJECT_JOB_WRITE,
            PROJECT_READ,
            PROJECT_WRITE,
            TOKEN_VAULT_APP_MANAGE,
        }

        /**
         * An enum containing [Permission]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Permission] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            ORG_MEMBER_MANAGE,
            ORG_READ,
            ORG_WRITE,
            PROJECT_API_KEY_MANAGE,
            PROJECT_CREATE,
            PROJECT_EXTRACT_MANAGE,
            PROJECT_JOB_WRITE,
            PROJECT_READ,
            PROJECT_WRITE,
            TOKEN_VAULT_APP_MANAGE,
            /**
             * An enum member indicating that [Permission] was instantiated with an unknown value.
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
                ORG_MEMBER_MANAGE -> Value.ORG_MEMBER_MANAGE
                ORG_READ -> Value.ORG_READ
                ORG_WRITE -> Value.ORG_WRITE
                PROJECT_API_KEY_MANAGE -> Value.PROJECT_API_KEY_MANAGE
                PROJECT_CREATE -> Value.PROJECT_CREATE
                PROJECT_EXTRACT_MANAGE -> Value.PROJECT_EXTRACT_MANAGE
                PROJECT_JOB_WRITE -> Value.PROJECT_JOB_WRITE
                PROJECT_READ -> Value.PROJECT_READ
                PROJECT_WRITE -> Value.PROJECT_WRITE
                TOKEN_VAULT_APP_MANAGE -> Value.TOKEN_VAULT_APP_MANAGE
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
                ORG_MEMBER_MANAGE -> Known.ORG_MEMBER_MANAGE
                ORG_READ -> Known.ORG_READ
                ORG_WRITE -> Known.ORG_WRITE
                PROJECT_API_KEY_MANAGE -> Known.PROJECT_API_KEY_MANAGE
                PROJECT_CREATE -> Known.PROJECT_CREATE
                PROJECT_EXTRACT_MANAGE -> Known.PROJECT_EXTRACT_MANAGE
                PROJECT_JOB_WRITE -> Known.PROJECT_JOB_WRITE
                PROJECT_READ -> Known.PROJECT_READ
                PROJECT_WRITE -> Known.PROJECT_WRITE
                TOKEN_VAULT_APP_MANAGE -> Known.TOKEN_VAULT_APP_MANAGE
                else -> throw LlamaCloudInvalidDataException("Unknown Permission: $value")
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
        fun validate(): Permission = apply {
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

            return other is Permission && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** Whether the role is held on an organization or a project. */
    class ScopeType @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val ORGANIZATION = of("organization")

            @JvmField val PROJECT = of("project")

            @JvmStatic fun of(value: String) = ScopeType(JsonField.of(value))
        }

        /** An enum containing [ScopeType]'s known values. */
        enum class Known {
            ORGANIZATION,
            PROJECT,
        }

        /**
         * An enum containing [ScopeType]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [ScopeType] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            ORGANIZATION,
            PROJECT,
            /**
             * An enum member indicating that [ScopeType] was instantiated with an unknown value.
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
                ORGANIZATION -> Value.ORGANIZATION
                PROJECT -> Value.PROJECT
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
                ORGANIZATION -> Known.ORGANIZATION
                PROJECT -> Known.PROJECT
                else -> throw LlamaCloudInvalidDataException("Unknown ScopeType: $value")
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
        fun validate(): ScopeType = apply {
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

            return other is ScopeType && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is RoleDefinition &&
            assignable == other.assignable &&
            name == other.name &&
            permissions == other.permissions &&
            scopeType == other.scopeType &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(assignable, name, permissions, scopeType, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "RoleDefinition{assignable=$assignable, name=$name, permissions=$permissions, scopeType=$scopeType, additionalProperties=$additionalProperties}"
}
