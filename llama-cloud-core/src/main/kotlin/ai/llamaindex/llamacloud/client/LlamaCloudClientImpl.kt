// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloud.client

import ai.llamaindex.llamacloud.core.ClientOptions
import ai.llamaindex.llamacloud.core.getPackageVersion
import ai.llamaindex.llamacloud.services.blocking.AlphaService
import ai.llamaindex.llamacloud.services.blocking.AlphaServiceImpl
import ai.llamaindex.llamacloud.services.blocking.BatchService
import ai.llamaindex.llamacloud.services.blocking.BatchServiceImpl
import ai.llamaindex.llamacloud.services.blocking.BetaService
import ai.llamaindex.llamacloud.services.blocking.BetaServiceImpl
import ai.llamaindex.llamacloud.services.blocking.ChatService
import ai.llamaindex.llamacloud.services.blocking.ChatServiceImpl
import ai.llamaindex.llamacloud.services.blocking.ClassifyService
import ai.llamaindex.llamacloud.services.blocking.ClassifyServiceImpl
import ai.llamaindex.llamacloud.services.blocking.ConfigurationService
import ai.llamaindex.llamacloud.services.blocking.ConfigurationServiceImpl
import ai.llamaindex.llamacloud.services.blocking.DataSinkService
import ai.llamaindex.llamacloud.services.blocking.DataSinkServiceImpl
import ai.llamaindex.llamacloud.services.blocking.DataSourceService
import ai.llamaindex.llamacloud.services.blocking.DataSourceServiceImpl
import ai.llamaindex.llamacloud.services.blocking.ExtractService
import ai.llamaindex.llamacloud.services.blocking.ExtractServiceImpl
import ai.llamaindex.llamacloud.services.blocking.ExtractionAgentService
import ai.llamaindex.llamacloud.services.blocking.ExtractionAgentServiceImpl
import ai.llamaindex.llamacloud.services.blocking.FileService
import ai.llamaindex.llamacloud.services.blocking.FileServiceImpl
import ai.llamaindex.llamacloud.services.blocking.IndexService
import ai.llamaindex.llamacloud.services.blocking.IndexServiceImpl
import ai.llamaindex.llamacloud.services.blocking.OrganizationService
import ai.llamaindex.llamacloud.services.blocking.OrganizationServiceImpl
import ai.llamaindex.llamacloud.services.blocking.ParsingService
import ai.llamaindex.llamacloud.services.blocking.ParsingServiceImpl
import ai.llamaindex.llamacloud.services.blocking.PipelineService
import ai.llamaindex.llamacloud.services.blocking.PipelineServiceImpl
import ai.llamaindex.llamacloud.services.blocking.ProjectService
import ai.llamaindex.llamacloud.services.blocking.ProjectServiceImpl
import ai.llamaindex.llamacloud.services.blocking.RetrievalService
import ai.llamaindex.llamacloud.services.blocking.RetrievalServiceImpl
import ai.llamaindex.llamacloud.services.blocking.RetrieverService
import ai.llamaindex.llamacloud.services.blocking.RetrieverServiceImpl
import ai.llamaindex.llamacloud.services.blocking.RoleService
import ai.llamaindex.llamacloud.services.blocking.RoleServiceImpl
import ai.llamaindex.llamacloud.services.blocking.SplitService
import ai.llamaindex.llamacloud.services.blocking.SplitServiceImpl
import ai.llamaindex.llamacloud.services.blocking.V2ProjectService
import ai.llamaindex.llamacloud.services.blocking.V2ProjectServiceImpl
import ai.llamaindex.llamacloud.services.blocking.WebhookConfigService
import ai.llamaindex.llamacloud.services.blocking.WebhookConfigServiceImpl
import java.util.function.Consumer

class LlamaCloudClientImpl(private val clientOptions: ClientOptions) : LlamaCloudClient {

