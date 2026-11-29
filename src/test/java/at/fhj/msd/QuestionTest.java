package at.fhj.msd;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class QuestionTest {

    private Question question;

    @BeforeEach
    void setUp() {
        question = new Question("Frage", "A", "B", "C", "D", "B");
    }

    @Test
    void testCheckAnswerTrueCapital() {
        assertTrue(question.checkAnswer("B"));
    }

    @Test
    void testCheckAnswerTrueSmall() {
        assertTrue(question.checkAnswer("b"));
    }

    @Test
    void testCheckAnswerTrueSmallWithSpace() {
        assertTrue(question.checkAnswer(" b "));
    }

    @Test
    void testCheckAnswerFalseCapital() {
        assertFalse(question.checkAnswer("A"));
    }
}