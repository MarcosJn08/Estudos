/** Contrato do sujeito (publicador). */
public interface Sujeito {
    void inscrever(Observador obs);
    void desinscrever(Observador obs);
    void notificarObservadores();
}
