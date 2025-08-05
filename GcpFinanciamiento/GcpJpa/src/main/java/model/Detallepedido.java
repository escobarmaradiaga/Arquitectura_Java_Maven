package model;

import java.io.Serializable;
import jakarta.persistence.*;
import java.math.BigDecimal;


/**
 * The persistent class for the DETALLEPEDIDOS database table.
 * 
 */
@Entity
@Table(name="DETALLEPEDIDOS", schema="EESCOBAR_LABS")
@NamedQuery(name="Detallepedido.findAll", query="SELECT d FROM Detallepedido d")
public class Detallepedido implements Serializable {
	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private DetallepedidoPK id;

	private int cantidad;

	private BigDecimal precio;

	//bi-directional many-to-one association to Maestropedido
	@ManyToOne
	@JoinColumn(name="PEDIDOID")
	private Maestropedido maestropedido;

	//bi-directional many-to-one association to Maestroproducto
	@ManyToOne
	@JoinColumn(name="PRODUCTOID")
	private Maestroproducto maestroproducto;

	public Detallepedido() {
	}

	public DetallepedidoPK getId() {
		return this.id;
	}

	public void setId(DetallepedidoPK id) {
		this.id = id;
	}

	public int getCantidad() {
		return this.cantidad;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}

	public BigDecimal getPrecio() {
		return this.precio;
	}

	public void setPrecio(BigDecimal precio) {
		this.precio = precio;
	}

	public Maestropedido getMaestropedido() {
		return this.maestropedido;
	}

	public void setMaestropedido(Maestropedido maestropedido) {
		this.maestropedido = maestropedido;
	}

	public Maestroproducto getMaestroproducto() {
		return this.maestroproducto;
	}

	public void setMaestroproducto(Maestroproducto maestroproducto) {
		this.maestroproducto = maestroproducto;
	}

}