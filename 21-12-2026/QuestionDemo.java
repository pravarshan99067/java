
abstract class Question {

    String questionText;
    final int maxMarks;

    Question(String questionText, int maxMarks) {
        this.questionText = questionText;
        this.maxMarks = maxMarks;
    }

    abstract int evaluateAnswer(String answer);

    void displayQuestion() {
        System.out.println("Question: " + questionText);
        System.out.println("Maximum Marks: " + maxMarks);
    }
}

class MCQQuestion extends Question {

    String correctAnswer;

    MCQQuestion(String questionText, int maxMarks, String correctAnswer) {
        super(questionText, maxMarks);
        this.correctAnswer = correctAnswer;
    }

    @Override
    int evaluateAnswer(String answer) {
        if (answer.equalsIgnoreCase(correctAnswer)) {
            return maxMarks;
        } else {
            return 0;
        }
    }
}

class DescriptiveQuestion extends Question {

    DescriptiveQuestion(String questionText, int maxMarks) {
        super(questionText, maxMarks);
    }

    @Override
    int evaluateAnswer(String answer) {
        if (answer.length() >= 50) {
            return maxMarks;
        } else {
            return maxMarks / 2;
        }
    }
}

public class QuestionDemo {

    public static void main(String[] args) {

        MCQQuestion mcq = new MCQQuestion(
            "What is the capital of India?", 2, "New Delhi"
        );

        DescriptiveQuestion descriptive = new DescriptiveQuestion(
            "Explain inheritance in Java.", 10
        );

        System.out.println("MCQ QUESTION");
        mcq.displayQuestion();

        int mcqMarks = mcq.evaluateAnswer("New Delhi");
        System.out.println("Obtained Marks: " + mcqMarks);

        System.out.println();

        System.out.println("DESCRIPTIVE QUESTION");
        descriptive.displayQuestion();

        int descriptiveMarks = descriptive.evaluateAnswer(
            "Inheritance allows one class to acquire the properties and methods of another class in Java."
        );

        System.out.println("Obtained Marks: " + descriptiveMarks);
    }
}
