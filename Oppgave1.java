import java.util.Scanner;

public class Oppgave1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Skriv inn din bruttoinntekt: ");
        double bruttoinntekt = scanner.nextDouble();

        double trinnskatt = beregnTrinnskatt(bruttoinntekt);

        System.out.printf("Din trinnskatt er: %.2f kr\n", trinnskatt);

        scanner.close();
    }

    public static double beregnTrinnskatt(double bruttoinntekt) {
        double skatt = 0;
        double[] grenser = {0, 208050, 260000, 647500, 1000000};
        double[] satser = {0.00, 0.017, 0.040, 0.136, 0.166};

        for (int i = 0; i < grenser.length; i++) {
            double inntektITrinn = 0;
            if (bruttoinntekt > grenser[i]) {
                inntektITrinn = (i < grenser.length - 1) ? Math.min(bruttoinntekt, grenser[i + 1]) - grenser[i] : bruttoinntekt - grenser[i];
                skatt += inntektITrinn * satser[i];
            }
        }
        return skatt;
    }
}

