public class Iphone implements ReprodutorMusical, AparelhoTelefonico, NavegadorInternet {

    @Override // Usar para sobrescrever os supermetodos (metodos da interface)
    public void tocar() {
        System.out.println("Tocando música...");
    }

    @Override
    public void pausar() {
        System.out.println("Música pausada.");
    }

    @Override
    public void selecionarMusica(String musica) {
        System.out.println("Música selecionado: " + musica);
    }

    @Override
    public void atender() {
        System.out.println("Atendendo chamada...");
    }

    @Override
    public void ligar(String exemplo) {
        System.out.println("Ligando para: " + exemplo);
    }

    @Override
    public void iniciarCorreioVoz() {
        System.out.println("Iniciando correio de voz...");
    }

    @Override
    public void adicionarNovaAba() {
        System.out.println("Nova aba adicionada.");
    }

    @Override
    public void exbirPagina(String url) {
        System.out.println("Exibindo página: " + url);
    }

    @Override
    public void atualizarPagina() {
        System.out.println("Página atualizada.");
    }
}
