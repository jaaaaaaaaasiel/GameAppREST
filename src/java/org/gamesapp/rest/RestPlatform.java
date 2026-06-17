package org.gamesapp.rest;

import com.google.gson.Gson;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import org.gamesapp.controllers.ControllerPlatform;
import org.gamesapp.models.Platform;

@Path("platform")
public class RestPlatform {
    private final Gson gson = new Gson();

    @Path("getAll")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAll() {
        ControllerPlatform cp = new ControllerPlatform();
        try {
            List<Platform> list = cp.getAll();
            return Response.ok(gson.toJson(list)).build();
        } catch (Exception e) {
            return Response.ok("{\"error\":\"Error al consultar\"}").build();
        }
    }

    @Path("save")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response save(String json) {
        ControllerPlatform cp = new ControllerPlatform();
        try {
            Platform p = gson.fromJson(json, Platform.class);
            p = cp.save(p);
            return Response.ok(gson.toJson(p)).build();
        } catch (Exception e) {
            return Response.ok("{\"error\":\"Error al insertar\"}").build();
        }
    }

    @Path("update")
    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response update(@QueryParam("id") int id, String json) {
        ControllerPlatform cp = new ControllerPlatform();
        try {
            Platform p = gson.fromJson(json, Platform.class);
            p.setIdPlatform(id);
            boolean success = cp.update(p);
            return Response.ok("{\"success\":" + success + "}").build();
        } catch (Exception e) {
            return Response.ok("{\"error\":\"Error al actualizar\"}").build();
        }
    }

    @Path("delete")
    @DELETE
    @Produces(MediaType.APPLICATION_JSON)
    public Response delete(@QueryParam("id") int id) {
        ControllerPlatform cp = new ControllerPlatform();
        try {
            boolean success = cp.delete(id);
            return Response.ok("{\"success\":" + success + "}").build();
        } catch (Exception e) {
            return Response.ok("{\"error\":\"Error al eliminar\"}").build();
        }
    }
}
