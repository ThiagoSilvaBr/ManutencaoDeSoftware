public class Transportadora implements  TipoFrete{

    @Override
    public boolean disponivel(double pesoKg, double distanciaKm, boolean mesmaCidade){
        return true;
    }

    @Override
    public double calcularFrete(double pesoKg, double distanciaKm){
         double frete = 20.00 + (1.00 * pesoKg) + (0.03 * distanciaKm);

         if (pesoKg > 50){
             double desconto = frete * 0.1;
             frete  = frete - desconto;
             return frete;
         }else{
             return frete;
         }
    }
    @Override
    public int prazoEntregaDias(){
        return 3;
    }
}
