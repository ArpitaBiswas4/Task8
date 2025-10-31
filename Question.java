import java.util.List;

// Question class - Represents a single quiz question
class Question {
    private String questionText;
    private List<String> options;
    private int correctAnswer; // Index of correct option (0-based)
    private String category;
    private int points;

    public Question(String questionText, List<String> options, int correctAnswer, String category, int points) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = correctAnswer;
        this.category = category;
        this.points = points;
    }

    public String getQuestionText() { return questionText; }
    public List<String> getOptions() { return options; }
    public int getCorrectAnswer() { return correctAnswer; }
    public String getCategory() { return category; }
    public int getPoints() { return points; }

    public boolean isCorrect(int userAnswer) {
        return userAnswer == correctAnswer;
    }

    public String getCorrectAnswerText() {
        return options.get(correctAnswer);
    }
}