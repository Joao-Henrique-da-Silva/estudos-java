public class Ex07 {

     public static void main(String[] args) {

          double N1, N2, N3, RES;

          System.out.println("Bem-vindo ao software calculador de médias");

          System.out.println("Digite a primeira nota que tem peso 1");

          N1 = Double.parseDouble(System.console().readLine());

          System.out.println("Digite a segunda nota que tem peso 2");

          N2 = Double.parseDouble(System.console().readLine());

          System.out.println("Digite a terceira nota que tem peso 3");

          N3 = Double.parseDouble(System.console().readLine());

          System.out.println("a média deste aluno é:");

          RES = ((N1 * 1) + (N2 * 2) + (N3 * 3)) / 6;

          System.out.println(RES);

     }
}
