package control;

import dao.AlunoDAO;
import model.Aluno;
import java.util.List;

/*
 * JUSTIFICATIVA GRASP: CONTROLLER
 * 
 * Esta classe é a implementação do padrão GRASP Controller.
 * Sua função é atuar como um intermediário entre a camada de
 * apresentação (a classe 'view.Main') e a camada de dados/lógica (o 'dao.AlunoDAO').
 *
 * - Ela recebe eventos da 'View' (ex: "o usuário quer
 * cadastrar um aluno").
 * - Ela delega o trabalho para as classes apropriadas
 * (ex: chama 'alunoDAO.cadastrar()').
 *
 *
 * Ao fazer isso, ela promove o BAIXO ACOPLAMENTO (LOW COUPLING).
 * A 'View' não "conhece" o 'DAO' (e vice-versa). A 'View' só conhece
 * o 'Controller'. Isso significa que podemos mudar a 'View' (de console
 * para uma interface gráfica) sem ter que mudar o 'DAO' ou o 'Controller'.
 */
public class AlunoController {

    // O Controller conhece o DAO 
    private AlunoDAO alunoDAO;

    public AlunoController() {
        this.alunoDAO = new AlunoDAO(); // Instancia o DAO
    }

    // Método que a View chama
    // o Controller faz a "ponte"
    public void cadastrarAluno(Aluno aluno) {
        // Regras de negócio podem ser adicionadas aqui (ex: validar matrícula)
        
        // Delega a responsabilidade de salvar para o DAO
        alunoDAO.cadastrar(aluno);
        
        System.out.println("[Controller] Pedido de cadastro enviado ao DAO.");
    }

    // Método que a View chama
    public List<Aluno> listarAlunos() {
        System.out.println("[Controller] Pedido de listagem enviado ao DAO.");
        
        // Delega a responsabilidade de buscar para o DAO
        return alunoDAO.listarTodos();
    }
}