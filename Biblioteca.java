import java.util.ArrayList;

public class Biblioteca {

    private ArrayList<Leitor> leitores;
    private ArrayList<Livro> livros;
    private ArrayList<Revista> revistas;
    private ArrayList<Emprestimo> emprestimos;

    public Biblioteca() {

        leitores = new  ArrayList<>();
        livros = new  ArrayList<>();
        revistas = new  ArrayList<>();
        emprestimos = new  ArrayList<>();

    }

    public ArrayList<Livro> getLivros() {
        return livros;
    }

    public ArrayList<Revista> getRevistas() {
        return revistas;
    }

    public ArrayList<Leitor> getLeitores() {
        return leitores;
    }

    public ArrayList<Emprestimo> getEmprestimos() {
        return emprestimos;
    }
}