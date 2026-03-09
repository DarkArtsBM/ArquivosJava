package app;

import entt.Funcionarios;
import repository.FuncionarioRepository;
import service.FuncionarioService;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        FuncionarioRepository repository = new FuncionarioRepository();
        FuncionarioService service = new FuncionarioService();

        System.out.print("Enter full file path: ");
        String path = sc.nextLine();

        try {

            List<Funcionarios> list = repository.lerArquivo(path);


            List<Funcionarios> listaLimpa = service.filtrarUnicosPorEmail(list);


            System.out.print("Enter salary: ");
            double salary = sc.nextDouble();


            System.out.println("Email of people whose salary is more than " + String.format("%.2f", salary) + ":");

            service.filtrarPorSalario(listaLimpa, salary,Funcionarios.porEmail() )
                    .forEach(f -> System.out.println(f.getEmail()));

            double sum = service.calcularSomaIniciandoCom(listaLimpa, "M");

            System.out.println("Sum of salary of people whose name starts with 'M': " + String.format("%.2f", sum));

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
