public class Revista extends Item{

    private int edicao;

    public Revista() {
        super();

    }

    public Revista(String titulo, int ano, int edicao) {
        super(titulo, ano);
        this.edicao = edicao;

    }

    public int getEdicao() {
        return edicao;
    }

    public void setEdicao(int edicao) {
        this.edicao = edicao;
    }

    public void mostrarRevista() {
        System.out.println("Titulo: " + titulo);
        System.out.println("Publicado: " + ano);
        System.out.println("Edição: " + edicao);
    }

}
