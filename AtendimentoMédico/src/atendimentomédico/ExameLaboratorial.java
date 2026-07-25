package atendimentomédico;

public class ExameLaboratorial extends Atendimento implements Laudavel {

    public ExameLaboratorial(String id, String nomePaciente, double custoBase, StatusAtendimento status,
            GrauUrgencia urgencia) throws CustoInvalidoException {
        super(id, nomePaciente, custoBase, status, urgencia);
    }

    public double calcularValorCobrado() {
        return getCustoBase() + 80;
    }

    public String emitirLaudo() {
        return "Laudo gerado para o paciente " + getNomePaciente();
    }

}
