package atendimentomédico;

public class ConsultaMedica extends Atendimento implements Laudavel {

    public ConsultaMedica(String id, String nomePaciente, double custoBase, StatusAtendimento status,
            GrauUrgencia urgencia) throws CustoInvalidoException {
        super(id, nomePaciente, custoBase, status, urgencia);
    }

    public String emitirLaudo() {
        return "Laudo gerado para o paciente " + getNomePaciente();
    }

    public double calcularValorCobrado() {

        if (this.getUrgencia() == GrauUrgencia.ALTO) {
            return (getCustoBase() * 1.30);

        } else {
            return this.getCustoBase();
        }
    }

}
