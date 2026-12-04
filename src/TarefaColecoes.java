import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class TarefaColecoes {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            String opcao;

            if (args.length > 0) {
                opcao = args[0].trim();
            } else {
                System.out.println("Escolha a tarefa:");
                System.out.println("1 - Ordenar nomes");
                System.out.println("2 - Separar pessoas por sexo");
                opcao = scanner.nextLine().trim();
            }

            switch (opcao.toLowerCase(Locale.ROOT)) {
                case "1", "nomes" -> ordenarNomes(scanner);
                case "2", "grupos" -> separarPessoasPorSexo(scanner);
                default -> System.out.println("Opção inválida. Use 1 ou 2.");
            }
        }
    }

    private static void ordenarNomes(Scanner scanner) {
        String entrada = scanner.nextLine();
        List<String> nomes = new ArrayList<>();

        if (!entrada.isBlank()) {
            nomes.addAll(Arrays.stream(entrada.split(","))
                    .map(String::trim)
                    .filter(nome -> !nome.isEmpty())
                    .toList());
        }

        Collections.sort(nomes, String.CASE_INSENSITIVE_ORDER);
        nomes.forEach(System.out::println);
    }

    private static void separarPessoasPorSexo(Scanner scanner) {
        String entrada = scanner.nextLine();
        List<String> masculino = new ArrayList<>();
        List<String> feminino = new ArrayList<>();

        if (!entrada.isBlank()) {
            for (String registro : entrada.split(",")) {
                String[] dados = registro.trim().split("-", 2);

                if (dados.length != 2 || dados[0].isBlank() || dados[1].isBlank()) {
                    System.out.println("Registro inválido: " + registro.trim());
                    return;
                }

                String nome = dados[0].trim();
                String sexo = dados[1].trim().toUpperCase(Locale.ROOT);

                if (sexo.equals("M") || sexo.equals("MASCULINO")) {
                    masculino.add(nome);
                } else if (sexo.equals("F") || sexo.equals("FEMININO")) {
                    feminino.add(nome);
                } else {
                    System.out.println("Sexo inválido: " + dados[1].trim());
                    return;
                }
            }
        }

        System.out.println("Masculino: " + masculino);
        System.out.println("Feminino: " + feminino);
    }
}
