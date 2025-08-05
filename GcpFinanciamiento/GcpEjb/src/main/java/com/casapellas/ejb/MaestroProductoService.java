package com.casapellas.ejb;

import com.casapellas.dto.MaestroProductoDTO;
import model.Maestroproducto;
import jakarta.ejb.Stateless;
import java.util.List;
import java.util.stream.Collectors;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class MaestroProductoService {

	@PersistenceContext(unitName = "GCPJPA")
	private EntityManager em;

	public void crearProducto(Maestroproducto maestroProducto) {
		em.persist(maestroProducto);
	}

	public MaestroProductoDTO encontrarProducto(int productoid) {
		Maestroproducto productos = em.find(Maestroproducto.class, productoid);
		return new MaestroProductoDTO(productos);
	}

	public List<Maestroproducto> listarProductos() {
		return em.createQuery("SELECT m FROM Maestroproducto m", Maestroproducto.class).getResultList();
	}

	public List<MaestroProductoDTO> listarProductosDTO() {
		List<Maestroproducto> productos = em.createQuery("SELECT m FROM Maestroproducto m", Maestroproducto.class)
				.getResultList();
		return productos.stream().map(MaestroProductoDTO::new).collect(Collectors.toList());

	}

	public void actualizarProducto(Maestroproducto maestroProducto) {
		em.merge(maestroProducto);
	}

	public void eliminarProducto(int productoid) {

		Maestroproducto producto = em.find(Maestroproducto.class, productoid);
		if (producto != null) {
			em.remove(producto);
		}

	}

}
