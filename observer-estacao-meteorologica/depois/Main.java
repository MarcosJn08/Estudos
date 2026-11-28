public class Main {
    public static void main(String[] args) {
        // O cliente cria a publicadora e os observadores separadamente...
        EstacaoMeteorologica estacao = new EstacaoMeteorologica();
        Observador painel = new PainelLEDDisplay();
        Observador sms    = new AlertaSMSDisplay();
        Observador log    = new LogSistemaObserver();

        // ...e depois registra os observadores na estação
        estacao.inscrever(painel);
        estacao.inscrever(sms);
        estacao.inscrever(log);

        System.out.println("=== Leitura 1: 25.0 °C ===");
        estacao.setTemperatura(25.0);

        System.out.println("\n=== Leitura 2: 42.5 °C ===");
        estacao.setTemperatura(42.5);

        // Novo observador, sem tocar na estação
        estacao.inscrever(new EstatisticasObserver());
        System.out.println("\n=== Leitura 3: 18.0 °C (+ Estatísticas) ===");
        estacao.setTemperatura(18.0);

        // Removendo o SMS em tempo de execução
        estacao.desinscrever(sms);
        System.out.println("\n=== Leitura 4: 45.0 °C (SMS removido) ===");
        estacao.setTemperatura(45.0);
    }
}
