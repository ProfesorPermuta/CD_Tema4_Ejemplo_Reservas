# Tema 4 · Reservas de un hotel

## Enunciado

```mermaid
classDiagram
    class ServicioReservas {
        -reloj: Reloj
        -pasarela: PasarelaPago
        -tarifa: CalculadoraTarifa
        +reservar(tarjeta: String, entrada: LocalDate, noches: int): double
    }
    class Reloj {
        <<interface>>
        +hoy(): LocalDate
    }
    class PasarelaPago {
        <<interface>>
        +cobrar(tarjeta: String, importe: double): boolean
    }
    class CalculadoraTarifa {
        +calcular(noches: int): double
    }
    Reloj --o ServicioReservas
    PasarelaPago --o ServicioReservas
    CalculadoraTarifa --o ServicioReservas
```

- `calcular`: 50 € por noche, con un 10 % de descuento a partir de 7 noches. Con 0 noches o menos lanza `IllegalArgumentException`.
- `reservar`: si la fecha de entrada es anterior a hoy, lanza `IllegalArgumentException`. Si no, cobra el total y lo devuelve. Si la pasarela rechaza el cobro, lanza `IllegalStateException`.

Siguiendo la **escuela clásica**, decide qué dependencias simulas y cuáles usas reales. Comprueba con un `ArgumentCaptor` el importe que se cobra.

## Qué se pide

1. **Diseña** las pruebas por escrito con la plantilla: casos normales, valores límite y casos de error.
2. **Programa los tests** con JUnit 5, siguiendo el formato AAA. El código de las clases ya está dado: no lo modifiques.
3. Pon `@DisplayName` en cada test y una **descripción** en cada assert.
4. **Ejecuta con cobertura** y revisa qué líneas y ramas quedan sin probar.

## Código dado

Las clases que hay que probar están en `src/main/java`.

## Solución

- `diseno.md`: diseño escrito de las pruebas.
- `src/test/java`: tests.

Intenta escribir tus pruebas antes de mirarla. Para ejecutar las pruebas (JDK 17 o superior):

```bash
mvn test
```
