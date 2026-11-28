import java.util.Scanner;

public class SurveyAverage {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        final int NUM_RESPONDENTS = 10;
        final int NUM_QUESTIONS = 6;

        int[][] survey = new int[NUM_RESPONDENTS][NUM_QUESTIONS];

        for (int i = 0; i < NUM_RESPONDENTS; i++) {
            System.out.println("\nRespondent " + (i + 1));

            for (int j = 0; j < NUM_QUESTIONS; j++) {
                System.out.print("Question " + (j + 1) + " (1-5): ");
                survey[i][j] = input.nextInt();
            }
        }

        System.out.println("\n=====================================");
        System.out.println("Average score of each respondent:");

        for (int i = 0; i < NUM_RESPONDENTS; i++) {
            int sum = 0;

            for (int j = 0; j < NUM_QUESTIONS; j++) {
                sum += survey[i][j];
            }

            double average = (double) sum / NUM_QUESTIONS;

            System.out.printf("Respondent %d: %.2f%n", i + 1, average);
        }

        System.out.println("\n=====================================");
        System.out.println("Average score of each question:");

        for (int j = 0; j < NUM_QUESTIONS; j++) {
            int sum = 0;

            for (int i = 0; i < NUM_RESPONDENTS; i++) {
                sum += survey[i][j];
            }

            double average = (double) sum / NUM_RESPONDENTS;

            System.out.printf("Question %d: %.2f%n", j + 1, average);
        }

        int total = 0;

        for (int i = 0; i < NUM_RESPONDENTS; i++) {
            for (int j = 0; j < NUM_QUESTIONS; j++) {
                total += survey[i][j];
            }
        }

        double overallAverage = (double) total / (NUM_RESPONDENTS * NUM_QUESTIONS);

        System.out.println("\n=====================================");
        System.out.printf("Overall average score: %.2f%n", overallAverage);

        input.close();
    }
}