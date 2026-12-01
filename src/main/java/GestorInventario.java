/**
 * Gestiona las reglas de negocio básicas del inventario de la tienda:
 * cálculo del precio final de venta, validación de existencias y
 * generación de códigos de lote.
 *
 * <p>Los métodos no guardan estado, por lo que una misma instancia
 * puede reutilizarse para cualquier cantidad de operaciones.</p>
 *
 * @author Ángel Daniel Zuñiga Gómez
 * @version 1.1
 */
public class GestorInventario {

    /**
     * Crea un gestor de inventario. No necesita configuración inicial
     * porque sus operaciones no guardan estado.
     */
    public GestorInventario() {
    }

    /**
     * Calcula el precio que paga el cliente después de aplicar los descuentos.
     *
     * <p>Primero se aplica el descuento de la promoción sobre el precio base.
     * Si el cliente es frecuente, se le da un 5% adicional sobre el monto que
     * ya tiene el descuento (los descuentos se acumulan, no se suman).
     * Por ejemplo, 200 con 10% de descuento y cliente frecuente queda en 171.</p>
     *
     * @param precioBase          precio original del producto; debe ser 0 o mayor
     * @param porcentajeDescuento descuento de la promoción en porcentaje, de 0 a 100
     * @param esClienteFrecuente  {@code true} si el cliente recibe el 5% adicional
     * @return el precio final a cobrar, nunca negativo
     * @throws IllegalArgumentException si el precio base es negativo o si el
     *                                  descuento está fuera del rango de 0 a 100,
     *                                  porque generaría precios negativos o mayores
     *                                  al original
     */
    public double calcularPrecioFinal(double precioBase, double porcentajeDescuento, boolean esClienteFrecuente) {
        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        // Un descuento fuera de 0-100 produciría precios negativos o un recargo.
        if (porcentajeDescuento < 0 || porcentajeDescuento > 100) {
            throw new IllegalArgumentException("El descuento debe estar entre 0 y 100");
        }
        double descuento = precioBase * (porcentajeDescuento / 100);
        double total = precioBase - descuento;

        if (esClienteFrecuente) {
            total = total - (total * 0.05);
        }
        return total;
    }

    /**
     * Indica si las existencias alcanzan para surtir un pedido.
     *
     * <p>Si se pide exactamente lo que hay en existencia, el pedido sí se puede
     * surtir. Las cantidades inválidas (existencias negativas o una cantidad
     * solicitada de 0 o menos) se tratan como un pedido que no se puede surtir,
     * en lugar de lanzar una excepción.</p>
     *
     * @param stockActual        unidades disponibles en inventario
     * @param cantidadSolicitada unidades que pide el cliente; debe ser mayor a 0
     * @return {@code true} si hay unidades suficientes para el pedido;
     *         {@code false} si no alcanzan o si alguno de los datos es inválido
     */
    public boolean hayStockSuficiente(int stockActual, int cantidadSolicitada) {
        if (stockActual < 0 || cantidadSolicitada <= 0) {
            return false;
        }
        return stockActual >= cantidadSolicitada;
    }

    /**
     * Genera el código con el que se identifica un lote en el inventario.
     *
     * <p>El código tiene el formato {@code CATEGORIA-NUMERO}: la categoría se
     * guarda sin espacios al inicio o al final y en mayúsculas, para que
     * "ropa" y " Ropa " produzcan el mismo código. Los números de lote empiezan
     * en 1, por lo que 0 y los negativos no son válidos.</p>
     *
     * @param categoria nombre de la categoría del producto; no puede ser nulo ni vacío
     * @param numero    número consecutivo del lote; debe ser mayor a 0
     * @return el código del lote, por ejemplo {@code "ROPA-15"}, o {@code null}
     *         si la categoría o el número no son válidos
     */
    public String generarCodigoLote(String categoria, int numero) {
        if (categoria == null || categoria.isBlank() || numero <= 0) {
            return null;
        }
        return categoria.trim().toUpperCase() + "-" + numero;
    }
}
