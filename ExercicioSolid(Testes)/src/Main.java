public class Main{
    public static void main(String[] args) {
        IPagamento pagamento = new CartaoDeCredito();
        ProcessadorPagamento processador = new ProcessadorPagamento(pagamento);
        processador.processar(50,3);
    }
}