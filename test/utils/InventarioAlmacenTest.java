package utils;

import static org.junit.jupiter.api.Assertions.*;

class InventarioAlmacenTest {

    @org.junit.jupiter.api.Test
    void calcularAjusteCategoria() {
        // Prueba para categoría premium
        double valorBase = 1000;
        double ajustePremium = InventarioAlmacen.calcularAjusteCategoria("premium", valorBase);
        assertEquals(200, ajustePremium, 0.01);

        // Prueba para categoría básica
        double ajusteBasica = InventarioAlmacen.calcularAjusteCategoria("basica", valorBase);
        assertEquals(-50, ajusteBasica, 0.01);

        double valorBase2 = -1000;
        double ajusteO= InventarioAlmacen.calcularAjusteCategoria("basica", valorBase);
        assertEquals(-50, ajusteO, 0.01);



    }
}