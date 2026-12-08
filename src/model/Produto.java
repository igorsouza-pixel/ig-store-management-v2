package model;

import java.io.Serializable;
public class Produto implements Serializable {
    private static final long serialVersionUID = 1L;
    private int id;
    private String nome;
    private double preco;
    private int quantidade;

    public Produto(int id, String nome, double preco, int quantidade) {
        
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido no construtor. O ID deve ser maior que zero.");
        }
        
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome inválido no construtor. O nome não pode ser nulo ou vazio.");
        }
    
        if (preco <= 0 || !Double.isFinite(preco)) {
            throw new IllegalArgumentException("Preço inválido no construtor. O preço deve ser maior que zero.");
        }
        if (quantidade < 0) {
            throw new IllegalArgumentException("Quantidade inválida no construtor. A quantidade deve ser um valor não negativo.");
        }
        
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setNome(String nome) {
        if (nome != null && !nome.trim().isEmpty()) {
            this.nome = nome;
        } else {
            System.out.println("Nome inválido. O nome não pode ser nulo ou vazio.");
        }
    }

    public void setPreco(double preco) {
        if (preco > 0 && Double.isFinite(preco)) {
            this.preco = preco;
        } else {
            System.out.println("Preço inválido. O preço deve ser maior que zero.");
        }
    }

    public void setQuantidade(int quantidade) {
        if (quantidade >= 0) {
            this.quantidade = quantidade;
        } else {
            System.out.println("Quantidade inválida. A quantidade deve ser um valor não negativo.");
        }
    }

    public double calcularValorEstoque() {
        return preco * quantidade;
    }

    
}