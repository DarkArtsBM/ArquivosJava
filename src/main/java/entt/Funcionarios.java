package entt;

import java.util.Comparator;

public class Funcionarios {
    private String nome;
    private String email;
    private Double salario;

    public Funcionarios(String nome, String email, Double salario) {
        this.nome = nome;
        this.email = email;
        this.salario = salario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Double getSalario() {
        return salario;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }


    public static Comparator<Funcionarios> porSalario() {
        return Comparator.comparing(Funcionarios::getSalario);
    }
    public static Comparator<Funcionarios> porEmail() {
        return Comparator.comparing(Funcionarios::getEmail);
    }
    public static Comparator<Funcionarios> porNome() {
        return Comparator.comparing(Funcionarios::getNome);
    }

    @Override
    public String toString() {
        return "Funcionarios{" +
                "nome='" + nome + '\'' +
                ", email='" + email + '\'' +
                ", salario=" + salario +
                '}';
    }
}
