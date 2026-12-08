package repository;

import java.io.Serializable;
import java.util.ArrayList;

import model.Produto;
import model.Cliente;
import model.Venda;

public class DadosLoja implements Serializable {

    private static final long serialVersionUID = 1L;

    private final ArrayList<Produto> produtos;
    private final ArrayList<Cliente> clientes;
    private final ArrayList<Venda> vendas;

    public DadosLoja(ArrayList<Produto> produtos,
                     ArrayList<Cliente> clientes,
                     ArrayList<Venda> vendas) {

        this.produtos = new ArrayList<>(produtos);
        this.clientes = new ArrayList<>(clientes);
        this.vendas = new ArrayList<>(vendas);
    }

    public ArrayList<Produto> getProdutos() {
        return new ArrayList<>(produtos);
    }

    public ArrayList<Cliente> getClientes() {
        return new ArrayList<>(clientes);
    }

    public ArrayList<Venda> getVendas() {
        return new ArrayList<>(vendas);
    }
}