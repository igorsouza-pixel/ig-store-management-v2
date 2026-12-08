package model;
import java.io.Serializable;
import java.util.ArrayList;

public class Cliente implements Serializable {
    private static final long serialVersionUID = 1L;
    private int id;
    private String nome;
    
    private String telefone;
    private String email;

public Cliente(int id, String nome, String telefone, String email) {

    if (id <= 0) {
        throw new IllegalArgumentException("ID inválido no construtor. O ID deve ser maior que zero.");
    }
    if (nome == null || nome.trim().isEmpty()) {
        throw new IllegalArgumentException("Nome inválido no construtor. O nome não pode ser nulo ou vazio.");
    }
    if (telefone == null || telefone.trim().isEmpty()) {
        throw new IllegalArgumentException("Telefone inválido no construtor. O telefone não pode ser nulo ou vazio.");
    }
    if (email == null || email.trim().isEmpty()) {
        throw new IllegalArgumentException("Email inválido no construtor. O email não pode ser nulo ou vazio.");
    }
    if (!email.contains("@") || !email.contains(".")) {
        throw new IllegalArgumentException("Email inválido no construtor. O email deve conter '@' e '.'."); 
    }

        this.id = id;
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
    }
    // getters and setters for the attributes
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome inválido. O nome não pode ser nulo ou vazio.");
        }
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        if (telefone == null || telefone.trim().isEmpty()) {
            throw new IllegalArgumentException("Telefone inválido. O telefone não pode ser nulo ou vazio.");
        }
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email inválido. O email não pode ser nulo ou vazio.");
        }
        if (!email.contains("@") || !email.contains(".")) {
            throw new IllegalArgumentException("Email inválido. O email deve conter '@' e '.'.");
        }
        this.email = email;
    }

    ArrayList<Cliente> clientes = new ArrayList<>();
    ArrayList<Cliente> listarClientes() {
        return new ArrayList<>(clientes);
    }
    ArrayList<Cliente> adicionarCliente(Cliente cliente) {
        if (cliente == null) {
            System.out.println("Cliente inválido. Não é possível adicionar.");
            return clientes;
        }
        clientes.add(cliente);
        System.out.println("Cliente adicionado com sucesso: " + cliente.getNome());
        return clientes;
    }
    ArrayList<Cliente> removerCliente(int id) {
        clientes.removeIf(cliente -> cliente.getId() == id);
        return clientes;
    }
    ArrayList<Cliente> buscarCliente(int id) {
        ArrayList<Cliente> resultado = new ArrayList<>();
        for (Cliente cliente : clientes) {
            if (cliente.getId() == id) {
                resultado.add(cliente);
            }
        }
        return resultado;
    }
    ArrayList<Cliente> editarCliente(int id, String novoNome, String novoTelefone, String novoEmail) {
        Cliente cliente = null;
        for (Cliente c : clientes) {
            if (c.getId() == id) {
                cliente = c;
                break;
            }
        }
        if (cliente != null) {
            cliente.setNome(novoNome);
            cliente.setTelefone(novoTelefone);
            cliente.setEmail(novoEmail);
        } else {
            System.out.println("Cliente não encontrado para edição.");
        }
        return clientes;
    }
    
}
