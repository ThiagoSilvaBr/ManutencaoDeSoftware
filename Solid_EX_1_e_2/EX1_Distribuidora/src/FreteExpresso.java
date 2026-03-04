public class FreteExpresso implements ITipoFrete {

    @Override
    public double calcularFrete(double pesoKg, Integer distanciaKm){
        if(pesoKg>50){
            System.out.println("Tipo de frete invalido para encomendas com mais de 50kg");
            return -1.0;
        }
        return 40.00 + (1.25 * pesoKg) + (0.01 * distanciaKm);
    }

}
