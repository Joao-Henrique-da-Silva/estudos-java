public class Ex08 {

     public static void main(String[] args) {

          double ALTURA, BASE, AREA;

          System.out.println("Bem-vindo ao software Área triângulo");

          System.out.println("Digite a altura do triângulo");

          ALTURA = Double.parseDouble(System.console().readLine());

          System.out.println("Digite a base triângulo");

          BASE = Double.parseDouble(System.console().readLine());


          System.out.println("a Área deste triangulo é:");

          AREA = (ALTURA * BASE) / 2;

          System.out.println(AREA);

     }
}
