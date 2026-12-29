import java.util.Scanner;

public class Ex14 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite o valor do salário mínimo: ");
        double salarioMinimo = scanner.nextDouble();

        System.out.print("Digite a quantidade de quilowatts consumida: ");
        double quilowattsConsumidos = scanner.nextDouble();

        // a. O valor de cada quilowatt é um quinto do salário mínimo
        double valorQuilowatt = salarioMinimo / 5;

        // b. O valor a ser pago é o consumo multiplicado pelo valor do quilowatt
        double valorAPagar = quilowattsConsumidos * valorQuilowatt;

        // c. O valor com desconto de 15%
        double valorComDesconto = valorAPagar * 0.85; // 100% - 15% = 85%

        // Saída de dados
        System.out.println("\n--- Resultado ---");
        System.out.printf("Valor de cada quilowatt: R$ %.2f%n", valorQuilowatt);
        System.out.printf("Valor a ser pago: R$ %.2f%n", valorAPagar);
        System.out.printf("Valor com desconto de 15%%: R$ %.2f%n", valorComDesconto);

        scanner.close();
    }
}
