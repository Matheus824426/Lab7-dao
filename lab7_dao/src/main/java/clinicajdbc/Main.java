package clinicajdbc;

import clinicajdbc.dao.PacienteDAO;
import clinicajdbc.dao.ProntuarioDAO;
import clinicajdbc.model.Paciente;
import clinicajdbc.model.Prontuario;
import clinicajdbc.util.CriarTabelas;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        CriarTabelas.criar();

        Scanner sc = new Scanner(System.in);
        PacienteDAO pacienteDAO = new PacienteDAO();
        ProntuarioDAO prontuarioDAO = new ProntuarioDAO();

        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Inserir paciente");
            System.out.println("2 - Listar pacientes");
            System.out.println("3 - Buscar paciente por id");
            System.out.println("4 - Atualizar paciente");
            System.out.println("5 - Excluir paciente");
            System.out.println("6 - Inserir prontuario");
            System.out.println("7 - Listar prontuarios");
            System.out.println("8 - Buscar prontuario por paciente id");
            System.out.println("9 - Atualizar prontuario");
            System.out.println("10 - Excluir prontuario");
            System.out.println("0 - Sair");
            System.out.print("Opcao: ");
            opcao = Integer.parseInt(sc.nextLine());

            try {
                switch (opcao) {
                    case 1:
                        System.out.print("Nome: ");
                        String nome = sc.nextLine();
                        System.out.print("Data de nascimento (AAAA-MM-DD): ");
                        LocalDate data = LocalDate.parse(sc.nextLine());
                        Paciente paciente = new Paciente(nome, data);
                        pacienteDAO.inserir(paciente);
                        System.out.println("Paciente inserido com id: " + paciente.getId());
                        break;

                    case 2:
                        List<Paciente> pacientes = pacienteDAO.listar();
                        for (Paciente p : pacientes) {
                            System.out.println(p);
                        }
                        break;

                    case 3:
                        System.out.print("Id do paciente: ");
                        int idPaciente = Integer.parseInt(sc.nextLine());
                        Paciente p = pacienteDAO.buscarPorId(idPaciente);
                        if (p != null) {
                            System.out.println(p);
                        } else {
                            System.out.println("Paciente nao encontrado.");
                        }
                        break;

                    case 4:
                        System.out.print("Id do paciente: ");
                        int idAtualizar = Integer.parseInt(sc.nextLine());
                        System.out.print("Novo nome: ");
                        String novoNome = sc.nextLine();
                        System.out.print("Nova data (AAAA-MM-DD): ");
                        LocalDate novaData = LocalDate.parse(sc.nextLine());
                        boolean atualizouPaciente = pacienteDAO.atualizar(new Paciente(idAtualizar, novoNome, novaData));
                        if (atualizouPaciente) {
                            System.out.println("Paciente atualizado.");
                        } else {
                            System.out.println("Paciente nao encontrado.");
                        }
                        break;

                    case 5:
                        System.out.print("Id do paciente: ");
                        int idExcluirPaciente = Integer.parseInt(sc.nextLine());
                        if (pacienteDAO.excluir(idExcluirPaciente)) {
                            System.out.println("Paciente excluido.");
                        } else {
                            System.out.println("Paciente nao encontrado.");
                        }
                        break;

                    case 6:
                        System.out.print("Id do paciente: ");
                        int pacienteId = Integer.parseInt(sc.nextLine());
                        System.out.print("Historico medico: ");
                        String historico = sc.nextLine();
                        Prontuario prontuario = new Prontuario(pacienteId, historico);
                        prontuarioDAO.inserir(prontuario);
                        System.out.println("Prontuario inserido com id: " + prontuario.getId());
                        break;

                    case 7:
                        List<Prontuario> prontuarios = prontuarioDAO.listar();
                        for (Prontuario pr : prontuarios) {
                            System.out.println(pr);
                        }
                        break;

                    case 8:
                        System.out.print("Id do paciente: ");
                        int idPacienteProntuario = Integer.parseInt(sc.nextLine());
                        Prontuario pr = prontuarioDAO.buscarPorPacienteId(idPacienteProntuario);
                        if (pr != null) {
                            System.out.println(pr);
                        } else {
                            System.out.println("Prontuario nao encontrado.");
                        }
                        break;

                    case 9:
                        System.out.print("Id do prontuario: ");
                        int idProntuario = Integer.parseInt(sc.nextLine());
                        System.out.print("Novo id do paciente: ");
                        int novoPacienteId = Integer.parseInt(sc.nextLine());
                        System.out.print("Novo historico: ");
                        String novoHistorico = sc.nextLine();
                        boolean atualizouProntuario = prontuarioDAO.atualizar(new Prontuario(idProntuario, novoPacienteId, novoHistorico));
                        if (atualizouProntuario) {
                            System.out.println("Prontuario atualizado.");
                        } else {
                            System.out.println("Prontuario nao encontrado.");
                        }
                        break;

                    case 10:
                        System.out.print("Id do prontuario: ");
                        int idExcluirProntuario = Integer.parseInt(sc.nextLine());
                        if (prontuarioDAO.excluir(idExcluirProntuario)) {
                            System.out.println("Prontuario excluido.");
                        } else {
                            System.out.println("Prontuario nao encontrado.");
                        }
                        break;

                    case 0:
                        System.out.println("Saindo...");
                        break;

                    default:
                        System.out.println("Opcao invalida.");
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }

        sc.close();
    }
}
