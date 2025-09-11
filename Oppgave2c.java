import java.util.Scanner;

public class Oppgave2c {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int NUM_STUDENTS = 10;
        
        System.out.println("Karakterleser");

        for (int i = 1; i <= NUM_STUDENTS; i++) {
            boolean validScore = false;
            int score = 0; 

            while (!validScore) {
                System.out.print("\nStudent " + i + ": Skriv inn poengsummen: ");
                if (scanner.hasNextInt()) {
                    score = scanner.nextInt();
                    if (score >= 0 && score <= 100) {
                        validScore = true;
                    } else {
                        System.out.println("Ugyldig poengsum. Poengsummen må være mellom 0 og 100.");
                    }
                } else {
                    System.out.println("Ugyldig input. Vennligst skriv inn et heltall.");
                    scanner.next();
                }
            }

            String grade = convertScoreToGrade(score);
            System.out.println("  -> Karakter for student " + i + ": " + grade);
        }

        System.out.println("\nAlle poengsummene er lest inn og karakterer er tildelt!");
        scanner.close();
    }

    public static String convertScoreToGrade(int score) {
        if (score < 0 || score > 100) {
            return "Ugyldig poengsum.";
        } else if (score >= 90) {
            return "A";
        } else if (score >= 80) {
            return "B";
        } else if (score >= 70) {
            return "C";
        } else if (score >= 60) {
            return "D";
        } else if (score >= 50) {
            return "E";
        } else {
            return "F";
        }
    }
}
