package com.casapellas.seguridad;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.io.Decoders;
import jakarta.enterprise.context.ApplicationScoped;

import javax.crypto.SecretKey;
import java.util.Date;


/**
	> Esta anotación CDI (Context and Dependency Injection) indica que esta clase es singleton: solo hay una instancia por aplicación.
 */
@ApplicationScoped
public class JwtProvider {

	
	/**
	 	> Es la clave secreta usada para firmar y verificar los tokens.
		> Está codificada en Base64 para que pueda convertirse fácilmente en una SecretKey.
	 */
    private final String secret = "n2z9L4eUf6x+uTmqg9wXH0yNjL5vH3azYVtnqKlzRUo=";
    
    
    /**
		> Representa la duración del token en milisegundos (en este caso, 1 hora).
		> Se usará para establecer la fecha de expiración del JWT.             
    */
    private final long expiracion = 3600000; // 1 hora

    
	/**
		> Decodifica la clave Base64 en un arreglo de bytes.
		> Genera una SecretKey válida usando jjwt para firmar o verificar el token con HMAC-SHA.
	 */    
    private SecretKey getSecretKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secret);
        return Keys.hmacShaKeyFor(keyBytes); // Esto devuelve un SecretKey compatible
    }
        

	/**
		Crea un JWT firmado con:
		
		> subject: el nombre de usuario (puedes agregar más claims si quieres).		
		> issuedAt: fecha de emisión del token.		
		> expiration: token válido por 1 hora.		
		> signWith: usa HMAC-SHA con tu SecretKey.		
		> Devuelve el token como un String.

	 */
    public String generarToken(String username) {
        return Jwts.builder()
                .subject(username)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + expiracion))
                .signWith(getSecretKey()) 
                .compact();
    }

   
    /**
	Valida un JWT firmado y:
	
		> Verifica la firma con tu SecretKey.
		> Verifica que el token no esté expirado ni alterado.
		> Extrae y retorna el subject (el nombre de usuario).
    */    
    
    public String validarToken(String token) {
        Jws<Claims> jws = Jwts.parser()
                .verifyWith(getSecretKey()) 
                .build()
                .parseSignedClaims(token);

        return jws.getPayload().getSubject();
    }
}
