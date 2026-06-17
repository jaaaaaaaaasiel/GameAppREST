package org.gamesapp.rest;

import com.google.gson.Gson;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import org.gamesapp.controllers.ControllerGame;
import org.gamesapp.models.Game;

@Path("game")
public class RestGame {
    private final Gson gson = new Gson();

    @Path("getAll")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAll() {
        ControllerGame cg = new ControllerGame();
        try {
            List<Game> list = cg.getAll();
            return Response.ok(gson.toJson(list)).build();
        } catch (Exception e) {
            return Response.ok("{\"error\":\"Error al consultar los videojuegos\"}").build();
        }
    }

    @Path("getById")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getById(@QueryParam("id") int id) {
        ControllerGame cg = new ControllerGame();
        try {
            Game g = cg.getById(id);
            return Response.ok(gson.toJson(g)).build();
        } catch (Exception e) {
            return Response.ok("{\"error\":\"Error al buscar por ID\"}").build();
        }
    }

    @Path("getByPlatform")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getByPlatform(@QueryParam("idPlatform") int idPlatform) {
        ControllerGame cg = new ControllerGame();
        try {
            List<Game> list = cg.getByPlatform(idPlatform);
            return Response.ok(gson.toJson(list)).build();
        } catch (Exception e) {
            return Response.ok("{\"error\":\"Error al buscar por plataforma\"}").build();
        }
    }

    @Path("save")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response save(String json) {
        ControllerGame cg = new ControllerGame();
        try {
            Game g = gson.fromJson(json, Game.class);
            g = cg.save(g);
            return Response.ok(gson.toJson(g)).build();
        } catch (Exception e) {
            return Response.ok("{\"error\":\"Error al insertar\"}").build();
        }
    }

    @Path("update")
    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response update(@QueryParam("id") int id, String json) {
        ControllerGame cg = new ControllerGame();
        try {
            Game g = gson.fromJson(json, Game.class);
            g.setIdGame(id);
            boolean success = cg.update(g);
            return Response.ok("{\"success\":" + success + "}").build();
        } catch (Exception e) {
            return Response.ok("{\"error\":\"Error al actualizar\"}").build();
        }
    }

    @Path("delete")
    @DELETE
    @Produces(MediaType.APPLICATION_JSON)
    public Response delete(@QueryParam("id") int id) {
        ControllerGame cg = new ControllerGame();
        try {
            boolean success = cg.delete(id);
            return Response.ok("{\"success\":" + success + "}").build();
        } catch (Exception e) {
            return Response.ok("{\"error\":\"Error al eliminar\"}").build();
        }
    }
    
    @Path("getByCategory")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getByCategory(@QueryParam("idCategory") int idCategory) {
        ControllerGame cg = new ControllerGame();
        try {
            List<Game> list = cg.getByCategory(idCategory);
            return Response.ok(gson.toJson(list)).build();
        } catch (Exception e) {
            return Response.ok("{\"error\":\"Error al consultar juegos por categoría\"}").build();
        }
    }

    @Path("getByDeveloper")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getByDeveloper(@QueryParam("idDeveloper") int idDeveloper) {
        ControllerGame cg = new ControllerGame();
        try {
            List<Game> list = cg.getByDeveloper(idDeveloper);
            return Response.ok(gson.toJson(list)).build();
        } catch (Exception e) {
            return Response.ok("{\"error\":\"Error al consultar juegos por desarrollador\"}").build();
        }
    }
}