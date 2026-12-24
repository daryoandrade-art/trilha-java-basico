public abstract class Conta implements IConta {

    private static final int AGENCIA = 1;
    private static int SEQUENCIAL = 0;

    protected int agencia;
    protected int numeroConta;
    protected double saldo;
    protected Cliente cliente;

    public Conta(Cliente cliente) {
        this.cliente = cliente;
        this.agencia = AGENCIA;
        this.numeroConta = ++SEQUENCIAL;
    }

    public int getAgencia() {
        return AGENCIA;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public double getSaldo() {
        return saldo;
    }

    @Override
    public void depositar(Double valor) {
        validarValorPositivo(valor);
        saldo += valor;
    }

    @Override
    public void sacar(Double valor) {
        validarValorPositivo(valor);
        if (valor > saldo) {
            throw new IllegalArgumentException("Saldo insuficiente.");
        }
        saldo -= valor;
    }

    @Override
    public void transferir(Conta contaDestino, Double valor) {
        if (contaDestino == null) {
            throw new IllegalArgumentException("A conta de destino nao pode ser nula.");
        }
        validarValorPositivo(valor);
        this.sacar(valor);
        contaDestino.depositar(valor);
    }

    private void validarValorPositivo(Double valor) {
        if (valor == null || !Double.isFinite(valor) || valor <= 0) {
            throw new IllegalArgumentException("O valor deve ser positivo e finito.");
        }
    }

    protected void imprimirInfosComuns() {
        System.out.println("Titular: " + this.cliente.getNome());
        System.out.println("Email: " + this.cliente.getEmail());
        if (this.cliente.getEndereco() != null) {
            System.out.println("Endereco: " + this.cliente.getEndereco());
        }
        System.out.println("Agencia: " + this.agencia);
        System.out.println("Numero da Conta: " + this.numeroConta);
        System.out.println("Saldo atual: " + this.saldo);
        System.out.println();
    }
}
