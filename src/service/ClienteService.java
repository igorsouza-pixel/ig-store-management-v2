package service;

import java.util.ArrayList;
import model.Cliente;

public class ClienteService {

    private ArrayList<Cliente> clientes = new ArrayList<>();

    public void carregarClientes(ArrayList<Cliente> clientesSalvos) {

        clientes.clear();
        clientes.addAll(clientesSalvos);
    }

    public Cliente buscarCliente(int id) {
        for (Cliente cliente : clientes) {
            if (cliente.getId() == id) {
                return cliente;
            }
        }
        return null;
    }

    public void adicionarCliente(Cliente cliente) {
        if (cliente == null) {
            System.out.println("Cliente inválido. Não é possível adicionar.");
            return;
        }

        if (buscarCliente(cliente.getId()) != null) {
            System.out.println("Já existe um cliente com esse ID.");
            return;
        }

        clientes.add(cliente);
        clientes.sort((c1, c2) -> Integer.compare(c1.getId(), c2.getId()));

        System.out.println("Cliente adicionado com sucesso: " + cliente.getNome());
    }

    public ArrayList<Cliente> listarClientes() {
        return new ArrayList<>(clientes);
    }

    public void removerCliente(int id) {
        if (clientes.removeIf(cliente -> cliente.getId() == id)) {
            System.out.println("Cliente removido com sucesso.");
        } else {
            System.out.println("Cliente não encontrado.");
        }
    }

    public void editarCliente(int id, String novoNome, String novoTelefone, String novoEmail) {

        Cliente cliente = buscarCliente(id);

        if (cliente == null) {
            System.out.println("Cliente não encontrado.");
            return;
        }

        if (novoNome == null || novoNome.trim().isEmpty()) {
            System.out.println("Nome inválido.");
            return;
        }

        if (novoTelefone == null || novoTelefone.trim().isEmpty()) {
            System.out.println("Telefone inválido.");
            return;
        }

        if (novoEmail == null || novoEmail.trim().isEmpty()
                || !novoEmail.contains("@") || !novoEmail.contains(".")) {
            System.out.println("Email inválido.");
            return;
        }

        cliente.setNome(novoNome);
        cliente.setTelefone(novoTelefone);
        cliente.setEmail(novoEmail);

        System.out.println("Cliente editado com sucesso.");
    }
}