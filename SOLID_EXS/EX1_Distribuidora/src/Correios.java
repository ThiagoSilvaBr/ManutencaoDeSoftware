public class Correios implements  TipoFrete{

    @Override
    public boolean disponivel(double pesoKg, double distanciaKm, boolean mesmaCidade){
        return pesoKg <= 30;
    }

    @Override
    public double calcularFrete(double pesoKg, double distanciaKm){
        return 12.00 + (1.50 * pesoKg) + (0.05 * distanciaKm);
    }
    @Override
    public int prazoEntregaDias(){
        return 5;
    }
}
