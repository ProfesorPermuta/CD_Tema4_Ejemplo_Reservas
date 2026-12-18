package reservas;

import java.time.LocalDate;

public class ServicioReservas {
    private final Reloj reloj;
    private final PasarelaPago pasarela;
    private final CalculadoraTarifa tarifa;

    public ServicioReservas(Reloj reloj, PasarelaPago pasarela, CalculadoraTarifa tarifa) {
        this.reloj = reloj;
        this.pasarela = pasarela;
        this.tarifa = tarifa;
    }

    public double reservar(String tarjeta, LocalDate entrada, int noches) {
        if (entrada.isBefore(reloj.hoy())) {
            throw new IllegalArgumentException("La fecha de entrada ya ha pasado");
        }
        double total = tarifa.calcular(noches);
        if (!pasarela.cobrar(tarjeta, total)) {
            throw new IllegalStateException("Pago rechazado");
        }
        return total;
    }
}
