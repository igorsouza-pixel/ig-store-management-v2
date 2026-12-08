package view;

import java.util.Scanner;
import java.util.NoSuchElementException;

import java.io.IOException;
import repository.ArquivoRepository;
import repository.DadosLoja;
import model.Produto;
import model.Cliente;
import model.Venda;

import model.pagamento.Pagamento;
import model.pagamento.PagamentoPix;
import model.pagamento.PagamentoCartao;
import model.pagamento.PagamentoDinheiro;

import service.ProdutoService;
import service.ClienteService;
import service.VendaService;

public class Menu {

    private final Scanner entrada = new Scanner(System.in);

    private final ProdutoService produtoService = new ProdutoService();
    private final ClienteService clienteService = new ClienteService();
    private final VendaService vendaService = new VendaService();
    private final ArquivoRepository arquivoRepository = new ArquivoRepository();

    private void salvarDados() {

        DadosLoja dados = new DadosLoja(
                produtoService.listarProdutos(),
                clienteService.listarClientes(),
                vendaService.listarVendas());

        try {

            arquivoRepository.salvar(dados);

            System.out.println("Dados salvos com sucesso!");

        } catch (IOException e) {

            System.out.println("Erro ao salvar os dados: "
                    + e.getMessage());
        }
    }

    private boolean carregarDados() {

        try {

            DadosLoja dados = arquivoRepository.carregar();

            if (dados == null) {

                System.out.println("Nenhum arquivo de dados encontrado.");
                return true;
            }

            produtoService.carregarProdutos(dados.getProdutos());
            clienteService.carregarClientes(dados.getClientes());
            vendaService.carregarVendas(dados.getVendas());

            System.out.println("Dados carregados com sucesso!");

            return true;

        } catch (IOException | ClassNotFoundException | ClassCastException e) {

            System.out.println("Erro ao carregar os dados: "
                    + e.getMessage());

            return false;
        }
    }

    public void iniciar() {

        if (!carregarDados()) {
            System.out.println("Sistema encerrado para proteger os dados.");
            entrada.close();
            return;
        }

        int opcao = -1;

        do {

            exibirMenu();

            try {

                System.out.print("Escolha uma opção: ");

                if (!entrada.hasNextLine()) {
                    System.out.println("Entrada encerrada.");
                    break;
                }

                String texto = entrada.nextLine().trim();

                if (texto.isEmpty()) {
                    continue;
                }

                opcao = Integer.parseInt(texto);

                switch (opcao) {

                    case 1:
                        cadastrarProduto();
                        salvarDados();
                        break;

                    case 2:
                        listarProdutos();
                        break;

                    case 3:
                        buscarProduto();
                        break;

                    case 4:
                        editarProduto();
                        salvarDados();
                        break;

                    case 5:
                        removerProduto();
                        salvarDados();
                        break;

                    case 6:
                        consultarEstoque();
                        break;

                    case 7:
                        cadastrarCliente();
                        salvarDados();
                        break;

                    case 8:
                        listarClientes();
                        break;

                    case 9:
                        buscarCliente();
                        break;

                    case 10:
                        editarCliente();
                        salvarDados();
                        break;

                    case 11:
                        removerCliente();
                        salvarDados();
                        break;

                    case 12:
                        registrarVenda();
                        salvarDados();
                        break;

                    case 13:
                        listarVendas();
                        break;

                    case 14:
                        consultarFaturamento();
                        break;

                    case 0:
                        salvarDados();
                        System.out.println("Encerrando o sistema...");
                        break;

                    default:
                        System.out.println("Opção inválida.");
                }

            } catch (NoSuchElementException e) {

                System.out.println("Entrada encerrada.");
                break;

            } catch (IllegalArgumentException e) {

                System.out.println("Erro: " + e.getMessage());

            }

        } while (opcao != 0);

        entrada.close();
    }

