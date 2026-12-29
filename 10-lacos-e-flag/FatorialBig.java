import java.math.BigInteger;

public class FatorialBig {

    public static void main(String[] args) {
        int numero;
        BigInteger fatorial;

        System.out.print("Informe um número inteiro: ");
        numero = Integer.parseInt(System.console().readLine());

        if (numero < 0) {
            System.out.println("Não existe fatorial de número negativo.");
            return;
        }

        fatorial = BigInteger.ONE;
        for (int i = 2; i <= numero; i++) {
            fatorial = fatorial.multiply(BigInteger.valueOf(i));
        }

        System.out.printf("O fatorial de %d é %s.%n", numero, fatorial.toString());
    }
}
