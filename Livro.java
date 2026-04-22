import java.util.ArrayList;

public class Livro extends Item {

    private String autor;

    public Livro() {
        super();

    }

    public Livro(String titulo, int ano, String autor) {
        super(titulo, ano);
        this.autor = autor;

    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void mostrarLivros() {
        System.out.println("Titulo: " + titulo);
        System.out.println("Publicado: " + ano);
        System.out.println("Autor: " + autor);
    }

}
