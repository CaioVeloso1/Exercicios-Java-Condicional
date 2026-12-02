import java.util.Scanner;

public class AprovadoOuReprovado {
    public static void main (String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Olá, digite a nota do aluno: ");
        double nota = Double.parseDouble(sc.nextLine());

        if (nota > 7.0) {
            System.out.println("Aprovado");
        } else {
            System.out.println("Reprovado");
        }

    }
}
