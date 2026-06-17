package org.gamesapp.rest;

import com.google.gson.Gson;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import org.gamesapp.controllers.ControllerUser;
import org.gamesapp.models.User;

@Path("user")
public class RestUser {
    private final Gson gson = new Gson();

    @Path("getAll")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAll() {
        ControllerUser cu = new ControllerUser();
        try {
            List<User> list = cu.getAll();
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
        ControllerUser cu = new ControllerUser();
        try {
            User u = gson.fromJson(json, User.class);
            u = cu.save(u);
            return Response.ok(gson.toJson(u)).build();
        } catch (Exception e) {
            return Response.ok("{\"error\":\"Error al insertar\"}").build();
        }
    }

    @Path("update")
    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response update(@QueryParam("id") int id, String json) {
        ControllerUser cu = new ControllerUser();
        try {
            User u = gson.fromJson(json, User.class);
            u.setIdUser(id);
            boolean success = cu.update(u);
            return Response.ok("{\"success\":" + success + "}").build();
        } catch (Exception e) {
            return Response.ok("{\"error\":\"Error al actualizar\"}").build();
        }
    }

    @Path("delete")
    @DELETE
    @Produces(MediaType.APPLICATION_JSON)
    public Response delete(@QueryParam("id") int id) {
        ControllerUser cu = new ControllerUser();
        try {
            boolean success = cu.delete(id);
            return Response.ok("{\"success\":" + success + "}").build();
        } catch (Exception e) {
            return Response.ok("{\"error\":\"Error al desactivar usuario\"}").build();
        }
    }
}
