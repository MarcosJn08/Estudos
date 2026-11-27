public class LogSistemaObserver implements Observador {
    @Override
    public void atualizar(double temp) {
        System.out.println("[Log] Temperatura registrada: " + temp + " °C");
    }
}
