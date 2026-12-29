import java.util.Scanner;

public class DivisiveisPor2e3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] valores = new int[4];

        for (int i = 0; i < 4; i++) {
            System.out.print("Digite o " + (i + 1) + "º valor inteiro: ");
            valores[i] = scanner.nextInt();
        }

        System.out.println("\nValores divisíveis por 2 e 3 simultaneamente:");

        boolean encontrou = false;

        for (int i = 0; i < 4; i++) {
            if (valores[i] % 2 == 0 && valores[i] % 3 == 0) {
                System.out.println(valores[i]);
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhum valor informado é divisível por 2 e 3 ao mesmo tempo.");
        }

        scanner.close();
    }
}
