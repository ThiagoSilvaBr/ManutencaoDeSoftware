public class FreteCorreios implements ITipoFrete {

    @Override
    public double calcularFrete(double pesoKg, Integer distanciaKm){
        if(pesoKg > 30){
            System.out.println("Tipo de frete invalido para encomendas com mais de 30kg");
            return -1.0;
        }

        return 12.00 + (1.50 * pesoKg) + (0.05 * distanciaKm);
    }
}
