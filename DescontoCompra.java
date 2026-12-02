import java.util.Scanner;

public class DescontoCompra {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o valor da compra:");
        double valor = Double.parseDouble(sc.nextLine().replace(",", "."));

        double valorFinal;

        if (valor > 100) {
            valorFinal = valor * 0.90;
        } else if (valor >= 50 && valor <= 100) {
            valorFinal = valor * 0.95;
        } else {
            valorFinal = valor;
        }

        System.out.println("Novo valor com desconto: " + valorFinal);

        sc.close();
    }
}