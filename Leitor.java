import java.util.Scanner;

public class Leitor {

    private String nome;
    private String cpf;
    private String email;

    public Leitor() {

    }

    public Leitor(String nome, String cpf, String email) {

        this.nome = nome;
        this.cpf = cpf;
        this.email = email;

    }

    public void mostrarLeitor() {
        System.out.println("Nome: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("Email: " + email);
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getEmail() {
        return email;
    }

}
