//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

public class Main {
    private static ArrayList<Aluno> listaAlunos = new ArrayList();
    private static ArrayList<Turma> listaTurmas = new ArrayList();

    public static void main(String[] args) {
        menuPrincipal();
    }

    public static void menuPrincipal() {
        System.out.println("\n==== Secretaria ====");
        System.out.println("1 - Alunos");
        System.out.println("2 - Turmas");
        System.out.println("3 - Sair");
        switch (Leitura.dados("Digite a opção desejada: ")) {
            case "1":
                menuAlunos();
                break;
            case "2":
                menuTurmas();
                break;
            case "3":
                System.out.println("Até breve...");
                System.exit(0);
                break;
            default:
                System.out.println("Opção inválida! Tente novamente");
                menuPrincipal();
        }

    }

    private static void menuTurmas() {
        System.out.println("\n==== Turmas ====");
        System.out.println("1 - Listar Turmas");
        System.out.println("2 - Cadastrar Turma");
        System.out.println("3 - Atualizar Turma");
        System.out.println("4 - Excluir Turma");
        System.out.println("5 - Voltar ao menu principal");
        switch (Leitura.dados("Digite a opção desejada: ")) {
            case "1":
                listarTurmas();
                menuTurmas();
                break;
            case "2":
                cadastrarTurma();
                menuTurmas();
                break;
            case "3":
                atualizarTurma();
                menuTurmas();
                break;
            case "4":
                excluirTurma();
                menuTurmas();
                break;
            case "5":
                menuPrincipal();
                break;
            default:
                System.out.println("Opção inválida! Tente novamente");
                menuTurmas();
        }

    }

    private static void menuAlunos() {
        System.out.println("\n==== Alunos ====");
        System.out.println("1 - Listar Alunos");
        System.out.println("2 - Cadastrar Aluno");
        System.out.println("3 - Atualizar Aluno");
        System.out.println("4 - Excluir Aluno");
        System.out.println("5 - Voltar ao menu principal");
        switch (Leitura.dados("Digite a opção desejada: ")) {
            case "1":
                listarAlunos();
                menuAlunos();
                break;
            case "2":
                cadastrarAluno();
                break;
            case "3":
                atualizarAluno();
                break;
            case "4":
                excluirAluno();
                break;
            case "5":
                menuPrincipal();
                break;
            default:
                System.out.println("Opção inválida! Tente novamente");
                menuAlunos();
        }

    }

    private static void excluirTurma() {
        if (isVazio(listaTurmas)) {
            System.out.println("Não há turmas cadastradas");
        } else {
            listarTurmasIndiceSigla();
            int idExcluir = validaIdTurma();
            if (confirmaExclusao()) {
                ((Turma)listaTurmas.get(idExcluir)).setAtivo(false);
                System.out.println("Turma excluída com sucesso!");
            }

        }
    }

    private static boolean isVazio(ArrayList<Turma> listaTurmas) {
        if (listaTurmas.isEmpty()) {
            return true;
        } else {
            for(Turma turma : listaTurmas) {
                if (turma.isAtivo()) {
                    return false;
                }
            }

            return true;
        }
    }

    private static boolean confirmaExclusao() {
        while(true) {
            switch (Leitura.dados("Você tem certeza? (S/N): ").toUpperCase()) {
                case "S":
                    return true;
                case "N":
                    return false;
                default:
                    System.out.println("Opção inválida, digite S para sim ou N para não!");
            }
        }
    }

    private static int validarItemLista(String opcao) {
        if (opcao.isBlank()) {
            return -1;
        } else {
            int opcaoNumero = -1;

            try {
                opcaoNumero = Integer.parseInt(opcao);
            } catch (NumberFormatException var3) {
                return -1;
            }

            int indiceLista = opcaoNumero - 1;
            return indiceLista >= 0 && listaTurmas.size() > indiceLista ? indiceLista : -1;
        }
    }

