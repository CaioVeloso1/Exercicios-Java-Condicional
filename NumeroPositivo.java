import java.util.Scanner;

public class NumeroPositivo {

    public static void main (String[] args){

        Scanner sc = new Scanner (System.in);

        System.out.println("Digite um numero? ");
        double numero = sc.nextDouble();

        if (numero > 0) {
            System.out.println("É positivo") ;
        } else {
        System.out.println("Não é positivo");
    }
}
    }

