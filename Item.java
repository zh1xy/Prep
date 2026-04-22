public class Item {

    protected String titulo;
    protected int ano;

    public Item() {

    }

    public Item(String titulo, int ano) {
        this.titulo = titulo;
        this.ano = ano;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAno() {
        return ano;
    }
}
