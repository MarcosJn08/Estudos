public class AlertaSMSDisplay implements Observador {
    @Override
    public void atualizar(double temp) {
        if (temp > 40.0) {
            System.out.println("[Alerta SMS] ALERTA DE CALOR EXTREMO: " + temp + " °C");
        }
    }
}