    private static void atualizarTurma() {
        if (isVazio(listaTurmas)) {
            System.out.println("Não há turmas cadastradas");
        } else {
            listarTurmasIndiceSigla();
            int idAtualizar = validaIdTurma();
            System.out.printf("O período atual é: %s", ((Turma)listaTurmas.get(idAtualizar)).getPeriodo());
            atualizarParcial("período", idAtualizar);
            System.out.printf("O curso atual é: %s", ((Turma)listaTurmas.get(idAtualizar)).getCurso());
            atualizarParcial("curso", idAtualizar);
            System.out.printf("A sigla atual é: %s", ((Turma)listaTurmas.get(idAtualizar)).getSigla());
            atualizarParcial("sigla", idAtualizar);
        }
    }

    private static void listarTurmasIndiceSigla() {
        System.out.println("\nLista das Turmas:");

        for(int i = 0; i < listaTurmas.size(); ++i) {
            if (((Turma)listaTurmas.get(i)).isAtivo()) {
                System.out.printf("\n%d - %s", i + 1, ((Turma)listaTurmas.get(i)).getSigla());
            }
        }

    }

    private static int validaIdTurma() {
        String opcao = Leitura.dados("\nDigite o número da turma desejada: ");
        int opcaoValida = -1;
        int opcaoUsuario = -1;

        while(opcaoValida == -1) {
            opcaoUsuario = validarItemLista(opcao);
            if (opcaoUsuario == -1) {
                System.out.println("Opção inválida! Digite novamente: ");
                opcao = Leitura.dados("Digite o número da turma desejada: ");
            } else {
                opcaoValida = opcaoUsuario;
            }
        }

        return opcaoValida;
    }

    private static void atualizarParcial(String atributo, int idAtualizar) {
        boolean rodarNovamente = true;

        while(rodarNovamente) {
            switch (Leitura.dados("\nDeseja modificar " + atributo + " ? (S/N): ").toUpperCase()) {
                case "S":
                    switch (atributo) {
                        case "período":
                            Periodo periodo = validarPeriodo();
                            ((Turma)listaTurmas.get(idAtualizar)).setPeriodo(periodo);
                            break;
                        case "curso":
                            String curso = validarCurso();
                            ((Turma)listaTurmas.get(idAtualizar)).setCurso(curso);
                            break;
                        case "sigla":
                            String sigla = validarSigla();
                            ((Turma)listaTurmas.get(idAtualizar)).setSigla(sigla);
                    }

                    System.out.println(atributo + " atualizado com sucesso!");
                    rodarNovamente = false;
                    break;
                case "N":
                    rodarNovamente = false;
                    break;
                default:
                    System.out.println("Opção inválida! Escolha S para SIM ou N para NÃO");
            }
        }

    }

    private static String validarSigla() {
        String sigla;
        for(sigla = Leitura.dados("Digite a sigla: "); !validarSigla(sigla); sigla = Leitura.dados("Digite a sigla: ")) {
            System.out.println("Sigla inválida! Precisa conter texto e não pode ser repetida");
        }

        return sigla;
    }

    private static void atualizarPeriodo(int idAtualizar) {
        boolean rodarNovamente = true;

        while(rodarNovamente) {
            switch (Leitura.dados("\nDeseja modificar o período? (S/N): ").toUpperCase()) {
                case "S":
                    Periodo periodo = validarPeriodo();
                    ((Turma)listaTurmas.get(idAtualizar)).setPeriodo(periodo);
                    System.out.println("Período atualizado com sucesso para " + String.valueOf(periodo));
                    rodarNovamente = false;
                    break;
                case "N":
                    rodarNovamente = false;
                    break;
                default:
                    System.out.println("Opção inválida! Escolha S para SIM ou N para NÃO");
            }
        }

    }

    private static void cadastrarTurma() {
        Periodo periodo = validarPeriodo();
        String curso = validarCurso();
        String sigla = validarSigla();
        Turma turma = new Turma(curso, sigla, periodo);
        listaTurmas.add(turma);
    }

