public class Boleto implements IPagamento{

    @Override
    public void pagar(double valor){
        System.out.println("Pagando via Boleto o valor de " + valor);
    }
}
