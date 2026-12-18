package reservas;

public interface PasarelaPago {
    boolean cobrar(String tarjeta, double importe);
}
