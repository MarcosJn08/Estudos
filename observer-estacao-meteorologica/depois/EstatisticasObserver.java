// Observador NOVO: criado sem alterar a estação
public class EstatisticasObserver implements Observador {
    private double soma = 0;
    private int total = 0;

    @Override
    public void atualizar(double temp) {
        soma += temp;
        total++;
        System.out.printf("[Estatísticas] média=%.1f °C%n", soma / total);
    }
}
