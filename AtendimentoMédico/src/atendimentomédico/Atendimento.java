package atendimentomédico;

public abstract class Atendimento implements Processavel{

    private String id;
    private String nomePaciente;
    private double custoBase;
    private StatusAtendimento status;
    private GrauUrgencia urgencia;

    public Atendimento(String id, String nomePaciente, double custoBase, StatusAtendimento status,
            GrauUrgencia urgencia) throws CustoInvalidoException {
        if (custoBase <= 0) {
            throw new CustoInvalidoException();
        } else {
            this.id = id;
            this.nomePaciente = nomePaciente;
            this.custoBase = custoBase;
            this.status = status;
            this.urgencia = urgencia;
        }
    }

    @Override
    public void processarAtendimento() throws AtendimentoInvalidoException {

        if (this.status == StatusAtendimento.FINALIZADO || this.status == StatusAtendimento.CANCELADO) {
            throw new AtendimentoInvalidoException();
        } else {
            this.status = StatusAtendimento.EM_ANDAMENTO;
            
        }
    }

    @Override
    public  abstract double calcularValorCobrado();

    public void alterarStatus(StatusAtendimento novoStatus) throws AtendimentoInvalidoException {
        if (this.status == StatusAtendimento.FINALIZADO || this.status == StatusAtendimento.CANCELADO) {
            throw new AtendimentoInvalidoException();
        } else {
            this.status = novoStatus;
        }
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNomePaciente() {
        return nomePaciente;
    }

    public void setNomePaciente(String nomePaciente) {
        this.nomePaciente = nomePaciente;
    }

    public double getCustoBase() {
        return custoBase;
    }

    public void setCustoBase(double custoBase) {
        this.custoBase = custoBase;
    }

    public StatusAtendimento getStatus() {
        return status;
    }

    public void setStatus(StatusAtendimento status) {
        this.status = status;
    }

    public GrauUrgencia getUrgencia() {
        return urgencia;
    }

    public void setUrgencia(GrauUrgencia urgencia) {
        this.urgencia = urgencia;
    }

    @Override
    public String toString() {
        return "Atendimento [id=" + id + ", nomePaciente=" + nomePaciente + ", custoBase=" + custoBase + ", status="
                + status + ", urgencia=" + urgencia + "]";
    }

    
}
