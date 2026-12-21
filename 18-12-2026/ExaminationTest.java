
class Examination {
    void calculateResult() {
        System.out.println("General examination result");
    }
}

class TheoryExamination extends Examination {
    void calculateResult() {
        double written = 80;
        double internal = 90;
        double result = written * 0.80 + internal * 0.20;
        System.out.println("Theory Result: " + result);
    }
}

class PracticalExamination extends Examination {
    void calculateResult() {
        double practical = 85;
        double viva = 75;
        double result = practical * 0.60 + viva * 0.40;
        System.out.println("Practical Result: " + result);
    }
}

class ProjectExamination extends Examination {
    void calculateResult() {
        double project = 90;
        double presentation = 80;
        double result = project * 0.70 + presentation * 0.30;
        System.out.println("Project Result: " + result);
    }
}

public class ExaminationTest {
    public static void main(String[] args) {
        Examination[] exams = new Examination[3];

        exams[0] = new TheoryExamination();
        exams[1] = new PracticalExamination();
        exams[2] = new ProjectExamination();

        for (int i = 0; i < exams.length; i++) {
            exams[i].calculateResult();
        }

        Examination e = new TheoryExamination();
        e.calculateResult();
    }
}
