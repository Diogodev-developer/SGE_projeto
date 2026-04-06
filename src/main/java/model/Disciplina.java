package model;

/**
 * Representa uma disciplina oferecida pela escola.
 */
public class Disciplina {

    private static int contadorId = 1;

    private final int id;
    private String nome;
    private String codigo;
    private int cargaHoraria;   // em horas
    private Professor professor;

    public Disciplina(String nome, String codigo, int cargaHoraria, Professor professor) {
        this.id = contadorId++;
        setNome(nome);
        setCodigo(codigo);
        setCargaHoraria(cargaHoraria);
        this.professor = professor;
    }

    // ── Getters e Setters ────────────────────────────────────────────────────

    public int getId() { return id; }

    public String getNome() { return nome; }
    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty())
            throw new IllegalArgumentException("Nome da disciplina não pode ser vazio.");
        this.nome = nome.trim();
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty())
            throw new IllegalArgumentException("Código da disciplina não pode ser vazio.");
        this.codigo = codigo.trim().toUpperCase();
    }

    public int getCargaHoraria() { return cargaHoraria; }
    public void setCargaHoraria(int cargaHoraria) {
        if (cargaHoraria <= 0)
            throw new IllegalArgumentException("Carga horária deve ser positiva.");
        this.cargaHoraria = cargaHoraria;
    }

    public Professor getProfessor() { return professor; }
    public void setProfessor(Professor professor) { this.professor = professor; }

    @Override
    public String toString() {
        String profNome = (professor != null) ? professor.getNome() : "Sem professor";
        return String.format("[ID:%d] %s (%s) | %dh | Prof: %s",
                id, nome, codigo, cargaHoraria, profNome);
    }
}
