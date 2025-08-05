package com.seguridad.api;


import com.casapellas.seguridad.AutenticationService;
import com.casapellas.seguridad.AutenticationServiceLocal;
import com.casapellas.seguridad.JwtProvider;

import jakarta.ejb.EJB;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;

@Path("/login")
public class AuthResource {


	@EJB
	 private AutenticationServiceLocal  authService;
	
    @Inject
    private JwtProvider jwtProvider;
    
	
    public static class Credenciales {
        public String username;
        public String password;
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response login(Credenciales cred) {
        if (authService.validarCredenciales(cred.username, cred.password)) {
            String token = jwtProvider.generarToken(cred.username);
            return Response.ok().header(HttpHeaders.AUTHORIZATION, "Bearer " + token).build();
        } else {
            return Response.status(Response.Status.UNAUTHORIZED).build();
        }
    }
	
}
