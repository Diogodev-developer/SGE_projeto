package ui;

import model.*;
import service.SistemaEscolar;

import java.util.List;


public class Menu {

    private final SistemaEscolar sistema = SistemaEscolar.getInstancia();


    public void iniciar() {
        cabecalho();
        int opcao;
        do {
            exibirMenuPrincipal();
            opcao = Console.lerInteiro("  Opção: ", 0, 5);
            Console.limparTela();

            switch (opcao) {
                case 1: menuAlunos();       break;
                case 2: menuProfessores();  break;
                case 3: menuDisciplinas();  break;
                case 4: menuNotas();        break;
                case 5: exibirResumo();     break;
                case 0: System.out.println("  Encerrando sistema. Até logo!\n"); break;
            }
        } while (opcao != 0);
    }

    private void exibirMenuPrincipal() {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║     SISTEMA DE GESTÃO ESCOLAR - SGE      ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.println("║  1. Gerenciar Alunos                     ║");
        System.out.println("║  2. Gerenciar Professores                ║");
        System.out.println("║  3. Gerenciar Disciplinas                ║");
        System.out.println("║  4. Lançar Notas e Frequência            ║");
        System.out.println("║  5. Resumo Geral                         ║");
        System.out.println("║  0. Sair                                 ║");
        System.out.println("╚══════════════════════════════════════════╝");
    }

    // MENU ALUNOS

    private void menuAlunos() {
        int opcao;
        do {
            System.out.println("┌─────────────────────────────┐");
            System.out.println("│        MENU ALUNOS          │");
            System.out.println("├─────────────────────────────┤");
            System.out.println("│  1. Cadastrar Aluno         │");
            System.out.println("│  2. Listar Alunos           │");
            System.out.println("│  3. Buscar por Matrícula    │");
            System.out.println("│  4. Matricular em Disciplina│");
            System.out.println("│  5. Boletim do Aluno        │");
            System.out.println("│  6. Remover Aluno           │");
            System.out.println("│  0. Voltar                  │");
            System.out.println("└─────────────────────────────┘");
            opcao = Console.lerInteiro("  Opção: ", 0, 6);
            Console.limparTela();

            switch (opcao) {
                case 1: cadastrarAluno();          break;
                case 2: listarAlunos();            break;
                case 3: buscarAluno();             break;
                case 4: matricularAluno();         break;
                case 5: exibirBoletim();           break;
                case 6: removerAluno();            break;
            }
        } while (opcao != 0);
    }

    private void cadastrarAluno() {
        System.out.println("\n  ── CADASTRO DE ALUNO ──────────────────");
        try {
            String nome     = Console.lerString("  Nome completo : ");
            String cpf      = Console.lerCpf(   "  CPF           : ");
            String email    = Console.lerEmail(  "  E-mail        : ");
            int anoIngresso = Console.lerInteiro("  Ano de ingresso (ex: 2024): ", 2000, 2100);

            System.out.println("\n  ── Endereço ──");
            Endereco end = lerEndereco();

            Aluno aluno = new Aluno(nome, cpf, email, end, anoIngresso);
            sistema.cadastrarAluno(aluno);

            System.out.println("\n  ✔  Aluno cadastrado! Matrícula: " + aluno.getMatricula());
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("\n  ✖  Erro: " + e.getMessage());
        }
        Console.pausar();
    }

    private void listarAlunos() {
        List<Aluno> alunos = sistema.listarAlunos();
        System.out.println("\n  ── LISTA DE ALUNOS (" + alunos.size() + ") ──────────────");
        if (alunos.isEmpty()) {
            System.out.println("  Nenhum aluno cadastrado.");
        } else {
            for (Aluno a : alunos) {
                System.out.println("  " + a);
            }
        }
        Console.pausar();
    }

    private void buscarAluno() {
        System.out.println("\n  ── BUSCAR ALUNO ───────────────────────");
        String matricula = Console.lerString("  Matrícula (ex: ALU-100): ");
        Aluno aluno = sistema.buscarAlunoPorMatricula(matricula);
        if (aluno == null) {
            System.out.println("  ✖  Aluno não encontrado.");
        } else {
            System.out.println("\n  " + aluno);
            if (aluno.getEndereco() != null)
                System.out.println("  Endereço: " + aluno.getEndereco());
        }
        Console.pausar();
    }

