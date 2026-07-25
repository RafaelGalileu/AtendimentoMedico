/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package atendimentomédico;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

/**
 *
 * @author RAFAEL
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        ArrayList<Atendimento> atendimentos = new ArrayList<>();

        int escolha = 100;

        while (escolha != 7) {

            System.out.println("---------MENU--------");
            System.out.println("1 - Cadastrar Atendimento");
            System.out.println("2 - Alterar Status do Atendimento");
            System.out.println("3 - Processar Atendimento");
            System.out.println("4 - Remover Cancelados");
            System.out.println("5 - Listar Atendimentos");
            System.out.println("6 - Exibir atendimentos com laudo");
            System.out.println("7 - Sair");
            System.out.print("Escolha uma opção: ");

            escolha = entrada.nextInt();

            if (escolha == 1) {

                System.out.println("Escolha o tipo de atendimento: ");
                System.out.println("1 - Consulta Médica");
                System.out.println("2 - Exame Laboratorial");
                System.out.println("3 - Triagem");
                int tipoAtendimento = entrada.nextInt();

                System.out.print("Digite o ID do atendimento: ");
                String id = entrada.next();

                System.out.print("Digite o nome do paciente: ");
                String nomePaciente = entrada.next();

                System.out.print("Digite o custo base do atendimento: ");
                double custoBase = entrada.nextDouble();

                StatusAtendimento status;
                GrauUrgencia urgencia;

                System.out.print(
                        "Digite o status do atendimento (1 - AGENDADO, 2 - EM_ANDAMENTO, 3 - FINALIZADO, 4 - CANCELADO): ");
                int statusInt = entrada.nextInt();
                if (statusInt == 1) {
                    status = StatusAtendimento.AGENDADO;
                } else if (statusInt == 2) {
                    status = StatusAtendimento.EM_ANDAMENTO;
                } else if (statusInt == 3) {
                    status = StatusAtendimento.FINALIZADO;
                } else if (statusInt == 4) {
                    status = StatusAtendimento.CANCELADO;
                } else {
                    System.out.println("Opção inválida. Definindo status como EM_ANDAMENTO.");
                    status = StatusAtendimento.EM_ANDAMENTO;
                }

                System.out.print("Digite o grau de urgência do atendimento (1 - BAIXO, 2 - MÉDIO, 3 - ALTO): ");
                int urgenciaInt = entrada.nextInt();
                if (urgenciaInt == 1) {
                    urgencia = GrauUrgencia.BAIXO;
                } else if (urgenciaInt == 2) {
                    urgencia = GrauUrgencia.MEDIO;
                } else if (urgenciaInt == 3) {
                    urgencia = GrauUrgencia.ALTO;
                } else {
                    System.out.println("Opção inválida. Definindo grau de urgência como BAIXO.");
                    urgencia = GrauUrgencia.BAIXO;
                }

                if (tipoAtendimento == 1) {
                    // Lógica para cadastro de Consulta Médica
                    try {
                        ConsultaMedica consulta = new ConsultaMedica(id, nomePaciente, custoBase, status, urgencia);
                        atendimentos.add(consulta);
                    } catch (CustoInvalidoException e) {
                        System.out.println("Erro ao cadastrar consulta médica: " + e.getMessage());
                    }
                } else if (tipoAtendimento == 2) {
                    // Lógica para cadastro de Exame Laboratorial
                    try {
                        ExameLaboratorial exame = new ExameLaboratorial(id, nomePaciente, custoBase, status, urgencia);
                        atendimentos.add(exame);
                    } catch (CustoInvalidoException e) {
                        System.out.println("Erro ao cadastrar exame laboratorial: " + e.getMessage());
                    }
                } else if (tipoAtendimento == 3) {
                    // Lógica para cadastro de Triagem
                    try {
                        Triagem triagem = new Triagem(id, nomePaciente, custoBase, status, urgencia);
                        atendimentos.add(triagem);
                    } catch (CustoInvalidoException e) {
                        System.out.println("Erro ao cadastrar triagem: " + e.getMessage());
                    }
                } else {
                    System.out.println("Opção inválida.");
                }
            } else if (escolha == 2) {
                // Lógica para alterar status do atendimento
                Iterator<Atendimento> iterator = atendimentos.iterator();
                while (iterator.hasNext()) {
                    Atendimento atendimento = iterator.next();
                    System.out.println(atendimento.toString());
                }
                System.out.print("Digite o ID do atendimento que deseja alterar o status: ");
                String idAlterar = entrada.next();

                System.out.print(
                        "Digite o novo status do atendimento (1 - AGENDADO, 2 - EM_ANDAMENTO, 3 - FINALIZADO, 4 - CANCELADO): ");
                int novoStatusInt = entrada.nextInt();
                StatusAtendimento novoStatus;
                if (novoStatusInt == 1) {
                    novoStatus = StatusAtendimento.AGENDADO;
                } else if (novoStatusInt == 2) {
                    novoStatus = StatusAtendimento.EM_ANDAMENTO;
                } else if (novoStatusInt == 3) {
                    novoStatus = StatusAtendimento.FINALIZADO;
                } else if (novoStatusInt == 4) {
                    novoStatus = StatusAtendimento.CANCELADO;
                } else {
                    System.out.println("Opção inválida. Definindo status como EM_ANDAMENTO.");
                    novoStatus = StatusAtendimento.EM_ANDAMENTO;
                }

                Iterator<Atendimento> iteratorAlterar = atendimentos.iterator();
                while (iteratorAlterar.hasNext()) {
                    Atendimento atendimento = iteratorAlterar.next();
                    if (atendimento.getId().equals(idAlterar)) {
                        try {
                            atendimento.alterarStatus(novoStatus);
                            System.out.println("Status alterado com sucesso.");
                        } catch (AtendimentoInvalidoException e) {
                            System.out.println("Erro ao alterar status: " + e.getMessage());
                        }
                        break;
                    }
                }

            } else if (escolha == 3) {
                // Lógica para processar atendimento
                Iterator<Atendimento> iterator = atendimentos.iterator();
                while (iterator.hasNext()) {
                    Atendimento atendimento = iterator.next();
                    try {
                        atendimento.processarAtendimento();
                        System.out.println("Atendimento ID " + atendimento.getId() + " processado com sucesso.");
                    } catch (AtendimentoInvalidoException e) {
                        System.out.println("Erro ao processar atendimento: " + e.getMessage());
                    }

                }
            } else if (escolha == 4) {
                // Lógica para remover atendimentos cancelados
                Iterator<Atendimento> iterator = atendimentos.iterator();
                while (iterator.hasNext()) {
                    Atendimento atendimento = iterator.next();
                    if (atendimento.getStatus() == StatusAtendimento.CANCELADO) {
                        System.out.println("Atendimento ID " + atendimento.getId() + " removido com sucesso.");
                        iterator.remove();

                    }
                }
            } else if (escolha == 5) {
                // Lógica para listar atendimentos
                Iterator<Atendimento> iterator = atendimentos.iterator();
                while (iterator.hasNext()) {
                    Atendimento atendimento = iterator.next();
                    if (atendimento.getStatus() != StatusAtendimento.CANCELADO) {
                        System.out.println(
                                atendimento.toString() + ", Valor Cobrado: " + atendimento.calcularValorCobrado());
                    }

                }
            } else if (escolha == 6) {
                // Lógica para exibir atendimentos com laudo
                for (Atendimento atendimento : atendimentos) {
                    if (atendimento instanceof Laudavel) {
                        System.out.println(atendimento.toString());
                    }
                }
            } else {
                System.out.println("Opção inválida.");
            }
        }
        entrada.close();

    }

}
