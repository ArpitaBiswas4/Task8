// QuestionResult class - Stores individual question result
class QuestionResult {
    private String questionText;
    private String userAnswerText;
    private String correctAnswerText;
    private boolean correct;
    private int points;

    public QuestionResult(String questionText, String userAnswerText,
                          String correctAnswerText, boolean correct, int points) {
        this.questionText = questionText;
        this.userAnswerText = userAnswerText;
        this.correctAnswerText = correctAnswerText;
        this.correct = correct;
        this.points = points;
    }

    public String getQuestionText() { return questionText; }
    public String getUserAnswerText() { return userAnswerText; }
    public String getCorrectAnswerText() { return correctAnswerText; }
    public boolean isCorrect() { return correct; }
    public int getPoints() { return points; }
}