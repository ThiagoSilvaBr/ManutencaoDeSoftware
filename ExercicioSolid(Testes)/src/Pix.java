public class Pix implements IPagamento, IComprovante{

    @Override
    public void pagar(double valor){
        System.out.println("Pagando via Pix o valor de " + valor);
    }

    @Override
    public void enviarComprovante(){
        System.out.println("Enviando comprovante do seu pagamento via Pix");
    }
}
