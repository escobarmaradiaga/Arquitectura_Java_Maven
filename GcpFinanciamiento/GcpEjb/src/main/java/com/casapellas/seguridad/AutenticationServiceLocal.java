package com.casapellas.seguridad;

import jakarta.ejb.Local;


@Local
public interface AutenticationServiceLocal {
	boolean validarCredenciales(String username, String password);
}
