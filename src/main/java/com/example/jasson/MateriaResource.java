package com.example.jasson;

import jakarta.transaction.Transactional;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.List;
import jakarta.ws.rs.NotFoundException;

@Path("/materias")
public class MateriaResource {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Materia> listar() {
        return Materia.listAll();
    }

    @POST
    @Transactional
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Materia crear(Materia materia) {
        if (materia.profesor == null || materia.profesor.id == null) {
            throw new BadRequestException("Debes indicar el profesor de la materia");
        }
        Profesor profesor = Profesor.findById(materia.profesor.id);
        if (profesor == null) {
            throw new NotFoundException("El profesor no existe");
        }
        materia.profesor = profesor;
        materia.persist();
        return materia;
    }

    @PUT
    @Path("/{id}")
    @Transactional
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Materia actualizar(@PathParam("id") Long id, Materia datos) {
        Materia materia = Materia.findById(id);
        if (materia == null) {
            throw new NotFoundException("La materia no existe");
        }
        materia.nombre = datos.nombre;
        if (datos.profesor != null && datos.profesor.id != null) {
            Profesor profesor = Profesor.findById(datos.profesor.id);
            if (profesor == null) {
                throw new NotFoundException("El profesor no existe");
            }
            materia.profesor = profesor;
        }
        return materia;
    }
        @DELETE
    @Path("/{id}")
    @Transactional
    public void borrar(@PathParam("id") Long id) {
        Materia materia = Materia.findById(id);
        if (materia == null) {
            throw new NotFoundException("La materia no existe");
        }
        Nota.delete("materia.id", id);
        materia.delete();
    }
    
}
