import java.util.Scanner;

public class CalculadoraSimples {

    public static void main (String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o primeiro numero: ");
        double numeroA = sc.nextDouble();

        System.out.println("Digite o segundo numero: ");
        double numeroB = sc.nextDouble();

        System.out.println("Digite o operador desta conta: ");
        char operador = sc.next().charAt(0);
        double resultado = 0;

        if (operador == '+') {
            resultado = numeroA + numeroB;
        } else if (operador == '-') {
            resultado = numeroA - numeroB;
        } else if (operador == '*') {
            resultado = numeroA * numeroB;
        } else if (operador == '/') {
            resultado = numeroA / numeroB;
        }
        System.out.println("O resultado é: " + resultado);
        sc.close();
    }
}
