import java.util.ArrayList;
import java.util.List;

// Leaderboard class - Tracks high scores
class Leaderboard {
    private List<QuizResult> results;

    public Leaderboard() {
        this.results = new ArrayList<>();
    }

    public void addResult(QuizResult result) {
        results.add(result);
    }

    public void displayLeaderboard() {
        if (results.isEmpty()) {
            System.out.println("\nNo quiz attempts yet!");
            return;
        }

        // Sort by percentage (descending)
        List<QuizResult> sorted = new ArrayList<>(results);
        sorted.sort((r1, r2) -> Double.compare(r2.getPercentage(), r1.getPercentage()));

        System.out.println("\n" + "-".repeat(90));
        System.out.println("                              LEADERBOARD");
        System.out.println("-".repeat(90));
        System.out.printf("%-5s %-20s %-20s %-10s %-10s %-10s%n",
                "Rank", "Player", "Category", "Score", "Percentage", "Grade");
        System.out.println("-".repeat(90));

        for (int i = 0; i < sorted.size(); i++) {
            QuizResult r = sorted.get(i);
            System.out.printf("%-5d %-20s %-20s %-10s %-10s %-10s%n",
                    (i + 1),
                    r.getPlayerName(),
                    r.getQuizCategory(),
                    r.getCorrectAnswers() + "/" + r.getTotalQuestions(),
                    String.format("%.2f%%", r.getPercentage()),
                    r.getGrade());
        }
        System.out.println("-".repeat(90));
    }

    public void displayPlayerHistory(String playerName) {
        List<QuizResult> playerResults = new ArrayList<>();
        for (QuizResult r : results) {
            if (r.getPlayerName().equalsIgnoreCase(playerName)) {
                playerResults.add(r);
            }
        }

        if (playerResults.isEmpty()) {
            System.out.println("\nNo quiz history found for " + playerName);
            return;
        }

        System.out.println("\n" + "-".repeat(90));
        System.out.println("                   QUIZ HISTORY FOR: " + playerName.toUpperCase());
        System.out.println("-".repeat(90));

        for (QuizResult r : playerResults) {
            System.out.println("Category   : " + r.getQuizCategory());
            System.out.println("Date       : " + r.getTimestamp());
            System.out.println("Score      : " + r.getCorrectAnswers() + "/" + r.getTotalQuestions());
            System.out.println("Percentage : " + String.format("%.2f%%", r.getPercentage()));
            System.out.println("Grade      : " + r.getGrade());
            System.out.println("-".repeat(90));
        }
    }
}