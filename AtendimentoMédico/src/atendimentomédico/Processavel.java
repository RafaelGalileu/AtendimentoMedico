package atendimentomédico;

public interface Processavel {
    double calcularValorCobrado();

    void processarAtendimento() throws AtendimentoInvalidoException;

}
