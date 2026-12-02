import java.util.Scanner;

public class FaixaEtaria {
    public static void main (String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Olá, digite sua idade: ");
        double idade = Double.parseDouble(sc.nextLine());

        if (idade <= 12) {
            System.out.println("Você é Criança ");
        } else if (idade > 12 && idade <= 17){
            System.out.println("Você é Adolescente");
        } else if (idade >= 18 && idade <=59){
            System.out.println("Você é Adulto");
    } else {
            System.out.println("Você é idoso");
        }
}
}
