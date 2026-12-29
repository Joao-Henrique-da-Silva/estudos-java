public class MediaNotasTurmaFlag {

    public static void main(String[] args) {

        int notasLidas, soma, nota;
        double media;

        soma = 0;
        notasLidas = 0;

        System.out.printf("Nota 1: ");
        nota = Integer.parseInt(System.console().readLine());

        while (nota >= 0) {
            soma = soma + nota;
            notasLidas = notasLidas + 1;
            System.out.printf("Nota %d: ", notasLidas + 1);
            nota = Integer.parseInt(System.console().readLine());
        }

        if (notasLidas > 0) {
            media = (double) soma / notasLidas;
            System.out.printf("Media das notas = %.1f\n", media);
        } else {
            System.out.println("Nenhuma nota foi informada.");
        }
    }
}
