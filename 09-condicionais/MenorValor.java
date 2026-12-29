import java.util.Scanner;

public class MenorValor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o primeiro valor inteiro: ");
        int a = scanner.nextInt();

        System.out.print("Digite o segundo valor inteiro: ");
        int b = scanner.nextInt();

        System.out.print("Digite o terceiro valor inteiro: ");
        int c = scanner.nextInt();

        int menor = a;

        if (b < menor) {
            menor = b;
        }
        if (c < menor) {
            menor = c;
        }

        System.out.println("O menor valor informado é: " + menor);

        scanner.close();
    }
}