    private void matricularAluno() {
        System.out.println("\n  ── MATRICULAR ALUNO EM DISCIPLINA ─────");
        Aluno aluno = selecionarAluno();
        if (aluno == null) return;

        Disciplina disc = selecionarDisciplina();
        if (disc == null) return;

        try {
            aluno.matricularEmDisciplina(disc);
            System.out.println("  ✔  Matrícula realizada com sucesso!");
        } catch (IllegalStateException e) {
            System.out.println("  ✖  " + e.getMessage());
        }
        Console.pausar();
    }

    private void exibirBoletim() {
        System.out.println("\n  ── BOLETIM DO ALUNO ───────────────────");
        Aluno aluno = selecionarAluno();
        if (aluno == null) return;

        System.out.println("\n  Aluno : " + aluno.getNome());
        System.out.println("  Matr. : " + aluno.getMatricula());
        System.out.println("  ─────────────────────────────────────────────────────────────────");

        if (!aluno.temMatriculas()) {
            System.out.println("  Aluno não possui matrículas em disciplinas.");
        } else {
            for (Matricula m : aluno.getMatriculas()) {
                System.out.println(m);
            }
        }
        Console.pausar();
    }

    private void removerAluno() {
        System.out.println("\n  ── REMOVER ALUNO ──────────────────────");
        String matricula = Console.lerString("  Matrícula do aluno: ");
        boolean removido = sistema.removerAluno(matricula);
        System.out.println(removido ? "  ✔  Aluno removido." : "  ✖  Aluno não encontrado.");
        Console.pausar();
    }

    // MENU PROFESSORES

    private void menuProfessores() {
        int opcao;
        do {
            System.out.println("┌──────────────────────────────┐");
            System.out.println("│      MENU PROFESSORES        │");
            System.out.println("├──────────────────────────────┤");
            System.out.println("│  1. Cadastrar Professor      │");
            System.out.println("│  2. Listar Professores       │");
            System.out.println("│  0. Voltar                   │");
            System.out.println("└──────────────────────────────┘");
            opcao = Console.lerInteiro("  Opção: ", 0, 2);
            Console.limparTela();

            switch (opcao) {
                case 1: cadastrarProfessor(); break;
                case 2: listarProfessores();  break;
            }
        } while (opcao != 0);
    }

    private void cadastrarProfessor() {
        System.out.println("\n  ── CADASTRO DE PROFESSOR ──────────────");
        try {
            String nome          = Console.lerString( "  Nome completo   : ");
            String cpf           = Console.lerCpf(    "  CPF             : ");
            String email         = Console.lerEmail(  "  E-mail          : ");
            String especialidade = Console.lerString( "  Especialidade   : ");
            double salario       = Console.lerDouble( "  Salário (R$)    : ", 0, 100000);

            System.out.println("\n  ── Endereço ──");
            Endereco end = lerEndereco();

            Professor prof = new Professor(nome, cpf, email, end, especialidade, salario);
            sistema.cadastrarProfessor(prof);

            System.out.println("\n  ✔  Professor cadastrado! Matrícula: " + prof.getMatricula());
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("\n  ✖  Erro: " + e.getMessage());
        }
        Console.pausar();
    }

    private void listarProfessores() {
        List<Professor> profs = sistema.listarProfessores();
        System.out.println("\n  ── LISTA DE PROFESSORES (" + profs.size() + ") ───────────");
        if (profs.isEmpty()) {
            System.out.println("  Nenhum professor cadastrado.");
        } else {
            for (Professor p : profs) {
                System.out.println("  " + p);
            }
        }
        Console.pausar();
    }


    // MENU DISCIPLINAS


    private void menuDisciplinas() {
        int opcao;
        do {
            System.out.println("┌──────────────────────────────┐");
            System.out.println("│      MENU DISCIPLINAS        │");
            System.out.println("├──────────────────────────────┤");
            System.out.println("│  1. Cadastrar Disciplina     │");
            System.out.println("│  2. Listar Disciplinas       │");
            System.out.println("│  0. Voltar                   │");
            System.out.println("└──────────────────────────────┘");
            opcao = Console.lerInteiro("  Opção: ", 0, 2);
            Console.limparTela();

            switch (opcao) {
                case 1: cadastrarDisciplina(); break;
                case 2: listarDisciplinas();   break;
            }
        } while (opcao != 0);
    }

