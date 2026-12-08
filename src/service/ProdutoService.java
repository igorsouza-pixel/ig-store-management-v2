package service;

import java.util.ArrayList;
import model.Produto;

public class ProdutoService {
    private ArrayList<Produto> produtos = new ArrayList<>();

    public void carregarProdutos(ArrayList<Produto> produtosSalvos) {

        produtos.clear();
        produtos.addAll(produtosSalvos);
    }

    public void adicionarProduto(Produto produto) {

        if (produto == null) {
            System.out.println("Produto inválido. Não é possível adicionar.");
            return;
        }

        if (buscarProduto(produto.getId()) != null) {
            System.out.println("Produto com ID " + produto.getId() + " já existe. Não é possível adicionar.");
        } else {
            produtos.add(produto);
            produtos.sort((p1, p2) -> Integer.compare(p1.getId(), p2.getId()));
            System.out.println("Produto adicionado com sucesso: " + produto.getNome());
        }
    }

    public void removerProduto(int id) {
        produtos.removeIf(produto -> produto.getId() == id);
    }

    public Produto buscarProduto(int id) {
        for (Produto produto : produtos) {
            if (produto.getId() == id) {
                return produto;
            }
        }
        return null;
    }

    public ArrayList<Produto> listarProdutos() {
        return new ArrayList<>(produtos);
    }

    public void editarProduto(int id, String novoNome, double novoPreco, int novaQuantidade) {
        if (novoNome == null || novoNome.trim().isEmpty()) {
            System.out.println("Nome inválido. Não é possível editar o produto.");
            return;
        }

        if (novoPreco <= 0 || !Double.isFinite(novoPreco)) {
            System.out.println("Preço inválido. Não é possível editar o produto.");
            return;

        }

        if (novaQuantidade < 0) {
            System.out.println("Quantidade inválida. Não é possível editar o produto.");
            return;
        }
        Produto produto = buscarProduto(id);
        if (produto != null) {
            produto.setNome(novoNome);
            produto.setPreco(novoPreco);
            produto.setQuantidade(novaQuantidade);
        } else {
            System.out.println("Produto não encontrado para ediçao.");
        }
    }
}
