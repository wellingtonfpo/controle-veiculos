import java.util.Scanner;

/**
 * Centraliza a leitura do teclado e as validações.
 */
public class Entrada {

    private final Scanner scanner = new Scanner(System.in);

    public String lerTexto(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = scanner.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("Campo obrigatório.");
        }
    }

    public int lerInteiro(String mensagem) {
        while (true) {
            try {
                return Integer.parseInt(lerTexto(mensagem));
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
            }
        }
    }

    /** Método genérico: mostra as opções de qualquer enum e devolve a escolhida. */
    public <E extends Enum<E>> E lerEnum(String titulo, E[] opcoes) {
        System.out.println(titulo);
        for (int i = 0; i < opcoes.length; i++) {
            System.out.println("  " + (i + 1) + " - " + opcoes[i]);
        }

        while (true) {
            int escolha = lerInteiro("Opção: ");
            if (escolha >= 1 && escolha <= opcoes.length) {
                return opcoes[escolha - 1];
            }
            System.out.println("Opção inválida.");
        }
    }
}
