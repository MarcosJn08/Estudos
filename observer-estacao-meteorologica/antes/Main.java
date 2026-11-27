public class Main {
    public static void main(String[] args) {
        EstacaoMeteorologica estacao = new EstacaoMeteorologica();

        System.out.println("=== Leitura 1: 25.0 °C ===");
        estacao.setTemperatura(25.0);

        System.out.println("\n=== Leitura 2: 42.5 °C ===");
        estacao.setTemperatura(42.5);

    }
}