    private static Periodo validarPeriodo() {
        switch (Leitura.dados("Digite o número do período escolhido:\n1 - Matutino\n2 - Vespertino\n3 - Noturno\n4 - Integral")) {
            case "1":
                return Periodo.MATUTINO;
            case "2":
                return Periodo.VESPERTINO;
            case "3":
                return Periodo.NOTURNO;
            case "4":
                return Periodo.INTEGRAL;
            default:
                System.out.println("Opção inválida, digite novamente");
                return validarPeriodo();
        }
    }

    private static String validarCurso() {
        String curso;
        for(curso = Leitura.dados("Digite o curso: "); !isCharacter(curso); curso = Leitura.dados("Digite o curso: ")) {
            System.out.println("Nome de curso inválido! Não use números ou caracteres especiais, por favor");
        }

        return curso;
    }

    private static boolean validarSigla(String sigla) {
        if (sigla.isBlank()) {
            return false;
        } else {
            for(Turma turma : listaTurmas) {
                if (turma.getSigla().equals(sigla)) {
                    return false;
                }
            }

            return true;
        }
    }

    private static boolean isCharacter(String texto) {
        String textoSemNumeros = texto.replaceAll("\\d", "");
        return !texto.isBlank() && texto.equals(textoSemNumeros);
    }

    private static void listarTurmas() {
        if (isVazio(listaTurmas)) {
            System.out.println("Não há turmas cadastradas");
        } else {
            for(Turma t : listaTurmas) {
                if (t.isAtivo()) {
                    System.out.println(t);
                }
            }

        }
    }

    private static void cadastrarAluno() {
        String nome = validarAluno();
        LocalDate dataNascimentoAluno = dataNascimentoValida();
        int idTurma = turmaDoAluno();
        Aluno aluno = new Aluno(nome, dataNascimentoAluno, (Turma)listaTurmas.get(idTurma), true);
        listaAlunos.add(aluno);
        menuAlunos();
    }

    private static String validarAluno() {
        if (isVazio(listaTurmas)) {
            System.out.println("Não há Turmas cadastrados ... Primeiro faça o cadastro da turma e depois o do aluno");
            menuAlunos();
        }

        String nomeDoAluno;
        for(nomeDoAluno = Leitura.dados("Digite o nome do Aluno :"); !somenteLetras(nomeDoAluno); nomeDoAluno = Leitura.dados("Digite o nome do Aluno , Novamente : :")) {
            System.out.println("Nome inválido , coloque somente letras no nome  ");
        }

        return nomeDoAluno;
    }

    private static LocalDate dataNascimentoValida() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        int idadeMinima = 14;
        int idadeMaxima = 130;
        LocalDate dataAtual = LocalDate.now();
        LocalDate dataMinima = dataAtual.minusYears((long)idadeMaxima);
        LocalDate dataMaxima = dataAtual.minusYears((long)idadeMinima);

