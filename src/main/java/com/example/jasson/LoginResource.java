package com.example.jasson;

import io.quarkus.elytron.security.common.BcryptUtil;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.Map;



@Path("/login")
public class LoginResource {

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response login(LoginRequest datos) {
        Usuario usuario = Usuario.find("correo", datos.correo()).firstResult();

        if (usuario == null || !BcryptUtil.matches(datos.password(), usuario.password)) {
            return Response.status(Response.Status.UNAUTHORIZED)
                    .entity(Map.of("mensaje", "Credenciales incorrectas"))
                    .build();
        }

        return Response.ok(Map.of("mensaje", "Login correcto", "nombre", usuario.nombre)).build();
    }
}