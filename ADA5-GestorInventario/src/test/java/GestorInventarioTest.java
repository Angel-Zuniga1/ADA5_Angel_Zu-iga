import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GestorInventarioTest {

    private static final double DELTA = 0.0001;

    private GestorInventario gestor;

    @BeforeEach
    void setUp() {
        gestor = new GestorInventario();
    }

    // ---------- calcularPrecioFinal ----------

    @Test
    void calcularPrecioFinal_descuentoNormalSinClienteFrecuente_aplicaSoloDescuento() {
        // Arrange
        double precioBase = 200.0;
        double descuento = 10.0;

        // Act
        double resultado = gestor.calcularPrecioFinal(precioBase, descuento, false);

        // Assert
        assertEquals(180.0, resultado, DELTA);
    }

    @Test
    void calcularPrecioFinal_clienteFrecuente_aplicaCincoPorCientoExtra() {
        // Arrange
        double precioBase = 200.0;
        double descuento = 10.0;

        // Act
        double resultado = gestor.calcularPrecioFinal(precioBase, descuento, true);

        // Assert
        assertEquals(171.0, resultado, DELTA);
    }

    @Test
    void calcularPrecioFinal_descuentoCero_devuelvePrecioBase() {
        // Arrange
        double precioBase = 150.0;

        // Act
        double resultado = gestor.calcularPrecioFinal(precioBase, 0.0, false);

        // Assert
        assertEquals(150.0, resultado, DELTA);
    }

    @Test
    void calcularPrecioFinal_descuentoCien_devuelveCero() {
        // Arrange
        double precioBase = 150.0;

        // Act
        double resultado = gestor.calcularPrecioFinal(precioBase, 100.0, true);

        // Assert
        assertEquals(0.0, resultado, DELTA);
    }

    @Test
    void calcularPrecioFinal_precioNegativo_lanzaExcepcion() {
        // Arrange
        double precioBase = -50.0;

        // Act + Assert
        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(precioBase, 10.0, false));
    }

    @Test
    void calcularPrecioFinal_descuentoNegativo_lanzaExcepcion() {
        // Arrange
        double descuentoInvalido = -10.0;

        // Act + Assert
        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(100.0, descuentoInvalido, false));
    }

    @Test
    void calcularPrecioFinal_descuentoMayorACien_lanzaExcepcion() {
        // Arrange
        double descuentoInvalido = 120.0;

        // Act + Assert
        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(100.0, descuentoInvalido, false));
    }

    // ---------- hayStockSuficiente ----------

    @Test
    void hayStockSuficiente_stockMayorASolicitado_devuelveTrue() {
        // Arrange
        int stock = 10;
        int solicitado = 3;

        // Act
        boolean resultado = gestor.hayStockSuficiente(stock, solicitado);

        // Assert
        assertTrue(resultado);
    }

    @Test
    void hayStockSuficiente_stockIgualASolicitado_devuelveTrue() {
        // Arrange
        int stock = 5;
        int solicitado = 5;

        // Act
        boolean resultado = gestor.hayStockSuficiente(stock, solicitado);

        // Assert
        assertTrue(resultado);
    }

    @Test
    void hayStockSuficiente_stockMenorASolicitado_devuelveFalse() {
        // Arrange
        int stock = 2;
        int solicitado = 5;

        // Act
        boolean resultado = gestor.hayStockSuficiente(stock, solicitado);

        // Assert
        assertFalse(resultado);
    }

    @Test
    void hayStockSuficiente_cantidadCero_devuelveFalse() {
        // Arrange
        int stock = 10;
        int solicitado = 0;

        // Act
        boolean resultado = gestor.hayStockSuficiente(stock, solicitado);

        // Assert
        assertFalse(resultado);
    }

    @Test
    void hayStockSuficiente_stockNegativo_devuelveFalse() {
        // Arrange
        int stock = -1;
        int solicitado = 1;

        // Act
        boolean resultado = gestor.hayStockSuficiente(stock, solicitado);

        // Assert
        assertFalse(resultado);
    }

    // ---------- generarCodigoLote ----------

    @Test
    void generarCodigoLote_datosValidos_devuelveCodigoEnMayusculas() {
        // Arrange
        String categoria = "  ropa ";
        int numero = 15;

        // Act
        String resultado = gestor.generarCodigoLote(categoria, numero);

        // Assert
        assertEquals("ROPA-15", resultado);
    }

    @Test
    void generarCodigoLote_categoriaNula_devuelveNull() {
        // Arrange
        String categoria = null;

        // Act
        String resultado = gestor.generarCodigoLote(categoria, 1);

        // Assert
        assertNull(resultado);
    }

    @Test
    void generarCodigoLote_categoriaVacia_devuelveNull() {
        // Arrange
        String categoria = "   ";

        // Act
        String resultado = gestor.generarCodigoLote(categoria, 1);

        // Assert
        assertNull(resultado);
    }

    @Test
    void generarCodigoLote_numeroCero_devuelveNull() {
        // Arrange
        int numero = 0;

        // Act
        String resultado = gestor.generarCodigoLote("ropa", numero);

        // Assert
        assertNull(resultado);
    }

    @Test
    void generarCodigoLote_numeroNegativo_devuelveNull() {
        // Arrange
        int numero = -3;

        // Act
        String resultado = gestor.generarCodigoLote("ropa", numero);

        // Assert
        assertNull(resultado);
    }
}
