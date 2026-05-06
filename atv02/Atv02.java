package atv02;

import java.util.ArrayList;
import java.util.Scanner;

public class Atv02 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Aluno> alunos = new ArrayList<>();
        double totalArrecadado = 0;

        System.out.print("Quantos alunos deseja cadastrar? ");
        int quantidade = sc.nextInt();
        sc.nextLine();

        boolean continuar = true;

        while (continuar) {

            for (int i = 0; i < quantidade; i++) {

                System.out.println("\n--- Cadastro do aluno " + (i + 1) + " ---");

                System.out.print("Matricula: ");
                String matricula = sc.nextLine();

                System.out.print("Nome: ");
                String nome = sc.nextLine();

                System.out.print("Email: ");
                String email = sc.nextLine();

                System.out.print("Serie/Ano: ");
                String serie = sc.nextLine();

                System.out.print("IRA: ");
                String ira = sc.nextLine();

                System.out.println("Tipo de aluno: 1-Regular | 2-Bolsista | 3-Integral");
                int tipo = sc.nextInt();
                sc.nextLine();

                Aluno aluno;

                switch (tipo) {
                    case 2:
                        aluno = new AlunoBolsista(matricula, nome, email, serie,ira);
                        break;
                    case 3:
                        aluno = new AlunoIntegral(matricula, nome, email, serie,ira);
                        break;
                    default:
                        aluno = new AlunoRegular(matricula, nome, email, serie,ira);
                }

                alunos.add(aluno);
                totalArrecadado += aluno.calcularMensalidade();
            }

            System.out.println("\nDeseja cadastrar mais alunos?");
            System.out.println("1 - Sim");
            System.out.println("2 - Mostrar alunos cadastrados");
            int opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 1) {
                System.out.print("Quantos alunos deseja cadastrar agora? ");
                quantidade = sc.nextInt();
                sc.nextLine();
            } else {
                continuar = false;
            }
        }

        // Exibir alunos
        System.out.println("\n===== MENSALIDADES =====");

        for (Aluno a : alunos) {
            System.out.println("Nome: " + a.getNome());
            System.out.println("Matricula: " + a.getMatricula());
            System.out.println("Email: " + a.getEmail());
            System.out.println("Ano: " + a.getSerie());
            System.out.println("ira: " + a.getIra());
            System.out.println("Mensalidade: R$ " + a.calcularMensalidade());
            System.out.println("--------------------------");
        }

        System.out.println("TOTAL ARRECADADO: R$ " + totalArrecadado);

        sc.close();
    }
}