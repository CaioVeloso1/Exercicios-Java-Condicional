import java.util.Scanner;

public class AnoBissexto {
    public static void main (String [] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Olá, qual o ano: ");
        double ano = Double.parseDouble(sc.nextLine());

                if ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0)) {
                    System.out.println("O ano " + ano + " é bissexto");
                } else {
                    System.out.println(" O numero não é bissexto ");
                }

                sc.close();
            }
        }
