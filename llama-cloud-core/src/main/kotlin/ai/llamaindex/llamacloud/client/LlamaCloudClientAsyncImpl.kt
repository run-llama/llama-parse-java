// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.client

import ai.llamaindex.llamacloud.core.ClientOptions
import ai.llamaindex.llamacloud.core.getPackageVersion
import ai.llamaindex.llamacloud.services.async.AlphaServiceAsync
import ai.llamaindex.llamacloud.services.async.AlphaServiceAsyncImpl
import ai.llamaindex.llamacloud.services.async.BatchServiceAsync
import ai.llamaindex.llamacloud.services.async.BatchServiceAsyncImpl
import ai.llamaindex.llamacloud.services.async.BetaServiceAsync
import ai.llamaindex.llamacloud.services.async.BetaServiceAsyncImpl
import ai.llamaindex.llamacloud.services.async.ChatServiceAsync
import ai.llamaindex.llamacloud.services.async.ChatServiceAsyncImpl
import ai.llamaindex.llamacloud.services.async.ClassifyServiceAsync
import ai.llamaindex.llamacloud.services.async.ClassifyServiceAsyncImpl
import ai.llamaindex.llamacloud.services.async.ConfigurationServiceAsync
import ai.llamaindex.llamacloud.services.async.ConfigurationServiceAsyncImpl
import ai.llamaindex.llamacloud.services.async.DataSinkServiceAsync
import ai.llamaindex.llamacloud.services.async.DataSinkServiceAsyncImpl
import ai.llamaindex.llamacloud.services.async.DataSourceServiceAsync
import ai.llamaindex.llamacloud.services.async.DataSourceServiceAsyncImpl
import ai.llamaindex.llamacloud.services.async.ExtractServiceAsync
import ai.llamaindex.llamacloud.services.async.ExtractServiceAsyncImpl
import ai.llamaindex.llamacloud.services.async.ExtractionAgentServiceAsync
import ai.llamaindex.llamacloud.services.async.ExtractionAgentServiceAsyncImpl
import ai.llamaindex.llamacloud.services.async.FileServiceAsync
import ai.llamaindex.llamacloud.services.async.FileServiceAsyncImpl
import ai.llamaindex.llamacloud.services.async.IndexServiceAsync
import ai.llamaindex.llamacloud.services.async.IndexServiceAsyncImpl
import ai.llamaindex.llamacloud.services.async.OrganizationServiceAsync
import ai.llamaindex.llamacloud.services.async.OrganizationServiceAsyncImpl
import ai.llamaindex.llamacloud.services.async.ParsingServiceAsync
import ai.llamaindex.llamacloud.services.async.ParsingServiceAsyncImpl
import ai.llamaindex.llamacloud.services.async.PipelineServiceAsync
import ai.llamaindex.llamacloud.services.async.PipelineServiceAsyncImpl
import ai.llamaindex.llamacloud.services.async.ProjectServiceAsync
import ai.llamaindex.llamacloud.services.async.ProjectServiceAsyncImpl
import ai.llamaindex.llamacloud.services.async.RetrievalServiceAsync
import ai.llamaindex.llamacloud.services.async.RetrievalServiceAsyncImpl
import ai.llamaindex.llamacloud.services.async.RetrieverServiceAsync
import ai.llamaindex.llamacloud.services.async.RetrieverServiceAsyncImpl
import ai.llamaindex.llamacloud.services.async.RoleServiceAsync
import ai.llamaindex.llamacloud.services.async.RoleServiceAsyncImpl
import ai.llamaindex.llamacloud.services.async.SplitServiceAsync
import ai.llamaindex.llamacloud.services.async.SplitServiceAsyncImpl
import ai.llamaindex.llamacloud.services.async.V2ProjectServiceAsync
import ai.llamaindex.llamacloud.services.async.V2ProjectServiceAsyncImpl
import ai.llamaindex.llamacloud.services.async.WebhookConfigServiceAsync
import ai.llamaindex.llamacloud.services.async.WebhookConfigServiceAsyncImpl
import java.util.function.Consumer

