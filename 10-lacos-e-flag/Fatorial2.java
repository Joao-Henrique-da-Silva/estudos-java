public class Fatorial2 {

    public static void main(String[] args) {
        int numero;
        long fatorial;

        System.out.print("Informe um número inteiro: ");

        try {
            numero = Integer.parseInt(System.console().readLine());
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida. Informe um número inteiro.");
            return;
        } catch (NullPointerException e) {
            System.out.println("Console indisponível.");
            return;
        }

        if (numero < 0) {
            System.out.println("Não existe fatorial de número negativo.");
            return;
        }

        fatorial = 1; // cobre 0! = 1
        for (int i = 2; i <= numero; i++) {
            fatorial *= i;
        }

        System.out.printf("O fatorial de %d é %d.%n", numero, fatorial);
    }
}
