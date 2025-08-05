package model;

import java.io.Serializable;
import jakarta.persistence.*;

/**
 * The primary key class for the DETALLEPEDIDOS database table.
 * 
 */
@Embeddable
public class DetallepedidoPK implements Serializable {
	//default serial version id, required for serializable classes.
	private static final long serialVersionUID = 1L;

	@Column(insertable=false, updatable=false)
	private int pedidoid;

	@Column(insertable=false, updatable=false)
	private int productoid;

	public DetallepedidoPK() {
	}
	public int getPedidoid() {
		return this.pedidoid;
	}
	public void setPedidoid(int pedidoid) {
		this.pedidoid = pedidoid;
	}
	public int getProductoid() {
		return this.productoid;
	}
	public void setProductoid(int productoid) {
		this.productoid = productoid;
	}

	public boolean equals(Object other) {
		if (this == other) {
			return true;
		}
		if (!(other instanceof DetallepedidoPK)) {
			return false;
		}
		DetallepedidoPK castOther = (DetallepedidoPK)other;
		return 
			(this.pedidoid == castOther.pedidoid)
			&& (this.productoid == castOther.productoid);
	}

	public int hashCode() {
		final int prime = 31;
		int hash = 17;
		hash = hash * prime + this.pedidoid;
		hash = hash * prime + this.productoid;
		
		return hash;
	}
}