    private val clientOptionsWithUserAgent =
        if (clientOptions.headers.names().contains("User-Agent")) clientOptions
        else
            clientOptions
                .toBuilder()
                .putHeader("User-Agent", "${javaClass.simpleName}/Java ${getPackageVersion()}")
                .build()

    // Pass the original clientOptions so that this client sets its own User-Agent.
    private val async: LlamaCloudClientAsync by lazy { LlamaCloudClientAsyncImpl(clientOptions) }

    private val withRawResponse: LlamaCloudClient.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val files: FileService by lazy { FileServiceImpl(clientOptionsWithUserAgent) }

    private val split: SplitService by lazy { SplitServiceImpl(clientOptionsWithUserAgent) }

    private val parsing: ParsingService by lazy { ParsingServiceImpl(clientOptionsWithUserAgent) }

    private val extract: ExtractService by lazy { ExtractServiceImpl(clientOptionsWithUserAgent) }

    private val batches: BatchService by lazy { BatchServiceImpl(clientOptionsWithUserAgent) }

    private val classify: ClassifyService by lazy {
        ClassifyServiceImpl(clientOptionsWithUserAgent)
    }

    private val configurations: ConfigurationService by lazy {
        ConfigurationServiceImpl(clientOptionsWithUserAgent)
    }

    private val webhookConfigs: WebhookConfigService by lazy {
        WebhookConfigServiceImpl(clientOptionsWithUserAgent)
    }

    private val projects: ProjectService by lazy { ProjectServiceImpl(clientOptionsWithUserAgent) }

    private val v2Projects: V2ProjectService by lazy {
        V2ProjectServiceImpl(clientOptionsWithUserAgent)
    }

    private val organizations: OrganizationService by lazy {
        OrganizationServiceImpl(clientOptionsWithUserAgent)
    }

    private val roles: RoleService by lazy { RoleServiceImpl(clientOptionsWithUserAgent) }

    private val dataSinks: DataSinkService by lazy {
        DataSinkServiceImpl(clientOptionsWithUserAgent)
    }

    private val extractionAgents: ExtractionAgentService by lazy {
        ExtractionAgentServiceImpl(clientOptionsWithUserAgent)
    }

    private val dataSources: DataSourceService by lazy {
        DataSourceServiceImpl(clientOptionsWithUserAgent)
    }

    private val pipelines: PipelineService by lazy {
        PipelineServiceImpl(clientOptionsWithUserAgent)
    }

    private val retrievers: RetrieverService by lazy {
        RetrieverServiceImpl(clientOptionsWithUserAgent)
    }

    private val indexes: IndexService by lazy { IndexServiceImpl(clientOptionsWithUserAgent) }

    private val retrieval: RetrievalService by lazy {
        RetrievalServiceImpl(clientOptionsWithUserAgent)
    }

    private val chat: ChatService by lazy { ChatServiceImpl(clientOptionsWithUserAgent) }

    private val beta: BetaService by lazy { BetaServiceImpl(clientOptionsWithUserAgent) }

    private val alpha: AlphaService by lazy { AlphaServiceImpl(clientOptionsWithUserAgent) }

    override fun async(): LlamaCloudClientAsync = async