    private void cadastrarDisciplina() {
        System.out.println("\n  ── CADASTRO DE DISCIPLINA ─────────────");
        try {
            String nome        = Console.lerString( "  Nome            : ");
            String codigo      = Console.lerString( "  Código (ex: MAT101): ");
            int cargaHoraria   = Console.lerInteiro("  Carga Horária (h): ", 1, 400);

            Professor prof = null;
            if (!sistema.listarProfessores().isEmpty()) {
                System.out.println("  Deseja vincular um professor? (1=Sim / 0=Não)");
                int vincular = Console.lerInteiro("  Opção: ", 0, 1);
                if (vincular == 1) {
                    listarProfessoresResumido();
                    String mat = Console.lerString("  Matrícula do professor: ");
                    prof = sistema.buscarProfessorPorMatricula(mat);
                    if (prof == null) System.out.println("  ⚠  Professor não encontrado. Disciplina sem professor.");
                }
            }

            Disciplina disc = new Disciplina(nome, codigo, cargaHoraria, prof);
            sistema.cadastrarDisciplina(disc);
            System.out.println("\n  ✔  Disciplina cadastrada! ID: " + disc.getId());
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("\n  ✖  Erro: " + e.getMessage());
        }
        Console.pausar();
    }

    private void listarDisciplinas() {
        List<Disciplina> discs = sistema.listarDisciplinas();
        System.out.println("\n  ── LISTA DE DISCIPLINAS (" + discs.size() + ") ──────────");
        if (discs.isEmpty()) {
            System.out.println("  Nenhuma disciplina cadastrada.");
        } else {
            for (Disciplina d : discs) {
                System.out.println("  " + d);
            }
        }
        Console.pausar();
    }

    // MENU NOTAS

    private void menuNotas() {
        int opcao;
        do {
            System.out.println("┌──────────────────────────────────┐");
            System.out.println("│   LANÇAMENTO DE NOTAS            │");
            System.out.println("├──────────────────────────────────┤");
            System.out.println("│  1. Lançar Nota Bimestral        │");
            System.out.println("│  2. Lançar Frequência            │");
            System.out.println("│  3. Consultar Situação do Aluno  │");
            System.out.println("│  0. Voltar                       │");
            System.out.println("└──────────────────────────────────┘");
            opcao = Console.lerInteiro("  Opção: ", 0, 3);
            Console.limparTela();

            switch (opcao) {
                case 1: lancarNota();       break;
                case 2: lancarFrequencia(); break;
                case 3: exibirBoletim();    break;
            }
        } while (opcao != 0);
    }

    private void lancarNota() {
        System.out.println("\n  ── LANÇAR NOTA ────────────────────────");
        Aluno aluno = selecionarAluno();
        if (aluno == null) return;

        if (!aluno.temMatriculas()) {
            System.out.println("  ✖  Aluno não possui matrículas em disciplinas.");
            Console.pausar(); return;
        }

        exibirMatriculasDoAluno(aluno);
        int discId = Console.lerInteiro("  ID da disciplina: ", 1, Integer.MAX_VALUE);
        Matricula matricula = aluno.getMatriculaPorDisciplinaId(discId);

        if (matricula == null) {
            System.out.println("  ✖  Matrícula não encontrada para essa disciplina.");
            Console.pausar(); return;
        }

        int bimestre = Console.lerInteiro("  Bimestre (1 a 4): ", 1, 4);
        double nota  = Console.lerDouble( "  Nota (0,0 a 10,0): ", 0.0, 10.0);

        try {
            matricula.lancarNota(bimestre, nota);
            System.out.printf("  ✔  Nota %.1f lançada no %dº bimestre.%n", nota, bimestre);
        } catch (IllegalArgumentException e) {
            System.out.println("  ✖  " + e.getMessage());
        }
        Console.pausar();
    }

