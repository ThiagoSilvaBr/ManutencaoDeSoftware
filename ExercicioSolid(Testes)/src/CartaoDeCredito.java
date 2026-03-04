public class CartaoDeCredito implements IPagamento, IParcela, IComprovante{

    @Override
    public void pagar(double valor){
        System.out.println("Pagando via Cartão de Crédito o valor de " + valor);
    }

    @Override
    public void parcelar(int vezes){
        System.out.println("Parcelando em "+ vezes + "X no Cartão de Crédito");
    }

    @Override
    public void enviarComprovante(){
        System.out.println("Enviando comprovante no seu aplicativo do Cartão de Crédito");
    }

}
