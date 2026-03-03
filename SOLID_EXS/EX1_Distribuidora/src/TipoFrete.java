public interface TipoFrete {

    public boolean disponivel(double pesoKg, double distanciaKm, boolean mesmaCidade);
    public double calcularFrete(double pesoKg, double distanciaKm);
    int prazoEntregaDias();
}
