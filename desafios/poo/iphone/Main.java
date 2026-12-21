public class Main {
    public static void main(String[] args) {
        // Validar pilares POO
        Iphone iphone = new Iphone();
        // Polimorfismo
        iphone.selecionarMusica("Hoje à noite - Calcinha Preta");
        iphone.tocar();
        iphone.pausar();
        iphone.exbirPagina("https://linkedin.com/daryoti"); // podem visitar.

        Walkman walkman = new Walkman();

        tocarMusica(iphone);
        tocarMusica(walkman);

    }

    // Substituibilidade
    static void tocarMusica(ReprodutorMusical dispositivo) {
        dispositivo.selecionarMusica("Hoje à noite - Calcinha Preta");
        dispositivo.tocar();
    }

}
