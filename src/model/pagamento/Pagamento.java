package model.pagamento;

import java.io.Serializable;

public abstract class Pagamento
        implements FormaPagamento, Serializable {

    private static final long serialVersionUID = 1L;

    private final double valor;

    public Pagamento(double valor) {

        if (valor <= 0 || !Double.isFinite(valor)) {
            throw new IllegalArgumentException(
                    "Valor de pagamento inválido.");
        }

        this.valor = valor;
    }

    public double getValor() {
        return valor;
    }

    @Override
    public abstract String getFormaPagamento();
}