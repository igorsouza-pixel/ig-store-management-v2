package model.pagamento;

public class PagamentoDinheiro extends Pagamento {

    public PagamentoDinheiro(double valor) {
        super(valor);
    }

    @Override
    public String getFormaPagamento() {
        return "Dinheiro";
    }
}