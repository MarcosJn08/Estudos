public class PainelLEDDisplay implements Observador {
    @Override
    public void atualizar(double temp) {
        System.out.println("[Painel LED] Temperatura exibida: " + temp + " °C");
    }
}
