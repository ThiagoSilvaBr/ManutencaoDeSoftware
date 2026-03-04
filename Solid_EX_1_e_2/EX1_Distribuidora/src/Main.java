public class Main {
    public static void main(String[] args) {

        ITipoFrete frete = new FreteTransportadora();

        System.out.println(CalculadoraFrete.calculaFrete(10.0, 10, frete));
    }
}
