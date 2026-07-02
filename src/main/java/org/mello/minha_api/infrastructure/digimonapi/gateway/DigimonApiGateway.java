package org.mello.minha_api.infrastructure.digimonapi.gateway;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import org.mello.minha_api.infrastructure.digimonapi.dto.DigimonApiListResponse;

@Path("/api/v1")
@RegisterRestClient(configKey = "service.digimonapi-base")
@Produces(MediaType.APPLICATION_JSON)
public interface DigimonApiGateway {
    @GET
    @Path("/digimon")
    DigimonApiListResponse listDigimons(@QueryParam() int x, @QueryParam() int y);

}
