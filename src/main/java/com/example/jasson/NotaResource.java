package com.example.jasson;

import jakarta.transaction.Transactional;
import jakarta.ws.rs.BadRequestException;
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

@Path("/notas")
public class NotaResource {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Nota> listar() {
        return Nota.listAll();
    }

    @POST
    @Transactional
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Nota crear(Nota nota) {
        if (nota.alumno == null || nota.alumno.id == null) {
            throw new BadRequestException("Debes indicar el alumno de la nota");
        }
        if (nota.materia == null || nota.materia.id == null) {
            throw new BadRequestException("Debes indicar la materia de la nota");
        }
        if (nota.valor < 0 || nota.valor > 5) {
            throw new BadRequestException("La nota debe ser entre 0 y 5");
        }
        Alumno alumno = Alumno.findById(nota.alumno.id);
        if (alumno == null) {
            throw new NotFoundException("El alumno no existe");
        }
        Materia materia = Materia.findById(nota.materia.id);
        if (materia == null) {
            throw new NotFoundException("La materia no existe");
        }
        nota.alumno = alumno;
        nota.materia = materia;
        nota.persist();
        return nota;
    }

    @PUT
    @Path("/{id}")
    @Transactional
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Nota actualizar(@PathParam("id") Long id, Nota datos) {
        Nota nota = Nota.findById(id);
        if (nota == null) {
            throw new NotFoundException("La nota no existe");
        }
        if (datos.valor < 0 || datos.valor > 5) {
            throw new BadRequestException("La nota debe ser entre 0 y 5");
        }
        nota.valor = datos.valor;
        return nota;
    }
        @DELETE
    @Path("/{id}")
    @Transactional
    public void borrar(@PathParam("id") Long id) {
        Nota nota = Nota.findById(id);
        if (nota == null) {
            throw new NotFoundException("La nota no existe");
        }
        nota.delete();
    }
}
