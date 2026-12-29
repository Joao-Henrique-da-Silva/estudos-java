import java.util.Scanner;

public class Ex13 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite o número de horas trabalhadas: ");
        double horasTrabalhadas = scanner.nextDouble();

        System.out.print("Digite o valor do salário mínimo: ");
        double salarioMinimo = scanner.nextDouble();

        // a. A hora trabalhada vale um décimo do salário mínimo
        double valorHora = salarioMinimo / 10;

        // b. O salário bruto equivale ao número de horas trabalhadas
        //    multiplicado pelo valor da hora trabalhada
        double salarioBruto = horasTrabalhadas * valorHora;

        // c. O imposto equivale a 3% do salário bruto
        double imposto = salarioBruto * 0.03;

        // d. O salário a receber equivale ao salário bruto menos o imposto
        double salarioAReceber = salarioBruto - imposto;

        // Saída de dados
        System.out.println("\n--- Resultado ---");
        System.out.printf("Valor da hora trabalhada: R$ %.2f%n", valorHora);
        System.out.printf("Salário bruto: R$ %.2f%n", salarioBruto);
        System.out.printf("Imposto (3%%): R$ %.2f%n", imposto);
        System.out.printf("Salário a receber: R$ %.2f%n", salarioAReceber);

        scanner.close();
    }
}
