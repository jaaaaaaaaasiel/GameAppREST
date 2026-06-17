package org.gamesapp.rest;

import com.google.gson.Gson;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import org.gamesapp.controllers.ControllerCategory;
import org.gamesapp.models.Category;

@Path("category")
public class RestCategory {
    private final Gson gson = new Gson();

    @Path("getAll")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAll() {
        ControllerCategory cc = new ControllerCategory();
        try {
            List<Category> list = cc.getAll();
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
        ControllerCategory cc = new ControllerCategory();
        try {
            Category c = gson.fromJson(json, Category.class);
            c = cc.save(c);
            return Response.ok(gson.toJson(c)).build();
        } catch (Exception e) {
            return Response.ok("{\"error\":\"Error al insertar\"}").build();
        }
    }

    @Path("update")
    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response update(@QueryParam("id") int id, String json) {
        ControllerCategory cc = new ControllerCategory();
        try {
            Category c = gson.fromJson(json, Category.class);
            c.setIdCategory(id);
            boolean success = cc.update(c);
            return Response.ok("{\"success\":" + success + "}").build();
        } catch (Exception e) {
            return Response.ok("{\"error\":\"Error al actualizar\"}").build();
        }
    }

    @Path("delete")
    @DELETE
    @Produces(MediaType.APPLICATION_JSON)
    public Response delete(@QueryParam("id") int id) {
        ControllerCategory cc = new ControllerCategory();
        try {
            boolean success = cc.delete(id);
            return Response.ok("{\"success\":" + success + "}").build();
        } catch (Exception e) {
            return Response.ok("{\"error\":\"Error al eliminar\"}").build();
        }
    }
}
