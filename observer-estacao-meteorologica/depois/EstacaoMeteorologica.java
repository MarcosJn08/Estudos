import java.util.ArrayList;
import java.util.List;

public class EstacaoMeteorologica implements Sujeito {
    private final List<Observador> observadores = new ArrayList<>();
    private double temperatura;

    @Override
    public void inscrever(Observador obs) {
        if (obs != null && !observadores.contains(obs)) {
            observadores.add(obs);
        }
    }

    @Override
    public void desinscrever(Observador obs) {
        observadores.remove(obs);
    }

    @Override
    public void notificarObservadores() {
        for (Observador obs : new ArrayList<>(observadores)) {
            obs.atualizar(temperatura);
        }
    }

    public void setTemperatura(double novaTemp) {
        this.temperatura = novaTemp;
        notificarObservadores();
    }

    public double getTemperatura() {
        return temperatura;
    }
}
