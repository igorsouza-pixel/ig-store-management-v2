package service;

import java.util.ArrayList;
import model.Venda;
import model.Cliente;
import model.Produto;
import model.pagamento.Pagamento;

public class VendaService {

    private ArrayList<Venda> vendas = new ArrayList<>();

    public void carregarVendas(ArrayList<Venda> vendasSalvas) {

        vendas.clear();
        vendas.addAll(vendasSalvas);
    }

    public Venda buscarVenda(int id) {

        for (Venda venda : vendas) {
            if (venda.getId() == id) {
                return venda;
            }
        }

        return null;
    }

    public void registrarVenda(int id, Cliente cliente,
            Produto produto, int quantidade,
            Pagamento pagamento) {

        if (id <= 0) {
            System.out.println("ID da venda inválido.");
            return;
        }

        if (buscarVenda(id) != null) {
            System.out.println("Já existe uma venda com esse ID.");
            return;
        }

        if (cliente == null) {
            System.out.println("Cliente não encontrado.");
            return;
        }

        if (produto == null) {
            System.out.println("Produto não encontrado.");
            return;
        }

        if (quantidade <= 0) {
            System.out.println("Quantidade inválida.");
            return;
        }

        if (produto.getQuantidade() < quantidade) {
            System.out.println("Estoque insuficiente.");
            return;
        }

        try {

            Venda venda = new Venda(
                    id, cliente, produto, quantidade, pagamento);

            produto.setQuantidade(
                    produto.getQuantidade() - quantidade);

            vendas.add(venda);

            System.out.println("Venda registrada com sucesso!");

            System.out.printf("Valor total: R$ %.2f%n",
                    venda.getValorTotal());

            System.out.println("Forma de pagamento: "
                    + pagamento.getFormaPagamento());

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());

        }
    }

    public ArrayList<Venda> listarVendas() {
        return new ArrayList<>(vendas);
    }

    public double calcularFaturamento() {

        double faturamento = 0;

        for (Venda venda : vendas) {
            faturamento += venda.getValorTotal();
        }

        return faturamento;
    }
}