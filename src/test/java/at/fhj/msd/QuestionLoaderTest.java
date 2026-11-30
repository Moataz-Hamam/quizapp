package at.fhj.msd;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class QuestionLoaderTest {

    private List<Question> questions;

    @BeforeEach
    void setUp() throws IOException {
        QuestionLoader loader = new QuestionLoader();
        questions = loader.loadQuestions();
    }

    @Test
    void testLoadsAllQuestions() {
        assertEquals(5, questions.size());
    }

    @Test
    void testFirstQuestionText() {
        assertEquals("Welcher Befehl erstellt einen neuen Branch und wechselt hinein?",
                questions.get(0).getQuestion());
    }

    @Test
    void testFirstQuestionCorrectAnswer() {
        assertTrue(questions.get(0).checkAnswer("B"));
    }
}