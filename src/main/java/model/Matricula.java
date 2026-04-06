package model;

/**
 * Representa a matrícula de um Aluno em uma Disciplina,
 * armazenando notas e frequência para cálculo da situação final.
 */
public class Matricula {

    /** Percentual mínimo de frequência para não reprovar por falta. */
    private static final double FREQUENCIA_MINIMA = 75.0;

    /** Nota mínima para aprovação. */
    private static final double NOTA_MINIMA_APROVACAO = 6.0;

    /** Nota mínima para ir à recuperação. */
    private static final double NOTA_MINIMA_RECUPERACAO = 4.0;

    public enum Situacao {
        APROVADO("Aprovado ✓"),
        REPROVADO_NOTA("Reprovado por Nota ✗"),
        REPROVADO_FALTA("Reprovado por Falta ✗"),
        RECUPERACAO("Em Recuperação ~"),
        EM_ANDAMENTO("Em Andamento...");

        private final String descricao;
        Situacao(String descricao) { this.descricao = descricao; }
        public String getDescricao() { return descricao; }
    }

    private final Disciplina disciplina;

    // Array fixo de 4 notas (bimestres)
    private final double[] notas;
    private int notasLancadas;

    private double frequencia; // percentual de 0 a 100

    public Matricula(Disciplina disciplina) {
        if (disciplina == null)
            throw new IllegalArgumentException("Disciplina não pode ser nula.");
        this.disciplina = disciplina;
        this.notas = new double[4];
        this.notasLancadas = 0;
        this.frequencia = 100.0;
    }

    // ── Getters ──────────────────────────────────────────────────────────────

    public Disciplina getDisciplina() { return disciplina; }
    public double[] getNotas() { return notas.clone(); }
    public int getNotasLancadas() { return notasLancadas; }
    public double getFrequencia() { return frequencia; }

    // ── Setters ──────────────────────────────────────────────────────────────

    /**
     * Lança a nota para o bimestre indicado (1 a 4).
     */
    public void lancarNota(int bimestre, double nota) {
        if (bimestre < 1 || bimestre > 4)
            throw new IllegalArgumentException("Bimestre deve ser entre 1 e 4.");
        if (nota < 0.0 || nota > 10.0)
            throw new IllegalArgumentException("Nota deve estar entre 0,0 e 10,0.");
        if (notas[bimestre - 1] == 0.0) notasLancadas++;
        notas[bimestre - 1] = nota;
    }

    public void setFrequencia(double frequencia) {
        if (frequencia < 0.0 || frequencia > 100.0)
            throw new IllegalArgumentException("Frequência deve estar entre 0% e 100%.");
        this.frequencia = frequencia;
    }

    // ── Lógica de Negócio ────────────────────────────────────────────────────

    /**
     * Calcula a média aritmética das notas lançadas.
     */
    public double calcularMedia() {
        if (notasLancadas == 0) return 0.0;
        double soma = 0.0;
        int lancadas = 0;
        for (double n : notas) {
            if (n > 0.0) { soma += n; lancadas++; }
        }
        return (lancadas > 0) ? soma / lancadas : 0.0;
    }

    /**
     * Determina a situação do aluno usando operadores lógicos e condicionais.
     */
    public Situacao getSituacao() {
        if (notasLancadas < 4) return Situacao.EM_ANDAMENTO;

        double media = calcularMedia();

        // Reprovado por falta (independente da nota)
        if (frequencia < FREQUENCIA_MINIMA) {
            return Situacao.REPROVADO_FALTA;
        }

        // Aprovado
        if (media >= NOTA_MINIMA_APROVACAO) {
            return Situacao.APROVADO;
        }

        // Recuperação
        if (media >= NOTA_MINIMA_RECUPERACAO && media < NOTA_MINIMA_APROVACAO) {
            return Situacao.RECUPERACAO;
        }

        // Reprovado por nota
        return Situacao.REPROVADO_NOTA;
    }

    @Override
    public String toString() {
        double media = calcularMedia();
        return String.format("  Disciplina: %-25s | Notas: [%.1f, %.1f, %.1f, %.1f] | Média: %.2f | Freq: %.1f%% | Situação: %s",
                disciplina.getNome(),
                notas[0], notas[1], notas[2], notas[3],
                media, frequencia,
                getSituacao().getDescricao());
    }
}
