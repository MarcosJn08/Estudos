import java.util.ArrayList;
import java.util.List;

// Publicador: classe comum, sem interface própria
public class EstacaoMeteorologica {
    private final List<Observador> observadores = new ArrayList<>();
    private double temperatura;

    public void inscrever(Observador obs) {
        observadores.add(obs);
    }

    public void desinscrever(Observador obs) {
        observadores.remove(obs);
    }

    public void notificarObservadores() {
        for (Observador obs : observadores) {
            obs.atualizar(temperatura);
        }
    }

    public void setTemperatura(double novaTemp) {
        this.temperatura = novaTemp;
        notificarObservadores();
    }
}