    private void lancarFrequencia() {
        System.out.println("\n  ── LANÇAR FREQUÊNCIA ──────────────────");
        Aluno aluno = selecionarAluno();
        if (aluno == null) return;

        if (!aluno.temMatriculas()) {
            System.out.println("  ✖  Aluno não possui matrículas.");
            Console.pausar(); return;
        }

        exibirMatriculasDoAluno(aluno);
        int discId = Console.lerInteiro("  ID da disciplina: ", 1, Integer.MAX_VALUE);
        Matricula matricula = aluno.getMatriculaPorDisciplinaId(discId);

        if (matricula == null) {
            System.out.println("  ✖  Matrícula não encontrada.");
            Console.pausar(); return;
        }

        double freq = Console.lerDouble("  Frequência (0 a 100%): ", 0.0, 100.0);
        try {
            matricula.setFrequencia(freq);
            System.out.printf("  ✔  Frequência de %.1f%% registrada.%n", freq);
        } catch (IllegalArgumentException e) {
            System.out.println("  ✖  " + e.getMessage());
        }
        Console.pausar();
    }

    // RESUMO GERAL

    private void exibirResumo() {
        System.out.println(sistema.gerarResumo());
        Console.pausar();
    }

    // HELPERS

    private Endereco lerEndereco() {
        try {
            String logradouro = Console.lerString("  Logradouro : ");
            String numero     = Console.lerString("  Número     : ");
            String bairro     = Console.lerString("  Bairro     : ");
            String cidade     = Console.lerString("  Cidade     : ");
            String uf         = Console.lerString("  UF (2 letras): ");
            String cep        = Console.lerCep(   "  CEP         : ");
            return new Endereco(logradouro, numero, bairro, cidade, uf, cep);
        } catch (IllegalArgumentException e) {
            System.out.println("  ⚠  Endereço inválido: " + e.getMessage() + ". Usando endereço padrão.");
            return new Endereco("Não informado", "S/N", "Não informado", "Não informado", "XX", "00000-000");
        }
    }

    private Aluno selecionarAluno() {
        if (sistema.listarAlunos().isEmpty()) {
            System.out.println("  ✖  Nenhum aluno cadastrado.");
            Console.pausar(); return null;
        }
        System.out.println("\n  Alunos disponíveis:");
        for (Aluno a : sistema.listarAlunos()) {
            System.out.printf("  %-10s | %s%n", a.getMatricula(), a.getNome());
        }
        String mat = Console.lerString("  Matrícula do aluno: ");
        Aluno aluno = sistema.buscarAlunoPorMatricula(mat);
        if (aluno == null) {
            System.out.println("  ✖  Aluno não encontrado.");
            Console.pausar(); return null;
        }
        return aluno;
    }

    private Disciplina selecionarDisciplina() {
        if (sistema.listarDisciplinas().isEmpty()) {
            System.out.println("  ✖  Nenhuma disciplina cadastrada.");
            Console.pausar(); return null;
        }
        System.out.println("\n  Disciplinas disponíveis:");
        for (Disciplina d : sistema.listarDisciplinas()) {
            System.out.printf("  [ID:%d] %s (%s)%n", d.getId(), d.getNome(), d.getCodigo());
        }
        int id = Console.lerInteiro("  ID da disciplina: ", 1, Integer.MAX_VALUE);
        Disciplina disc = sistema.buscarDisciplinaPorId(id);
        if (disc == null) {
            System.out.println("  ✖  Disciplina não encontrada.");
            Console.pausar(); return null;
        }
        return disc;
    }

    private void exibirMatriculasDoAluno(Aluno aluno) {
        System.out.println("  Disciplinas matriculadas:");
        for (Matricula m : aluno.getMatriculas()) {
            System.out.printf("  [ID:%d] %s%n",
                    m.getDisciplina().getId(), m.getDisciplina().getNome());
        }
    }

    private void listarProfessoresResumido() {
        for (Professor p : sistema.listarProfessores()) {
            System.out.printf("  %-10s | %s%n", p.getMatricula(), p.getNome());
        }
    }

    private void cabecalho() {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║   Sistema de Gestão Escolar  v1.0        ║");
        System.out.println("║   TCC - Módulo I                         ║");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.println();
    }
}
