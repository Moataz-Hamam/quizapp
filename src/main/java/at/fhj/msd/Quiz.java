package at.fhj.msd;

import java.util.List;
import java.util.Scanner;

public class Quiz {

    private List<Question> questions;

    public Quiz(List<Question> questions) {
        this.questions = questions;
    }

    public void start() {

        int count = 0;
        Scanner scanner = new Scanner(System.in);

        for (Question question : questions ) {

            System.out.println(question.getQuestion());
            System.out.println("A) " + question.getOptionA());
            System.out.println("B) " + question.getOptionB());
            System.out.println("C) " + question.getOptionC());
            System.out.println("D) " + question.getOptionD());

            String input = scanner.nextLine();

            if (question.checkAnswer(input)) {
                System.out.println("Correct!");
                count++;
            }
            else {
                System.out.println("Not Correct!");
            }
        }
        System.out.println(count + " of " + questions.size());
    }
}
