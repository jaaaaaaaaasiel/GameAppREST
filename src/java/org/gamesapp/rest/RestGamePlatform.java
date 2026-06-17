package org.gamesapp.rest;

import com.google.gson.Gson;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.gamesapp.controllers.ControllerGamePlatform;
import org.gamesapp.models.GamePlatform;

@Path("gameplatform")
public class RestGamePlatform {
    private final Gson gson = new Gson();

    @Path("addPlatform")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response addPlatform(String json) {
        ControllerGamePlatform cgp = new ControllerGamePlatform();
        try {
            GamePlatform gp = gson.fromJson(json, GamePlatform.class);
            gp = cgp.addPlatformToGame(gp);
            return Response.ok(gson.toJson(gp)).build();
        } catch (Exception e) {
            return Response.ok("{\"error\":\"Error al asociar plataforma\"}").build();
        }
    }

    @Path("removePlatform")
    @DELETE
    @Produces(MediaType.APPLICATION_JSON)
    public Response removePlatform(@QueryParam("idGame") int idGame, @QueryParam("idPlatform") int idPlatform) {
        ControllerGamePlatform cgp = new ControllerGamePlatform();
        try {
            boolean success = cgp.removePlatformFromGame(idGame, idPlatform);
            return Response.ok("{\"success\":" + success + "}").build();
        } catch (Exception e) {
            return Response.ok("{\"error\":\"Error al desvincular plataforma\"}").build();
        }
    }
}
