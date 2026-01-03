public class iPhone implements ReprodutorMusical, AparelhoTelefonico, NavegadorInternet {

    // Atributos
    private String modelo;
    private String numeroSerie;

    // Construtores
    public iPhone() {
        this.modelo = "iPhone";
        this.numeroSerie = "000000";
    }

    public iPhone(String modelo, String numeroSerie) {
        this.modelo = modelo;
        this.numeroSerie = numeroSerie;
    }

    // Getters e Setters
    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getNumeroSerie() {
        return numeroSerie;
    }

    public void setNumeroSerie(String numeroSerie) {
        this.numeroSerie = numeroSerie;
    }

    // Implementação de ReprodutorMusical
    @Override
    public void tocar() {
        System.out.println("Tocando música...");
    }

    @Override
    public void pausar() {
        System.out.println("Música pausada.");
    }

    @Override
    public void selecionarMusica(String musica) {
        System.out.println("Selecionando música: " + musica);
    }

    // Implementação de AparelhoTelefonico
    @Override
    public void ligar(String numero) {
        System.out.println("Ligando para: " + numero);
    }

    @Override
    public void atender() {
        System.out.println("Atendendo chamada...");
    }

    @Override
    public void iniciarCorreioVoz() {
        System.out.println("Iniciando correio de voz...");
    }

    // Implementação de NavegadorInternet
    @Override
    public void exibirPagina(String url) {
        System.out.println("Exibindo página: " + url);
    }

    @Override
    public void adicionarNovaAba() {
        System.out.println("Nova aba adicionada.");
    }

    @Override
    public void atualizarPagina() {
        System.out.println("Página atualizada.");
    }

    // Método para demonstrar todos os recursos
    public void demonstrarFuncionalidades() {
        System.out.println("=== Demonstrando funcionalidades do " + modelo + " ===");

        System.out.println("\n--- Reprodutor Musical ---");
        selecionarMusica("Bohemian Rhapsody - Queen");
        tocar();
        pausar();

        System.out.println("\n--- Aparelho Telefônico ---");
        ligar("(11) 99999-9999");
        atender();
        iniciarCorreioVoz();

        System.out.println("\n--- Navegador na Internet ---");
        exibirPagina("https://www.example.com");
        adicionarNovaAba();
        atualizarPagina();
    }
}