public class Ex06 {

    public static void main(String[] args) {

        double salario, vendas, total;

        System.out.println("Digite o salário");
        salario = Double.parseDouble(System.console().readLine());

        System.out.println("Digite o total de vendas do mês atual");
        vendas = Double.parseDouble(System.console().readLine());

        total = salario + (vendas * 0.04);

        System.out.printf("Salário mais a comissão de 4%% sobre as vendas: R$ %.2f%n", total);
    }
}
