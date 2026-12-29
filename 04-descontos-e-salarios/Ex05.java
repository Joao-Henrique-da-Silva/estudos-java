public class Ex05 {

     public static void main(String[] args) {

          double N1, RES, SAL;

          System.out.println("Digite o salário para calcular  o acrésimo de 5% de gratificação e após calcular o desconto de imposto de 7% automaticamente");
          N1 = Double.parseDouble(System.console().readLine());

          RES = (N1 * 105) / 100;

          SAL = (RES * 93) / 100;

          System.out.println(SAL);

     }
}
