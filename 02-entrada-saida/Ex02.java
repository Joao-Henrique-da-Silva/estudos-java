public class Ex02 {

     public static void main(String[] args) {

          double N1, N2, RES;

          System.out.println("Digite um número como numerador de uma divisão!");

          N1 = Double.parseDouble(System.console().readLine());

          System.out.println("Digite outro número que será o denominador!");

          N2 = Double.parseDouble(System.console().readLine());

          RES = N1 / N2;

          System.out.println(RES);

     }
}
