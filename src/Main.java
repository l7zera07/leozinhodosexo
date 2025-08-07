import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int menu;

        do {
            menu = exibirMenu(s);

            switch (menu) {
                case 1:
                    System.out.println("Stranger Thisngs: Uma mistura de empolgante de suspense, mistério sobrenatural");
                    break;
                case 2:
                    System.out.println("Dragon ball: Melhor dos melhores dos animes");
                    break;
                case 3:
                    System.out.println("Cobra Kai: Melhor série adolecente com muita empolgação na hora das luta e uma histoira muito boa");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente");
                    break;
            }
        }while (menu != 0);

        s.close();
    }

    public static int exibirMenu(Scanner scanner) {
        System.out.println("\n===== ESTFLIX =====");
        System.out.println("1. Stranger Things");
        System.out.println("2. Dragon");
        System.out.println("3. Cobra Kai");
        System.out.print("Escolha uma opção (1 a 3 ou 0 para finalizar");
        return scanner.nextInt();
    }

}
