package atendimentomédico;

public class AtendimentoInvalidoException extends Exception {
    public AtendimentoInvalidoException() {
        super("O atendimento não pode ter o status alterado");
    }
}
