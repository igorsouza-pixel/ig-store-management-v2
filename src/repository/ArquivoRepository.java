package repository;

import java.io.*;
import java.nio.file.*;

public class ArquivoRepository {

    private final Path caminho = Paths.get("dados", "loja.dat");

    public void salvar(DadosLoja dados) throws IOException {

        Files.createDirectories(caminho.getParent());

        Path temporario = caminho.resolveSibling("loja.tmp");

        try (ObjectOutputStream saida = new ObjectOutputStream(
                Files.newOutputStream(temporario))) {

            saida.writeObject(dados);
        }

        try {
            Files.move(temporario, caminho,
                    StandardCopyOption.REPLACE_EXISTING,
                    StandardCopyOption.ATOMIC_MOVE);

        } catch (AtomicMoveNotSupportedException e) {

            Files.move(temporario, caminho,
                    StandardCopyOption.REPLACE_EXISTING);
        }
    }

    public DadosLoja carregar()
            throws IOException, ClassNotFoundException {

        if (Files.notExists(caminho)) {
            return null;
        }

        try (ObjectInputStream entrada = new ObjectInputStream(
                Files.newInputStream(caminho))) {

            return (DadosLoja) entrada.readObject();
        }
    }
}