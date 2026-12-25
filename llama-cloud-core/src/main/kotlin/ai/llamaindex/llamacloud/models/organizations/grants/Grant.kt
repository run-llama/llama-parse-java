// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.models.organizations.grants

import ai.llamaindex.llamacloud.core.BaseDeserializer
import ai.llamaindex.llamacloud.core.BaseSerializer
import ai.llamaindex.llamacloud.core.Enum
import ai.llamaindex.llamacloud.core.ExcludeMissing
import ai.llamaindex.llamacloud.core.JsonField
import ai.llamaindex.llamacloud.core.JsonMissing
import ai.llamaindex.llamacloud.core.JsonValue
import ai.llamaindex.llamacloud.core.checkRequired
import ai.llamaindex.llamacloud.core.getOrThrow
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

/** A role one principal holds on an organization or one of its projects. */
class Grant
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val principal: JsonField<Principal>,
    private val role: JsonField<Role>,
    private val scope: JsonField<Scope>,
    private val updatedAt: JsonField<OffsetDateTime>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("principal")
        @ExcludeMissing
        principal: JsonField<Principal> = JsonMissing.of(),
        @JsonProperty("role") @ExcludeMissing role: JsonField<Role> = JsonMissing.of(),
        @JsonProperty("scope") @ExcludeMissing scope: JsonField<Scope> = JsonMissing.of(),
        @JsonProperty("updated_at")
        @ExcludeMissing
        updatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
    ) : this(id, createdAt, principal, role, scope, updatedAt, mutableMapOf())

    /**
     * The grant's ID.
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * When the grant was created.
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

    /**
     * Who holds the role.
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun principal(): Principal = principal.getRequired("principal")

    /**
     * The role held.
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun role(): Role = role.getRequired("role")

    /**
     * Where the role is held.
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun scope(): Scope = scope.getRequired("scope")

    /**
     * When the grant last changed.
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun updatedAt(): OffsetDateTime = updatedAt.getRequired("updated_at")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at")
    @ExcludeMissing
    fun _createdAt(): JsonField<OffsetDateTime> = createdAt

    /**
     * Returns the raw JSON value of [principal].
     *
     * Unlike [principal], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("principal") @ExcludeMissing fun _principal(): JsonField<Principal> = principal

    /**
     * Returns the raw JSON value of [role].
     *
     * Unlike [role], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("role") @ExcludeMissing fun _role(): JsonField<Role> = role

    /**
     * Returns the raw JSON value of [scope].
     *
     * Unlike [scope], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("scope") @ExcludeMissing fun _scope(): JsonField<Scope> = scope

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at")
    @ExcludeMissing
    fun _updatedAt(): JsonField<OffsetDateTime> = updatedAt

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
         * Returns a mutable builder for constructing an instance of [Grant].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .createdAt()
         * .principal()
         * .role()
         * .scope()
         * .updatedAt()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [Grant]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var createdAt: JsonField<OffsetDateTime>? = null
        private var principal: JsonField<Principal>? = null
        private var role: JsonField<Role>? = null
        private var scope: JsonField<Scope>? = null
        private var updatedAt: JsonField<OffsetDateTime>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(grant: Grant) = apply {
            id = grant.id
            createdAt = grant.createdAt
            principal = grant.principal
            role = grant.role
            scope = grant.scope
            updatedAt = grant.updatedAt
            additionalProperties = grant.additionalProperties.toMutableMap()
        }

        /** The grant's ID. */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /** When the grant was created. */
        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        /** Who holds the role. */
        fun principal(principal: Principal) = principal(JsonField.of(principal))

        /**
         * Sets [Builder.principal] to an arbitrary JSON value.
         *
         * You should usually call [Builder.principal] with a well-typed [Principal] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun principal(principal: JsonField<Principal>) = apply { this.principal = principal }

        /** Alias for calling [principal] with `Principal.ofInvite(invite)`. */
        fun principal(invite: InvitePrincipal) = principal(Principal.ofInvite(invite))

        /**
         * Alias for calling [principal] with the following:
         * ```java
         * InvitePrincipal.builder()
         *     .type(InvitePrincipal.Type.INVITE)
         *     .email(email)
         *     .build()
         * ```
         */
        fun invitePrincipal(email: String) =
            principal(
                InvitePrincipal.builder().type(InvitePrincipal.Type.INVITE).email(email).build()
            )

        /** Alias for calling [principal] with `Principal.ofUser(user)`. */
        fun principal(user: UserPrincipal) = principal(Principal.ofUser(user))

        /**
         * Alias for calling [principal] with the following:
         * ```java
         * UserPrincipal.builder()
         *     .type(UserPrincipal.Type.USER)
         *     .userId(userId)
         *     .build()
         * ```
         */
        fun userPrincipal(userId: String) =
            principal(UserPrincipal.builder().type(UserPrincipal.Type.USER).userId(userId).build())

        /** The role held. */
        fun role(role: Role) = role(JsonField.of(role))

        /**
         * Sets [Builder.role] to an arbitrary JSON value.
         *
         * You should usually call [Builder.role] with a well-typed [Role] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun role(role: JsonField<Role>) = apply { this.role = role }

        /** Where the role is held. */
        fun scope(scope: Scope) = scope(JsonField.of(scope))

        /**
         * Sets [Builder.scope] to an arbitrary JSON value.
         *
         * You should usually call [Builder.scope] with a well-typed [Scope] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun scope(scope: JsonField<Scope>) = apply { this.scope = scope }

        /** Alias for calling [scope] with `Scope.ofOrganization(organization)`. */
        fun scope(organization: OrganizationScope) = scope(Scope.ofOrganization(organization))

        /**
         * Alias for calling [scope] with the following:
         * ```java
         * OrganizationScope.builder()
         *     .type(OrganizationScope.Type.ORGANIZATION)
         *     .organizationId(organizationId)
         *     .build()
         * ```
         */
        fun organizationScope(organizationId: String) =
            scope(
                OrganizationScope.builder()
                    .type(OrganizationScope.Type.ORGANIZATION)
                    .organizationId(organizationId)
                    .build()
            )

        /** Alias for calling [scope] with `Scope.ofProject(project)`. */
        fun scope(project: ProjectScope) = scope(Scope.ofProject(project))

        /**
         * Alias for calling [scope] with the following:
         * ```java
         * ProjectScope.builder()
         *     .type(ProjectScope.Type.PROJECT)
         *     .projectId(projectId)
         *     .build()
         * ```
         */
        fun projectScope(projectId: String) =
            scope(
                ProjectScope.builder().type(ProjectScope.Type.PROJECT).projectId(projectId).build()
            )

        /** When the grant last changed. */
        fun updatedAt(updatedAt: OffsetDateTime) = updatedAt(JsonField.of(updatedAt))

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun updatedAt(updatedAt: JsonField<OffsetDateTime>) = apply { this.updatedAt = updatedAt }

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
         * Returns an immutable instance of [Grant].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .createdAt()
         * .principal()
         * .role()
         * .scope()
         * .updatedAt()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): Grant =
            Grant(
                checkRequired("id", id),
                checkRequired("createdAt", createdAt),
                checkRequired("principal", principal),
                checkRequired("role", role),
                checkRequired("scope", scope),
                checkRequired("updatedAt", updatedAt),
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
    fun validate(): Grant = apply {
        if (validated) {
            return@apply
        }

        id()
        createdAt()
        principal().validate()
        role().validate()
        scope().validate()
        updatedAt()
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
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (principal.asKnown().getOrNull()?.validity() ?: 0) +
            (role.asKnown().getOrNull()?.validity() ?: 0) +
            (scope.asKnown().getOrNull()?.validity() ?: 0) +
            (if (updatedAt.asKnown().isPresent) 1 else 0)

    /** Who holds the role. */
    @JsonDeserialize(using = Principal.Deserializer::class)
    @JsonSerialize(using = Principal.Serializer::class)
    class Principal
    private constructor(
        private val invite: InvitePrincipal? = null,
        private val user: UserPrincipal? = null,
        private val _json: JsonValue? = null,
    ) {

        /** A pending invitation that holds a grant until someone accepts it. */
        fun invite(): Optional<InvitePrincipal> = Optional.ofNullable(invite)

        /** A user who holds a grant. */
        fun user(): Optional<UserPrincipal> = Optional.ofNullable(user)

        fun isInvite(): Boolean = invite != null

        fun isUser(): Boolean = user != null

        /** A pending invitation that holds a grant until someone accepts it. */
        fun asInvite(): InvitePrincipal = invite.getOrThrow("invite")

        /** A user who holds a grant. */
        fun asUser(): UserPrincipal = user.getOrThrow("user")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of
         * the SDK gracefully, consider overriding [Visitor.unknown]:
         * ```java
         * import ai.llamaindex.llamacloud.core.JsonValue;
         * import java.util.Optional;
         *
         * Optional<String> result = principal.accept(new Principal.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitInvite(InvitePrincipal invite) {
         *         return Optional.of(invite.toString());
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
                invite != null -> visitor.visitInvite(invite)
                user != null -> visitor.visitUser(user)
                else -> visitor.unknown(_json)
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
        fun validate(): Principal = apply {
            if (validated) {
                return@apply
            }

            accept(
                object : Visitor<Unit> {
                    override fun visitInvite(invite: InvitePrincipal) {
                        invite.validate()
                    }

                    override fun visitUser(user: UserPrincipal) {
                        user.validate()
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
                    override fun visitInvite(invite: InvitePrincipal) = invite.validity()

                    override fun visitUser(user: UserPrincipal) = user.validity()

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Principal && invite == other.invite && user == other.user
        }

        override fun hashCode(): Int = Objects.hash(invite, user)

        override fun toString(): String =
            when {
                invite != null -> "Principal{invite=$invite}"
                user != null -> "Principal{user=$user}"
                _json != null -> "Principal{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Principal")
            }

        companion object {

            /** A pending invitation that holds a grant until someone accepts it. */
            @JvmStatic fun ofInvite(invite: InvitePrincipal) = Principal(invite = invite)

            /** A user who holds a grant. */
            @JvmStatic fun ofUser(user: UserPrincipal) = Principal(user = user)
        }

        /**
         * An interface that defines how to map each variant of [Principal] to a value of type [T].
         */
        interface Visitor<out T> {

            /** A pending invitation that holds a grant until someone accepts it. */
            fun visitInvite(invite: InvitePrincipal): T

            /** A user who holds a grant. */
            fun visitUser(user: UserPrincipal): T

            /**
             * Maps an unknown variant of [Principal] to a value of type [T].
             *
             * An instance of [Principal] can contain an unknown variant if it was deserialized from
             * data that doesn't match any known variant. For example, if the SDK is on an older
             * version than the API, then the API may respond with new variants that the SDK is
             * unaware of.
             *
             * @throws LlamaCloudInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw LlamaCloudInvalidDataException("Unknown Principal: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Principal>(Principal::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Principal {
                val json = JsonValue.fromJsonNode(node)
                val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

                when (type) {
                    "invite" -> {
                        return tryDeserialize(node, jacksonTypeRef<InvitePrincipal>())?.let {
                            Principal(invite = it, _json = json)
                        } ?: Principal(_json = json)
                    }
                    "user" -> {
                        return tryDeserialize(node, jacksonTypeRef<UserPrincipal>())?.let {
                            Principal(user = it, _json = json)
                        } ?: Principal(_json = json)
                    }
                }

                return Principal(_json = json)
            }
        }

        internal class Serializer : BaseSerializer<Principal>(Principal::class) {

            override fun serialize(
                value: Principal,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.invite != null -> generator.writeObject(value.invite)
                    value.user != null -> generator.writeObject(value.user)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Principal")
                }
            }
        }
    }

    /** The role held. */
    class Role @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmStatic fun of(value: String) = Role(JsonField.of(value))
        }

        /** An enum containing [Role]'s known values. */
        enum class Known {
            ADMIN,
            AGENT_VIEWER,
            VIEWER,
            VIEWER_V2,
        }

        /**
         * An enum containing [Role]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Role] can contain an unknown value in a couple of cases:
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
            /** An enum member indicating that [Role] was instantiated with an unknown value. */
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
                else -> throw LlamaCloudInvalidDataException("Unknown Role: $value")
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
        fun validate(): Role = apply {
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

            return other is Role && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** Where the role is held. */
    @JsonDeserialize(using = Scope.Deserializer::class)
    @JsonSerialize(using = Scope.Serializer::class)
    class Scope
    private constructor(
        private val organization: OrganizationScope? = null,
        private val project: ProjectScope? = null,
        private val _json: JsonValue? = null,
    ) {

        /** A grant held on an organization, which covers its projects as its role allows. */
        fun organization(): Optional<OrganizationScope> = Optional.ofNullable(organization)

        /** A grant held on one project. */
        fun project(): Optional<ProjectScope> = Optional.ofNullable(project)

        fun isOrganization(): Boolean = organization != null

        fun isProject(): Boolean = project != null

        /** A grant held on an organization, which covers its projects as its role allows. */
        fun asOrganization(): OrganizationScope = organization.getOrThrow("organization")

        /** A grant held on one project. */
        fun asProject(): ProjectScope = project.getOrThrow("project")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of
         * the SDK gracefully, consider overriding [Visitor.unknown]:
         * ```java
         * import ai.llamaindex.llamacloud.core.JsonValue;
         * import java.util.Optional;
         *
         * Optional<String> result = scope.accept(new Scope.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitOrganization(OrganizationScope organization) {
         *         return Optional.of(organization.toString());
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
                organization != null -> visitor.visitOrganization(organization)
                project != null -> visitor.visitProject(project)
                else -> visitor.unknown(_json)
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
        fun validate(): Scope = apply {
            if (validated) {
                return@apply
            }

            accept(
                object : Visitor<Unit> {
                    override fun visitOrganization(organization: OrganizationScope) {
                        organization.validate()
                    }

                    override fun visitProject(project: ProjectScope) {
                        project.validate()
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
                    override fun visitOrganization(organization: OrganizationScope) =
                        organization.validity()

                    override fun visitProject(project: ProjectScope) = project.validity()

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Scope && organization == other.organization && project == other.project
        }

        override fun hashCode(): Int = Objects.hash(organization, project)

        override fun toString(): String =
            when {
                organization != null -> "Scope{organization=$organization}"
                project != null -> "Scope{project=$project}"
                _json != null -> "Scope{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Scope")
            }

        companion object {

            /** A grant held on an organization, which covers its projects as its role allows. */
            @JvmStatic
            fun ofOrganization(organization: OrganizationScope) = Scope(organization = organization)

            /** A grant held on one project. */
            @JvmStatic fun ofProject(project: ProjectScope) = Scope(project = project)
        }

        /** An interface that defines how to map each variant of [Scope] to a value of type [T]. */
        interface Visitor<out T> {

            /** A grant held on an organization, which covers its projects as its role allows. */
            fun visitOrganization(organization: OrganizationScope): T

            /** A grant held on one project. */
            fun visitProject(project: ProjectScope): T

            /**
             * Maps an unknown variant of [Scope] to a value of type [T].
             *
             * An instance of [Scope] can contain an unknown variant if it was deserialized from
             * data that doesn't match any known variant. For example, if the SDK is on an older
             * version than the API, then the API may respond with new variants that the SDK is
             * unaware of.
             *
             * @throws LlamaCloudInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw LlamaCloudInvalidDataException("Unknown Scope: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Scope>(Scope::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Scope {
                val json = JsonValue.fromJsonNode(node)
                val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

                when (type) {
                    "organization" -> {
                        return tryDeserialize(node, jacksonTypeRef<OrganizationScope>())?.let {
                            Scope(organization = it, _json = json)
                        } ?: Scope(_json = json)
                    }
                    "project" -> {
                        return tryDeserialize(node, jacksonTypeRef<ProjectScope>())?.let {
                            Scope(project = it, _json = json)
                        } ?: Scope(_json = json)
                    }
                }

                return Scope(_json = json)
            }
        }

        internal class Serializer : BaseSerializer<Scope>(Scope::class) {

            override fun serialize(
                value: Scope,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.organization != null -> generator.writeObject(value.organization)
                    value.project != null -> generator.writeObject(value.project)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Scope")
                }
            }
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is Grant &&
            id == other.id &&
            createdAt == other.createdAt &&
            principal == other.principal &&
            role == other.role &&
            scope == other.scope &&
            updatedAt == other.updatedAt &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(id, createdAt, principal, role, scope, updatedAt, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "Grant{id=$id, createdAt=$createdAt, principal=$principal, role=$role, scope=$scope, updatedAt=$updatedAt, additionalProperties=$additionalProperties}"
}
