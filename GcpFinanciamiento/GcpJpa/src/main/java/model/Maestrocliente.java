package model;

import java.io.Serializable;
import jakarta.persistence.*;
import java.util.List;


/**
 * The persistent class for the MAESTROCLIENTES database table.
 * 
 */
@Entity
@Table(name="MAESTROCLIENTES", schema="EESCOBAR_LABS")
@NamedQuery(name="Maestrocliente.findAll", query="SELECT m FROM Maestrocliente m")
public class Maestrocliente implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int clienteid;

	private String apellido;

	private String direccion;

	private String email;

	private String nombre;

	private String telefono;

	//bi-directional many-to-one association to Maestrofactura
	@OneToMany(mappedBy="maestrocliente")
	private List<Maestrofactura> maestrofacturas;

	//bi-directional many-to-one association to Maestropedido
	@OneToMany(mappedBy="maestrocliente")
	private List<Maestropedido> maestropedidos;

	public Maestrocliente() {
	}

	public int getClienteid() {
		return this.clienteid;
	}

	public void setClienteid(int clienteid) {
		this.clienteid = clienteid;
	}

	public String getApellido() {
		return this.apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public String getDireccion() {
		return this.direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public String getEmail() {
		return this.email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getNombre() {
		return this.nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getTelefono() {
		return this.telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public List<Maestrofactura> getMaestrofacturas() {
		return this.maestrofacturas;
	}

	public void setMaestrofacturas(List<Maestrofactura> maestrofacturas) {
		this.maestrofacturas = maestrofacturas;
	}

	public Maestrofactura addMaestrofactura(Maestrofactura maestrofactura) {
		getMaestrofacturas().add(maestrofactura);
		maestrofactura.setMaestrocliente(this);

		return maestrofactura;
	}

	public Maestrofactura removeMaestrofactura(Maestrofactura maestrofactura) {
		getMaestrofacturas().remove(maestrofactura);
		maestrofactura.setMaestrocliente(null);

		return maestrofactura;
	}

	public List<Maestropedido> getMaestropedidos() {
		return this.maestropedidos;
	}

	public void setMaestropedidos(List<Maestropedido> maestropedidos) {
		this.maestropedidos = maestropedidos;
	}

	public Maestropedido addMaestropedido(Maestropedido maestropedido) {
		getMaestropedidos().add(maestropedido);
		maestropedido.setMaestrocliente(this);

		return maestropedido;
	}

	public Maestropedido removeMaestropedido(Maestropedido maestropedido) {
		getMaestropedidos().remove(maestropedido);
		maestropedido.setMaestrocliente(null);

		return maestropedido;
	}

}