import service.SistemaEscolar;
import model.*;
import ui.Menu;

public class Main {

    public static void main(String[] args) {
        SistemaEscolar sistema = SistemaEscolar.getInstancia();
        popularDadosExemplo(sistema);
        new Menu().iniciar();
    }


    private static void popularDadosExemplo(SistemaEscolar sistema) {
        try {
            // Endereços
            Endereco end1 = new Endereco("Rua das Flores", "123", "Centro",
                    "São Paulo", "SP", "01000-000");
            Endereco end2 = new Endereco("Av. Paulista", "1000", "Bela Vista",
                    "São Paulo", "SP", "01310-100");
            Endereco end3 = new Endereco("Rua XV de Novembro", "45", "Centro",
                    "Curitiba", "PR", "80020-310");

            // Professores
            Professor prof1 = new Professor("Ana Paula Souza", "123.456.789-00",
                    "ana.souza@escola.edu", end1, "Matemática", 5500.00);
            Professor prof2 = new Professor("Carlos Mendes", "987.654.321-00",
                    "carlos.mendes@escola.edu", end2, "Programação", 6000.00);
            sistema.cadastrarProfessor(prof1);
            sistema.cadastrarProfessor(prof2);

            // Disciplinas
            Disciplina mat    = new Disciplina("Matemática",          "MAT101", 80,  prof1);
            Disciplina prog   = new Disciplina("Lógica de Programação","PRG101", 60,  prof2);
            Disciplina port   = new Disciplina("Língua Portuguesa",   "POR101", 80,  null);
            sistema.cadastrarDisciplina(mat);
            sistema.cadastrarDisciplina(prog);
            sistema.cadastrarDisciplina(port);

            // Alunos
            Aluno a1 = new Aluno("João Silva",    "111.222.333-44", "joao@email.com",  end3, 2024);
            Aluno a2 = new Aluno("Maria Oliveira","555.666.777-88", "maria@email.com", end1, 2024);
            Aluno a3 = new Aluno("Pedro Costa",  "999.000.111-22", "pedro@email.com", end2, 2023);
            sistema.cadastrarAluno(a1);
            sistema.cadastrarAluno(a2);
            sistema.cadastrarAluno(a3);

            // Matrículas em disciplinas
            a1.matricularEmDisciplina(mat);
            a1.matricularEmDisciplina(prog);
            a2.matricularEmDisciplina(mat);
            a2.matricularEmDisciplina(port);
            a3.matricularEmDisciplina(prog);
            a3.matricularEmDisciplina(mat);

            // Notas - João (aprovado em prog, reprovado por nota em mat)
            Matricula m1 = a1.getMatriculaPorDisciplinaId(mat.getId());
            m1.lancarNota(1, 4.0); m1.lancarNota(2, 3.5);
            m1.lancarNota(3, 4.5); m1.lancarNota(4, 3.0);
            m1.setFrequencia(90.0);

            Matricula m2 = a1.getMatriculaPorDisciplinaId(prog.getId());
            m2.lancarNota(1, 8.0); m2.lancarNota(2, 7.5);
            m2.lancarNota(3, 9.0); m2.lancarNota(4, 8.5);
            m2.setFrequencia(95.0);

            // Notas - Maria (reprovada por falta em mat)
            Matricula m3 = a2.getMatriculaPorDisciplinaId(mat.getId());
            m3.lancarNota(1, 8.0); m3.lancarNota(2, 7.0);
            m3.lancarNota(3, 9.0); m3.lancarNota(4, 8.0);
            m3.setFrequencia(60.0); // abaixo dos 75%

            // Notas - Pedro (em recuperação)
            Matricula m4 = a3.getMatriculaPorDisciplinaId(prog.getId());
            m4.lancarNota(1, 5.0); m4.lancarNota(2, 4.5);
            m4.lancarNota(3, 5.5); m4.lancarNota(4, 4.0);
            m4.setFrequencia(80.0);

        } catch (Exception e) {
            System.out.println("Aviso: erro ao carregar dados de exemplo: " + e.getMessage());
        }
    }
}
