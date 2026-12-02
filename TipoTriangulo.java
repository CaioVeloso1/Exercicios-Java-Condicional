import java.util.Scanner;

public class TipoTriangulo {

    public static void main (String[] args) {

        Scanner sc = new Scanner (System.in);

        System.out.println("Qual o valor do lado A? ");
        double ladoA = sc.nextDouble();
        System.out.println("Qual o valor do lado B? ");
        double ladoB = sc.nextDouble();
        System.out.println("Qual o valor do lado C? ");
        double ladoC = sc.nextDouble();

        if (ladoA + ladoB <= ladoC || ladoA + ladoC <= ladoB || ladoB + ladoC <= ladoA) {
            System.out.println("Não forma triângulo");
        } else if (ladoA == ladoB && ladoB == ladoC) {
            System.out.println("Equilátero");
        } else if (ladoA == ladoB || ladoA == ladoC && ladoB == ladoC){
            System.out.println("Isósceles");
        } else {
            System.out.println("Escaleno");
        }
        sc.close();
    }
}
