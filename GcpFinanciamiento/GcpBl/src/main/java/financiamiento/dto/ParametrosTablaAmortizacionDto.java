package financiamiento.dto;

import java.math.BigDecimal;

/**
 * DTO para los parámetros de la tabla de amortización.
 */

public class ParametrosTablaAmortizacionDto {
    public BigDecimal monto;
    public int plazoMeses;
    public BigDecimal tasaAnual;  // Ej: 0.15 para 15%
    public String metodo;         // "frances", "aleman", "americano"	
}
