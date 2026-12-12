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
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class TableItem
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val csv: JsonField<String>,
    private val html: JsonField<String>,
    private val md: JsonField<String>,
    private val rows: JsonField<List<List<Row?>>>,
    private val bbox: JsonField<List<BBox>>,
    private val cellStyles: JsonField<List<CellStyle>>,
    private val description: JsonField<String>,
    private val mergedFromPages: JsonField<List<Long>>,
    private val mergedIntoPage: JsonField<Long>,
    private val parseConcerns: JsonField<List<ParseConcern>>,
    private val type: JsonField<Type>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("csv") @ExcludeMissing csv: JsonField<String> = JsonMissing.of(),
        @JsonProperty("html") @ExcludeMissing html: JsonField<String> = JsonMissing.of(),
        @JsonProperty("md") @ExcludeMissing md: JsonField<String> = JsonMissing.of(),
        @JsonProperty("rows") @ExcludeMissing rows: JsonField<List<List<Row?>>> = JsonMissing.of(),
        @JsonProperty("bbox") @ExcludeMissing bbox: JsonField<List<BBox>> = JsonMissing.of(),
        @JsonProperty("cell_styles")
        @ExcludeMissing
        cellStyles: JsonField<List<CellStyle>> = JsonMissing.of(),
        @JsonProperty("description")
        @ExcludeMissing
        description: JsonField<String> = JsonMissing.of(),
        @JsonProperty("merged_from_pages")
        @ExcludeMissing
        mergedFromPages: JsonField<List<Long>> = JsonMissing.of(),
        @JsonProperty("merged_into_page")
        @ExcludeMissing
        mergedIntoPage: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("parse_concerns")
        @ExcludeMissing
        parseConcerns: JsonField<List<ParseConcern>> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
    ) : this(
        csv,
        html,
        md,
        rows,
        bbox,
        cellStyles,
        description,
        mergedFromPages,
        mergedIntoPage,
        parseConcerns,
        type,
        mutableMapOf(),
    )

    /**
     * CSV representation of the table
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun csv(): String = csv.getRequired("csv")

    /**
     * HTML representation of the table
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun html(): String = html.getRequired("html")

    /**
     * Markdown representation preserving formatting
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun md(): String = md.getRequired("md")

    /**
     * Table data as array of arrays (string, number, or null)
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun rows(): List<List<Row?>> = rows.getRequired("rows")

    /**
     * List of bounding boxes
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun bbox(): Optional<List<BBox>> = bbox.getOptional("bbox")

    /**
     * Spreadsheet tables with input_options.spreadsheet.extract_cell_styles: each styled cell by
     * address, with its text and background colors
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun cellStyles(): Optional<List<CellStyle>> = cellStyles.getOptional("cell_styles")

    /**
     * Agentic Max: a short generated description of the table or of the chart it was transcribed
     * from. Model-written, not printed on the page; absent when not generated
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun description(): Optional<String> = description.getOptional("description")

    /**
     * List of page numbers with tables that were merged into this table (e.g., [1, 2, 3, 4])
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun mergedFromPages(): Optional<List<Long>> = mergedFromPages.getOptional("merged_from_pages")

    /**
     * Populated when merged into another table. Page number where the full merged table begins
     * (used on empty tables).
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun mergedIntoPage(): Optional<Long> = mergedIntoPage.getOptional("merged_into_page")

    /**
     * Quality concerns detected during table extraction, indicating the table may have issues
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun parseConcerns(): Optional<List<ParseConcern>> = parseConcerns.getOptional("parse_concerns")

    /**
     * Table item type
     *
     * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun type(): Optional<Type> = type.getOptional("type")

    /**
     * Returns the raw JSON value of [csv].
     *
     * Unlike [csv], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("csv") @ExcludeMissing fun _csv(): JsonField<String> = csv

    /**
     * Returns the raw JSON value of [html].
     *
     * Unlike [html], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("html") @ExcludeMissing fun _html(): JsonField<String> = html

    /**
     * Returns the raw JSON value of [md].
     *
     * Unlike [md], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("md") @ExcludeMissing fun _md(): JsonField<String> = md

    /**
     * Returns the raw JSON value of [rows].
     *
     * Unlike [rows], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("rows") @ExcludeMissing fun _rows(): JsonField<List<List<Row?>>> = rows

    /**
     * Returns the raw JSON value of [bbox].
     *
     * Unlike [bbox], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("bbox") @ExcludeMissing fun _bbox(): JsonField<List<BBox>> = bbox

    /**
     * Returns the raw JSON value of [cellStyles].
     *
     * Unlike [cellStyles], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("cell_styles")
    @ExcludeMissing
    fun _cellStyles(): JsonField<List<CellStyle>> = cellStyles

    /**
     * Returns the raw JSON value of [description].
     *
     * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("description") @ExcludeMissing fun _description(): JsonField<String> = description

    /**
     * Returns the raw JSON value of [mergedFromPages].
     *
     * Unlike [mergedFromPages], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("merged_from_pages")
    @ExcludeMissing
    fun _mergedFromPages(): JsonField<List<Long>> = mergedFromPages

    /**
     * Returns the raw JSON value of [mergedIntoPage].
     *
     * Unlike [mergedIntoPage], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("merged_into_page")
    @ExcludeMissing
    fun _mergedIntoPage(): JsonField<Long> = mergedIntoPage

    /**
     * Returns the raw JSON value of [parseConcerns].
     *
     * Unlike [parseConcerns], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("parse_concerns")
    @ExcludeMissing
    fun _parseConcerns(): JsonField<List<ParseConcern>> = parseConcerns

    /**
     * Returns the raw JSON value of [type].
     *
     * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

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
         * Returns a mutable builder for constructing an instance of [TableItem].
         *
         * The following fields are required:
         * ```java
         * .csv()
         * .html()
         * .md()
         * .rows()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [TableItem]. */
    class Builder internal constructor() {

        private var csv: JsonField<String>? = null
        private var html: JsonField<String>? = null
        private var md: JsonField<String>? = null
        private var rows: JsonField<MutableList<List<Row?>>>? = null
        private var bbox: JsonField<MutableList<BBox>>? = null
        private var cellStyles: JsonField<MutableList<CellStyle>>? = null
        private var description: JsonField<String> = JsonMissing.of()
        private var mergedFromPages: JsonField<MutableList<Long>>? = null
        private var mergedIntoPage: JsonField<Long> = JsonMissing.of()
        private var parseConcerns: JsonField<MutableList<ParseConcern>>? = null
        private var type: JsonField<Type> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(tableItem: TableItem) = apply {
            csv = tableItem.csv
            html = tableItem.html
            md = tableItem.md
            rows = tableItem.rows.map { it.toMutableList() }
            bbox = tableItem.bbox.map { it.toMutableList() }
            cellStyles = tableItem.cellStyles.map { it.toMutableList() }
            description = tableItem.description
            mergedFromPages = tableItem.mergedFromPages.map { it.toMutableList() }
            mergedIntoPage = tableItem.mergedIntoPage
            parseConcerns = tableItem.parseConcerns.map { it.toMutableList() }
            type = tableItem.type
            additionalProperties = tableItem.additionalProperties.toMutableMap()
        }

        /** CSV representation of the table */
        fun csv(csv: String) = csv(JsonField.of(csv))

        /**
         * Sets [Builder.csv] to an arbitrary JSON value.
         *
         * You should usually call [Builder.csv] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun csv(csv: JsonField<String>) = apply { this.csv = csv }

        /** HTML representation of the table */
        fun html(html: String) = html(JsonField.of(html))

        /**
         * Sets [Builder.html] to an arbitrary JSON value.
         *
         * You should usually call [Builder.html] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun html(html: JsonField<String>) = apply { this.html = html }

        /** Markdown representation preserving formatting */
        fun md(md: String) = md(JsonField.of(md))

        /**
         * Sets [Builder.md] to an arbitrary JSON value.
         *
         * You should usually call [Builder.md] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun md(md: JsonField<String>) = apply { this.md = md }

        /** Table data as array of arrays (string, number, or null) */
        fun rows(rows: List<List<Row?>>) = rows(JsonField.of(rows))

        /**
         * Sets [Builder.rows] to an arbitrary JSON value.
         *
         * You should usually call [Builder.rows] with a well-typed `List<List<Row?>>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun rows(rows: JsonField<List<List<Row?>>>) = apply {
            this.rows = rows.map { it.toMutableList() }
        }

        /**
         * Adds a single [List<Row?>] to [rows].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addRow(row: List<Row?>) = apply {
            rows = (rows ?: JsonField.of(mutableListOf())).also { checkKnown("rows", it).add(row) }
        }

        /** List of bounding boxes */
        fun bbox(bbox: List<BBox>?) = bbox(JsonField.ofNullable(bbox))

        /** Alias for calling [Builder.bbox] with `bbox.orElse(null)`. */
        fun bbox(bbox: Optional<List<BBox>>) = bbox(bbox.getOrNull())

        /**
         * Sets [Builder.bbox] to an arbitrary JSON value.
         *
         * You should usually call [Builder.bbox] with a well-typed `List<BBox>` value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun bbox(bbox: JsonField<List<BBox>>) = apply {
            this.bbox = bbox.map { it.toMutableList() }
        }

        /**
         * Adds a single [BBox] to [Builder.bbox].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addBbox(bbox: BBox) = apply {
            this.bbox =
                (this.bbox ?: JsonField.of(mutableListOf())).also {
                    checkKnown("bbox", it).add(bbox)
                }
        }

        /**
         * Spreadsheet tables with input_options.spreadsheet.extract_cell_styles: each styled cell
         * by address, with its text and background colors
         */
        fun cellStyles(cellStyles: List<CellStyle>?) = cellStyles(JsonField.ofNullable(cellStyles))

        /** Alias for calling [Builder.cellStyles] with `cellStyles.orElse(null)`. */
        fun cellStyles(cellStyles: Optional<List<CellStyle>>) = cellStyles(cellStyles.getOrNull())

        /**
         * Sets [Builder.cellStyles] to an arbitrary JSON value.
         *
         * You should usually call [Builder.cellStyles] with a well-typed `List<CellStyle>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun cellStyles(cellStyles: JsonField<List<CellStyle>>) = apply {
            this.cellStyles = cellStyles.map { it.toMutableList() }
        }

        /**
         * Adds a single [CellStyle] to [cellStyles].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addCellStyle(cellStyle: CellStyle) = apply {
            cellStyles =
                (cellStyles ?: JsonField.of(mutableListOf())).also {
                    checkKnown("cellStyles", it).add(cellStyle)
                }
        }

        /**
         * Agentic Max: a short generated description of the table or of the chart it was
         * transcribed from. Model-written, not printed on the page; absent when not generated
         */
        fun description(description: String?) = description(JsonField.ofNullable(description))

        /** Alias for calling [Builder.description] with `description.orElse(null)`. */
        fun description(description: Optional<String>) = description(description.getOrNull())

        /**
         * Sets [Builder.description] to an arbitrary JSON value.
         *
         * You should usually call [Builder.description] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun description(description: JsonField<String>) = apply { this.description = description }

        /**
         * List of page numbers with tables that were merged into this table (e.g., [1, 2, 3, 4])
         */
        fun mergedFromPages(mergedFromPages: List<Long>?) =
            mergedFromPages(JsonField.ofNullable(mergedFromPages))

        /** Alias for calling [Builder.mergedFromPages] with `mergedFromPages.orElse(null)`. */
        fun mergedFromPages(mergedFromPages: Optional<List<Long>>) =
            mergedFromPages(mergedFromPages.getOrNull())

        /**
         * Sets [Builder.mergedFromPages] to an arbitrary JSON value.
         *
         * You should usually call [Builder.mergedFromPages] with a well-typed `List<Long>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun mergedFromPages(mergedFromPages: JsonField<List<Long>>) = apply {
            this.mergedFromPages = mergedFromPages.map { it.toMutableList() }
        }

        /**
         * Adds a single [Long] to [mergedFromPages].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addMergedFromPage(mergedFromPage: Long) = apply {
            mergedFromPages =
                (mergedFromPages ?: JsonField.of(mutableListOf())).also {
                    checkKnown("mergedFromPages", it).add(mergedFromPage)
                }
        }

        /**
         * Populated when merged into another table. Page number where the full merged table begins
         * (used on empty tables).
         */
        fun mergedIntoPage(mergedIntoPage: Long?) =
            mergedIntoPage(JsonField.ofNullable(mergedIntoPage))

        /**
         * Alias for [Builder.mergedIntoPage].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun mergedIntoPage(mergedIntoPage: Long) = mergedIntoPage(mergedIntoPage as Long?)

        /** Alias for calling [Builder.mergedIntoPage] with `mergedIntoPage.orElse(null)`. */
        fun mergedIntoPage(mergedIntoPage: Optional<Long>) =
            mergedIntoPage(mergedIntoPage.getOrNull())

        /**
         * Sets [Builder.mergedIntoPage] to an arbitrary JSON value.
         *
         * You should usually call [Builder.mergedIntoPage] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun mergedIntoPage(mergedIntoPage: JsonField<Long>) = apply {
            this.mergedIntoPage = mergedIntoPage
        }

        /**
         * Quality concerns detected during table extraction, indicating the table may have issues
         */
        fun parseConcerns(parseConcerns: List<ParseConcern>?) =
            parseConcerns(JsonField.ofNullable(parseConcerns))

        /** Alias for calling [Builder.parseConcerns] with `parseConcerns.orElse(null)`. */
        fun parseConcerns(parseConcerns: Optional<List<ParseConcern>>) =
            parseConcerns(parseConcerns.getOrNull())

        /**
         * Sets [Builder.parseConcerns] to an arbitrary JSON value.
         *
         * You should usually call [Builder.parseConcerns] with a well-typed `List<ParseConcern>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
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

        /** Table item type */
        fun type(type: Type) = type(JsonField.of(type))

        /**
         * Sets [Builder.type] to an arbitrary JSON value.
         *
         * You should usually call [Builder.type] with a well-typed [Type] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun type(type: JsonField<Type>) = apply { this.type = type }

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
         * Returns an immutable instance of [TableItem].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .csv()
         * .html()
         * .md()
         * .rows()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): TableItem =
            TableItem(
                checkRequired("csv", csv),
                checkRequired("html", html),
                checkRequired("md", md),
                checkRequired("rows", rows).map { it.toImmutable() },
                (bbox ?: JsonMissing.of()).map { it.toImmutable() },
                (cellStyles ?: JsonMissing.of()).map { it.toImmutable() },
                description,
                (mergedFromPages ?: JsonMissing.of()).map { it.toImmutable() },
                mergedIntoPage,
                (parseConcerns ?: JsonMissing.of()).map { it.toImmutable() },
                type,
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
    fun validate(): TableItem = apply {
        if (validated) {
            return@apply
        }

        csv()
        html()
        md()
        rows().forEach { it.forEach { it?.validate() } }
        bbox().ifPresent { it.forEach { it.validate() } }
        cellStyles().ifPresent { it.forEach { it.validate() } }
        description()
        mergedFromPages()
        mergedIntoPage()
        parseConcerns().ifPresent { it.forEach { it.validate() } }
        type().ifPresent { it.validate() }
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
        (if (csv.asKnown().isPresent) 1 else 0) +
            (if (html.asKnown().isPresent) 1 else 0) +
            (if (md.asKnown().isPresent) 1 else 0) +
            (rows.asKnown().getOrNull()?.sumOf {
                it.sumOf { (it?.validity() ?: 0).toInt() }.toInt()
            } ?: 0) +
            (bbox.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (cellStyles.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (description.asKnown().isPresent) 1 else 0) +
            (mergedFromPages.asKnown().getOrNull()?.size ?: 0) +
            (if (mergedIntoPage.asKnown().isPresent) 1 else 0) +
            (parseConcerns.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (type.asKnown().getOrNull()?.validity() ?: 0)

    @JsonDeserialize(using = Row.Deserializer::class)
    @JsonSerialize(using = Row.Serializer::class)
    class Row
    private constructor(
        private val string: String? = null,
        private val number: Double? = null,
        private val _json: JsonValue? = null,
    ) {

        fun string(): Optional<String> = Optional.ofNullable(string)

        fun number(): Optional<Double> = Optional.ofNullable(number)

        fun isString(): Boolean = string != null

        fun isNumber(): Boolean = number != null

        fun asString(): String = string.getOrThrow("string")

        fun asNumber(): Double = number.getOrThrow("number")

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
         * Optional<String> result = row.accept(new Row.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitString(String string) {
         *         return Optional.of(string.toString());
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
                string != null -> visitor.visitString(string)
                number != null -> visitor.visitNumber(number)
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
        fun validate(): Row = apply {
            if (validated) {
                return@apply
            }

            accept(
                object : Visitor<Unit> {
                    override fun visitString(string: String) {}

                    override fun visitNumber(number: Double) {}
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
                    override fun visitString(string: String) = 1

                    override fun visitNumber(number: Double) = 1

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Row && string == other.string && number == other.number
        }

        override fun hashCode(): Int = Objects.hash(string, number)

        override fun toString(): String =
            when {
                string != null -> "Row{string=$string}"
                number != null -> "Row{number=$number}"
                _json != null -> "Row{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Row")
            }

        companion object {

            @JvmStatic fun ofString(string: String) = Row(string = string)

            @JvmStatic fun ofNumber(number: Double) = Row(number = number)
        }

        /** An interface that defines how to map each variant of [Row] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitString(string: String): T

            fun visitNumber(number: Double): T

            /**
             * Maps an unknown variant of [Row] to a value of type [T].
             *
             * An instance of [Row] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version
             * than the API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws LlamaCloudInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw LlamaCloudInvalidDataException("Unknown Row: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Row>(Row::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Row {
                val json = JsonValue.fromJsonNode(node)

                val bestMatches =
                    sequenceOf(
                            tryDeserialize(node, jacksonTypeRef<String>())?.let {
                                Row(string = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<Double>())?.let {
                                Row(number = it, _json = json)
                            },
                        )
                        .filterNotNull()
                        .allMaxBy { it.validity() }
                        .toList()
                return when (bestMatches.size) {
                    // This can happen if what we're deserializing is completely incompatible with
                    // all the possible variants (e.g. deserializing from boolean).
                    0 -> Row(_json = json)
                    1 -> bestMatches.single()
                    // If there's more than one match with the highest validity, then use the first
                    // completely valid match, or simply the first match if none are completely
                    // valid.
                    else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                }
            }
        }

        internal class Serializer : BaseSerializer<Row>(Row::class) {

            override fun serialize(
                value: Row,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.string != null -> generator.writeObject(value.string)
                    value.number != null -> generator.writeObject(value.number)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Row")
                }
            }
        }
    }

    /** A styled spreadsheet cell: the facts that differ from Excel's default look. */
    class CellStyle
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val cell: JsonField<String>,
        private val backgroundColor: JsonField<String>,
        private val bold: JsonField<Boolean>,
        private val color: JsonField<String>,
        private val italic: JsonField<Boolean>,
        private val runs: JsonField<List<Run>>,
        private val strikethrough: JsonField<Boolean>,
        private val underline: JsonField<Boolean>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("cell") @ExcludeMissing cell: JsonField<String> = JsonMissing.of(),
            @JsonProperty("background_color")
            @ExcludeMissing
            backgroundColor: JsonField<String> = JsonMissing.of(),
            @JsonProperty("bold") @ExcludeMissing bold: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("color") @ExcludeMissing color: JsonField<String> = JsonMissing.of(),
            @JsonProperty("italic") @ExcludeMissing italic: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("runs") @ExcludeMissing runs: JsonField<List<Run>> = JsonMissing.of(),
            @JsonProperty("strikethrough")
            @ExcludeMissing
            strikethrough: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("underline")
            @ExcludeMissing
            underline: JsonField<Boolean> = JsonMissing.of(),
        ) : this(
            cell,
            backgroundColor,
            bold,
            color,
            italic,
            runs,
            strikethrough,
            underline,
            mutableMapOf(),
        )

        /**
         * Cell address in the sheet, e.g. 'B3'
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun cell(): String = cell.getRequired("cell")

        /**
         * Cell fill color as lowercase #rrggbb, when the cell is filled
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun backgroundColor(): Optional<String> = backgroundColor.getOptional("background_color")

        /**
         * Bold text
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun bold(): Optional<Boolean> = bold.getOptional("bold")

        /**
         * Text color as lowercase #rrggbb, when not the default black
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun color(): Optional<String> = color.getOptional("color")

        /**
         * Italic text
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun italic(): Optional<Boolean> = italic.getOptional("italic")

        /**
         * A rich-text cell's runs, in order, when parts of its text differ in look
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun runs(): Optional<List<Run>> = runs.getOptional("runs")

        /**
         * Struck-through text
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun strikethrough(): Optional<Boolean> = strikethrough.getOptional("strikethrough")

        /**
         * Underlined text
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun underline(): Optional<Boolean> = underline.getOptional("underline")

        /**
         * Returns the raw JSON value of [cell].
         *
         * Unlike [cell], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("cell") @ExcludeMissing fun _cell(): JsonField<String> = cell

        /**
         * Returns the raw JSON value of [backgroundColor].
         *
         * Unlike [backgroundColor], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("background_color")
        @ExcludeMissing
        fun _backgroundColor(): JsonField<String> = backgroundColor

        /**
         * Returns the raw JSON value of [bold].
         *
         * Unlike [bold], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("bold") @ExcludeMissing fun _bold(): JsonField<Boolean> = bold

        /**
         * Returns the raw JSON value of [color].
         *
         * Unlike [color], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("color") @ExcludeMissing fun _color(): JsonField<String> = color

        /**
         * Returns the raw JSON value of [italic].
         *
         * Unlike [italic], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("italic") @ExcludeMissing fun _italic(): JsonField<Boolean> = italic

        /**
         * Returns the raw JSON value of [runs].
         *
         * Unlike [runs], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("runs") @ExcludeMissing fun _runs(): JsonField<List<Run>> = runs

        /**
         * Returns the raw JSON value of [strikethrough].
         *
         * Unlike [strikethrough], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("strikethrough")
        @ExcludeMissing
        fun _strikethrough(): JsonField<Boolean> = strikethrough

        /**
         * Returns the raw JSON value of [underline].
         *
         * Unlike [underline], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("underline") @ExcludeMissing fun _underline(): JsonField<Boolean> = underline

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
             * Returns a mutable builder for constructing an instance of [CellStyle].
             *
             * The following fields are required:
             * ```java
             * .cell()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [CellStyle]. */
        class Builder internal constructor() {

            private var cell: JsonField<String>? = null
            private var backgroundColor: JsonField<String> = JsonMissing.of()
            private var bold: JsonField<Boolean> = JsonMissing.of()
            private var color: JsonField<String> = JsonMissing.of()
            private var italic: JsonField<Boolean> = JsonMissing.of()
            private var runs: JsonField<MutableList<Run>>? = null
            private var strikethrough: JsonField<Boolean> = JsonMissing.of()
            private var underline: JsonField<Boolean> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(cellStyle: CellStyle) = apply {
                cell = cellStyle.cell
                backgroundColor = cellStyle.backgroundColor
                bold = cellStyle.bold
                color = cellStyle.color
                italic = cellStyle.italic
                runs = cellStyle.runs.map { it.toMutableList() }
                strikethrough = cellStyle.strikethrough
                underline = cellStyle.underline
                additionalProperties = cellStyle.additionalProperties.toMutableMap()
            }

            /** Cell address in the sheet, e.g. 'B3' */
            fun cell(cell: String) = cell(JsonField.of(cell))

            /**
             * Sets [Builder.cell] to an arbitrary JSON value.
             *
             * You should usually call [Builder.cell] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun cell(cell: JsonField<String>) = apply { this.cell = cell }

            /** Cell fill color as lowercase #rrggbb, when the cell is filled */
            fun backgroundColor(backgroundColor: String?) =
                backgroundColor(JsonField.ofNullable(backgroundColor))

            /** Alias for calling [Builder.backgroundColor] with `backgroundColor.orElse(null)`. */
            fun backgroundColor(backgroundColor: Optional<String>) =
                backgroundColor(backgroundColor.getOrNull())

            /**
             * Sets [Builder.backgroundColor] to an arbitrary JSON value.
             *
             * You should usually call [Builder.backgroundColor] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun backgroundColor(backgroundColor: JsonField<String>) = apply {
                this.backgroundColor = backgroundColor
            }

            /** Bold text */
            fun bold(bold: Boolean?) = bold(JsonField.ofNullable(bold))

            /**
             * Alias for [Builder.bold].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun bold(bold: Boolean) = bold(bold as Boolean?)

            /** Alias for calling [Builder.bold] with `bold.orElse(null)`. */
            fun bold(bold: Optional<Boolean>) = bold(bold.getOrNull())

            /**
             * Sets [Builder.bold] to an arbitrary JSON value.
             *
             * You should usually call [Builder.bold] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun bold(bold: JsonField<Boolean>) = apply { this.bold = bold }

            /** Text color as lowercase #rrggbb, when not the default black */
            fun color(color: String?) = color(JsonField.ofNullable(color))

            /** Alias for calling [Builder.color] with `color.orElse(null)`. */
            fun color(color: Optional<String>) = color(color.getOrNull())

            /**
             * Sets [Builder.color] to an arbitrary JSON value.
             *
             * You should usually call [Builder.color] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun color(color: JsonField<String>) = apply { this.color = color }

            /** Italic text */
            fun italic(italic: Boolean?) = italic(JsonField.ofNullable(italic))

            /**
             * Alias for [Builder.italic].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun italic(italic: Boolean) = italic(italic as Boolean?)

            /** Alias for calling [Builder.italic] with `italic.orElse(null)`. */
            fun italic(italic: Optional<Boolean>) = italic(italic.getOrNull())

            /**
             * Sets [Builder.italic] to an arbitrary JSON value.
             *
             * You should usually call [Builder.italic] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun italic(italic: JsonField<Boolean>) = apply { this.italic = italic }

            /** A rich-text cell's runs, in order, when parts of its text differ in look */
            fun runs(runs: List<Run>?) = runs(JsonField.ofNullable(runs))

            /** Alias for calling [Builder.runs] with `runs.orElse(null)`. */
            fun runs(runs: Optional<List<Run>>) = runs(runs.getOrNull())

            /**
             * Sets [Builder.runs] to an arbitrary JSON value.
             *
             * You should usually call [Builder.runs] with a well-typed `List<Run>` value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun runs(runs: JsonField<List<Run>>) = apply {
                this.runs = runs.map { it.toMutableList() }
            }

            /**
             * Adds a single [Run] to [runs].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addRun(run: Run) = apply {
                runs =
                    (runs ?: JsonField.of(mutableListOf())).also { checkKnown("runs", it).add(run) }
            }

            /** Struck-through text */
            fun strikethrough(strikethrough: Boolean?) =
                strikethrough(JsonField.ofNullable(strikethrough))

            /**
             * Alias for [Builder.strikethrough].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun strikethrough(strikethrough: Boolean) = strikethrough(strikethrough as Boolean?)

            /** Alias for calling [Builder.strikethrough] with `strikethrough.orElse(null)`. */
            fun strikethrough(strikethrough: Optional<Boolean>) =
                strikethrough(strikethrough.getOrNull())

            /**
             * Sets [Builder.strikethrough] to an arbitrary JSON value.
             *
             * You should usually call [Builder.strikethrough] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun strikethrough(strikethrough: JsonField<Boolean>) = apply {
                this.strikethrough = strikethrough
            }

            /** Underlined text */
            fun underline(underline: Boolean?) = underline(JsonField.ofNullable(underline))

            /**
             * Alias for [Builder.underline].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun underline(underline: Boolean) = underline(underline as Boolean?)

            /** Alias for calling [Builder.underline] with `underline.orElse(null)`. */
            fun underline(underline: Optional<Boolean>) = underline(underline.getOrNull())

            /**
             * Sets [Builder.underline] to an arbitrary JSON value.
             *
             * You should usually call [Builder.underline] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun underline(underline: JsonField<Boolean>) = apply { this.underline = underline }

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
             * Returns an immutable instance of [CellStyle].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .cell()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): CellStyle =
                CellStyle(
                    checkRequired("cell", cell),
                    backgroundColor,
                    bold,
                    color,
                    italic,
                    (runs ?: JsonMissing.of()).map { it.toImmutable() },
                    strikethrough,
                    underline,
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
        fun validate(): CellStyle = apply {
            if (validated) {
                return@apply
            }

            cell()
            backgroundColor()
            bold()
            color()
            italic()
            runs().ifPresent { it.forEach { it.validate() } }
            strikethrough()
            underline()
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
            (if (cell.asKnown().isPresent) 1 else 0) +
                (if (backgroundColor.asKnown().isPresent) 1 else 0) +
                (if (bold.asKnown().isPresent) 1 else 0) +
                (if (color.asKnown().isPresent) 1 else 0) +
                (if (italic.asKnown().isPresent) 1 else 0) +
                (runs.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (strikethrough.asKnown().isPresent) 1 else 0) +
                (if (underline.asKnown().isPresent) 1 else 0)

        /** One run of a rich-text spreadsheet cell: its text and the font it shows. */
        class Run
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val text: JsonField<String>,
            private val bold: JsonField<Boolean>,
            private val color: JsonField<String>,
            private val italic: JsonField<Boolean>,
            private val strikethrough: JsonField<Boolean>,
            private val underline: JsonField<Boolean>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("text") @ExcludeMissing text: JsonField<String> = JsonMissing.of(),
                @JsonProperty("bold") @ExcludeMissing bold: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("color") @ExcludeMissing color: JsonField<String> = JsonMissing.of(),
                @JsonProperty("italic")
                @ExcludeMissing
                italic: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("strikethrough")
                @ExcludeMissing
                strikethrough: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("underline")
                @ExcludeMissing
                underline: JsonField<Boolean> = JsonMissing.of(),
            ) : this(text, bold, color, italic, strikethrough, underline, mutableMapOf())

            /**
             * The run's text
             *
             * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun text(): String = text.getRequired("text")

            /**
             * Bold text
             *
             * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun bold(): Optional<Boolean> = bold.getOptional("bold")

            /**
             * Text color as lowercase #rrggbb, when not the default black
             *
             * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun color(): Optional<String> = color.getOptional("color")

            /**
             * Italic text
             *
             * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun italic(): Optional<Boolean> = italic.getOptional("italic")

            /**
             * Struck-through text
             *
             * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun strikethrough(): Optional<Boolean> = strikethrough.getOptional("strikethrough")

            /**
             * Underlined text
             *
             * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun underline(): Optional<Boolean> = underline.getOptional("underline")

            /**
             * Returns the raw JSON value of [text].
             *
             * Unlike [text], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("text") @ExcludeMissing fun _text(): JsonField<String> = text

            /**
             * Returns the raw JSON value of [bold].
             *
             * Unlike [bold], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("bold") @ExcludeMissing fun _bold(): JsonField<Boolean> = bold

            /**
             * Returns the raw JSON value of [color].
             *
             * Unlike [color], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("color") @ExcludeMissing fun _color(): JsonField<String> = color

            /**
             * Returns the raw JSON value of [italic].
             *
             * Unlike [italic], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("italic") @ExcludeMissing fun _italic(): JsonField<Boolean> = italic

            /**
             * Returns the raw JSON value of [strikethrough].
             *
             * Unlike [strikethrough], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("strikethrough")
            @ExcludeMissing
            fun _strikethrough(): JsonField<Boolean> = strikethrough

            /**
             * Returns the raw JSON value of [underline].
             *
             * Unlike [underline], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("underline")
            @ExcludeMissing
            fun _underline(): JsonField<Boolean> = underline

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
                 * Returns a mutable builder for constructing an instance of [Run].
                 *
                 * The following fields are required:
                 * ```java
                 * .text()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Run]. */
            class Builder internal constructor() {

                private var text: JsonField<String>? = null
                private var bold: JsonField<Boolean> = JsonMissing.of()
                private var color: JsonField<String> = JsonMissing.of()
                private var italic: JsonField<Boolean> = JsonMissing.of()
                private var strikethrough: JsonField<Boolean> = JsonMissing.of()
                private var underline: JsonField<Boolean> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(run: Run) = apply {
                    text = run.text
                    bold = run.bold
                    color = run.color
                    italic = run.italic
                    strikethrough = run.strikethrough
                    underline = run.underline
                    additionalProperties = run.additionalProperties.toMutableMap()
                }

                /** The run's text */
                fun text(text: String) = text(JsonField.of(text))

                /**
                 * Sets [Builder.text] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.text] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun text(text: JsonField<String>) = apply { this.text = text }

                /** Bold text */
                fun bold(bold: Boolean?) = bold(JsonField.ofNullable(bold))

                /**
                 * Alias for [Builder.bold].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun bold(bold: Boolean) = bold(bold as Boolean?)

                /** Alias for calling [Builder.bold] with `bold.orElse(null)`. */
                fun bold(bold: Optional<Boolean>) = bold(bold.getOrNull())

                /**
                 * Sets [Builder.bold] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.bold] with a well-typed [Boolean] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun bold(bold: JsonField<Boolean>) = apply { this.bold = bold }

                /** Text color as lowercase #rrggbb, when not the default black */
                fun color(color: String?) = color(JsonField.ofNullable(color))

                /** Alias for calling [Builder.color] with `color.orElse(null)`. */
                fun color(color: Optional<String>) = color(color.getOrNull())

                /**
                 * Sets [Builder.color] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.color] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun color(color: JsonField<String>) = apply { this.color = color }

                /** Italic text */
                fun italic(italic: Boolean?) = italic(JsonField.ofNullable(italic))

                /**
                 * Alias for [Builder.italic].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun italic(italic: Boolean) = italic(italic as Boolean?)

                /** Alias for calling [Builder.italic] with `italic.orElse(null)`. */
                fun italic(italic: Optional<Boolean>) = italic(italic.getOrNull())

                /**
                 * Sets [Builder.italic] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.italic] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun italic(italic: JsonField<Boolean>) = apply { this.italic = italic }

                /** Struck-through text */
                fun strikethrough(strikethrough: Boolean?) =
                    strikethrough(JsonField.ofNullable(strikethrough))

                /**
                 * Alias for [Builder.strikethrough].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun strikethrough(strikethrough: Boolean) = strikethrough(strikethrough as Boolean?)

                /** Alias for calling [Builder.strikethrough] with `strikethrough.orElse(null)`. */
                fun strikethrough(strikethrough: Optional<Boolean>) =
                    strikethrough(strikethrough.getOrNull())

                /**
                 * Sets [Builder.strikethrough] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.strikethrough] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun strikethrough(strikethrough: JsonField<Boolean>) = apply {
                    this.strikethrough = strikethrough
                }

                /** Underlined text */
                fun underline(underline: Boolean?) = underline(JsonField.ofNullable(underline))

                /**
                 * Alias for [Builder.underline].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun underline(underline: Boolean) = underline(underline as Boolean?)

                /** Alias for calling [Builder.underline] with `underline.orElse(null)`. */
                fun underline(underline: Optional<Boolean>) = underline(underline.getOrNull())

                /**
                 * Sets [Builder.underline] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.underline] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun underline(underline: JsonField<Boolean>) = apply { this.underline = underline }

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
                 * Returns an immutable instance of [Run].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .text()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Run =
                    Run(
                        checkRequired("text", text),
                        bold,
                        color,
                        italic,
                        strikethrough,
                        underline,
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
            fun validate(): Run = apply {
                if (validated) {
                    return@apply
                }

                text()
                bold()
                color()
                italic()
                strikethrough()
                underline()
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
                (if (text.asKnown().isPresent) 1 else 0) +
                    (if (bold.asKnown().isPresent) 1 else 0) +
                    (if (color.asKnown().isPresent) 1 else 0) +
                    (if (italic.asKnown().isPresent) 1 else 0) +
                    (if (strikethrough.asKnown().isPresent) 1 else 0) +
                    (if (underline.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Run &&
                    text == other.text &&
                    bold == other.bold &&
                    color == other.color &&
                    italic == other.italic &&
                    strikethrough == other.strikethrough &&
                    underline == other.underline &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    text,
                    bold,
                    color,
                    italic,
                    strikethrough,
                    underline,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Run{text=$text, bold=$bold, color=$color, italic=$italic, strikethrough=$strikethrough, underline=$underline, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is CellStyle &&
                cell == other.cell &&
                backgroundColor == other.backgroundColor &&
                bold == other.bold &&
                color == other.color &&
                italic == other.italic &&
                runs == other.runs &&
                strikethrough == other.strikethrough &&
                underline == other.underline &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                cell,
                backgroundColor,
                bold,
                color,
                italic,
                runs,
                strikethrough,
                underline,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "CellStyle{cell=$cell, backgroundColor=$backgroundColor, bold=$bold, color=$color, italic=$italic, runs=$runs, strikethrough=$strikethrough, underline=$underline, additionalProperties=$additionalProperties}"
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
            @JsonProperty("details") @ExcludeMissing details: JsonField<String> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonField<String> = JsonMissing.of(),
        ) : this(details, type, mutableMapOf())

        /**
         * Human-readable details about the concern
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun details(): String = details.getRequired("details")

        /**
         * Type of parse concern (e.g. header_value_type_mismatch, inconsistent_row_cell_count)
         *
         * @throws LlamaCloudInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun type(): String = type.getRequired("type")

        /**
         * Returns the raw JSON value of [details].
         *
         * Unlike [details], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("details") @ExcludeMissing fun _details(): JsonField<String> = details

        /**
         * Returns the raw JSON value of [type].
         *
         * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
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
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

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
             * You should usually call [Builder.details] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun details(details: JsonField<String>) = apply { this.details = details }

            /**
             * Type of parse concern (e.g. header_value_type_mismatch, inconsistent_row_cell_count)
             */
            fun type(type: String) = type(JsonField.of(type))

            /**
             * Sets [Builder.type] to an arbitrary JSON value.
             *
             * You should usually call [Builder.type] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun type(type: JsonField<String>) = apply { this.type = type }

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
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws LlamaCloudInvalidDataException if any value type in this object doesn't match its
         *   expected type.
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
            (if (details.asKnown().isPresent) 1 else 0) + (if (type.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is ParseConcern &&
                details == other.details &&
                type == other.type &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(details, type, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "ParseConcern{details=$details, type=$type, additionalProperties=$additionalProperties}"
    }

    /** Table item type */
    class Type @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val TABLE = of("table")

            @JvmStatic fun of(value: String) = Type(JsonField.of(value))
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            TABLE
        }

        /**
         * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Type] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            TABLE,
            /** An enum member indicating that [Type] was instantiated with an unknown value. */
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
                TABLE -> Value.TABLE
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
                TABLE -> Known.TABLE
                else -> throw LlamaCloudInvalidDataException("Unknown Type: $value")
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

            return other is Type && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is TableItem &&
            csv == other.csv &&
            html == other.html &&
            md == other.md &&
            rows == other.rows &&
            bbox == other.bbox &&
            cellStyles == other.cellStyles &&
            description == other.description &&
            mergedFromPages == other.mergedFromPages &&
            mergedIntoPage == other.mergedIntoPage &&
            parseConcerns == other.parseConcerns &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            csv,
            html,
            md,
            rows,
            bbox,
            cellStyles,
            description,
            mergedFromPages,
            mergedIntoPage,
            parseConcerns,
            type,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "TableItem{csv=$csv, html=$html, md=$md, rows=$rows, bbox=$bbox, cellStyles=$cellStyles, description=$description, mergedFromPages=$mergedFromPages, mergedIntoPage=$mergedIntoPage, parseConcerns=$parseConcerns, type=$type, additionalProperties=$additionalProperties}"
}
