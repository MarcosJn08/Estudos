public class EstatisticasObserver implements Observador {
    private double soma = 0;
    private int total = 0;
    private double maxima = Double.NEGATIVE_INFINITY;
    private double minima = Double.POSITIVE_INFINITY;

    @Override
    public void atualizar(double temp) {
        soma += temp;
        total++;
        maxima = Math.max(maxima, temp);
        minima = Math.min(minima, temp);
        System.out.printf("[Estatísticas] média=%.1f °C | mín=%.1f °C | máx=%.1f °C%n",
                soma / total, minima, maxima);
    }
}
