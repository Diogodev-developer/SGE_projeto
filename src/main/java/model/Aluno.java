package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Representa um Aluno. Herda de Pessoa.
 * Gerencia suas matrículas em disciplinas.
 */
public class Aluno extends Pessoa {

    private static int contadorMatricula = 100;

    private final String matricula;
    private int anoIngresso;
    private final List<Matricula> matriculas; // coleção de matrículas em disciplinas

    public Aluno(String nome, String cpf, String email, Endereco endereco, int anoIngresso) {
        super(nome, cpf, email, endereco);
        this.matricula = "ALU-" + (contadorMatricula++);
        setAnoIngresso(anoIngresso);
        this.matriculas = new ArrayList<>();
    }

    // ── Getters e Setters ────────────────────────────────────────────────────

    public String getMatricula() { return matricula; }

    public int getAnoIngresso() { return anoIngresso; }
    public void setAnoIngresso(int anoIngresso) {
        if (anoIngresso < 2000 || anoIngresso > 2100)
            throw new IllegalArgumentException("Ano de ingresso inválido.");
        this.anoIngresso = anoIngresso;
    }

    /** Retorna visão imutável das matrículas. */
    public List<Matricula> getMatriculas() {
        return Collections.unmodifiableList(matriculas);
    }

    // ── Operações de Matrícula ────────────────────────────────────────────────

    /**
     * Matricula o aluno em uma disciplina, impedindo duplicatas.
     */
    public void matricularEmDisciplina(Disciplina disciplina) {
        for (Matricula m : matriculas) {
            if (m.getDisciplina().getId() == disciplina.getId()) {
                throw new IllegalStateException(
                        "Aluno já está matriculado na disciplina: " + disciplina.getNome());
            }
        }
        matriculas.add(new Matricula(disciplina));
    }

    /**
     * Retorna a matrícula em uma disciplina específica pelo ID.
     */
    public Matricula getMatriculaPorDisciplinaId(int disciplinaId) {
        for (Matricula m : matriculas) {
            if (m.getDisciplina().getId() == disciplinaId) return m;
        }
        return null;
    }

    /**
     * Verifica se o aluno está matriculado em alguma disciplina.
     */
    public boolean temMatriculas() {
        return !matriculas.isEmpty();
    }

    @Override
    public String getTipo() { return "Aluno"; }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Matrícula: %s | Ingresso: %d",
                matricula, anoIngresso);
    }
}
