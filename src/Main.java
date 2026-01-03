public class Main {
    public static void main(String[] args) {
        // Criando um iPhone
        iPhone meuIphone = new iPhone("iPhone 15 Pro", "SN123456789");

        // Demonstrando funcionalidades
        meuIphone.demonstrarFuncionalidades();

        // Testando individualmente cada interface
        System.out.println("\n\n=== Testando interfaces individualmente ===");

        // Usando como Reprodutor Musical
        ReprodutorMusical reprodutor = meuIphone;
        System.out.println("\nUsando como Reprodutor Musical:");
        reprodutor.selecionarMusica("Imagine - John Lennon");
        reprodutor.tocar();
        reprodutor.pausar();

        // Usando como Aparelho Telefônico
        AparelhoTelefonico telefone = meuIphone;
        System.out.println("\nUsando como Aparelho Telefônico:");
        telefone.ligar("(21) 98765-4321");
        telefone.atender();

        // Usando como Navegador na Internet
        NavegadorInternet navegador = meuIphone;
        System.out.println("\nUsando como Navegador na Internet:");
        navegador.exibirPagina("https://www.google.com");
        navegador.adicionarNovaAba();
    }
}