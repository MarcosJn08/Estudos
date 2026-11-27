public class EstacaoMeteorologica {
    private double temperatura;

    private final PainelLED painelLED = new PainelLED();
    private final AlertaSMS alertaSMS = new AlertaSMS();
    private final LogSistema logSistema = new LogSistema();

    public void setTemperatura(double novaTemp) {
        this.temperatura = novaTemp;

        painelLED.atualizarPainel(novaTemp);
        alertaSMS.enviarNotificacao(novaTemp);
        logSistema.gravarLog(novaTemp);
    }

    public double getTemperatura() {
        return temperatura;
    }
}
