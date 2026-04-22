import java.time.LocalDate;

public class Emprestimo {

    private Leitor leitor;
    private Item item;
    private LocalDate dataEmprestimo;
    private int dias;
    private boolean devolvido;

    public Emprestimo(Leitor leitor, Item item, LocalDate dataEmprestimo, int dias) {
        this.leitor = leitor;
        this.item = item;
        this.dataEmprestimo = dataEmprestimo;
        this.dias = dias;
        this.devolvido = false;

    }

    public Leitor getLeitor() {
        return leitor;
    }

    public Item getItem() {
        return item;
    }

    public boolean isDevolvido() {
        return devolvido;
    }

    public void devolver() {
        devolvido = true;
    }

    public void mostrarEmprestimo() {
        System.out.println("🔖");
        System.out.println("Leitor: " + leitor.getNome());
        System.out.println("Item: " + item.getTitulo());
        System.out.println("Data do empréstimo: " + dataEmprestimo);
        System.out.println("Prazo: " + dias + " dias");
        System.out.println("Data prevista: " + dataEmprestimo.plusDays(dias));
        System.out.println("Situação: " + (devolvido ? "Devolvido" : "Em andamento"));
        System.out.println("➖➖➖➖➖➖➖➖➖➖➖");

    }

}