    override fun withRawResponse(): LlamaCloudClient.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): LlamaCloudClient =
        LlamaCloudClientImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun files(): FileService = files

    override fun split(): SplitService = split

    override fun parsing(): ParsingService = parsing

    override fun extract(): ExtractService = extract

    override fun batches(): BatchService = batches

    override fun classify(): ClassifyService = classify

    override fun configurations(): ConfigurationService = configurations

    override fun webhookConfigs(): WebhookConfigService = webhookConfigs

    override fun projects(): ProjectService = projects

    override fun v2Projects(): V2ProjectService = v2Projects

    override fun organizations(): OrganizationService = organizations

    override fun roles(): RoleService = roles

    override fun dataSinks(): DataSinkService = dataSinks

    override fun extractionAgents(): ExtractionAgentService = extractionAgents

    override fun dataSources(): DataSourceService = dataSources

    override fun pipelines(): PipelineService = pipelines

    override fun retrievers(): RetrieverService = retrievers

    override fun indexes(): IndexService = indexes

    override fun retrieval(): RetrievalService = retrieval

    override fun chat(): ChatService = chat

    override fun beta(): BetaService = beta

    override fun alpha(): AlphaService = alpha

    override fun close() = clientOptions.close()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        LlamaCloudClient.WithRawResponse {

        private val files: FileService.WithRawResponse by lazy {
            FileServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val split: SplitService.WithRawResponse by lazy {
            SplitServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val parsing: ParsingService.WithRawResponse by lazy {
            ParsingServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val extract: ExtractService.WithRawResponse by lazy {
            ExtractServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val batches: BatchService.WithRawResponse by lazy {
            BatchServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val classify: ClassifyService.WithRawResponse by lazy {
            ClassifyServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val configurations: ConfigurationService.WithRawResponse by lazy {
            ConfigurationServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val webhookConfigs: WebhookConfigService.WithRawResponse by lazy {
            WebhookConfigServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val projects: ProjectService.WithRawResponse by lazy {
            ProjectServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val v2Projects: V2ProjectService.WithRawResponse by lazy {
            V2ProjectServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val organizations: OrganizationService.WithRawResponse by lazy {
            OrganizationServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val roles: RoleService.WithRawResponse by lazy {
            RoleServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val dataSinks: DataSinkService.WithRawResponse by lazy {
            DataSinkServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val extractionAgents: ExtractionAgentService.WithRawResponse by lazy {
            ExtractionAgentServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val dataSources: DataSourceService.WithRawResponse by lazy {
            DataSourceServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val pipelines: PipelineService.WithRawResponse by lazy {
            PipelineServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val retrievers: RetrieverService.WithRawResponse by lazy {
            RetrieverServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val indexes: IndexService.WithRawResponse by lazy {
            IndexServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val retrieval: RetrievalService.WithRawResponse by lazy {
            RetrievalServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val chat: ChatService.WithRawResponse by lazy {
            ChatServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val beta: BetaService.WithRawResponse by lazy {
            BetaServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val alpha: AlphaService.WithRawResponse by lazy {
            AlphaServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): LlamaCloudClient.WithRawResponse =
            LlamaCloudClientImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun files(): FileService.WithRawResponse = files

        override fun split(): SplitService.WithRawResponse = split

        override fun parsing(): ParsingService.WithRawResponse = parsing

        override fun extract(): ExtractService.WithRawResponse = extract

        override fun batches(): BatchService.WithRawResponse = batches

        override fun classify(): ClassifyService.WithRawResponse = classify

        override fun configurations(): ConfigurationService.WithRawResponse = configurations

        override fun webhookConfigs(): WebhookConfigService.WithRawResponse = webhookConfigs

        override fun projects(): ProjectService.WithRawResponse = projects

        override fun v2Projects(): V2ProjectService.WithRawResponse = v2Projects

        override fun organizations(): OrganizationService.WithRawResponse = organizations

        override fun roles(): RoleService.WithRawResponse = roles

        override fun dataSinks(): DataSinkService.WithRawResponse = dataSinks

        override fun extractionAgents(): ExtractionAgentService.WithRawResponse = extractionAgents

        override fun dataSources(): DataSourceService.WithRawResponse = dataSources

        override fun pipelines(): PipelineService.WithRawResponse = pipelines

        override fun retrievers(): RetrieverService.WithRawResponse = retrievers

        override fun indexes(): IndexService.WithRawResponse = indexes

        override fun retrieval(): RetrievalService.WithRawResponse = retrieval

        override fun chat(): ChatService.WithRawResponse = chat

        override fun beta(): BetaService.WithRawResponse = beta

        override fun alpha(): AlphaService.WithRawResponse = alpha
    }
}
