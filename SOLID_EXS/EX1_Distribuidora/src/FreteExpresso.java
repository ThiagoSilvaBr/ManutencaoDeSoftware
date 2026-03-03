public class FreteExpresso implements TipoFrete{

    @Override
    public boolean disponivel(double pesoKg, double distanciaKm, boolean mesmaCidade){
        return true;
    }
    @Override
    public double calcularFrete(double pesoKg, double distanciaKm){
        return 40.00 + (1.25 * pesoKg) + (0.01 * distanciaKm);
    }
    @Override
    public int prazoEntregaDias(){
        return 1;
    }
}
