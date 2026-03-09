package service;

import entt.Funcionarios;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.collectingAndThen;
import static java.util.stream.Collectors.toCollection;

public class FuncionarioService {

    public List<Funcionarios> filtrarPorSalario(List<Funcionarios> list, double corte, Comparator<Funcionarios> estrategiaOrdenacao) {
        return list.stream()
                .filter(f -> f.getSalario() > corte)
                .sorted(estrategiaOrdenacao)
                .collect(Collectors.toList());
    }

    public double calcularSomaIniciandoCom(List<Funcionarios> list, String letra) {
        return list.stream()
                .filter(f -> f.getNome().toUpperCase().startsWith(letra.toUpperCase()))
                .mapToDouble(Funcionarios::getSalario)
                .sum();
    }
    // Dentro de com.projeto.services.FuncionarioService
    public List<Funcionarios> filtrarUnicosPorEmail(List<Funcionarios> listaBruta) {
        return listaBruta.stream()
                .collect(collectingAndThen(
                        toCollection(() -> new TreeSet<>(Comparator.comparing(Funcionarios::getEmail))),
                        ArrayList::new
                ));
    }
}
