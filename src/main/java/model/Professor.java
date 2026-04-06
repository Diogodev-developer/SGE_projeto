package model;

/**
 * Representa um Professor. Herda de Pessoa.
 */
public class Professor extends Pessoa {

    private static int contadorMatricula = 1000;

    private final String matricula;
    private String especialidade;
    private double salario;

    public Professor(String nome, String cpf, String email, Endereco endereco,
                     String especialidade, double salario) {
        super(nome, cpf, email, endereco);
        this.matricula = "PROF-" + (contadorMatricula++);
        setEspecialidade(especialidade);
        setSalario(salario);
    }

    // ── Getters e Setters ────────────────────────────────────────────────────

    public String getMatricula() { return matricula; }

    public String getEspecialidade() { return especialidade; }
    public void setEspecialidade(String especialidade) {
        if (especialidade == null || especialidade.trim().isEmpty())
            throw new IllegalArgumentException("Especialidade não pode ser vazia.");
        this.especialidade = especialidade.trim();
    }

    public double getSalario() { return salario; }
    public void setSalario(double salario) {
        if (salario < 0)
            throw new IllegalArgumentException("Salário não pode ser negativo.");
        this.salario = salario;
    }

    @Override
    public String getTipo() { return "Professor"; }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Matrícula: %s | Especialidade: %s",
                matricula, especialidade);
    }
}
