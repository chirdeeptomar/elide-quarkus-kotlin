package com.empyrean.elide

import jakarta.annotation.Priority
import jakarta.enterprise.context.ApplicationScoped
import jakarta.enterprise.inject.Alternative
import jakarta.enterprise.inject.Produces
import jakarta.inject.Inject
import jakarta.inject.Named
import org.eclipse.microprofile.config.inject.ConfigProperty

import com.yahoo.elide.Elide
import com.yahoo.elide.swagger.OpenApiBuilder
import com.yahoo.elide.swagger.resources.ApiDocsEndpoint
import io.swagger.v3.oas.models.info.Info
import io.swagger.v3.oas.models.servers.Server

@ApplicationScoped
@Alternative
@Priority(1)
class ElideSetting {

    @Inject
    @Named("elide")
    lateinit var elide: Elide

    @ConfigProperty(name = "elide.json-api.path", defaultValue = "/api/v1")
    lateinit var jsonApiPath: String

    @ConfigProperty(name = "elide.json-api.title", defaultValue = "Elide API")
    lateinit var apiTitle: String

    @Produces
    @Named("apiDocs")
    @ApplicationScoped
    fun buildSwagger(): List<ApiDocsEndpoint.ApiDocsRegistration> {
        val dictionary = elide.elideSettings.entityDictionary
        val docs = mutableListOf<ApiDocsEndpoint.ApiDocsRegistration>()

        dictionary.getApiVersions().forEach { apiVersion ->
            val info = Info().title(apiTitle).version(apiVersion)
            val builder = OpenApiBuilder(dictionary).apiVersion(apiVersion)
            val openApi = builder.build().info(info).addServersItem(Server().url(jsonApiPath))
            docs.add(ApiDocsEndpoint.ApiDocsRegistration("api", { openApi }, apiVersion))
        }

        return docs
    }
}
