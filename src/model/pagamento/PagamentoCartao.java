package model.pagamento;

public class PagamentoCartao extends Pagamento {

    public PagamentoCartao(double valor) {
        super(valor);
    }

    @Override
    public String getFormaPagamento() {
        return "Cartão";
    }
}