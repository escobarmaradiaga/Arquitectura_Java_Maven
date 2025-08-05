package com.casapellas.financiamiento;

import financiamiento.logica.AmortizacionService;
import financiamiento.dto.ParametrosTablaAmortizacionDto;
import financiamiento.dto.TablaAmortizacionDto;

import jakarta.ejb.Stateless;
import java.util.List;

/**
 * Simulador de crédito para generar tablas de amortización.
 */
@Stateless
public class SimuladorCredito {
	private AmortizacionService service = new AmortizacionService();

	public List<TablaAmortizacionDto> simular(ParametrosTablaAmortizacionDto dto) {
		return service.generarTabla(dto);
	}
}
