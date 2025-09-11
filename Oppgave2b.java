import java.util.Scanner;

public class Oppgave2b {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        for (int i = 1; i <= 10; i++) {
            System.out.println("\n--- Student " + i + " ---"); 
            System.out.print("Skriv inn poengsummen for student " + i + ": ");
            int score = scanner.nextInt();

            String grade = convertScoreToGrade(score);
            System.out.println("Karakteren er: " + grade);
        }

        scanner.close();
    }

    public static String convertScoreToGrade(int score) {
        if (score < 0 || score > 100) {
            return "Ugyldig poengsum. Poengsummen må være mellom 0 og 100.";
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
