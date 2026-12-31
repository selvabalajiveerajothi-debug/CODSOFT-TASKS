import java.util.Scanner;

public class Task4_QuizApplicationWithTimer {

    static class Question {
        String question;
        String[] options;
        char answer;

        Question(String question, String[] options, char answer) {
            this.question = question;
            this.options = options;
            this.answer = answer;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Question[] questions = {
            new Question(
                "Which keyword creates a class in Java?",
                new String[]{"class", "new", "static", "void"}, 'A'
            ),
            new Question(
                "Which is the main method?",
                new String[]{"start()", "main()", "run()", "init()"}, 'B'
            ),
            new Question(
                "Which data type stores true or false?",
                new String[]{"int", "char", "boolean", "double"}, 'C'
            ),
            new Question(
                "Which symbol ends a Java statement?",
                new String[]{".", ":", ";", ","}, 'C'
            ),
            new Question(
                "Which keyword creates an object?",
                new String[]{"this", "void", "static", "new"}, 'D'
            )
        };

        int score = 0;
        int correct = 0;
        int incorrect = 0;

        System.out.println("===== JAVA QUIZ =====");
        System.out.println("Time limit: 15 seconds per question");

        for (int i = 0; i < questions.length; i++) {

            Question q = questions[i];

            System.out.println("\nQuestion " + (i + 1));
            System.out.println(q.question);

            for (int j = 0; j < q.options.length; j++) {
                System.out.println(
                    (char)('A' + j) + ". " + q.options[j]
                );
            }

            System.out.print("Enter your answer: ");

            long startTime = System.currentTimeMillis();

            String input = sc.nextLine().trim().toUpperCase();

            long endTime = System.currentTimeMillis();

            long timeTaken = (endTime - startTime) / 1000;

            if (timeTaken > 15) {
                System.out.println("Time is over!");
                System.out.println("Correct answer: " + q.answer);
                incorrect++;

            } else if (input.length() == 1 &&
                       input.charAt(0) == q.answer) {

                System.out.println("Correct answer!");
                score++;
                correct++;

            } else {
                System.out.println("Wrong answer!");
                System.out.println("Correct answer: " + q.answer);
                incorrect++;
            }
        }

        System.out.println("\n===== QUIZ RESULT =====");
        System.out.println("Total Questions: " + questions.length);
        System.out.println("Correct Answers: " + correct);
        System.out.println("Incorrect Answers: " + incorrect);
        System.out.println("Final Score: " + score);

        sc.close();
    }
}