public class Main {
    public static void main(String[] args) {
        EstacaoMeteorologica estacao = new EstacaoMeteorologica();

        Observador painel = new PainelLEDDisplay();
        Observador sms    = new AlertaSMSDisplay();
        Observador log    = new LogSistemaObserver();

        estacao.inscrever(painel);
        estacao.inscrever(sms);
        estacao.inscrever(log);

        System.out.println("=== Leitura 1: 25.0 °C (3 observadores) ===");
        estacao.setTemperatura(25.0);

        System.out.println("\n=== Leitura 2: 42.5 °C (3 observadores) ===");
        estacao.setTemperatura(42.5);

        EstatisticasObserver estatisticas = new EstatisticasObserver();
        estacao.inscrever(estatisticas);

        System.out.println("\n=== Leitura 3: 18.0 °C (+ Estatísticas, adicionado em tempo de execução) ===");
        estacao.setTemperatura(18.0);

        estacao.desinscrever(sms);

        System.out.println("\n=== Leitura 4: 45.0 °C (SMS desinscrito: não há alerta) ===");
        estacao.setTemperatura(45.0);
    }
}