        while(true) {
            String dataNascimentoAlunoValida = Leitura.dados("Escreva a data de nascimento do aluno: \nDigite no Formato (dd/MM/yyyy)");

            try {
                LocalDate data = LocalDate.parse(dataNascimentoAlunoValida, formato);
                if (!data.isBefore(dataMinima) && !data.isAfter(dataMaxima)) {
                    return data;
                }

                System.out.println("Data inválida! O aluno deve ter entre " + idadeMinima + " e " + idadeMaxima + " anos.");
            } catch (DateTimeParseException var8) {
                System.out.println("Formato inválido! Use dd/MM/yyyy, por exemplo: 12/02/1998");
            }
        }
    }

    private static int turmaDoAluno() {
        while(true) {
            System.out.println("\nQual a turma que o aluno pertence?");

            for(int i = 0; i < listaTurmas.size(); ++i) {
                if (((Turma)listaTurmas.get(i)).isAtivo()) {
                    System.out.printf("%d - %s\n", i + 1, listaTurmas.get(i));
                }
            }

            String opcao = Leitura.dados("Digite o número da turma: ");

            try {
                int numero = Integer.parseInt(opcao);
                if (numero >= 1 && numero <= listaTurmas.size() && ((Turma)listaTurmas.get(numero - 1)).isAtivo()) {
                    System.out.println("Aluno Criado com sucesso");
                    return numero - 1;
                }

                System.out.println("Número inválido! Digite um número correspondente a uma turma ativa.");
            } catch (NumberFormatException var2) {
                System.out.println("Opção inválida! Digite apenas números.");
            }
        }
    }

    public static boolean somenteLetras(String nomeDoAluno) {
        return nomeDoAluno.matches("[A-Za-zÀ-ÿ]+( [A-Za-zÀ-ÿ]+)*");
    }

    private static void listarAlunos() {
        if (isAlunoVazio(listaAlunos)) {
            System.out.println("Não Há Alunos Cadastrados");
        } else {
            for(Aluno a : listaAlunos) {
                if (a.isAlunoAtivo()) {
                    System.out.println(a);
                }
            }

        }
    }

    private static boolean isAlunoVazio(ArrayList<Aluno> listaAlunos) {
        if (listaAlunos.isEmpty()) {
            return true;
        } else {
            for(Aluno aluno : listaAlunos) {
                if (aluno.isAlunoAtivo()) {
                    return false;
                }
            }

            return true;
        }
    }

    private static void excluirAluno() {
        if (isAlunoVazio(listaAlunos)) {
            System.out.println("Não há Alunos cadastrados");
            menuAlunos();
        } else {
            listarAlunoSigla();
            int alunoExcluir = validaIdAluno();
            if (confirmaExclusao()) {
                ((Aluno)listaAlunos.get(alunoExcluir)).setAlunoAtivo(false);
                System.out.println("Aluno excluído com sucesso!");
                menuAlunos();
            }

        }
    }

    private static int validaIdAluno() {
        String opcao = Leitura.dados("\nDigite o número do Aluno : ");
        int opcaoValida = -1;
        int opcaoUsuario = -1;

        while(opcaoValida == -1) {
            opcaoUsuario = validarItemAluno(opcao);
            if (opcaoUsuario == -1) {
                System.out.println("Opção inválida! Digite novamente: ");
                opcao = Leitura.dados("Digite o número da turma desejada: ");
            } else {
                opcaoValida = opcaoUsuario;
            }
        }

        return opcaoValida;
    }

    private static int validarItemAluno(String opcao) {
        if (opcao.isBlank()) {
            return -1;
        } else {
            int opcaoNumero = -1;

            try {
                opcaoNumero = Integer.parseInt(opcao);
            } catch (NumberFormatException var3) {
                return -1;
            }

            int indiceLista = opcaoNumero - 1;
            return indiceLista >= 0 && listaAlunos.size() > indiceLista ? indiceLista : -1;
        }
    }

    private static void listarAlunoSigla() {
        System.out.println("\nLista dos Alunos :");

        for(int i = 0; i < listaAlunos.size(); ++i) {
            if (((Aluno)listaAlunos.get(i)).isAlunoAtivo()) {
                System.out.printf("\n%d - %s", i + 1, listaAlunos.get(i));
            }
        }

    }

    private static void atualizarAluno() {
        if (isAlunoVazio(listaAlunos)) {
            System.out.println("Não Há Alunos Cadastrados");
            menuAlunos();
        } else {
            listarAlunoSigla();
            int idAtualizarAluno = validaIdAluno();

            System.out.printf("O Nome atual é: %s", ((Aluno)listaAlunos.get(idAtualizarAluno)).getNome());
            atualizarParcialAluno("nome", idAtualizarAluno);

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            System.out.printf("A Data de Nascimento atual é: %s",
                    ((Aluno)listaAlunos.get(idAtualizarAluno)).getDataNascimento().format(formatter));
            atualizarParcialAluno("datanascimento", idAtualizarAluno);

            System.out.printf("A Turma atual é: %s", ((Aluno)listaAlunos.get(idAtualizarAluno)).getTurma());
            atualizarParcialAluno("turma", idAtualizarAluno);

            menuAlunos();
        }
    }

    private static void atualizarParcialAluno(String atributo, int idAtualizarAluno) {
        boolean rodarNovamente = true;

        while (rodarNovamente) {
            switch (Leitura.dados("\nDeseja modificar " + atributo + " ? (S/N): ").toLowerCase()) {
                case "s":
                    switch (atributo.toLowerCase()) {
                        case "nome":
                            String nome = validarNome();
                            ((Aluno)listaAlunos.get(idAtualizarAluno)).setNome(nome);
                            System.out.println("Nome atualizado com sucesso!");
                            break;

                        case "datanascimento":
                            LocalDate dataNascimento = validarDataNascimento();
                            ((Aluno)listaAlunos.get(idAtualizarAluno)).setDataNascimento(dataNascimento);
                            System.out.println("Data de nascimento atualizada com sucesso!");
                            break;

                        case "turma":
                            Turma turma = validarTurma();
                            ((Aluno)listaAlunos.get(idAtualizarAluno)).setTurma(turma);
                            System.out.println("Turma atualizada com sucesso!");
                            break;
                    }

                    rodarNovamente = false;
                    break;

                case "n":
                    rodarNovamente = false;
                    break;

                default:
                    System.out.println("Opção inválida! Escolha S para SIM ou N para NÃO");
            }
        }
    }

    private static Turma validarTurma() {
        if (isVazio(listaTurmas)) {
            System.out.println("Não há turmas cadastradas!");
            return null;
        } else {
            while(true) {
                System.out.println("\nEscolha a nova turma:");

                for(int i = 0; i < listaTurmas.size(); ++i) {
                    if (((Turma)listaTurmas.get(i)).isAtivo()) {
                        System.out.printf("%d - %s\n", i + 1, listaTurmas.get(i));
                    }
                }

                String opcao = Leitura.dados("Digite o número da turma: ");

                try {
                    int numero = Integer.parseInt(opcao);
                    if (numero >= 1 && numero <= listaTurmas.size() && ((Turma)listaTurmas.get(numero - 1)).isAtivo()) {
                        return (Turma)listaTurmas.get(numero - 1);
                    }

                    System.out.println("Número inválido! Escolha uma turma ativa.");
                } catch (NumberFormatException var2) {
                    System.out.println("Digite apenas números!");
                }
            }
        }
    }

    private static LocalDate validarDataNascimento() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        int idadeMinima = 14;
        int idadeMaxima = 130;
        LocalDate dataAtual = LocalDate.now();
        LocalDate dataMinima = dataAtual.minusYears((long)idadeMaxima);
        LocalDate dataMaxima = dataAtual.minusYears((long)idadeMinima);

        while(true) {
            String dataStr = Leitura.dados("Digite a data de nascimento (dd/MM/yyyy): ");

            try {
                LocalDate data = LocalDate.parse(dataStr, formato);
                if (!data.isBefore(dataMinima) && !data.isAfter(dataMaxima)) {
                    return data;
                }

                System.out.println("Data inválida! O aluno deve ter entre " + idadeMinima + " e " + idadeMaxima + " anos.");
            } catch (DateTimeParseException var8) {
                System.out.println("Formato inválido! Use dd/MM/yyyy, por exemplo: 12/02/1998");
            }
        }
    }

    private static String validarNome() {
        String opcaoNome;
        for(opcaoNome = Leitura.dados("Digite o nome do aluno: "); !isCharacter(opcaoNome); opcaoNome = Leitura.dados("Digite o nome: ")) {
            System.out.println("Nome inválido! Não use números ou caracteres especiais.");
        }

        return opcaoNome;
    }
}
