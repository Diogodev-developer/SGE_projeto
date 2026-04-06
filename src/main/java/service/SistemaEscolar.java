package service;

import model.Aluno;
import model.Disciplina;
import model.Matricula;
import model.Professor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Repositório central do sistema.
 * Gerencia as coleções de Alunos, Professores e Disciplinas.
 * Implementa o padrão Singleton para garantir uma única instância.
 */
public class SistemaEscolar {

    // ── Singleton ────────────────────────────────────────────────────────────

    private static SistemaEscolar instancia;

    private SistemaEscolar() {
        alunos = new ArrayList<>();
        professores = new ArrayList<>();
        disciplinas = new ArrayList<>();
    }

    public static SistemaEscolar getInstancia() {
        if (instancia == null) instancia = new SistemaEscolar();
        return instancia;
    }

    // ── Repositórios ─────────────────────────────────────────────────────────

    private final List<Aluno> alunos;
    private final List<Professor> professores;
    private final List<Disciplina> disciplinas;


    // ALUNOS


    public void cadastrarAluno(Aluno aluno) {
        if (aluno == null) throw new IllegalArgumentException("Aluno não pode ser nulo.");
        if (buscarAlunoPorCpf(aluno.getCpf()) != null)
            throw new IllegalStateException("Já existe um aluno com o CPF: " + aluno.getCpf());
        alunos.add(aluno);
    }

    public List<Aluno> listarAlunos() {
        return Collections.unmodifiableList(alunos);
    }

    public Aluno buscarAlunoPorCpf(String cpf) {
        for (Aluno a : alunos) {
            if (a.getCpf().equals(cpf)) return a;
        }
        return null;
    }

    public Aluno buscarAlunoPorMatricula(String matricula) {
        for (Aluno a : alunos) {
            if (a.getMatricula().equalsIgnoreCase(matricula)) return a;
        }
        return null;
    }

    public boolean removerAluno(String matricula) {
        Aluno a = buscarAlunoPorMatricula(matricula);
        if (a != null) { alunos.remove(a); return true; }
        return false;
    }


    // PROFESSORES


    public void cadastrarProfessor(Professor professor) {
        if (professor == null) throw new IllegalArgumentException("Professor não pode ser nulo.");
        if (buscarProfessorPorCpf(professor.getCpf()) != null)
            throw new IllegalStateException("Já existe um professor com o CPF: " + professor.getCpf());
        professores.add(professor);
    }

    public List<Professor> listarProfessores() {
        return Collections.unmodifiableList(professores);
    }

    public Professor buscarProfessorPorCpf(String cpf) {
        for (Professor p : professores) {
            if (p.getCpf().equals(cpf)) return p;
        }
        return null;
    }

    public Professor buscarProfessorPorMatricula(String matricula) {
        for (Professor p : professores) {
            if (p.getMatricula().equalsIgnoreCase(matricula)) return p;
        }
        return null;
    }

    // DISCIPLINAS


    public void cadastrarDisciplina(Disciplina disciplina) {
        if (disciplina == null) throw new IllegalArgumentException("Disciplina não pode ser nula.");
        if (buscarDisciplinaPorCodigo(disciplina.getCodigo()) != null)
            throw new IllegalStateException("Já existe disciplina com código: " + disciplina.getCodigo());
        disciplinas.add(disciplina);
    }

    public List<Disciplina> listarDisciplinas() {
        return Collections.unmodifiableList(disciplinas);
    }

    public Disciplina buscarDisciplinaPorId(int id) {
        for (Disciplina d : disciplinas) {
            if (d.getId() == id) return d;
        }
        return null;
    }

    public Disciplina buscarDisciplinaPorCodigo(String codigo) {
        for (Disciplina d : disciplinas) {
            if (d.getCodigo().equalsIgnoreCase(codigo)) return d;
        }
        return null;
    }


    // RELATÓRIOS

    /**
     * Retorna estatísticas gerais do sistema.
     */
    public String gerarResumo() {
        int aprovados = 0, reprovados = 0, recuperacao = 0, emAndamento = 0;

        for (Aluno a : alunos) {
            for (Matricula m : a.getMatriculas()) {
                switch (m.getSituacao()) {
                    case APROVADO:            aprovados++;    break;
                    case REPROVADO_NOTA:
                    case REPROVADO_FALTA:     reprovados++;   break;
                    case RECUPERACAO:         recuperacao++;  break;
                    case EM_ANDAMENTO:        emAndamento++;  break;
                }
            }
        }

        return String.format(
            "╔═══════════════════════════════════════╗%n" +
            "║         RESUMO DO SISTEMA             ║%n" +
            "╠═══════════════════════════════════════╣%n" +
            "║  Alunos cadastrados   : %-14d ║%n" +
            "║  Professores          : %-14d ║%n" +
            "║  Disciplinas          : %-14d ║%n" +
            "╠═══════════════════════════════════════╣%n" +
            "║  Matrículas Aprovadas : %-14d ║%n" +
            "║  Em Recuperação       : %-14d ║%n" +
            "║  Reprovadas           : %-14d ║%n" +
            "║  Em Andamento         : %-14d ║%n" +
            "╚═══════════════════════════════════════╝",
            alunos.size(), professores.size(), disciplinas.size(),
            aprovados, recuperacao, reprovados, emAndamento
        );
    }
}
