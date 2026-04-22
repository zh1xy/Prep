static Biblioteca biblioteca = new Biblioteca();

public static void main(String[] args) {

    Scanner scan = new Scanner(System.in);
    Demo.carregar(biblioteca);

    int opcao = 100;

    do {

        System.out.println("[0] - Sair");
        System.out.println("[1] - Cadastro de leitor");
        System.out.println("[2] - Cadastrar item");
        System.out.println("[3] - Cadastrar emprestimo");
        System.out.println("[4] - Realizar devolução");
        System.out.println("[5] - Listar emprestimos");
        opcao = scan.nextInt();

        switch (opcao) {

            default: System.out.println("Selecione uma opção válida."); break;
            case 0: break;
            case 1: cadastroLeitor(scan); break;
            case 2: cadastrarItem(scan); break;
            case 3: cadastrarEmprestimo(scan); break;
            case 4: realizarDevolucao(scan); break;
            case 5: listarEmprestimos(); break;

        }

    } while (opcao != 0);

}

    public static void cadastroLeitor(Scanner scan) {

    Leitor leitor = new Leitor();

        System.out.println("Digite o nome do leitor: ");
        leitor.setNome(scan.next());

        System.out.println("Digite o cpf do leitor: ");
        leitor.setCpf(scan.next());

        System.out.println("Digite o e-mail do leitor: ");
        leitor.setEmail(scan.next());

        biblioteca.getLeitores().add(leitor);
        leitor.mostrarLeitor();
        System.out.println("✅ Leitor cadastrado! ✅");
        System.out.println();

}

    public static void cadastrarItem(Scanner scan) {

    int opcao = 100;

        System.out.println("Qual item deseja cadastrar?");
        System.out.println("[1] - Livro");
        System.out.println("[2] - Revista");
        opcao = scan.nextInt();
        scan.nextLine();

        switch (opcao) {

            default: System.out.println("❌ Selecione uma opção válida ❌"); break;
            case 1: cadastrarLivro(scan); break;
            case 2: cadastrarRevista(scan); break;

        }

    }

    public static void cadastrarLivro(Scanner scan) {

    Livro livro = new Livro();

        System.out.println("Digite o titulo do livro: ");
        livro.setTitulo(scan.next());
        System.out.println("Digite o ano em que o livro foi publicado: ");
        livro.setAno(scan.nextInt());
        scan.nextLine();
        System.out.println("Digite o autor do livro: ");
        livro.setAutor(scan.nextLine());

        biblioteca.getLivros().add(livro);
        livro.mostrarLivros();

        System.out.println("✅ Livro cadastrado! ✅");
        System.out.println();

    }

    public static void cadastrarRevista(Scanner scan) {

    Revista revista = new Revista();

        System.out.println("Digite o titulo do revista: ");
        revista.setTitulo(scan.nextLine());
        System.out.println("Digite o ano em que a revista foi publicada: ");
        revista.setAno(scan.nextInt());
        System.out.println("Digite a edicao da revista: ");
        revista.setEdicao(scan.nextInt());

        biblioteca.getRevistas().add(revista);
        revista.mostrarRevista();

        System.out.println("✅ Revista cadastrada! ✅");
        System.out.println();

    }

    public static void cadastrarEmprestimo(Scanner scan) {

    int emprestimosAtivos = 0;

    for (Emprestimo e : biblioteca.getEmprestimos()) {

        if (!e.isDevolvido()) {
            emprestimosAtivos++;
        }
    }

        if (emprestimosAtivos >= 10) {
            System.out.println("❌ Não é possível registrar mais empréstimos. ❌");
            System.out.println("❌ Já existem 10 empréstimos ativos. ❌");
            return;
        }

        if (biblioteca.getLeitores().isEmpty()) {
            System.out.println("❌ Nenhum leitor cadastrado. ❌");
            return;
        }

        System.out.println("Escolha qual leitor vai pegar um item emprestado: ");

        for (int i = 0; i < biblioteca.getLeitores().size(); i++) {
            System.out.println("[" + (i + 1) + "] - " + biblioteca.getLeitores().get(i).getNome());
        }

        int escolhaLeitor = scan.nextInt();
        Leitor leitor = biblioteca.getLeitores().get(escolhaLeitor - 1);

        System.out.println("Qual tipo de item deseja emprestar?");
        System.out.println("[1] - Livro");
        System.out.println("[2] - Revista");
        int tipo = scan.nextInt();

        Item itemEscolhido = null;

        switch (tipo) {

            case 1:

                if (biblioteca.getLivros().isEmpty()) {
                    System.out.println("❌ Nenhum livro cadastrado. ❌");
                    return;
                }

                System.out.println("Escolha qual livro será emprestado:");

                for (int i = 0; i < biblioteca.getLivros().size(); i++) {
                    System.out.println("[" + (i + 1) + "] - " + biblioteca.getLivros().get(i).getTitulo());
                }

                int escolhaLivro = scan.nextInt();
                itemEscolhido = biblioteca.getLivros().get(escolhaLivro - 1);
                break;

            case 2:

                if (biblioteca.getRevistas().isEmpty()) {
                    System.out.println("❌ Nenhuma revista cadastrada. ❌");
                    return;
                }

                System.out.println("Escolha qual revista será emprestada:");

                for (int i = 0; i < biblioteca.getRevistas().size(); i++) {
                    System.out.println("[" + (i + 1) + "] - " + biblioteca.getRevistas().get(i).getTitulo());
                }

                int escolhaRevista = scan.nextInt();
                itemEscolhido = biblioteca.getRevistas().get(escolhaRevista - 1);
                break;

            default:
                System.out.println("❌ Tipo inválido. ❌");
                return;
        }

        System.out.println("Digite a data do empréstimo:");
        System.out.print("Dia: ");
        int dia = scan.nextInt();

        System.out.print("Mês: ");
        int mes = scan.nextInt();

        System.out.print("Ano: ");
        int ano = scan.nextInt();

        LocalDate dataEmprestimo = LocalDate.of(ano, mes, dia);

        System.out.println("Quantos dias o leitor poderá ficar com o item?");
        int dias = scan.nextInt();

        Emprestimo emprestimo = new Emprestimo(leitor, itemEscolhido, dataEmprestimo, dias);
        biblioteca.getEmprestimos().add(emprestimo);

        System.out.println("✅ Empréstimo registrado com sucesso. ✅");
        System.out.println();
        emprestimo.mostrarEmprestimo();

}

