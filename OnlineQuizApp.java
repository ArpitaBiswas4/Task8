import java.util.List;
import java.util.Scanner;

// Main Application
public class OnlineQuizApp {
    private static Scanner scanner = new Scanner(System.in);
    private static Leaderboard leaderboard = new Leaderboard();
    private static String currentPlayer = "";

    public static void main(String[] args) {
        System.out.println("\n╔════════════════════════════════════════════════╗");
        System.out.println("║          WELCOME TO ONLINE QUIZ APP            ║");
        System.out.println("║            Test Your Knowledge!                ║");
        System.out.println("╚════════════════════════════════════════════════╝");

        // Get player name
        System.out.print("\nEnter your name: ");
        currentPlayer = scanner.nextLine().trim();

        if (currentPlayer.isEmpty()) {
            currentPlayer = "Guest";
        }

        System.out.println("\nWelcome, " + currentPlayer + "! ");

        int choice = 0;
        do {
            displayMainMenu();
            choice = getIntInput("\nEnter your choice: ");

            switch (choice) {
                case 1:
                    selectAndStartQuiz();
                    break;
                case 2:
                    leaderboard.displayLeaderboard();
                    break;
                case 3:
                    leaderboard.displayPlayerHistory(currentPlayer);
                    break;
                case 4:
                    showInstructions();
                    break;
                case 0:
                    System.out.println("\n✓ Thank you for playing! Goodbye, " + currentPlayer + "! ");
                    break;
                default:
                    System.out.println("\n✗ Invalid choice! Please try again.");
            }
        } while (choice != 0);

        scanner.close();
    }

    private static void displayMainMenu() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("                    MAIN MENU");
        System.out.println("=".repeat(60));
        System.out.println("1. Start Quiz");
        System.out.println("2. View Leaderboard");
        System.out.println("3. View My Quiz History");
        System.out.println("4. Instructions");
        System.out.println("0. Exit");
        System.out.println("=".repeat(60));
    }

    private static void selectAndStartQuiz() {
        System.out.println("\n" + "-".repeat(60));
        System.out.println("                 SELECT QUIZ CATEGORY");
        System.out.println("-".repeat(60));
        System.out.println("1. Java Programming (10 questions)");
        System.out.println("2. General Knowledge (8 questions)");
        System.out.println("3. Science (7 questions)");
        System.out.println("4. Mixed Quiz (9 questions)");
        System.out.println("0. Back to Main Menu");
        System.out.println("-".repeat(60));

        int choice = getIntInput("\nSelect category: ");

        List<Question> questions = null;
        String category = "";

        switch (choice) {
            case 1:
                questions = QuizBank.getJavaQuestions();
                category = "Java Programming";
                break;
            case 2:
                questions = QuizBank.getGeneralKnowledgeQuestions();
                category = "General Knowledge";
                break;
            case 3:
                questions = QuizBank.getScienceQuestions();
                category = "Science";
                break;
            case 4:
                questions = QuizBank.getMixedQuestions();
                category = "Mixed Quiz";
                break;
            case 0:
                return;
            default:
                System.out.println("\n✗ Invalid choice!");
                return;
        }

        if (questions != null && !questions.isEmpty()) {
            Quiz quiz = new Quiz(category, questions, currentPlayer);
            QuizResult result = quiz.startQuiz(scanner);

            // Display results
            result.displaySummary();

            // Add to leaderboard
            leaderboard.addResult(result);

            // Ask if user wants detailed results
            System.out.print("\nDo you want to see detailed results? (yes/no): ");
            String response = scanner.nextLine().trim();
            if (response.equalsIgnoreCase("yes")) {
                result.displayDetailedResults();
            }
        }
    }

    private static void showInstructions() {
        System.out.println("\n" + "-".repeat(60));
        System.out.println("                    INSTRUCTIONS");
        System.out.println("-".repeat(60));
        System.out.println("• Select a quiz category to start");
        System.out.println("• Each question has 4 options");
        System.out.println("• Enter the number (1-4) of your answer");
        System.out.println("• Each correct answer earns 10 points");
        System.out.println("• You cannot skip questions");
        System.out.println("• Results are shown immediately after quiz");
        System.out.println("• Your scores are added to the leaderboard");
        System.out.println("• Grading Scale:");
        System.out.println("    A+ : 90% and above");
        System.out.println("    A  : 80-89%");
        System.out.println("    B  : 70-79%");
        System.out.println("    C  : 60-69%");
        System.out.println("    D  : 50-59%");
        System.out.println("    F  : Below 50%");
        System.out.println("-".repeat(60));
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("✗ Invalid input! Please enter a number.");
            }
        }
    }
}