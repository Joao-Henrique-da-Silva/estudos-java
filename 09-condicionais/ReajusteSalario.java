import java.util.Scanner;

public class ReajusteSalario {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe o salário do funcionário: R$ ");
        double salario = scanner.nextDouble();

        double salarioReajustado;

        if (salario < 5000.00) {
            salarioReajustado = salario * 1.30;  // aumento de 30%
            System.out.println("O funcionário tem direito ao aumento de 30%.");
        } else {
            salarioReajustado = salario;          // sem aumento
            System.out.println("O funcionário não tem direito ao aumento.");
        }

        System.out.printf("Salário informado:   R$ %.2f%n", salario);
        System.out.printf("Salário reajustado:  R$ %.2f%n", salarioReajustado);

        scanner.close();
    }
}
