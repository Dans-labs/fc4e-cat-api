package org.grnet.cat.api.endpoints;

import jakarta.validation.Valid;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.enums.SchemaType;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.parameters.Parameter;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import org.grnet.cat.dtos.InformativeResponse;

@Path("/v1/guidance")
//@Authenticated
//@SecurityScheme(securitySchemeName = "Authentication",
//        description = "JWT token",
//        type = SecuritySchemeType.HTTP,
//        scheme = "bearer",
//        bearerFormat = "JWT",
//        in = SecuritySchemeIn.HEADER)

public class GuidanceEndpoint {

    public static final String GUIDANCE = "Guidance";

    @Tag(name = GUIDANCE)
    @Operation(
            summary = "Retrieve available guidance by type.",
            description = "Some Guidance endpoint that retrieves available guidance by type. ")
    @APIResponse(
            responseCode = "200",
            description = "Some guidance.",
            content = @Content(schema = @Schema(
                    type = SchemaType.OBJECT,
                    implementation = InformativeResponse.class)))
    @APIResponse(
            responseCode = "401",
            description = "User has not been authenticated.",
            content = @Content(schema = @Schema(
                    type = SchemaType.OBJECT,
                    implementation = InformativeResponse.class)))
    @APIResponse(
            responseCode = "403",
            description = "Not permitted.",
            content = @Content(schema = @Schema(
                    type = SchemaType.OBJECT,
                    implementation = InformativeResponse.class)))
    @APIResponse(
            responseCode = "500",
            description = "Internal Server Error.",
            content = @Content(schema = @Schema(
                    type = SchemaType.OBJECT,
                    implementation = InformativeResponse.class)))
//    @SecurityRequirement(name = "Authentication")
    @GET
    @Path("/typology/{pgid}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response findGuidanceById(@Parameter(
        description = "The pid_graph ID of the Guidance type to retrieve.",
        required = true,
        example = "pid_graph:6279AE43",
        schema = @Schema(type = SchemaType.STRING)) @PathParam("pgid")
    @Valid String pgid) {

        var response = new InformativeResponse();
        response.code = 200;
        response.message = "Success for retrieving guidance by type: " + pgid;

        return Response.ok().entity(response).build();
    }

}
