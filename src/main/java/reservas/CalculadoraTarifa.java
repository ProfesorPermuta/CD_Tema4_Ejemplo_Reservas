package reservas;

public class CalculadoraTarifa {

    public double calcular(int noches) {
        if (noches <= 0) {
            throw new IllegalArgumentException("Las noches deben ser positivas");
        }
        double total = noches * 50.0;
        return noches >= 7 ? total * 0.9 : total;
    }
}
