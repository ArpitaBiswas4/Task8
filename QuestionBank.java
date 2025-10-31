import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

// QuizBank class - Stores all quiz questions
class QuizBank {

    public static List<Question> getJavaQuestions() {
        List<Question> questions = new ArrayList<>();

        questions.add(new Question(
                "What is the size of int in Java?",
                Arrays.asList("8 bits", "16 bits", "32 bits", "64 bits"),
                2, "Java", 10
        ));

        questions.add(new Question(
                "Which keyword is used for inheritance in Java?",
                Arrays.asList("implements", "extends", "inherits", "super"),
                1, "Java", 10
        ));

        questions.add(new Question(
                "What is the default value of a boolean variable in Java?",
                Arrays.asList("true", "false", "0", "null"),
                1, "Java", 10
        ));

        questions.add(new Question(
                "Which of these is NOT a Java access modifier?",
                Arrays.asList("public", "private", "protected", "package"),
                3, "Java", 10
        ));

        questions.add(new Question(
                "What does JVM stand for?",
                Arrays.asList("Java Virtual Machine", "Java Variable Method", "Java Visual Manager", "Java Version Manager"),
                0, "Java", 10
        ));

        questions.add(new Question(
                "Which method is the entry point of a Java program?",
                Arrays.asList("start()", "main()", "run()", "execute()"),
                1, "Java", 10
        ));

        questions.add(new Question(
                "Which collection class allows duplicate elements?",
                Arrays.asList("Set", "Map", "List", "TreeSet"),
                2, "Java", 10
        ));

        questions.add(new Question(
                "What is the parent class of all classes in Java?",
                Arrays.asList("System", "String", "Object", "Class"),
                2, "Java", 10
        ));

        questions.add(new Question(
                "Which operator is used to compare two values in Java?",
                Arrays.asList("=", "==", "===", "equals"),
                1, "Java", 10
        ));

        questions.add(new Question(
                "What is the output of 5 / 2 in Java?",
                Arrays.asList("2.5", "2", "3", "2.0"),
                1, "Java", 10
        ));

        return questions;
    }

    public static List<Question> getGeneralKnowledgeQuestions() {
        List<Question> questions = new ArrayList<>();

        questions.add(new Question(
                "What is the capital of France?",
                Arrays.asList("London", "Berlin", "Paris", "Madrid"),
                2, "General Knowledge", 10
        ));

        questions.add(new Question(
                "Who painted the Mona Lisa?",
                Arrays.asList("Vincent van Gogh", "Leonardo da Vinci", "Pablo Picasso", "Michelangelo"),
                1, "General Knowledge", 10
        ));

        questions.add(new Question(
                "What is the largest planet in our solar system?",
                Arrays.asList("Earth", "Mars", "Jupiter", "Saturn"),
                2, "General Knowledge", 10
        ));

        questions.add(new Question(
                "In which year did World War II end?",
                Arrays.asList("1943", "1944", "1945", "1946"),
                2, "General Knowledge", 10
        ));

        questions.add(new Question(
                "What is the smallest country in the world?",
                Arrays.asList("Monaco", "Vatican City", "San Marino", "Liechtenstein"),
                1, "General Knowledge", 10
        ));

        questions.add(new Question(
                "Who wrote 'Romeo and Juliet'?",
                Arrays.asList("Charles Dickens", "William Shakespeare", "Jane Austen", "Mark Twain"),
                1, "General Knowledge", 10
        ));

        questions.add(new Question(
                "What is the chemical symbol for gold?",
                Arrays.asList("Go", "Gd", "Au", "Ag"),
                2, "General Knowledge", 10
        ));

        questions.add(new Question(
                "How many continents are there?",
                Arrays.asList("5", "6", "7", "8"),
                2, "General Knowledge", 10
        ));

        return questions;
    }

    public static List<Question> getScienceQuestions() {
        List<Question> questions = new ArrayList<>();

        questions.add(new Question(
                "What is the speed of light?",
                Arrays.asList("300,000 km/s", "150,000 km/s", "450,000 km/s", "600,000 km/s"),
                0, "Science", 10
        ));

        questions.add(new Question(
                "What is the chemical formula for water?",
                Arrays.asList("H2O", "CO2", "O2", "H2O2"),
                0, "Science", 10
        ));

        questions.add(new Question(
                "What is the powerhouse of the cell?",
                Arrays.asList("Nucleus", "Ribosome", "Mitochondria", "Chloroplast"),
                2, "Science", 10
        ));

        questions.add(new Question(
                "What force keeps planets in orbit around the sun?",
                Arrays.asList("Magnetic force", "Gravitational force", "Nuclear force", "Electric force"),
                1, "Science", 10
        ));

        questions.add(new Question(
                "What is the hardest natural substance on Earth?",
                Arrays.asList("Gold", "Iron", "Diamond", "Platinum"),
                2, "Science", 10
        ));

        questions.add(new Question(
                "How many bones are in the adult human body?",
                Arrays.asList("186", "206", "226", "246"),
                1, "Science", 10
        ));

        questions.add(new Question(
                "What gas do plants absorb from the atmosphere?",
                Arrays.asList("Oxygen", "Nitrogen", "Carbon Dioxide", "Hydrogen"),
                2, "Science", 10
        ));

        return questions;
    }

    public static List<Question> getMixedQuestions() {
        List<Question> mixed = new ArrayList<>();

        List<Question> javaQs = getJavaQuestions();
        List<Question> gkQs = getGeneralKnowledgeQuestions();
        List<Question> sciQs = getScienceQuestions();

        mixed.addAll(javaQs.subList(0, Math.min(3, javaQs.size())));
        mixed.addAll(gkQs.subList(0, Math.min(3, gkQs.size())));
        mixed.addAll(sciQs.subList(0, Math.min(3, sciQs.size())));

        Collections.shuffle(mixed);
        return mixed;
    }
}
