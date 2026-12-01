# ADA 5 – GestorInventario

Actividad de Aprendizaje 5 de Construcción de Software (Facultad de Matemáticas, UADY).

Módulo heredado `GestorInventario.java` al que se le agregaron pruebas unitarias con JUnit 5, se le corrigieron defectos de lógica y se documentó con Javadoc.

## Estructura

```
src/main/java/GestorInventario.java       Código de producción
src/test/java/GestorInventarioTest.java   Pruebas unitarias (JUnit 5)
docs/                                      Documentación HTML generada con Javadoc
pom.xml                                    Configuración de Maven (Java 17, JUnit 5.10.2)
```

## Cómo ejecutar las pruebas

- **NetBeans:** clic derecho sobre el proyecto → *Test*.
- **Línea de comandos:** `mvn test`

## Cambios en esta versión (1.1)

### Defectos corregidos

| # | Método | Defecto | Corrección |
|---|--------|---------|------------|
| 1 | `calcularPrecioFinal` | Aceptaba descuentos negativos o mayores a 100%, lo que daba precios mayores al original o negativos. | Lanza `IllegalArgumentException` si el descuento está fuera del rango 0–100. |
| 2 | `hayStockSuficiente` | Usaba `>` en lugar de `>=`, así que si se pedía exactamente lo que había en existencia respondía que no había stock. | Se cambió la comparación a `>=`. |
| 3 | `generarCodigoLote` | Generaba códigos con número de lote 0 o negativo (por ejemplo `ROPA-0` o `ROPA--3`). | Devuelve `null` si el número es 0 o menor, igual que con una categoría inválida. |

### Pruebas agregadas

`GestorInventarioTest` contiene 17 pruebas independientes con la estructura AAA (Arrange, Act, Assert), sin `if` ni ciclos. Cubren:

- **Casos normales:** descuento común, cliente frecuente, stock suficiente y código de lote válido.
- **Casos límite:** descuento de 0% y 100%, stock igual a la cantidad solicitada, número de lote 0.
- **Casos de error:** precio negativo, descuento negativo o mayor a 100, cantidad 0, stock negativo, categoría nula o vacía, número de lote negativo.

Usan `assertEquals`, `assertTrue`, `assertFalse`, `assertNull` y `assertThrows`.

### Documentación

Se documentaron la clase y sus tres métodos públicos con Javadoc (`@author`, `@version`, `@param`, `@return`, `@throws`). El HTML generado está en la carpeta `docs/`; para verlo, abre `docs/index.html` en el navegador.

## Autor

Ángel Daniel Zuñiga Gómez
