import java.util.Scanner;

public class VerificarTriangulo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o primeiro valor:");
        double ladoA = Double.parseDouble(sc.nextLine().replace(",", "."));

        System.out.println("Digite o segundo valor:");
        double ladoB = Double.parseDouble(sc.nextLine().replace(",", "."));

        System.out.println("Digite o terceiro valor:");
        double ladoC = Double.parseDouble(sc.nextLine().replace(",", "."));

        if (ladoA + ladoB > ladoC && ladoA + ladoC > ladoB && ladoB + ladoC > ladoA) {
            System.out.println("Forma triângulo");
        } else {
            System.out.println("Não forma triângulo");
        }

        sc.close();
    }
}
