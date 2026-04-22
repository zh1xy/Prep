public class Demo {

    public static void carregar(Biblioteca biblioteca) {

        Leitor leitor1 = new Leitor("Gabriel", "06274314950", "gabriel@gmail.com");
        Leitor leitor2 = new Leitor("Jonas", "07411344440", "jonas@gmail.com");
        Leitor leitor3 = new Leitor("Lucas", "08762344140", "lucas@gmail.com");
        Leitor leitor4 = new Leitor("Paulo", "05624422040", "paulo@gmail.com");

        biblioteca.getLeitores().add(leitor1);
        biblioteca.getLeitores().add(leitor2);
        biblioteca.getLeitores().add(leitor3);
        biblioteca.getLeitores().add(leitor4);

        Livro livro1 = new Livro("Game of Thrones", 2013, "George R. R. Martin");
        Livro livro2 = new Livro("Moby Dick", 1851, "Herman Melville");
        Livro livro3 = new Livro("Dom Quixote", 1605, "Miguel de Cervantes");

        biblioteca.getLivros().add(livro1);
        biblioteca.getLivros().add(livro2);
        biblioteca.getLivros().add(livro3);

        Revista revista1 = new Revista("Manchete", 2000, 194);

        biblioteca.getRevistas().add(revista1);

    }
}
