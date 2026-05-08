package utils;
public class InventarioAlmacen implements Números_mágicos {
    public double calcularTotalInventario(int numeroProductos, double precioUnitario, int mesesCatalogo, int diasDesdeUltimaVenta, int stockActual, String tipoCategoria) {
        double penalizacionRotacion = 0;
        double bonificacionStock = 0;
        // Cálculo del valor base del inventario
        double valorBase = numeroProductos * precioUnitario;
        // Descuento por antigüedad (si lleva más de 12 meses   // en catálogo)
        double descuentoAntiguedad = calcularDescuentoAntiguedad(mesesCatalogo, valorBase);
        // Penalización por baja rotación (más de 60 días sin vender)  double penalRot = 0;
        calcularPenalizacionRotacion(diasDesdeUltimaVenta, valorBase);
        // Bonificación por stock alto (más de 100 unidades)  double bonifStock = 0;
        calcularBonificacionStock(stockActual, valorBase);
        // Ajuste por tipo de categoría
        double ajusteCategoria = calcularAjusteCategoria(tipoCategoria, valorBase);
        // Cálculo final
        return valorBase - descuentoAntiguedad - penalizacionRotacion + bonificacionStock + ajusteCategoria;
    }

    static double calcularAjusteCategoria(String tipoCategoria, double valorBase) {
        double ajusteCategoria = 0;
        if (tipoCategoria.equals("premium")) {
            ajusteCategoria = valorBase * 0.20;
        } else if (tipoCategoria.equals("basica")) {
            ajusteCategoria = -valorBase * 0.05;
        }
        return ajusteCategoria;
    }

    private static void calcularBonificacionStock(int stockActual, double valorBase) {
        if (stockActual > 100) {
            double bonificacionStock = valorBase * 0.05;
        }
    }

    private static void calcularPenalizacionRotacion(int diasDesdeUltimaVenta, double valorBase) {
        if (diasDesdeUltimaVenta > 60) {
            double penalizacionRotacion = valorBase * 0.10;
        }
    }

    private static double calcularDescuentoAntiguedad(int mesesCatalogo, double valorBase) {
        double descuentoAntiguedad = 0;
        if (mesesCatalogo > 12) {
            descuentoAntiguedad = valorBase * 0.15;
        }
        return descuentoAntiguedad;
    }
}