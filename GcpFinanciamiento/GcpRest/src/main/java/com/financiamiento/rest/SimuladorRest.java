package com.financiamiento.rest;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;

import java.util.List;

import com.casapellas.financiamiento.SimuladorCredito;

import financiamiento.dto.ParametrosTablaAmortizacionDto;
import financiamiento.dto.TablaAmortizacionDto;


@Path("/simulador")
@Consumes("application/json")
@Produces("application/json")
public class SimuladorRest {

	
    @Inject
    private SimuladorCredito bean;

    @POST
    public List<TablaAmortizacionDto> Generar(ParametrosTablaAmortizacionDto dto) {
        return bean.simular(dto);
    }
	
}
