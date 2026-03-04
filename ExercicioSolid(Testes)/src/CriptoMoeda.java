public class CriptoMoeda implements IPagamento{

    @Override
    public void pagar(double valor){
        System.out.println("Pagando via Criptomoeda o valor de " + valor);
    }
}
