package at.fhj.msd;

import java.io.IOException;
import java.util.List;

public class App {

    public static void main(String[] args) throws IOException {

        List<Question> questions = new QuestionLoader().loadQuestions();

        Quiz quiz = new Quiz(questions);

        quiz.start();

    }
}
