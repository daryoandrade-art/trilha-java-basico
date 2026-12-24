import java.util.ArrayList;
import java.util.List;

public class Banco {
    private String nome;
    private final List<Conta> contas = new ArrayList<>();

    public Banco(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void adicionarConta(Conta conta) {
        if (conta == null) {
            throw new IllegalArgumentException("A conta nao pode ser nula.");
        }
        contas.add(conta);
    }

    public int getQuantidadeContas() {
        return contas.size();
    }

    public void imprimirContas() {
        System.out.println("=== Contas do banco " + nome + " ===");
        for (Conta conta : contas) {
            conta.imprimirExtrato();
        }
    }
}