class LlamaCloudClientAsyncImpl(private val clientOptions: ClientOptions) : LlamaCloudClientAsync {

    private val clientOptionsWithUserAgent =
        if (clientOptions.headers.names().contains("User-Agent")) clientOptions
        else
            clientOptions
                .toBuilder()
                .putHeader("User-Agent", "${javaClass.simpleName}/Java ${getPackageVersion()}")
                .build()

    // Pass the original clientOptions so that this client sets its own User-Agent.
    private val sync: LlamaCloudClient by lazy { LlamaCloudClientImpl(clientOptions) }

    private val withRawResponse: LlamaCloudClientAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val files: FileServiceAsync by lazy { FileServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val split: SplitServiceAsync by lazy {
        SplitServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val parsing: ParsingServiceAsync by lazy {
        ParsingServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val extract: ExtractServiceAsync by lazy {
        ExtractServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val batches: BatchServiceAsync by lazy {
        BatchServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val classify: ClassifyServiceAsync by lazy {
        ClassifyServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val configurations: ConfigurationServiceAsync by lazy {
        ConfigurationServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val webhookConfigs: WebhookConfigServiceAsync by lazy {
        WebhookConfigServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val projects: ProjectServiceAsync by lazy {
        ProjectServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val v2Projects: V2ProjectServiceAsync by lazy {
        V2ProjectServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val organizations: OrganizationServiceAsync by lazy {
        OrganizationServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val roles: RoleServiceAsync by lazy { RoleServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val dataSinks: DataSinkServiceAsync by lazy {
        DataSinkServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val extractionAgents: ExtractionAgentServiceAsync by lazy {
        ExtractionAgentServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val dataSources: DataSourceServiceAsync by lazy {
        DataSourceServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val pipelines: PipelineServiceAsync by lazy {
        PipelineServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val retrievers: RetrieverServiceAsync by lazy {
        RetrieverServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val indexes: IndexServiceAsync by lazy {
        IndexServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val retrieval: RetrievalServiceAsync by lazy {
        RetrievalServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val chat: ChatServiceAsync by lazy { ChatServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val beta: BetaServiceAsync by lazy { BetaServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val alpha: AlphaServiceAsync by lazy {
        AlphaServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    override fun sync(): LlamaCloudClient = sync

    override fun withRawResponse(): LlamaCloudClientAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): LlamaCloudClientAsync =
        LlamaCloudClientAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun files(): FileServiceAsync = files

    override fun split(): SplitServiceAsync = split

    override fun parsing(): ParsingServiceAsync = parsing

    override fun extract(): ExtractServiceAsync = extract

    override fun batches(): BatchServiceAsync = batches

    override fun classify(): ClassifyServiceAsync = classify

    override fun configurations(): ConfigurationServiceAsync = configurations

    override fun webhookConfigs(): WebhookConfigServiceAsync = webhookConfigs

    override fun projects(): ProjectServiceAsync = projects

    override fun v2Projects(): V2ProjectServiceAsync = v2Projects

    override fun organizations(): OrganizationServiceAsync = organizations

    override fun roles(): RoleServiceAsync = roles

    override fun dataSinks(): DataSinkServiceAsync = dataSinks

    override fun extractionAgents(): ExtractionAgentServiceAsync = extractionAgents

    override fun dataSources(): DataSourceServiceAsync = dataSources

    override fun pipelines(): PipelineServiceAsync = pipelines

    override fun retrievers(): RetrieverServiceAsync = retrievers

    override fun indexes(): IndexServiceAsync = indexes

    override fun retrieval(): RetrievalServiceAsync = retrieval

    override fun chat(): ChatServiceAsync = chat

    override fun beta(): BetaServiceAsync = beta

    override fun alpha(): AlphaServiceAsync = alpha

    override fun close() = clientOptions.close()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        LlamaCloudClientAsync.WithRawResponse {

        private val files: FileServiceAsync.WithRawResponse by lazy {
            FileServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val split: SplitServiceAsync.WithRawResponse by lazy {
            SplitServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val parsing: ParsingServiceAsync.WithRawResponse by lazy {
            ParsingServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val extract: ExtractServiceAsync.WithRawResponse by lazy {
            ExtractServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val batches: BatchServiceAsync.WithRawResponse by lazy {
            BatchServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val classify: ClassifyServiceAsync.WithRawResponse by lazy {
            ClassifyServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val configurations: ConfigurationServiceAsync.WithRawResponse by lazy {
            ConfigurationServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val webhookConfigs: WebhookConfigServiceAsync.WithRawResponse by lazy {
            WebhookConfigServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val projects: ProjectServiceAsync.WithRawResponse by lazy {
            ProjectServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val v2Projects: V2ProjectServiceAsync.WithRawResponse by lazy {
            V2ProjectServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val organizations: OrganizationServiceAsync.WithRawResponse by lazy {
            OrganizationServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val roles: RoleServiceAsync.WithRawResponse by lazy {
            RoleServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val dataSinks: DataSinkServiceAsync.WithRawResponse by lazy {
            DataSinkServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val extractionAgents: ExtractionAgentServiceAsync.WithRawResponse by lazy {
            ExtractionAgentServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val dataSources: DataSourceServiceAsync.WithRawResponse by lazy {
            DataSourceServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val pipelines: PipelineServiceAsync.WithRawResponse by lazy {
            PipelineServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val retrievers: RetrieverServiceAsync.WithRawResponse by lazy {
            RetrieverServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val indexes: IndexServiceAsync.WithRawResponse by lazy {
            IndexServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val retrieval: RetrievalServiceAsync.WithRawResponse by lazy {
            RetrievalServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val chat: ChatServiceAsync.WithRawResponse by lazy {
            ChatServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val beta: BetaServiceAsync.WithRawResponse by lazy {
            BetaServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val alpha: AlphaServiceAsync.WithRawResponse by lazy {
            AlphaServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): LlamaCloudClientAsync.WithRawResponse =
            LlamaCloudClientAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun files(): FileServiceAsync.WithRawResponse = files

        override fun split(): SplitServiceAsync.WithRawResponse = split

        override fun parsing(): ParsingServiceAsync.WithRawResponse = parsing

        override fun extract(): ExtractServiceAsync.WithRawResponse = extract

        override fun batches(): BatchServiceAsync.WithRawResponse = batches

        override fun classify(): ClassifyServiceAsync.WithRawResponse = classify

        override fun configurations(): ConfigurationServiceAsync.WithRawResponse = configurations

        override fun webhookConfigs(): WebhookConfigServiceAsync.WithRawResponse = webhookConfigs

        override fun projects(): ProjectServiceAsync.WithRawResponse = projects

        override fun v2Projects(): V2ProjectServiceAsync.WithRawResponse = v2Projects

        override fun organizations(): OrganizationServiceAsync.WithRawResponse = organizations

        override fun roles(): RoleServiceAsync.WithRawResponse = roles

        override fun dataSinks(): DataSinkServiceAsync.WithRawResponse = dataSinks

        override fun extractionAgents(): ExtractionAgentServiceAsync.WithRawResponse =
            extractionAgents

        override fun dataSources(): DataSourceServiceAsync.WithRawResponse = dataSources

        override fun pipelines(): PipelineServiceAsync.WithRawResponse = pipelines

        override fun retrievers(): RetrieverServiceAsync.WithRawResponse = retrievers

        override fun indexes(): IndexServiceAsync.WithRawResponse = indexes

        override fun retrieval(): RetrievalServiceAsync.WithRawResponse = retrieval

        override fun chat(): ChatServiceAsync.WithRawResponse = chat

        override fun beta(): BetaServiceAsync.WithRawResponse = beta

        override fun alpha(): AlphaServiceAsync.WithRawResponse = alpha
    }
}
