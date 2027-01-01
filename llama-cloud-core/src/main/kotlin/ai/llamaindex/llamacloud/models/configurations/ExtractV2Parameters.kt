// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.models.configurations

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
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Typed parameters for an *extract v2* product configuration. */
class ExtractV2Parameters
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val dataSchema: JsonField<DataSchema>,
    private val productType: JsonValue,
    private val advancedCitations: JsonField<Boolean>,
    private val citeSources: JsonField<Boolean>,
    private val confidenceScores: JsonField<Boolean>,
    private val disableCache: JsonField<Boolean>,
    private val effort: JsonField<Effort>,
    private val extractionTarget: JsonField<ExtractionTarget>,
    private val maxCreditsPerPage: JsonField<Long>,
    private val maxPages: JsonField<Long>,
    private val parseConfigId: JsonField<String>,
    private val parseTier: JsonField<ParseTier>,
    private val sheetNames: JsonField<List<String>>,
    private val spreadsheetMode: JsonField<Boolean>,
    private val systemPrompt: JsonField<String>,
    private val targetPages: JsonField<String>,
    private val tier: JsonField<Tier>,
    private val version: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("data_schema")
        @ExcludeMissing
        dataSchema: JsonField<DataSchema> = JsonMissing.of(),
        @JsonProperty("product_type") @ExcludeMissing productType: JsonValue = JsonMissing.of(),
        @JsonProperty("advanced_citations")
        @ExcludeMissing
        advancedCitations: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("cite_sources")
        @ExcludeMissing
        citeSources: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("confidence_scores")
        @ExcludeMissing
        confidenceScores: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("disable_cache")
        @ExcludeMissing
        disableCache: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("effort") @ExcludeMissing effort: JsonField<Effort> = JsonMissing.of(),
        @JsonProperty("extraction_target")
        @ExcludeMissing
        extractionTarget: JsonField<ExtractionTarget> = JsonMissing.of(),
        @JsonProperty("max_credits_per_page")
        @ExcludeMissing
        maxCreditsPerPage: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("max_pages") @ExcludeMissing maxPages: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("parse_config_id")
        @ExcludeMissing
        parseConfigId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("parse_tier")
        @ExcludeMissing
        parseTier: JsonField<ParseTier> = JsonMissing.of(),
        @JsonProperty("sheet_names")
        @ExcludeMissing
        sheetNames: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("spreadsheet_mode")
        @ExcludeMissing
        spreadsheetMode: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("system_prompt")
        @ExcludeMissing
        systemPrompt: JsonField<String> = JsonMissing.of(),
        @JsonProperty("target_pages")
        @ExcludeMissing
        targetPages: JsonField<String> = JsonMissing.of(),
        @JsonProperty("tier") @ExcludeMissing tier: JsonField<Tier> = JsonMissing.of(),
        @JsonProperty("version") @ExcludeMissing version: JsonField<String> = JsonMissing.of(),
    ) : this(
        dataSchema,
        productType,
        advancedCitations,
        citeSources,
        confidenceScores,
        disableCache,
        effort,
        extractionTarget,
        maxCreditsPerPage,
        maxPages,
        parseConfigId,
        parseTier,
        sheetNames,
        spreadsheetMode,
        systemPrompt,
        targetPages,
        tier,
        version,
        mutableMapOf(),
    )

    /**
     * JSON Schema defining the fields to extract. Validate with the /schema/validate endpoint
     * first.
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun dataSchema(): DataSchema = dataSchema.getRequired("data_schema")

    /**
     * Product type.
     *
     * Expected to always return the following:
     * ```java
     * JsonValue.from("extract_v2")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("product_type") @ExcludeMissing fun _productType(): JsonValue = productType

    /**
     * More precise citation bounding boxes. Set to false for faster extraction with less precise
     * boxes.
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun advancedCitations(): Optional<Boolean> = advancedCitations.getOptional("advanced_citations")

    /**
     * Include citations in results. Returned under `extract_metadata` when you read the job with
     * `expand=extract_metadata`. Text-level on `turbo` (no bounding boxes).
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun citeSources(): Optional<Boolean> = citeSources.getOptional("cite_sources")

    /**
     * Include confidence scores in results. Returned under `extract_metadata` when you read the job
     * with `expand=extract_metadata`.
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun confidenceScores(): Optional<Boolean> = confidenceScores.getOptional("confidence_scores")

    /**
     * Disable reuse and storage of Extract results
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun disableCache(): Optional<Boolean> = disableCache.getOptional("disable_cache")

    /**
     * Use 'max' for additional processing effort on agentic_plus. Priced by the processing each
     * document needs, with the page price as the minimum. Omit or set to null for the tier's
     * default behavior.
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun effort(): Optional<Effort> = effort.getOptional("effort")

    /**
     * Deprecated. Define repeating items as an array in data_schema instead of using per_page or
     * per_table_row.
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    @Deprecated("deprecated")
    fun extractionTarget(): Optional<ExtractionTarget> =
        extractionTarget.getOptional("extraction_target")

    /**
     * The most Extract credits a Max effort job may bill per page, page price included. Requires
     * effort 'max' on agentic_plus.
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun maxCreditsPerPage(): Optional<Long> = maxCreditsPerPage.getOptional("max_credits_per_page")

    /**
     * Maximum number of pages to process. Omit for no limit.
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun maxPages(): Optional<Long> = maxPages.getOptional("max_pages")

    /**
     * Saved parse configuration ID to control how the document is parsed before extraction. Turbo
     * extract does not support parse configuration or produce a parse output; use another tier if
     * your workflow requires parsed text.
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun parseConfigId(): Optional<String> = parseConfigId.getOptional("parse_config_id")

    /**
     * Parse tier to use before extraction. Defaults to the extract tier if not specified. Turbo
     * extract does not support parse configuration or produce a parse output; use another tier if
     * your workflow requires parsed text.
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun parseTier(): Optional<ParseTier> = parseTier.getOptional("parse_tier")

    /**
     * Optional worksheet names to extract when spreadsheet_mode is on. Overrides target_pages for
     * spreadsheets; omit to extract every sheet. Names are matched exactly (case-sensitive) — pass
     * them as a list, e.g. ["Sheet 1", "My Sheet"].
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun sheetNames(): Optional<List<String>> = sheetNames.getOptional("sheet_names")

    /**
     * Extract structured data directly from spreadsheet cells (.xlsx/.xls/.csv). Billed at the
     * standard per-page Extract rate, with page count derived from workbook size.
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun spreadsheetMode(): Optional<Boolean> = spreadsheetMode.getOptional("spreadsheet_mode")

    /**
     * Custom system prompt to guide extraction behavior
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun systemPrompt(): Optional<String> = systemPrompt.getOptional("system_prompt")

    /**
     * Comma-separated page numbers or ranges to process (1-based). Omit to process all pages.
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun targetPages(): Optional<String> = targetPages.getOptional("target_pages")

    /**
     * Extract tier: cost_effective (5 credits/page), agentic (15 credits/page), agentic_plus (50
     * credits/page), or turbo (10 credits/page)
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun tier(): Optional<Tier> = tier.getOptional("tier")

    /**
     * Extract version name, such as '2.5'. Use 'latest' for the newest compatible release for the
     * selected tier. Dates (YYYY-MM-DD) are also supported, which will use the latest version on or
     * before the specified date.
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun version(): Optional<String> = version.getOptional("version")

    /**
     * Returns the raw JSON value of [dataSchema].
     *
     * Unlike [dataSchema], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("data_schema")
    @ExcludeMissing
    fun _dataSchema(): JsonField<DataSchema> = dataSchema

    /**
     * Returns the raw JSON value of [advancedCitations].
     *
     * Unlike [advancedCitations], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("advanced_citations")
    @ExcludeMissing
    fun _advancedCitations(): JsonField<Boolean> = advancedCitations

    /**
     * Returns the raw JSON value of [citeSources].
     *
     * Unlike [citeSources], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("cite_sources")
    @ExcludeMissing
    fun _citeSources(): JsonField<Boolean> = citeSources

    /**
     * Returns the raw JSON value of [confidenceScores].
     *
     * Unlike [confidenceScores], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("confidence_scores")
    @ExcludeMissing
    fun _confidenceScores(): JsonField<Boolean> = confidenceScores

    /**
     * Returns the raw JSON value of [disableCache].
     *
     * Unlike [disableCache], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("disable_cache")
    @ExcludeMissing
    fun _disableCache(): JsonField<Boolean> = disableCache

    /**
     * Returns the raw JSON value of [effort].
     *
     * Unlike [effort], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("effort") @ExcludeMissing fun _effort(): JsonField<Effort> = effort

    /**
     * Returns the raw JSON value of [extractionTarget].
     *
     * Unlike [extractionTarget], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @Deprecated("deprecated")
    @JsonProperty("extraction_target")
    @ExcludeMissing
    fun _extractionTarget(): JsonField<ExtractionTarget> = extractionTarget

    /**
     * Returns the raw JSON value of [maxCreditsPerPage].
     *
     * Unlike [maxCreditsPerPage], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("max_credits_per_page")
    @ExcludeMissing
    fun _maxCreditsPerPage(): JsonField<Long> = maxCreditsPerPage

    /**
     * Returns the raw JSON value of [maxPages].
     *
     * Unlike [maxPages], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("max_pages") @ExcludeMissing fun _maxPages(): JsonField<Long> = maxPages

    /**
     * Returns the raw JSON value of [parseConfigId].
     *
     * Unlike [parseConfigId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("parse_config_id")
    @ExcludeMissing
    fun _parseConfigId(): JsonField<String> = parseConfigId

    /**
     * Returns the raw JSON value of [parseTier].
     *
     * Unlike [parseTier], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("parse_tier") @ExcludeMissing fun _parseTier(): JsonField<ParseTier> = parseTier

    /**
     * Returns the raw JSON value of [sheetNames].
     *
     * Unlike [sheetNames], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("sheet_names")
    @ExcludeMissing
    fun _sheetNames(): JsonField<List<String>> = sheetNames

    /**
     * Returns the raw JSON value of [spreadsheetMode].
     *
     * Unlike [spreadsheetMode], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("spreadsheet_mode")
    @ExcludeMissing
    fun _spreadsheetMode(): JsonField<Boolean> = spreadsheetMode

    /**
     * Returns the raw JSON value of [systemPrompt].
     *
     * Unlike [systemPrompt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("system_prompt")
    @ExcludeMissing
    fun _systemPrompt(): JsonField<String> = systemPrompt

    /**
     * Returns the raw JSON value of [targetPages].
     *
     * Unlike [targetPages], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("target_pages")
    @ExcludeMissing
    fun _targetPages(): JsonField<String> = targetPages

    /**
     * Returns the raw JSON value of [tier].
     *
     * Unlike [tier], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("tier") @ExcludeMissing fun _tier(): JsonField<Tier> = tier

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
         * Returns a mutable builder for constructing an instance of [ExtractV2Parameters].
         *
         * The following fields are required:
         * ```java
         * .dataSchema()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ExtractV2Parameters]. */
    class Builder internal constructor() {

        private var dataSchema: JsonField<DataSchema>? = null
        private var productType: JsonValue = JsonValue.from("extract_v2")
        private var advancedCitations: JsonField<Boolean> = JsonMissing.of()
        private var citeSources: JsonField<Boolean> = JsonMissing.of()
        private var confidenceScores: JsonField<Boolean> = JsonMissing.of()
        private var disableCache: JsonField<Boolean> = JsonMissing.of()
        private var effort: JsonField<Effort> = JsonMissing.of()
        private var extractionTarget: JsonField<ExtractionTarget> = JsonMissing.of()
        private var maxCreditsPerPage: JsonField<Long> = JsonMissing.of()
        private var maxPages: JsonField<Long> = JsonMissing.of()
        private var parseConfigId: JsonField<String> = JsonMissing.of()
        private var parseTier: JsonField<ParseTier> = JsonMissing.of()
        private var sheetNames: JsonField<MutableList<String>>? = null
        private var spreadsheetMode: JsonField<Boolean> = JsonMissing.of()
        private var systemPrompt: JsonField<String> = JsonMissing.of()
        private var targetPages: JsonField<String> = JsonMissing.of()
        private var tier: JsonField<Tier> = JsonMissing.of()
        private var version: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(extractV2Parameters: ExtractV2Parameters) = apply {
            dataSchema = extractV2Parameters.dataSchema
            productType = extractV2Parameters.productType
            advancedCitations = extractV2Parameters.advancedCitations
            citeSources = extractV2Parameters.citeSources
            confidenceScores = extractV2Parameters.confidenceScores
            disableCache = extractV2Parameters.disableCache
            effort = extractV2Parameters.effort
            extractionTarget = extractV2Parameters.extractionTarget
            maxCreditsPerPage = extractV2Parameters.maxCreditsPerPage
            maxPages = extractV2Parameters.maxPages
            parseConfigId = extractV2Parameters.parseConfigId
            parseTier = extractV2Parameters.parseTier
            sheetNames = extractV2Parameters.sheetNames.map { it.toMutableList() }
            spreadsheetMode = extractV2Parameters.spreadsheetMode
            systemPrompt = extractV2Parameters.systemPrompt
            targetPages = extractV2Parameters.targetPages
            tier = extractV2Parameters.tier
            version = extractV2Parameters.version
            additionalProperties = extractV2Parameters.additionalProperties.toMutableMap()
        }

        /**
         * JSON Schema defining the fields to extract. Validate with the /schema/validate endpoint
         * first.
         */
        fun dataSchema(dataSchema: DataSchema) = dataSchema(JsonField.of(dataSchema))

        /**
         * Sets [Builder.dataSchema] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dataSchema] with a well-typed [DataSchema] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun dataSchema(dataSchema: JsonField<DataSchema>) = apply { this.dataSchema = dataSchema }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("extract_v2")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun productType(productType: JsonValue) = apply { this.productType = productType }

        /**
         * More precise citation bounding boxes. Set to false for faster extraction with less
         * precise boxes.
         */
        fun advancedCitations(advancedCitations: Boolean) =
            advancedCitations(JsonField.of(advancedCitations))

        /**
         * Sets [Builder.advancedCitations] to an arbitrary JSON value.
         *
         * You should usually call [Builder.advancedCitations] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun advancedCitations(advancedCitations: JsonField<Boolean>) = apply {
            this.advancedCitations = advancedCitations
        }

        /**
         * Include citations in results. Returned under `extract_metadata` when you read the job
         * with `expand=extract_metadata`. Text-level on `turbo` (no bounding boxes).
         */
        fun citeSources(citeSources: Boolean) = citeSources(JsonField.of(citeSources))

        /**
         * Sets [Builder.citeSources] to an arbitrary JSON value.
         *
         * You should usually call [Builder.citeSources] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun citeSources(citeSources: JsonField<Boolean>) = apply { this.citeSources = citeSources }

        /**
         * Include confidence scores in results. Returned under `extract_metadata` when you read the
         * job with `expand=extract_metadata`.
         */
        fun confidenceScores(confidenceScores: Boolean) =
            confidenceScores(JsonField.of(confidenceScores))

        /**
         * Sets [Builder.confidenceScores] to an arbitrary JSON value.
         *
         * You should usually call [Builder.confidenceScores] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun confidenceScores(confidenceScores: JsonField<Boolean>) = apply {
            this.confidenceScores = confidenceScores
        }

        /** Disable reuse and storage of Extract results */
        fun disableCache(disableCache: Boolean) = disableCache(JsonField.of(disableCache))

        /**
         * Sets [Builder.disableCache] to an arbitrary JSON value.
         *
         * You should usually call [Builder.disableCache] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun disableCache(disableCache: JsonField<Boolean>) = apply {
            this.disableCache = disableCache
        }

        /**
         * Use 'max' for additional processing effort on agentic_plus. Priced by the processing each
         * document needs, with the page price as the minimum. Omit or set to null for the tier's
         * default behavior.
         */
        fun effort(effort: Effort?) = effort(JsonField.ofNullable(effort))

        /** Alias for calling [Builder.effort] with `effort.orElse(null)`. */
        fun effort(effort: Optional<Effort>) = effort(effort.getOrNull())

        /**
         * Sets [Builder.effort] to an arbitrary JSON value.
         *
         * You should usually call [Builder.effort] with a well-typed [Effort] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun effort(effort: JsonField<Effort>) = apply { this.effort = effort }

        /**
         * Deprecated. Define repeating items as an array in data_schema instead of using per_page
         * or per_table_row.
         */
        @Deprecated("deprecated")
        fun extractionTarget(extractionTarget: ExtractionTarget) =
            extractionTarget(JsonField.of(extractionTarget))

        /**
         * Sets [Builder.extractionTarget] to an arbitrary JSON value.
         *
         * You should usually call [Builder.extractionTarget] with a well-typed [ExtractionTarget]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        @Deprecated("deprecated")
        fun extractionTarget(extractionTarget: JsonField<ExtractionTarget>) = apply {
            this.extractionTarget = extractionTarget
        }

        /**
         * The most Extract credits a Max effort job may bill per page, page price included.
         * Requires effort 'max' on agentic_plus.
         */
        fun maxCreditsPerPage(maxCreditsPerPage: Long?) =
            maxCreditsPerPage(JsonField.ofNullable(maxCreditsPerPage))

        /**
         * Alias for [Builder.maxCreditsPerPage].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun maxCreditsPerPage(maxCreditsPerPage: Long) =
            maxCreditsPerPage(maxCreditsPerPage as Long?)

        /** Alias for calling [Builder.maxCreditsPerPage] with `maxCreditsPerPage.orElse(null)`. */
        fun maxCreditsPerPage(maxCreditsPerPage: Optional<Long>) =
            maxCreditsPerPage(maxCreditsPerPage.getOrNull())

        /**
         * Sets [Builder.maxCreditsPerPage] to an arbitrary JSON value.
         *
         * You should usually call [Builder.maxCreditsPerPage] with a well-typed [Long] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun maxCreditsPerPage(maxCreditsPerPage: JsonField<Long>) = apply {
            this.maxCreditsPerPage = maxCreditsPerPage
        }

        /** Maximum number of pages to process. Omit for no limit. */
        fun maxPages(maxPages: Long?) = maxPages(JsonField.ofNullable(maxPages))

        /**
         * Alias for [Builder.maxPages].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun maxPages(maxPages: Long) = maxPages(maxPages as Long?)

        /** Alias for calling [Builder.maxPages] with `maxPages.orElse(null)`. */
        fun maxPages(maxPages: Optional<Long>) = maxPages(maxPages.getOrNull())

        /**
         * Sets [Builder.maxPages] to an arbitrary JSON value.
         *
         * You should usually call [Builder.maxPages] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun maxPages(maxPages: JsonField<Long>) = apply { this.maxPages = maxPages }

        /**
         * Saved parse configuration ID to control how the document is parsed before extraction.
         * Turbo extract does not support parse configuration or produce a parse output; use another
         * tier if your workflow requires parsed text.
         */
        fun parseConfigId(parseConfigId: String?) =
            parseConfigId(JsonField.ofNullable(parseConfigId))

        /** Alias for calling [Builder.parseConfigId] with `parseConfigId.orElse(null)`. */
        fun parseConfigId(parseConfigId: Optional<String>) =
            parseConfigId(parseConfigId.getOrNull())

        /**
         * Sets [Builder.parseConfigId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.parseConfigId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun parseConfigId(parseConfigId: JsonField<String>) = apply {
            this.parseConfigId = parseConfigId
        }

        /**
         * Parse tier to use before extraction. Defaults to the extract tier if not specified. Turbo
         * extract does not support parse configuration or produce a parse output; use another tier
         * if your workflow requires parsed text.
         */
        fun parseTier(parseTier: ParseTier?) = parseTier(JsonField.ofNullable(parseTier))

        /** Alias for calling [Builder.parseTier] with `parseTier.orElse(null)`. */
        fun parseTier(parseTier: Optional<ParseTier>) = parseTier(parseTier.getOrNull())

        /**
         * Sets [Builder.parseTier] to an arbitrary JSON value.
         *
         * You should usually call [Builder.parseTier] with a well-typed [ParseTier] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun parseTier(parseTier: JsonField<ParseTier>) = apply { this.parseTier = parseTier }

        /**
         * Optional worksheet names to extract when spreadsheet_mode is on. Overrides target_pages
         * for spreadsheets; omit to extract every sheet. Names are matched exactly (case-sensitive)
         * — pass them as a list, e.g. ["Sheet 1", "My Sheet"].
         */
        fun sheetNames(sheetNames: List<String>?) = sheetNames(JsonField.ofNullable(sheetNames))

        /** Alias for calling [Builder.sheetNames] with `sheetNames.orElse(null)`. */
        fun sheetNames(sheetNames: Optional<List<String>>) = sheetNames(sheetNames.getOrNull())

        /**
         * Sets [Builder.sheetNames] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sheetNames] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun sheetNames(sheetNames: JsonField<List<String>>) = apply {
            this.sheetNames = sheetNames.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [sheetNames].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addSheetName(sheetName: String) = apply {
            sheetNames =
                (sheetNames ?: JsonField.of(mutableListOf())).also {
                    checkKnown("sheetNames", it).add(sheetName)
                }
        }

        /**
         * Extract structured data directly from spreadsheet cells (.xlsx/.xls/.csv). Billed at the
         * standard per-page Extract rate, with page count derived from workbook size.
         */
        fun spreadsheetMode(spreadsheetMode: Boolean) =
            spreadsheetMode(JsonField.of(spreadsheetMode))

        /**
         * Sets [Builder.spreadsheetMode] to an arbitrary JSON value.
         *
         * You should usually call [Builder.spreadsheetMode] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun spreadsheetMode(spreadsheetMode: JsonField<Boolean>) = apply {
            this.spreadsheetMode = spreadsheetMode
        }

        /** Custom system prompt to guide extraction behavior */
        fun systemPrompt(systemPrompt: String?) = systemPrompt(JsonField.ofNullable(systemPrompt))

        /** Alias for calling [Builder.systemPrompt] with `systemPrompt.orElse(null)`. */
        fun systemPrompt(systemPrompt: Optional<String>) = systemPrompt(systemPrompt.getOrNull())

        /**
         * Sets [Builder.systemPrompt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.systemPrompt] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun systemPrompt(systemPrompt: JsonField<String>) = apply {
            this.systemPrompt = systemPrompt
        }

        /**
         * Comma-separated page numbers or ranges to process (1-based). Omit to process all pages.
         */
        fun targetPages(targetPages: String?) = targetPages(JsonField.ofNullable(targetPages))

        /** Alias for calling [Builder.targetPages] with `targetPages.orElse(null)`. */
        fun targetPages(targetPages: Optional<String>) = targetPages(targetPages.getOrNull())

        /**
         * Sets [Builder.targetPages] to an arbitrary JSON value.
         *
         * You should usually call [Builder.targetPages] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun targetPages(targetPages: JsonField<String>) = apply { this.targetPages = targetPages }

        /**
         * Extract tier: cost_effective (5 credits/page), agentic (15 credits/page), agentic_plus
         * (50 credits/page), or turbo (10 credits/page)
         */
        fun tier(tier: Tier) = tier(JsonField.of(tier))

        /**
         * Sets [Builder.tier] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tier] with a well-typed [Tier] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun tier(tier: JsonField<Tier>) = apply { this.tier = tier }

        /**
         * Extract version name, such as '2.5'. Use 'latest' for the newest compatible release for
         * the selected tier. Dates (YYYY-MM-DD) are also supported, which will use the latest
         * version on or before the specified date.
         */
        fun version(version: String) = version(JsonField.of(version))

        /**
         * Sets [Builder.version] to an arbitrary JSON value.
         *
         * You should usually call [Builder.version] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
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
         * Returns an immutable instance of [ExtractV2Parameters].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .dataSchema()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ExtractV2Parameters =
            ExtractV2Parameters(
                checkRequired("dataSchema", dataSchema),
                productType,
                advancedCitations,
                citeSources,
                confidenceScores,
                disableCache,
                effort,
                extractionTarget,
                maxCreditsPerPage,
                maxPages,
                parseConfigId,
                parseTier,
                (sheetNames ?: JsonMissing.of()).map { it.toImmutable() },
                spreadsheetMode,
                systemPrompt,
                targetPages,
                tier,
                version,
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
    fun validate(): ExtractV2Parameters = apply {
        if (validated) {
            return@apply
        }

        dataSchema().validate()
        _productType().let {
            if (it != JsonValue.from("extract_v2")) {
                throw LlamaCloudInvalidDataException("'productType' is invalid, received $it")
            }
        }
        advancedCitations()
        citeSources()
        confidenceScores()
        disableCache()
        effort().ifPresent { it.validate() }
        extractionTarget().ifPresent { it.validate() }
        maxCreditsPerPage()
        maxPages()
        parseConfigId()
        parseTier().ifPresent { it.validate() }
        sheetNames()
        spreadsheetMode()
        systemPrompt()
        targetPages()
        tier().ifPresent { it.validate() }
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
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        (dataSchema.asKnown().getOrNull()?.validity() ?: 0) +
            productType.let { if (it == JsonValue.from("extract_v2")) 1 else 0 } +
            (if (advancedCitations.asKnown().isPresent) 1 else 0) +
            (if (citeSources.asKnown().isPresent) 1 else 0) +
            (if (confidenceScores.asKnown().isPresent) 1 else 0) +
            (if (disableCache.asKnown().isPresent) 1 else 0) +
            (effort.asKnown().getOrNull()?.validity() ?: 0) +
            (extractionTarget.asKnown().getOrNull()?.validity() ?: 0) +
            (if (maxCreditsPerPage.asKnown().isPresent) 1 else 0) +
            (if (maxPages.asKnown().isPresent) 1 else 0) +
            (if (parseConfigId.asKnown().isPresent) 1 else 0) +
            (parseTier.asKnown().getOrNull()?.validity() ?: 0) +
            (sheetNames.asKnown().getOrNull()?.size ?: 0) +
            (if (spreadsheetMode.asKnown().isPresent) 1 else 0) +
            (if (systemPrompt.asKnown().isPresent) 1 else 0) +
            (if (targetPages.asKnown().isPresent) 1 else 0) +
            (tier.asKnown().getOrNull()?.validity() ?: 0) +
            (if (version.asKnown().isPresent) 1 else 0)

    /**
     * JSON Schema defining the fields to extract. Validate with the /schema/validate endpoint
     * first.
     */
    class DataSchema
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

            /** Returns a mutable builder for constructing an instance of [DataSchema]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [DataSchema]. */
        class Builder internal constructor() {

            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(dataSchema: DataSchema) = apply {
                additionalProperties = dataSchema.additionalProperties.toMutableMap()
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
             * Returns an immutable instance of [DataSchema].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): DataSchema = DataSchema(additionalProperties.toImmutable())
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
        fun validate(): DataSchema = apply {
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

            return other is DataSchema && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "DataSchema{additionalProperties=$additionalProperties}"
    }

    /**
     * Use 'max' for additional processing effort on agentic_plus. Priced by the processing each
     * document needs, with the page price as the minimum. Omit or set to null for the tier's
     * default behavior.
     */
    class Effort @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val MAX = of("max")

            @JvmStatic fun of(value: String) = Effort(JsonField.of(value))
        }

        /** An enum containing [Effort]'s known values. */
        enum class Known {
            MAX
        }

        /**
         * An enum containing [Effort]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Effort] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            MAX,
            /** An enum member indicating that [Effort] was instantiated with an unknown value. */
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
                MAX -> Value.MAX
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
                MAX -> Known.MAX
                else -> throw LlamaCloudInvalidDataException("Unknown Effort: $value")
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
        fun validate(): Effort = apply {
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

            return other is Effort && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * Deprecated. Define repeating items as an array in data_schema instead of using per_page or
     * per_table_row.
     */
    @Deprecated("deprecated")
    class ExtractionTarget @JsonCreator private constructor(private val value: JsonField<String>) :
        Enum {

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

            @JvmField val PER_DOC = of("per_doc")

            @JvmField val PER_PAGE = of("per_page")

            @JvmField val PER_TABLE_ROW = of("per_table_row")

            @JvmStatic fun of(value: String) = ExtractionTarget(JsonField.of(value))
        }

        /** An enum containing [ExtractionTarget]'s known values. */
        enum class Known {
            PER_DOC,
            PER_PAGE,
            PER_TABLE_ROW,
        }

        /**
         * An enum containing [ExtractionTarget]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [ExtractionTarget] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            PER_DOC,
            PER_PAGE,
            PER_TABLE_ROW,
            /**
             * An enum member indicating that [ExtractionTarget] was instantiated with an unknown
             * value.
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
                PER_DOC -> Value.PER_DOC
                PER_PAGE -> Value.PER_PAGE
                PER_TABLE_ROW -> Value.PER_TABLE_ROW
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
                PER_DOC -> Known.PER_DOC
                PER_PAGE -> Known.PER_PAGE
                PER_TABLE_ROW -> Known.PER_TABLE_ROW
                else -> throw LlamaCloudInvalidDataException("Unknown ExtractionTarget: $value")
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
        fun validate(): ExtractionTarget = apply {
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

            return other is ExtractionTarget && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * Parse tier to use before extraction. Defaults to the extract tier if not specified. Turbo
     * extract does not support parse configuration or produce a parse output; use another tier if
     * your workflow requires parsed text.
     */
    class ParseTier @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            AGENTIC,
            AGENTIC_PLUS,
            COST_EFFECTIVE,
            FAST,
            /**
             * An enum member indicating that [ParseTier] was instantiated with an unknown value.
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
                AGENTIC -> Value.AGENTIC
                AGENTIC_PLUS -> Value.AGENTIC_PLUS
                COST_EFFECTIVE -> Value.COST_EFFECTIVE
                FAST -> Value.FAST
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
                AGENTIC -> Known.AGENTIC
                AGENTIC_PLUS -> Known.AGENTIC_PLUS
                COST_EFFECTIVE -> Known.COST_EFFECTIVE
                FAST -> Known.FAST
                else -> throw LlamaCloudInvalidDataException("Unknown ParseTier: $value")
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

    /**
     * Extract tier: cost_effective (5 credits/page), agentic (15 credits/page), agentic_plus (50
     * credits/page), or turbo (10 credits/page)
     */
    class Tier @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val AGENTIC = of("agentic")

            @JvmField val AGENTIC_PLUS = of("agentic_plus")

            @JvmField val COST_EFFECTIVE = of("cost_effective")

            @JvmField val TURBO = of("turbo")

            @JvmStatic fun of(value: String) = Tier(JsonField.of(value))
        }

        /** An enum containing [Tier]'s known values. */
        enum class Known {
            AGENTIC,
            AGENTIC_PLUS,
            COST_EFFECTIVE,
            TURBO,
        }

        /**
         * An enum containing [Tier]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Tier] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            AGENTIC,
            AGENTIC_PLUS,
            COST_EFFECTIVE,
            TURBO,
            /** An enum member indicating that [Tier] was instantiated with an unknown value. */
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
                AGENTIC -> Value.AGENTIC
                AGENTIC_PLUS -> Value.AGENTIC_PLUS
                COST_EFFECTIVE -> Value.COST_EFFECTIVE
                TURBO -> Value.TURBO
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
                AGENTIC -> Known.AGENTIC
                AGENTIC_PLUS -> Known.AGENTIC_PLUS
                COST_EFFECTIVE -> Known.COST_EFFECTIVE
                TURBO -> Known.TURBO
                else -> throw LlamaCloudInvalidDataException("Unknown Tier: $value")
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
        fun validate(): Tier = apply {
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

            return other is Tier && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ExtractV2Parameters &&
            dataSchema == other.dataSchema &&
            productType == other.productType &&
            advancedCitations == other.advancedCitations &&
            citeSources == other.citeSources &&
            confidenceScores == other.confidenceScores &&
            disableCache == other.disableCache &&
            effort == other.effort &&
            extractionTarget == other.extractionTarget &&
            maxCreditsPerPage == other.maxCreditsPerPage &&
            maxPages == other.maxPages &&
            parseConfigId == other.parseConfigId &&
            parseTier == other.parseTier &&
            sheetNames == other.sheetNames &&
            spreadsheetMode == other.spreadsheetMode &&
            systemPrompt == other.systemPrompt &&
            targetPages == other.targetPages &&
            tier == other.tier &&
            version == other.version &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            dataSchema,
            productType,
            advancedCitations,
            citeSources,
            confidenceScores,
            disableCache,
            effort,
            extractionTarget,
            maxCreditsPerPage,
            maxPages,
            parseConfigId,
            parseTier,
            sheetNames,
            spreadsheetMode,
            systemPrompt,
            targetPages,
            tier,
            version,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "ExtractV2Parameters{dataSchema=$dataSchema, productType=$productType, advancedCitations=$advancedCitations, citeSources=$citeSources, confidenceScores=$confidenceScores, disableCache=$disableCache, effort=$effort, extractionTarget=$extractionTarget, maxCreditsPerPage=$maxCreditsPerPage, maxPages=$maxPages, parseConfigId=$parseConfigId, parseTier=$parseTier, sheetNames=$sheetNames, spreadsheetMode=$spreadsheetMode, systemPrompt=$systemPrompt, targetPages=$targetPages, tier=$tier, version=$version, additionalProperties=$additionalProperties}"
}
