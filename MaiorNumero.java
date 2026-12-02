public class MaiorNumero {
    public static void main (String[] args){
        int numeroA = 10;
        int numeroB = 12;
        int numeroC = 13;

        if (numeroA > numeroB && numeroA > numeroC) {
            System.out.println("O numero " + numeroA + " É maior que o numero " + numeroB + " e " + numeroC);
        } else if (numeroB > numeroA && numeroB > numeroC) {
            System.out.println("O numero " + numeroB + " É maior que o numero " + numeroA + " e " + numeroC);
        } else {
            System.out.println("O numero " + numeroC + " É maior que o numero " + numeroA + " e " + numeroB);
        }
    }
}
