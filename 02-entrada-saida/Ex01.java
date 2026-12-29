public class Ex01 {

     public static void main(String[] args) {

          double N1, N2, RES;

          System.out.println("Digite um número!");

          N1 = Double.parseDouble(System.console().readLine());

          System.out.println("Digite outro número!");

          N2 = Double.parseDouble(System.console().readLine());

          RES = N1 - N2;

          System.out.println(RES);

     }
}
