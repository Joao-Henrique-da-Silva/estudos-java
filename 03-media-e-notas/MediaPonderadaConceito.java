import java.util.Scanner;

public class MediaPonderadaConceito {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nota do trabalho de laboratório (peso 2): ");
        double laboratorio = scanner.nextDouble();

        System.out.print("Nota da avaliação semestral (peso 3): ");
        double semestral = scanner.nextDouble();

        System.out.print("Nota do exame final (peso 5): ");
        double exameFinal = scanner.nextDouble();

        // Média ponderada: soma dos produtos nota × peso dividida pela soma dos pesos
        double mediaPonderada = (laboratorio * 2 + semestral * 3 + exameFinal * 5) / 10.0;

        char conceito;

        if (mediaPonderada >= 8.0) {
            conceito = 'A';
        } else if (mediaPonderada >= 7.0) {
            conceito = 'B';
        } else if (mediaPonderada >= 6.0) {
            conceito = 'C';
        } else if (mediaPonderada >= 5.0) {
            conceito = 'D';
        } else {
            conceito = 'E';
        }

        System.out.printf("%nMédia ponderada: %.2f%n", mediaPonderada);
        System.out.println("Conceito: " + conceito);

        scanner.close();
    }
}
