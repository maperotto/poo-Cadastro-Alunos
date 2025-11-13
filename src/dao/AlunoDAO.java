package dao;

import model.Aluno;
import java.util.ArrayList;
import java.util.List;

/*
 * 
 * JUSTIFICATIVA GRASP: ALTA COESÃO 
 * 
 * Esta classe DAO (Data Access Object) é um exemplo de Alta Coesão.
 * Sua única responsabilidade é gerenciar a "persistência" (neste caso,
 * uma lista em memória) dos objetos Aluno.
 *
 * Ela não se preocupa com a interface do usuário (View) nem com
 * a lógica de coordenação (Controller). Está 100% focada em
 * operações de dados (CRUD - Create, Read, Update, Delete).
 *
 * Manter a coesão alta torna o sistema mais fácil de manter e entender.
 * Se precisássemos mudar de um ArrayList para um banco de dados MySQL,
 * APENAS esta classe seria modificada.
 */
public class AlunoDAO {

    // Simulação de um banco de dados em memória.
    private static List<Aluno> bancoDeDadosSimulado = new ArrayList<>();

    // Método para "salvar" um aluno no banco
    public void cadastrar(Aluno aluno) {
        bancoDeDadosSimulado.add(aluno);
        System.out.println("[DAO] Aluno salvo: " + aluno.getNome());
    }

    // Método para "buscar" todos os alunos do banco
    public List<Aluno> listarTodos() {
        System.out.println("[DAO] Listando todos os alunos...");
        return new ArrayList<>(bancoDeDadosSimulado); // Retorna uma cópia da lista
    }
}