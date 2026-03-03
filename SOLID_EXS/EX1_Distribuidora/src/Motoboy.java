public class Motoboy implements TipoFrete{

    @Override
    public boolean disponivel(double pesoKg, double distanciaKm, boolean mesmaCidade){
        return pesoKg <= 10 && mesmaCidade && distanciaKm <= 15;
    }

    @Override
    public double calcularFrete(double pesoKg, double distanciaKm){
        return 8.00 + (2.00 * distanciaKm);
    }
    @Override
    public int prazoEntregaDias(){
        return 0;
    }
}
