package model;

/**
 * Classe abstrata que representa uma Pessoa no sistema.
 * Serve como base para Aluno e Professor (Herança / Abstração).
 */
public abstract class Pessoa {

    private String nome;
    private String cpf;
    private String email;
    private Endereco endereco;

    public Pessoa(String nome, String cpf, String email, Endereco endereco) {
        setNome(nome);
        setCpf(cpf);
        setEmail(email);
        this.endereco = endereco;
    }

    // ── Getters e Setters com validação ──────────────────────────────────────

    public String getNome() { return nome; }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio.");
        }
        this.nome = nome.trim();
    }

    public String getCpf() { return cpf; }

    public void setCpf(String cpf) {
        if (!validarCpfFormato(cpf)) {
            throw new IllegalArgumentException("CPF inválido. Use o formato: 000.000.000-00");
        }
        this.cpf = cpf;
    }

    public String getEmail() { return email; }

    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("E-mail inválido.");
        }
        this.email = email.trim().toLowerCase();
    }

    public Endereco getEndereco() { return endereco; }
    public void setEndereco(Endereco endereco) { this.endereco = endereco; }

    // ── Método abstrato: cada subclasse define seu tipo ───────────────────────

    public abstract String getTipo();

    // ── Utilitários ──────────────────────────────────────────────────────────

    /**
     * Valida se o CPF possui o formato XXX.XXX.XXX-XX (apenas formato, não dígito verificador).
     */
    private boolean validarCpfFormato(String cpf) {
        if (cpf == null) return false;
        return cpf.matches("\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}");
    }

    @Override
    public String toString() {
        return String.format("[%s] %s | CPF: %s | E-mail: %s", getTipo(), nome, cpf, email);
    }
}
