package model;

import java.io.Serializable;
import jakarta.persistence.*;
import java.math.BigDecimal;


/**
 * The persistent class for the DETALLEFACTURAS database table.
 * 
 */
@Entity
@Table(name="DETALLEFACTURAS", schema="EESCOBAR_LABS")
@NamedQuery(name="Detallefactura.findAll", query="SELECT d FROM Detallefactura d")
public class Detallefactura implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int detalleid;

	private int cantidad;

	private BigDecimal preciounitario;

	//bi-directional many-to-one association to Maestrofactura
	@ManyToOne
	@JoinColumn(name="FACTURAID")
	private Maestrofactura maestrofactura;

	//bi-directional many-to-one association to Maestroproducto
	@ManyToOne
	@JoinColumn(name="PRODUCTOID")
	private Maestroproducto maestroproducto;

	public Detallefactura() {
	}

	public int getDetalleid() {
		return this.detalleid;
	}

	public void setDetalleid(int detalleid) {
		this.detalleid = detalleid;
	}

	public int getCantidad() {
		return this.cantidad;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}

	public BigDecimal getPreciounitario() {
		return this.preciounitario;
	}

	public void setPreciounitario(BigDecimal preciounitario) {
		this.preciounitario = preciounitario;
	}

	public Maestrofactura getMaestrofactura() {
		return this.maestrofactura;
	}

	public void setMaestrofactura(Maestrofactura maestrofactura) {
		this.maestrofactura = maestrofactura;
	}

	public Maestroproducto getMaestroproducto() {
		return this.maestroproducto;
	}

	public void setMaestroproducto(Maestroproducto maestroproducto) {
		this.maestroproducto = maestroproducto;
	}

}