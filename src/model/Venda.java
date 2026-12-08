package model;
import java.io.Serializable;
import java.time.LocalDateTime;
import model.pagamento.Pagamento;

public class Venda implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private Cliente cliente;
    private Produto produto;
    private int quantidade;
    private double valorUnitario;
    private double valorTotal;
    private LocalDateTime dataVenda;
    private Pagamento pagamento;

    public Venda(int id, Cliente cliente, Produto produto,
                 int quantidade, Pagamento pagamento) {

        if (id <= 0) {
            throw new IllegalArgumentException("ID da venda inválido.");
        }

        if (cliente == null) {
            throw new IllegalArgumentException("Cliente inválido.");
        }

        if (produto == null) {
            throw new IllegalArgumentException("Produto inválido.");
        }

        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade inválida.");
        }

        if (pagamento == null) {
            throw new IllegalArgumentException("Pagamento inválido.");
        }

        double total = produto.getPreco() * quantidade;

        if (!Double.isFinite(total) ||
                Math.abs(pagamento.getValor() - total) > 0.000001) {
            throw new IllegalArgumentException(
                    "Valor do pagamento diferente do valor da venda.");
        }

        this.id = id;
        this.cliente = cliente;
        this.produto = produto;
        this.quantidade = quantidade;
        this.valorUnitario = produto.getPreco();
        this.valorTotal = total;
        this.dataVenda = LocalDateTime.now();
        this.pagamento = pagamento;
    }

    public int getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Produto getProduto() {
        return produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public double getValorUnitario() {
        return valorUnitario;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public LocalDateTime getDataVenda() {
        return dataVenda;
    }

    public Pagamento getPagamento() {
        return pagamento;
    }
}