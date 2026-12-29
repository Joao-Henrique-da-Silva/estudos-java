import java.util.Scanner;

public class Ex12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite o preço de fábrica do veículo: R$ ");
        double precoFabrica = scanner.nextDouble();

        System.out.print("Digite o percentual de lucro do distribuidor (%): ");
        double percentualLucro = scanner.nextDouble();

        System.out.print("Digite o percentual de impostos (%): ");
        double percentualImpostos = scanner.nextDouble();

        // Cálculo do lucro do distribuidor
        double valorLucro = precoFabrica * (percentualLucro / 100.0);

        // Cálculo dos impostos
        double valorImpostos = precoFabrica * (percentualImpostos / 100.0);

        // Cálculo do preço final
        double precoFinal = precoFabrica + valorLucro + valorImpostos;

        // Exibição dos resultados
        System.out.println("\n===== RESULTADO =====");
        System.out.printf("a) Lucro do distribuidor: R$ %.2f%n", valorLucro);
        System.out.printf("b) Impostos: R$ %.2f%n", valorImpostos);
        System.out.printf("c) Preço final do produto: R$ %.2f%n", precoFinal);

        scanner.close();
    }
}