public static void realizarDevolucao(Scanner scan) {

        if (biblioteca.getEmprestimos().isEmpty()) {
            System.out.println("❌ Nenhum empréstimo cadastrado. ❌");
            return;
        }

        boolean existeEmprestimoAberto = false;

        for (Emprestimo emprestimo : biblioteca.getEmprestimos()) {
            if (!emprestimo.isDevolvido()) {
                existeEmprestimoAberto = true;
                break;
            }
        }

        if (!existeEmprestimoAberto) {
            System.out.println("Todos os empréstimos já foram devolvidos.");
            return;
        }

        System.out.println("Escolha qual empréstimo deseja devolver:");

        for (int i = 0; i < biblioteca.getEmprestimos().size(); i++) {

            Emprestimo emprestimo = biblioteca.getEmprestimos().get(i);

            if (!emprestimo.isDevolvido()) {
                System.out.println("[" + (i + 1) + "] - "
                        + emprestimo.getLeitor().getNome()
                        + " / "
                        + emprestimo.getItem().getTitulo());
            }
        }

        int opcao = scan.nextInt();

        biblioteca.getEmprestimos().get(opcao - 1).devolver();

        System.out.println("✅ Devolução realizada com sucesso. ✅");

}

public static void listarEmprestimos() {

    if (biblioteca.getEmprestimos().isEmpty()) {
        System.out.println("❌ Nenhum empréstimo cadastrado. ❌");
        return;
    }

    System.out.println("===== 🔖 EMPRÉSTIMOS 🔖 =====");

    for (int i = 0; i < biblioteca.getEmprestimos().size(); i++) {

        System.out.println("[" + (i + 1) + "]");

        biblioteca.getEmprestimos().get(i).mostrarEmprestimo();

        System.out.println();
    }
}