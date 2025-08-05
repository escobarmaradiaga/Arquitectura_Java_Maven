package com.casapellas.seguridad;


import jakarta.ejb.Stateless;


@Stateless
public class AutenticationService implements AutenticationServiceLocal{

//    public String login(String username, String password) {
//        // Validación básica (puedes usar repositorio en producción)
//        if ("admin".equals(username) && "1234".equals(password)) {
//            return jwtProvider.generarToken(username);
//        }
//        throw new RuntimeException("Credenciales inválidas");
//    }
//	
    
    public boolean validarCredenciales(String username, String password) {
//        Usuario user = em.find(Usuario.class, username);
//        return user != null && user.getPassword().equals(password);
    	return ("admin".equals(username) && "1234".equals(password));
    }
	
}
