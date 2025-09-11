import java.util.Scanner;

public class Oppgave3 {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        System.out.print("Skriv inn et positivt heltall: ");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("Ugyldig input.");
            return;
        }

        long fakultet = 1;
        for (int i = 1; i <= n; i++) {
            fakultet = fakultet * i; 
        }

        System.out.println(n + "! = " + fakultet);
    }
}

