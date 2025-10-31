import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

// QuizResult class - Stores quiz attempt results
class QuizResult {
    private String playerName;
    private String quizCategory;
    private int totalQuestions;
    private int correctAnswers;
    private int totalPoints;
    private int earnedPoints;
    private double percentage;
    private String timestamp;
    private long timeTaken; // in seconds
    private List<QuestionResult> questionResults;

    public QuizResult(String playerName, String quizCategory) {
        this.playerName = playerName;
        this.quizCategory = quizCategory;
        this.timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm:ss"));
        this.questionResults = new ArrayList<>();
    }

    public void calculateScore(int totalQuestions, int correctAnswers, int totalPoints, int earnedPoints) {
        this.totalQuestions = totalQuestions;
        this.correctAnswers = correctAnswers;
        this.totalPoints = totalPoints;
        this.earnedPoints = earnedPoints;
        this.percentage = (totalQuestions > 0) ? (correctAnswers * 100.0 / totalQuestions) : 0;
    }

    public void setTimeTaken(long seconds) {
        this.timeTaken = seconds;
    }

    public void addQuestionResult(QuestionResult qr) {
        questionResults.add(qr);
    }

    // Getters
    public String getPlayerName() { return playerName; }
    public String getQuizCategory() { return quizCategory; }
    public int getTotalQuestions() { return totalQuestions; }
    public int getCorrectAnswers() { return correctAnswers; }
    public int getTotalPoints() { return totalPoints; }
    public int getEarnedPoints() { return earnedPoints; }
    public double getPercentage() { return percentage; }
    public String getTimestamp() { return timestamp; }
    public long getTimeTaken() { return timeTaken; }
    public List<QuestionResult> getQuestionResults() { return questionResults; }

    public String getGrade() {
        if (percentage >= 90) return "A+";
        if (percentage >= 80) return "A";
        if (percentage >= 70) return "B";
        if (percentage >= 60) return "C";
        if (percentage >= 50) return "D";
        return "F";
    }

    public void displaySummary() {
        System.out.println("\n" + "-".repeat(70));
        System.out.println("                        QUIZ RESULTS");
        System.out.println("-".repeat(70));
        System.out.println("Player Name       : " + playerName);
        System.out.println("Quiz Category     : " + quizCategory);
        System.out.println("Date & Time       : " + timestamp);
        System.out.println("Time Taken        : " + formatTime(timeTaken));
        System.out.println("-".repeat(70));
        System.out.println("Total Questions   : " + totalQuestions);
        System.out.println("Correct Answers   : " + correctAnswers);
        System.out.println("Wrong Answers     : " + (totalQuestions - correctAnswers));
        System.out.println("Points Earned     : " + earnedPoints + "/" + totalPoints);
        System.out.println("Percentage        : " + String.format("%.2f%%", percentage));
        System.out.println("Grade             : " + getGrade());
        System.out.println("-".repeat(70));
    }

    public void displayDetailedResults() {
        System.out.println("\n" + "-".repeat(70));
        System.out.println("                   DETAILED QUIZ RESULTS");
        System.out.println("-".repeat(70));

        for (int i = 0; i < questionResults.size(); i++) {
            QuestionResult qr = questionResults.get(i);
            System.out.println("\nQuestion " + (i + 1) + ": " + qr.getQuestionText());
            System.out.println("Your Answer    : " + qr.getUserAnswerText());
            System.out.println("Correct Answer : " + qr.getCorrectAnswerText());
            System.out.println("Status         : " + (qr.isCorrect() ? "✓ Correct" : "✗ Wrong"));
            System.out.println("Points         : " + (qr.isCorrect() ? qr.getPoints() : 0) + "/" + qr.getPoints());
            System.out.println("-".repeat(70));
        }
    }

    private String formatTime(long seconds) {
        long minutes = seconds / 60;
        long secs = seconds % 60;
        return String.format("%d min %d sec", minutes, secs);
    }
}