package repository;

import entt.Funcionarios;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;



public class FuncionarioRepository {

    public List<Funcionarios> lerArquivo(String path) throws IOException {
        try (Stream<String> lines = Files.lines(Paths.get(path))) {
            return lines
                    .map(line -> line.split(","))
                    .map(fields -> new Funcionarios(fields[0], fields[1], Double.parseDouble(fields[2])))
                    .collect(Collectors.toList());
        }
    }


}
