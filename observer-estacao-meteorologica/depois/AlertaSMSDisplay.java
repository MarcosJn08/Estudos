public class AlertaSMSDisplay implements Observador {
    private static final double LIMITE_CALOR_EXTREMO = 40.0;

    @Override
    public void atualizar(double temp) {
        if (temp > LIMITE_CALOR_EXTREMO) {
            System.out.println("[Alerta SMS] ALERTA DE CALOR EXTREMO: " + temp + " °C");
        }
    }
}
