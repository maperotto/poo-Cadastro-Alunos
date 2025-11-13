package view;

import control.AlunoController;
import model.Aluno;

import java.util.List;
import java.util.Scanner;

// Esta é a classe 'View' (Apresentação).
// Note que ela SÓ conversa com o 'AlunoController'.
// Ela não sabe (e não deve saber) da existência do 'AlunoDAO'.
public class Main {

    public static void main(String[] args) {
        // A View instancia o Scanner e o Controller
        Scanner sc = new Scanner(System.in);
        AlunoController controller = new AlunoController();
        int opcao;

        do {
            System.out.println("\n========= MENU ALUNOS =========");
            System.out.println("1 - Cadastrar Aluno");
            System.out.println("2 - Listar Alunos");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = Integer.parseInt(sc.nextLine());

            switch (opcao) {
                case 1 -> cadastrarAluno(sc, controller);
                case 2 -> listarAlunos(controller);
                case 0 -> System.out.println("Encerrando...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        sc.close();
    }

    // Método para o sub-menu de cadastro
    private static void cadastrarAluno(Scanner sc, AlunoController controller) {
        System.out.println("\n--- Cadastrar Novo Aluno ---");
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Matrícula: ");
        String matricula = sc.nextLine();

        /*
         * 
         * JUSTIFICATIVA GRASP: CREATOR 
         * 
         * Para criar o objeto 'Aluno'
         * O padrão Creator diz que a classe 'Main' (View) é uma boa candidata
         * porque ela "possui" ou "agrega" as informações necessárias para
         * criar o 'Aluno' o nome e a matrícula, que acabamos de coletar
         * do usuário via Scanner
         *
         * A 'Main' cria o objeto 'Aluno' e o entrega "pronto" para o
         * 'Controller', que então o repassa para o 'DAO'
         */
        Aluno novoAluno = new Aluno(nome, matricula);

        // A View chama o Controller, NUNCA o DAO
        controller.cadastrarAluno(novoAluno);

        System.out.println("Aluno cadastrado com sucesso pela View!");
    }

    // Método para o sub-menu de listagem
    private static void listarAlunos(AlunoController controller) {
        System.out.println("\n--- Lista de Alunos ---");
        
        // A View pede os dados ao Controller
        List<Aluno> alunos = controller.listarAlunos();

        if (alunos.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
        } else {
            // A View é responsável por formatar e exibir os dados
            for (Aluno aluno : alunos) {
                System.out.println(aluno.toString()); // Usa o toString() do Aluno
            }
        }
    }
}