    private void exibirMenu() {

        System.out.println("\n================================");
        System.out.println("      IG STORE SYSTEM V2.0");
        System.out.println("================================");

        System.out.println("\n===== PRODUTOS =====");
        System.out.println("01 - Cadastrar produto");
        System.out.println("02 - Listar produtos");
        System.out.println("03 - Buscar produto");
        System.out.println("04 - Editar produto");
        System.out.println("05 - Remover produto");
        System.out.println("06 - Consultar estoque");

        System.out.println("\n===== CLIENTES =====");
        System.out.println("07 - Cadastrar cliente");
        System.out.println("08 - Listar clientes");
        System.out.println("09 - Buscar cliente");
        System.out.println("10 - Editar cliente");
        System.out.println("11 - Remover cliente");

        System.out.println("\n===== VENDAS =====");
        System.out.println("12 - Registrar venda");
        System.out.println("13 - Histórico de vendas");
        System.out.println("14 - Consultar faturamento");

        System.out.println("\n00 - Sair do sistema");
        System.out.println("================================");
    }

    // MÉTODOS DE LEITURA

    private String lerTexto(String mensagem) {

        System.out.print(mensagem);
        return entrada.nextLine().trim();
    }

    private int lerInteiro(String mensagem) {

        while (true) {

            try {

                return Integer.parseInt(lerTexto(mensagem));

            } catch (NumberFormatException e) {

                System.out.println("Entrada inválida. Digite um número inteiro.");
            }
        }
    }

    private double lerDouble(String mensagem) {

        while (true) {

            try {

                double valor = Double.parseDouble(
                        lerTexto(mensagem).replace(",", "."));

                if (!Double.isFinite(valor)) {

                    System.out.println("Digite um valor numérico válido.");
                    continue;
                }

                return valor;

            } catch (NumberFormatException e) {

                System.out.println("Entrada inválida. Digite um valor numérico.");
            }
        }
    }

    // GERENCIAMENTO DE PRODUTOS

    private void cadastrarProduto() {

        int id = lerInteiro("ID: ");
        String nome = lerTexto("Nome: ");
        double preco = lerDouble("Preço: R$ ");
        int quantidade = lerInteiro("Quantidade: ");

        Produto produto = new Produto(
                id, nome, preco, quantidade);

        produtoService.adicionarProduto(produto);
    }

    private void exibirProduto(Produto produto) {

        System.out.println("ID: " + produto.getId());
        System.out.println("Nome: " + produto.getNome());

        System.out.printf("Preço: R$ %.2f%n",
                produto.getPreco());

        System.out.println("Quantidade: "
                + produto.getQuantidade());

        System.out.println("------------------------");
    }

    private void listarProdutos() {

        if (produtoService.listarProdutos().isEmpty()) {

            System.out.println("Nenhum produto cadastrado.");
            return;
        }

        for (Produto produto : produtoService.listarProdutos()) {

            exibirProduto(produto);
        }
    }

    private void buscarProduto() {

        int id = lerInteiro("ID do produto: ");

        Produto produto = produtoService.buscarProduto(id);

        if (produto == null) {

            System.out.println("Produto não encontrado.");
            return;
        }

        exibirProduto(produto);
    }

    private void editarProduto() {

        int id = lerInteiro("ID do produto: ");

        if (produtoService.buscarProduto(id) == null) {

            System.out.println("Produto não encontrado.");
            return;
        }

        String nome = lerTexto("Novo nome: ");
        double preco = lerDouble("Novo preço: R$ ");
        int quantidade = lerInteiro("Nova quantidade: ");

        produtoService.editarProduto(
                id, nome, preco, quantidade);
    }

    private void removerProduto() {

        int id = lerInteiro("ID do produto: ");

        if (produtoService.buscarProduto(id) == null) {

            System.out.println("Produto não encontrado.");
            return;
        }

        produtoService.removerProduto(id);

        System.out.println("Produto removido com sucesso.");
    }

    private void consultarEstoque() {

        int totalUnidades = 0;
        double valorTotal = 0;

        for (Produto produto : produtoService.listarProdutos()) {

            totalUnidades += produto.getQuantidade();
            valorTotal += produto.calcularValorEstoque();
        }

        System.out.println("Total de unidades: " + totalUnidades);

        System.out.printf("Valor total do estoque: R$ %.2f%n",
                valorTotal);
    }

    // GERENCIAMENTO DE CLIENTES

    private void cadastrarCliente() {

        int id = lerInteiro("ID: ");
        String nome = lerTexto("Nome: ");
        String telefone = lerTexto("Telefone: ");
        String email = lerTexto("Email: ");

        Cliente cliente = new Cliente(
                id, nome, telefone, email);

        clienteService.adicionarCliente(cliente);
    }

