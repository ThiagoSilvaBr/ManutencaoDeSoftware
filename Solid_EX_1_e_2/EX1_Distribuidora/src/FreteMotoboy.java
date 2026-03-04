public class FreteMotoboy implements ITipoFrete {


    @Override
    public double calcularFrete(double pesoKg, Integer distanciaKm){
        if(distanciaKm > 15){
            System.out.println("Tipo de entrega indisponivel para mais de 15kg");
            return -1.0;
        }

        if (pesoKg > 10){
            System.out.println("Tipo de frete invalido para encomendas com mais de 10kg");
            return -1.0;
        }

        return 8.00 + (2.00 * distanciaKm);
    }

}
