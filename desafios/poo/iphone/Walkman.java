class Walkman implements ReprodutorMusical {
    @Override
    public void tocar() {
        System.out.println("[Walkman] Rodando fita cassete...");
    }

    @Override
    public void pausar() {
        System.out.println("[Walkman] Fita pausada.");
    }

    @Override
    public void selecionarMusica(String exemplo) {
        System.out.println("[Walkman] Avançando fita para: " + exemplo);
    }
}