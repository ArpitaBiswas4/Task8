import java.util.*;
import java.time.Duration;
import java.time.Instant;

// Quiz class - Manages quiz execution
class Quiz {
    private String category;
    private List<Question> questions;
    private QuizResult result;
    private String playerName;

    public Quiz(String category, List<Question> questions, String playerName) {
        this.category = category;
        this.questions = questions;
        this.playerName = playerName;
        this.result = new QuizResult(playerName, category);
    }

    public QuizResult startQuiz(Scanner scanner) {
        System.out.println("\n" + "-".repeat(70));
        System.out.println("                   STARTING QUIZ: " + category.toUpperCase());
        System.out.println("-".repeat(70));
        System.out.println("Total Questions: " + questions.size());
        System.out.println("Instructions:");
        System.out.println("  • Answer each question by entering the option number (1-4)");
        System.out.println("  • Each correct answer earns points");
        System.out.println("  • You cannot skip questions");
        System.out.println("-".repeat(70));

        System.out.println("\nPress Enter to begin...");
        scanner.nextLine();

        Instant startTime = Instant.now();

        int correctAnswers = 0;
        int totalPoints = 0;
        int earnedPoints = 0;

        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            totalPoints += q.getPoints();

            System.out.println("\n" + "-".repeat(70));
            System.out.println("Question " + (i + 1) + " of " + questions.size() +
                    " [" + q.getPoints() + " points]");
            System.out.println("-".repeat(70));
            System.out.println(q.getQuestionText());
            System.out.println();

            List<String> options = q.getOptions();
            for (int j = 0; j < options.size(); j++) {
                System.out.println("  " + (j + 1) + ". " + options.get(j));
            }

            int userAnswer = -1;
            boolean validInput = false;

            while (!validInput) {
                System.out.print("\nYour answer (1-" + options.size() + "): ");
                try {
                    String input = scanner.nextLine().trim();
                    userAnswer = Integer.parseInt(input) - 1; // Convert to 0-based index

                    if (userAnswer >= 0 && userAnswer < options.size()) {
                        validInput = true;
                    } else {
                        System.out.println("✗ Invalid option! Please enter a number between 1 and " + options.size());
                    }
                } catch (NumberFormatException e) {
                    System.out.println("✗ Invalid input! Please enter a number.");
                }
            }

            boolean isCorrect = q.isCorrect(userAnswer);

            if (isCorrect) {
                correctAnswers++;
                earnedPoints += q.getPoints();
                System.out.println("\n✓ Correct! +" + q.getPoints() + " points");
            } else {
                System.out.println("\n✗ Wrong! The correct answer is: " + q.getCorrectAnswerText());
            }

            // Store question result
            String userAnswerText = userAnswer >= 0 && userAnswer < options.size() ?
                    options.get(userAnswer) : "No answer";
            QuestionResult qr = new QuestionResult(
                    q.getQuestionText(),
                    userAnswerText,
                    q.getCorrectAnswerText(),
                    isCorrect,
                    q.getPoints()
            );
            result.addQuestionResult(qr);

            // Pause before next question
            if (i < questions.size() - 1) {
                System.out.println("\nPress Enter for next question...");
                scanner.nextLine();
            }
        }

        Instant endTime = Instant.now();
        long timeTaken = Duration.between(startTime, endTime).getSeconds();

        result.calculateScore(questions.size(), correctAnswers, totalPoints, earnedPoints);
        result.setTimeTaken(timeTaken);

        return result;
    }

    public String getCategory() { return category; }
}
