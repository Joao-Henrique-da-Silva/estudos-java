public class Ex10 {

     public static void main(String[] args) {

          double JARDAS, MILHAS, POLEGADAS, PES;

          System.out.println("Bem-vindo ao conversor de unidades padrão USA pés para POLEGADAS/JARDAS/MILHAS");

          System.out.println("Digite a medida em pés para ser convertida em polegada");

          PES = Double.parseDouble(System.console().readLine());

          POLEGADAS = PES * 12;

          System.out.println(POLEGADAS);


          System.out.println("Digite a medida em pés para ser convertida em jardas");

          PES = Double.parseDouble(System.console().readLine());

          JARDAS =   PES / 3;

          System.out.println(JARDAS);


          System.out.println("Digite a medida em pés para ser convertida em milhas");

          PES = Double.parseDouble(System.console().readLine());

          MILHAS = PES / 5280;

          System.out.println(MILHAS);

     }
}
