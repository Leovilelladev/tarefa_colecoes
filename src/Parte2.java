import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Parte2 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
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
}
