package model;

import java.io.Serializable;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;


/**
 * The persistent class for the MAESTROPEDIDOS database table.
 * 
 */
@Entity
@Table(name="MAESTROPEDIDOS", schema="EESCOBAR_LABS")
@NamedQuery(name="Maestropedido.findAll", query="SELECT m FROM Maestropedido m")
public class Maestropedido implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int pedidoid;

	private String estado;

	@Temporal(TemporalType.DATE)
	private Date fecha;

	private BigDecimal total;

	//bi-directional many-to-one association to Detallepedido
	@OneToMany(mappedBy="maestropedido")
	private List<Detallepedido> detallepedidos;

	//bi-directional many-to-one association to Maestrocliente
	@ManyToOne
	@JoinColumn(name="CLIENTEID")
	private Maestrocliente maestrocliente;

	public Maestropedido() {
	}

	public int getPedidoid() {
		return this.pedidoid;
	}

	public void setPedidoid(int pedidoid) {
		this.pedidoid = pedidoid;
	}

	public String getEstado() {
		return this.estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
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

	public List<Detallepedido> getDetallepedidos() {
		return this.detallepedidos;
	}

	public void setDetallepedidos(List<Detallepedido> detallepedidos) {
		this.detallepedidos = detallepedidos;
	}

	public Detallepedido addDetallepedido(Detallepedido detallepedido) {
		getDetallepedidos().add(detallepedido);
		detallepedido.setMaestropedido(this);

		return detallepedido;
	}

	public Detallepedido removeDetallepedido(Detallepedido detallepedido) {
		getDetallepedidos().remove(detallepedido);
		detallepedido.setMaestropedido(null);

		return detallepedido;
	}

	public Maestrocliente getMaestrocliente() {
		return this.maestrocliente;
	}

	public void setMaestrocliente(Maestrocliente maestrocliente) {
		this.maestrocliente = maestrocliente;
	}

}