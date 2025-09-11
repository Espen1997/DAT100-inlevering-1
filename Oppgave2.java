import java.util.Scanner;

public class Oppgave2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Skriv inn poengsummen: ");
        int score = scanner.nextInt();

        String grade = convertScoreToGrade(score);
        System.out.println("Karakteren er: " + grade);

        scanner.close();
    }

    public static String convertScoreToGrade(int score) {
        if (score < 0 || score > 100) {
            return "Ugyldig poengsum.";
        }

        if (score >= 90) {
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
