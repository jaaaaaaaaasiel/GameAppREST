package org.gamesapp.rest;

import com.google.gson.Gson;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import org.gamesapp.controllers.ControllerReview;
import org.gamesapp.models.Review;

@Path("review")
public class RestReview {
    private final Gson gson = new Gson();

    @Path("getAll")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAll() {
        ControllerReview cr = new ControllerReview();
        try {
            List<Review> list = cr.getAll();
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
        ControllerReview cr = new ControllerReview();
        try {
            Review r = gson.fromJson(json, Review.class);
            r = cr.save(r);
            return Response.ok(gson.toJson(r)).build();
        } catch (Exception e) {
            return Response.ok("{\"error\":\"Error al insertar\"}").build();
        }
    }

    @Path("update")
    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response update(@QueryParam("id") int id, String json) {
        ControllerReview cr = new ControllerReview();
        try {
            Review r = gson.fromJson(json, Review.class);
            r.setIdReview(id);
            boolean success = cr.update(r);
            return Response.ok("{\"success\":" + success + "}").build();
        } catch (Exception e) {
            return Response.ok("{\"error\":\"Error al actualizar\"}").build();
        }
    }

    @Path("delete")
    @DELETE
    @Produces(MediaType.APPLICATION_JSON)
    public Response delete(@QueryParam("id") int id) {
        ControllerReview cr = new ControllerReview();
        try {
            boolean success = cr.delete(id);
            return Response.ok("{\"success\":" + success + "}").build();
        } catch (Exception e) {
            return Response.ok("{\"error\":\"Error al eliminar\"}").build();
        }
    }
}
