import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Parte1 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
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
    }
}
