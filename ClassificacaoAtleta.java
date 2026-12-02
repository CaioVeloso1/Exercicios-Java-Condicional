import java.util.Scanner;

public class ClassificacaoAtleta {
    public static void main (String[] args){

        Scanner sc = new Scanner (System.in);

        System.out.println ("Qual a sua idade? ");
        int idade = sc.nextInt();

        if (idade <= 13) {
            System.out.println("Você é da categoria: INFANTIL ");
        } else if (idade <= 17) {
            System.out.println("Você é da categoria: JUVENIL ");
        } else if (idade <= 35) {
            System.out.println("Você é da categoria: ADULTO ");
        } else {
            System.out.println("Você é da categoria: MASTER");
        }
        sc.close();
    }
}
