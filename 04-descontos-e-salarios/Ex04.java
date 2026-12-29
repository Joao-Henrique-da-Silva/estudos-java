public class Ex04 {

    public static void main(String[] args) {

        double N1, RES;

        System.out.println("Bem-vindo ao nosso mercado");
        System.out.println("Digite o preço atual e ganhe 10% de desconto");

        N1 = Double.parseDouble(System.console().readLine());

        RES = N1 * 0.9;

        System.out.printf("Preço com desconto: R$ %.2f%n", RES);
    }
}
