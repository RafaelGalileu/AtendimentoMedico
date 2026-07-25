package atendimentomédico;

public class Triagem extends Atendimento{

    public Triagem(String id, String nomePaciente, double custoBase, StatusAtendimento status, GrauUrgencia urgencia)
            throws CustoInvalidoException {
        super(id, nomePaciente, custoBase, status, urgencia);
    }

    public double calcularValorCobrado() {
        return getCustoBase() * 0.5;
    }

}
