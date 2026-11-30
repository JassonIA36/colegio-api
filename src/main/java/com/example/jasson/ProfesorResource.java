package com.example.jasson;

import jakarta.transaction.Transactional;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.List;
import io.quarkus.elytron.security.common.BcryptUtil;
import jakarta.validation.Valid;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import java.util.Map;

@Path("/profesores")
public class ProfesorResource {
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Profesor> listar() {
        return Profesor.listAll();

    }

    @POST
    @Transactional
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Profesor crear(@Valid Profesor profesor) {
        if (Usuario.count("correo", profesor.correo) > 0) {
            throw new WebApplicationException(
                    Response.status(Response.Status.CONFLICT)
                            .entity(Map.of("mensaje", "Ya existe un usuario con ese correo"))
                            .build());
        }
        profesor.password = BcryptUtil.bcryptHash(profesor.password);
        profesor.persist();
        return profesor;
    }

    @PUT
    @Path("/{id}")
    @Transactional
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Profesor actualizar(@PathParam("id") Long id, Profesor datos) {
        Profesor profesor = Profesor.findById(id);
        if (profesor == null) {
            throw new NotFoundException("El profesor no existe");
        }
        profesor.nombre = datos.nombre;
        profesor.especialidad = datos.especialidad;
        return profesor;
    }
        @DELETE
    @Path("/{id}")
    @Transactional
    public void borrar(@PathParam("id") Long id) {
        Profesor profesor = Profesor.findById(id);
        if (profesor == null) {
            throw new NotFoundException("El profesor no existe");
        }
        List<Materia> materias = Materia.list("profesor.id", id);
        for (Materia materia : materias) {
            Nota.delete("materia.id", materia.id);
            materia.delete();
        }
        profesor.delete();
    }
}
