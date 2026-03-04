public class ProcessadorPagamento {

    IPagamento pagamento;
    public ProcessadorPagamento(IPagamento pagamento) {
        this.pagamento = pagamento;
    }

    public void processar(double valor, int vezes){
        pagamento.pagar(valor);

        if(pagamento instanceof IParcela){
            ((IParcela) pagamento).parcelar(vezes);
        }

        if(pagamento instanceof IComprovante){
            ((IComprovante) pagamento).enviarComprovante();
        }
    }
}
