public class Ex09 {

     public static void main(String[] args) {

          double LADO, AREA;

          System.out.println("Calcule a área do quadrado através deste programa");

          System.out.println("Digite o valor de um lado");

          LADO = Double.parseDouble(System.console().readLine());

          System.out.println("A área deste quadrado é:");

          AREA = (LADO * LADO);

          System.out.println(AREA);

     }
}
