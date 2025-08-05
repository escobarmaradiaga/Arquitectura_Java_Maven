package model;

import java.io.Serializable;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;


/**
 * The persistent class for the MAESTROFACTURAS database table.
 * 
 */
@Entity
@Table(name="MAESTROFACTURAS", schema="EESCOBAR_LABS")
@NamedQuery(name="Maestrofactura.findAll", query="SELECT m FROM Maestrofactura m")
public class Maestrofactura implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int facturaid;

	@Temporal(TemporalType.DATE)
	private Date fecha;

	private BigDecimal total;

	//bi-directional many-to-one association to Detallefactura
	@OneToMany(mappedBy="maestrofactura")
	private List<Detallefactura> detallefacturas;

	//bi-directional many-to-one association to Maestrocliente
	@ManyToOne
	@JoinColumn(name="CLIENTEID")
	private Maestrocliente maestrocliente;

	public Maestrofactura() {
	}

	public int getFacturaid() {
		return this.facturaid;
	}

	public void setFacturaid(int facturaid) {
		this.facturaid = facturaid;
	}

	public Date getFecha() {
		return this.fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public BigDecimal getTotal() {
		return this.total;
	}

	public void setTotal(BigDecimal total) {
		this.total = total;
	}

	public List<Detallefactura> getDetallefacturas() {
		return this.detallefacturas;
	}

	public void setDetallefacturas(List<Detallefactura> detallefacturas) {
		this.detallefacturas = detallefacturas;
	}

	public Detallefactura addDetallefactura(Detallefactura detallefactura) {
		getDetallefacturas().add(detallefactura);
		detallefactura.setMaestrofactura(this);

		return detallefactura;
	}

	public Detallefactura removeDetallefactura(Detallefactura detallefactura) {
		getDetallefacturas().remove(detallefactura);
		detallefactura.setMaestrofactura(null);

		return detallefactura;
	}

	public Maestrocliente getMaestrocliente() {
		return this.maestrocliente;
	}

	public void setMaestrocliente(Maestrocliente maestrocliente) {
		this.maestrocliente = maestrocliente;
	}

}