    private void exibirCliente(Cliente cliente) {

        System.out.println("ID: " + cliente.getId());
        System.out.println("Nome: " + cliente.getNome());
        System.out.println("Telefone: " + cliente.getTelefone());
        System.out.println("Email: " + cliente.getEmail());
        System.out.println("------------------------");
    }

    private void listarClientes() {

        if (clienteService.listarClientes().isEmpty()) {

            System.out.println("Nenhum cliente cadastrado.");
            return;
        }

        for (Cliente cliente : clienteService.listarClientes()) {

            exibirCliente(cliente);
        }
    }

    private void buscarCliente() {

        int id = lerInteiro("ID do cliente: ");

        Cliente cliente = clienteService.buscarCliente(id);

        if (cliente == null) {

            System.out.println("Cliente não encontrado.");
            return;
        }

        exibirCliente(cliente);
    }

    private void editarCliente() {

        int id = lerInteiro("ID do cliente: ");

        if (clienteService.buscarCliente(id) == null) {

            System.out.println("Cliente não encontrado.");
            return;
        }

        String nome = lerTexto("Novo nome: ");
        String telefone = lerTexto("Novo telefone: ");
        String email = lerTexto("Novo email: ");

        clienteService.editarCliente(
                id, nome, telefone, email);
    }

    private void removerCliente() {

        int id = lerInteiro("ID do cliente: ");

        clienteService.removerCliente(id);
    }

    // GERENCIAMENTO DE VENDAS

    private void registrarVenda() {

        int id = lerInteiro("ID da venda: ");

        if (id <= 0 || vendaService.buscarVenda(id) != null) {

            System.out.println("ID inválido ou já cadastrado.");
            return;
        }

        int idCliente = lerInteiro("ID do cliente: ");

        Cliente cliente = clienteService.buscarCliente(idCliente);

        if (cliente == null) {

            System.out.println("Cliente não encontrado.");
            return;
        }

        int idProduto = lerInteiro("ID do produto: ");

        Produto produto = produtoService.buscarProduto(idProduto);

        if (produto == null) {

            System.out.println("Produto não encontrado.");
            return;
        }

        int quantidade = lerInteiro("Quantidade: ");

        if (quantidade <= 0) {

            System.out.println("Quantidade inválida.");
            return;
        }

        if (quantidade > produto.getQuantidade()) {

            System.out.println("Estoque insuficiente.");
            return;
        }

        double total = produto.getPreco() * quantidade;

        System.out.printf("Valor total: R$ %.2f%n", total);

        System.out.println("\n===== PAGAMENTO =====");
        System.out.println("1 - PIX");
        System.out.println("2 - Cartão");
        System.out.println("3 - Dinheiro");

        int forma = lerInteiro("Forma de pagamento: ");

        Pagamento pagamento;

        switch (forma) {

            case 1:
                pagamento = new PagamentoPix(total);
                break;

            case 2:
                pagamento = new PagamentoCartao(total);
                break;

            case 3:
                pagamento = new PagamentoDinheiro(total);
                break;

            default:
                System.out.println("Forma de pagamento inválida.");
                return;
        }

        vendaService.registrarVenda(
                id, cliente, produto, quantidade, pagamento);
    }

    private void listarVendas() {

        if (vendaService.listarVendas().isEmpty()) {

            System.out.println("Nenhuma venda registrada.");
            return;
        }

        for (Venda venda : vendaService.listarVendas()) {

            System.out.println("ID: " + venda.getId());

            System.out.println("Cliente: "
                    + venda.getCliente().getNome());

            System.out.println("Produto: "
                    + venda.getProduto().getNome());

            System.out.println("Quantidade: "
                    + venda.getQuantidade());

            System.out.printf("Valor total: R$ %.2f%n",
                    venda.getValorTotal());

            System.out.println("Pagamento: "
                    + venda.getPagamento().getFormaPagamento());

            System.out.println("Data: " + venda.getDataVenda());

            System.out.println("------------------------");
        }
    }

    private void consultarFaturamento() {

        System.out.printf("Faturamento total: R$ %.2f%n",
                vendaService.calcularFaturamento());
    }
}