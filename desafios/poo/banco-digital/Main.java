public class Main {
    public static void main(String[] args) {
        Cliente cliente1 = new Cliente();
        cliente1.setNome("Daryo S. Andrade");
        cliente1.setEmail("daryo@email.com");
        cliente1.setEndereco(new Endereco("Rua das Flores, 123", "Sao Paulo"));

        Cliente cliente2 = new Cliente("Euclides", "euclides@email.com");
        cliente2.setEndereco(new Endereco("Rua Central, 45", "Santos"));

        Conta cc = new ContaCorrente(cliente1);
        Conta cp = new ContaPoupanca(cliente2);

        Banco banco = new Banco("Banco Digital");
        banco.adicionarConta(cc);
        banco.adicionarConta(cp);

        System.out.println("=== Operacoes validas ===");
        cc.depositar(1000.0);
        cp.depositar(500.50);
        cc.sacar(150.0);
        cp.transferir(cc, 200.0);

        System.out.println("Saque de 150.0 realizado na conta corrente.");
        System.out.println("Transferencia de 200.0 realizada da poupanca para a conta corrente.");

        System.out.println("\n=== Exemplos de validacao ===");
        executarComValidacao("Deposito com valor zero", () -> cc.depositar(0.0));
        executarComValidacao("Saque maior que o saldo", () -> cp.sacar(500.0));
        executarComValidacao("Transferencia sem conta de destino", () -> cp.transferir(null, 10.0));

        System.out.println("\nQuantidade de contas cadastradas: " + banco.getQuantidadeContas());
        System.out.println("\n=== Saldos finais ===");
        banco.imprimirContas();
    }

    private static void executarComValidacao(String descricao, Runnable operacao) {
        try {
            operacao.run();
            System.out.println(descricao + ": operacao aceita.");
        } catch (IllegalArgumentException e) {
            System.out.println(descricao + ": operacao rejeitada - " + e.getMessage());
        }
    }
}
