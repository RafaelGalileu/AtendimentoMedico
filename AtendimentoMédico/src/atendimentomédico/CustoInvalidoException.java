package atendimentomédico;

public class CustoInvalidoException extends Exception {

    public CustoInvalidoException() {
        super("O custo do atendimento é inválido");
    }
}
