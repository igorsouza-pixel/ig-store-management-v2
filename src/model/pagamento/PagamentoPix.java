package model.pagamento;

public class PagamentoPix extends Pagamento {

    public PagamentoPix(double valor) {
        super(valor);
    }

    @Override
    public String getFormaPagamento() {
        return "PIX";
    }
}