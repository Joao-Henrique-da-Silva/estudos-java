import java.util.Scanner;

public class CalculoIdade {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite o ano de nascimento: ");
        int anoNascimento = scanner.nextInt();

        System.out.print("Digite o ano atual: ");
        int anoAtual = scanner.nextInt();

        // Cálculo da idade em anos
        int idadeAnos = anoAtual - anoNascimento;

        // Cálculo da idade em meses (cada ano possui 12 meses)
        int idadeMeses = idadeAnos * 12;

        // Cálculo da idade em dias (cada ano possui 365 dias)
        int idadeDias = idadeAnos * 365;

        // Cálculo da idade em semanas (cada ano possui 52 semanas)
        int idadeSemanas = idadeAnos * 52;

        // Exibição dos resultados
        System.out.println("\n===== RESULTADO =====");
        System.out.println("a) Idade em anos: " + idadeAnos + " anos");
        System.out.println("b) Idade em meses: " + idadeMeses + " meses");
        System.out.println("c) Idade em dias: " + idadeDias + " dias");
        System.out.println("d) Idade em semanas: " + idadeSemanas + " semanas");

        scanner.close();
    }
}
