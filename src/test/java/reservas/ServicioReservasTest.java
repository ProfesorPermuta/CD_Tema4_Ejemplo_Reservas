package reservas;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ServicioReservasTest {


    private static final LocalDate HOY = LocalDate.of(2026, 3, 10);

    @Mock
    private Reloj reloj;

    @Mock
    private PasarelaPago pasarela;

    @Captor
    private ArgumentCaptor<Double> importe;

    private ServicioReservas servicio;

    @BeforeEach
    void setUp() {
        // Escuela clásica: la calculadora es real, solo se simula lo externo
        servicio = new ServicioReservas(reloj, pasarela, new CalculadoraTarifa());
    }

    @Test
    @DisplayName("P01: reservar - Caso normal - Cobrar una estancia corta sin descuento")
    void p01_estanciaCorta() {
        // Arrange
        when(reloj.hoy()).thenReturn(HOY);
        when(pasarela.cobrar(eq("1111"), anyDouble())).thenReturn(true);
        double esperado = 100.0;

        // Act
        double resultado = servicio.reservar("1111", HOY.plusDays(1), 2);

        // Assert
        assertEquals(esperado, resultado, 0.001, "El total debe ser 100.0");
        verify(pasarela, description("Debe cobrar el total")).cobrar(eq("1111"), importe.capture());
        assertEquals(esperado, importe.getValue(), 0.001, "El importe cobrado debe ser 100.0");
    }

    @Test
    @DisplayName("P02: reservar - Valor límite - No aplicar descuento con 6 noches")
    void p02_seisNoches() {
        // Arrange
        when(reloj.hoy()).thenReturn(HOY);
        when(pasarela.cobrar(eq("1111"), anyDouble())).thenReturn(true);
        double esperado = 300.0;

        // Act
        double resultado = servicio.reservar("1111", HOY.plusDays(1), 6);

        // Assert
        assertEquals(esperado, resultado, 0.001, "El total debe ser 300.0");
        verify(pasarela, description("Debe cobrar el total")).cobrar(eq("1111"), importe.capture());
        assertEquals(esperado, importe.getValue(), 0.001, "El importe cobrado debe ser 300.0");
    }

    @Test
    @DisplayName("P03: reservar - Valor límite - Aplicar el descuento con 7 noches")
    void p03_sieteNoches() {
        // Arrange
        when(reloj.hoy()).thenReturn(HOY);
        when(pasarela.cobrar(eq("1111"), anyDouble())).thenReturn(true);
        double esperado = 315.0;

        // Act
        double resultado = servicio.reservar("1111", HOY.plusDays(1), 7);

        // Assert
        assertEquals(esperado, resultado, 0.001, "El total debe ser 315.0");
        verify(pasarela, description("Debe cobrar el total")).cobrar(eq("1111"), importe.capture());
        assertEquals(esperado, importe.getValue(), 0.001, "El importe cobrado debe ser 315.0");
    }

    @Test
    @DisplayName("P04: reservar - Caso de error - Rechazar una fecha de entrada pasada")
    void p04_fechaPasada() {
        // Arrange
        when(reloj.hoy()).thenReturn(HOY);

        // Act
        Executable accion = () -> servicio.reservar("1111", HOY.minusDays(1), 2);

        // Assert
        assertThrows(IllegalArgumentException.class, accion, "Una fecha pasada debe rechazarse");
        verifyNoInteractions(pasarela);
    }

    @Test
    @DisplayName("P05: reservar - Caso de error - Avisar de que el pago ha sido rechazado")
    void p05_pagoRechazado() {
        // Arrange
        when(reloj.hoy()).thenReturn(HOY);
        when(pasarela.cobrar(anyString(), anyDouble())).thenReturn(false);

        // Act
        Executable accion = () -> servicio.reservar("1111", HOY.plusDays(1), 2);

        // Assert
        assertThrows(IllegalStateException.class, accion, "Un pago rechazado debe lanzar excepción");
        verify(pasarela, times(1).description("Solo debe intentar cobrar una vez")).cobrar("1111", 100.0);
    }
}
