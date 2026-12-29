import java.util.Scanner;

public class MaiorValor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o primeiro valor inteiro: ");
        int a = scanner.nextInt();

        System.out.print("Digite o segundo valor inteiro: ");
        int b = scanner.nextInt();

        System.out.print("Digite o terceiro valor inteiro: ");
        int c = scanner.nextInt();

        int maior = a;

        if (b > maior) {
            maior = b;
        }
        if (c > maior) {
            maior = c;
        }

        System.out.println("O maior valor informado é: " + maior);

        scanner.close();
    }
}
