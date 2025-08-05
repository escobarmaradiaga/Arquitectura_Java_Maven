package com.casapellas.rest;

import java.util.List;

import com.casapellas.dto.MaestroProductoDTO;
import com.casapellas.ejb.MaestroProductoService;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import model.Maestroproducto;


@Path("/producto")
public class MaestroProductoResource {

	@EJB
	 private MaestroProductoService productoEJB;

	@GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<MaestroProductoDTO>  listarProducto() {
        return productoEJB.listarProductosDTO();
    }	
	
    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response encontrarProducto(@PathParam("id") int id) {
    	MaestroProductoDTO producto = productoEJB.encontrarProducto(id);
        if (producto != null) {
            return Response.ok(producto).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }	
	
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response crearProducto(Maestroproducto producto) {
    	productoEJB.crearProducto(producto);
        return Response.status(Response.Status.CREATED).entity(producto).build();
    }	
    
    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response actualizarProducto(@PathParam("id") int id, Maestroproducto producto) {
    	MaestroProductoDTO productoExistente = productoEJB.encontrarProducto(id);
        if (productoExistente != null) {
        	producto.setProductoid(id);
        	productoEJB.actualizarProducto(producto);
            return Response.ok(producto).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }
    

    @DELETE
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response eliminarProducto(@PathParam("id") int id) {
    	MaestroProductoDTO productoExistente = productoEJB.encontrarProducto(id);
        if (productoExistente != null) {
        	productoEJB.eliminarProducto(id);
            return Response.noContent().build();
        } else {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }    
	
}
