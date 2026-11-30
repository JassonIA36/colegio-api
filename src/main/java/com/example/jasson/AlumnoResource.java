package com.example.jasson;

import jakarta.transaction.Transactional;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import java.util.List;
import io.quarkus.elytron.security.common.BcryptUtil;
import jakarta.validation.Valid;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import java.util.Map;
import lombok.extern.jbosslog.JBossLog;

@JBossLog
@Path("/alumnos")
public class AlumnoResource {
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Alumno> listar() {

        return Alumno.listAll();

    }

    @POST
    @Transactional
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Alumno crear(@Valid Alumno alumno) {
        if (Usuario.count("correo", alumno.correo) > 0) {
            throw new WebApplicationException(
                    Response.status(Response.Status.CONFLICT)
                            .entity(Map.of("mensaje", "Ya existe un usuario con ese correo"))
                            .build());
        }
        alumno.password = BcryptUtil.bcryptHash(alumno.password);
        alumno.persist();
        log.info("Alumno registrado: " + alumno.correo);
        return alumno;
    }

    @PUT
    @Path("/{id}")
    @Transactional
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Alumno actualizar(@PathParam("id") Long id, Alumno datos) {
        Alumno alumno = Alumno.findById(id);
        if (alumno == null) {
            throw new NotFoundException("El alumno no existe");
        }
        alumno.nombre = datos.nombre;
        alumno.grado = datos.grado;
        return alumno;
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public void borrar(@PathParam("id") Long id) {
        Alumno alumno = Alumno.findById(id);
        if (alumno == null) {
            throw new NotFoundException("El alumno no existe");
        }
        Nota.delete("alumno.id", id);
        alumno.delete();
    }
}
