package financiamiento.logica;

import financiamiento.dto.ParametrosTablaAmortizacionDto;
import financiamiento.dto.TablaAmortizacionDto;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class AmortizacionService {

	 public List<TablaAmortizacionDto> generarTabla(ParametrosTablaAmortizacionDto sim) {
	        switch (sim.metodo.toLowerCase()) {
	            case "francesa":
	                return generarFrances(sim);
	            case "alemana":
	                return generarAleman(sim);
	            case "americana":
	                return generarAmericano(sim);
	            default:
	                throw new IllegalArgumentException("Método no válido: " + sim.metodo);
	        }
	    }

	    private List<TablaAmortizacionDto> generarFrances(ParametrosTablaAmortizacionDto sim) {
	        BigDecimal monto = sim.monto;
	        int n = sim.plazoMeses;
	        BigDecimal tasaMensual = sim.tasaAnual.divide(BigDecimal.valueOf(12), 10, RoundingMode.HALF_UP);

	        BigDecimal unoMasI = tasaMensual.add(BigDecimal.ONE);
	        BigDecimal numerador = monto.multiply(tasaMensual).multiply(unoMasI.pow(n));
	        BigDecimal denominador = unoMasI.pow(n).subtract(BigDecimal.ONE);
	        BigDecimal cuota = numerador.divide(denominador, 2, RoundingMode.HALF_UP);

	        BigDecimal saldo = monto;
	        List<TablaAmortizacionDto> tabla = new ArrayList<>();

	        for (int i = 1; i <= n; i++) {
	            BigDecimal interes = saldo.multiply(tasaMensual).setScale(2, RoundingMode.HALF_UP);
	            BigDecimal amort = cuota.subtract(interes).setScale(2, RoundingMode.HALF_UP);
	            saldo = saldo.subtract(amort).setScale(2, RoundingMode.HALF_UP);

	            tabla.add(fila(i, cuota, interes, amort, saldo.max(BigDecimal.ZERO)));
	        }

	        return tabla;
	    }

	    private List<TablaAmortizacionDto> generarAleman(ParametrosTablaAmortizacionDto sim) {
	        BigDecimal monto = sim.monto;
	        int n = sim.plazoMeses;
	        BigDecimal tasaMensual = sim.tasaAnual.divide(BigDecimal.valueOf(12), 10, RoundingMode.HALF_UP);

	        BigDecimal amortizacion = monto.divide(BigDecimal.valueOf(n), 2, RoundingMode.HALF_UP);
	        BigDecimal saldo = monto;

	        List<TablaAmortizacionDto> tabla = new ArrayList<>();

	        for (int i = 1; i <= n; i++) {
	            BigDecimal interes = saldo.multiply(tasaMensual).setScale(2, RoundingMode.HALF_UP);
	            BigDecimal cuota = amortizacion.add(interes).setScale(2, RoundingMode.HALF_UP);
	            saldo = saldo.subtract(amortizacion).setScale(2, RoundingMode.HALF_UP);

	            tabla.add(fila(i, cuota, interes, amortizacion, saldo.max(BigDecimal.ZERO)));
	        }

	        return tabla;
	    }

	    private List<TablaAmortizacionDto> generarAmericano(ParametrosTablaAmortizacionDto sim) {
	        BigDecimal monto = sim.monto;
	        int n = sim.plazoMeses;
	        BigDecimal tasaMensual = sim.tasaAnual.divide(BigDecimal.valueOf(12), 10, RoundingMode.HALF_UP);
	        BigDecimal interesFijo = monto.multiply(tasaMensual).setScale(2, RoundingMode.HALF_UP);

	        List<TablaAmortizacionDto> tabla = new ArrayList<>();

	        for (int i = 1; i <= n; i++) {
	            BigDecimal amort = (i == n) ? monto : BigDecimal.ZERO;
	            BigDecimal cuota = interesFijo.add(amort).setScale(2, RoundingMode.HALF_UP);
	            BigDecimal saldo = (i == n) ? BigDecimal.ZERO : monto;

	            tabla.add(fila(i, cuota, interesFijo, amort, saldo));
	        }

	        return tabla;
	    }

	    private TablaAmortizacionDto fila(int num, BigDecimal cuota, BigDecimal interes, BigDecimal amort, BigDecimal saldo) {
	    	TablaAmortizacionDto dto = new TablaAmortizacionDto();
	        dto.numeroCuota = num;
	        dto.cuota = cuota;
	        dto.interes = interes;
	        dto.amortizacion = amort;
	        dto.saldoPendiente = saldo;
	        return dto;
	    }	
	
	
}
