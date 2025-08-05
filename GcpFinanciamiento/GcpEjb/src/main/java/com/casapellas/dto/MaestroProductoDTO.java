package com.casapellas.dto;

import java.math.BigDecimal;

import model.Maestroproducto;

public class MaestroProductoDTO implements java.io.Serializable{
	private int productoid;

	private String descripcion;

	private String nombre;

	private BigDecimal precio;

	private int stock;	
	
	public MaestroProductoDTO(Maestroproducto maestroproducto) {
		this.productoid = maestroproducto.getProductoid();
		this.descripcion = maestroproducto.getDescripcion();
		this.nombre = maestroproducto.getNombre();
		this.precio = maestroproducto.getPrecio();
		this.stock = maestroproducto.getStock();
	}
	
	public int getProductoid() {
		return this.productoid;
	}
	
	public void setProductoid(int productoid) {
		this.productoid = productoid;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getNombre() {
		return this.nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public BigDecimal getPrecio() {
		return this.precio;
	}

	public void setPrecio(BigDecimal precio) {
		this.precio = precio;
	}

	public int getStock() {
		return this.stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}	
}
