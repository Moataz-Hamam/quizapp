package at.fhj.msd;

public class Question {

    private String question;
    private String optionA;
    private String optionB;
    private String optionC;
    private String optionD;
    private String correctAnswer;

    public Question(String question, String optionA, String optionB, String optionC, String optionD, String correctAnswer) {
        this.question = question;
        this.optionA = optionA;
        this.optionB = optionB;
        this.optionC = optionC;
        this.optionD = optionD;
        this.correctAnswer = correctAnswer;
    }

    public String getQuestion() {
        return question;
    }

    public String getOptionA() {
        return optionA;
    }

    public String getOptionB() {
        return optionB;
    }

    public String getOptionC() {
        return optionC;
    }

    public String getOptionD() {
        return optionD;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    /**
     * Checks if the given answer is correct.
     * Upper/lower case and spaces before or after the answer are ignored.
     *
     * @param userAnswer the answer typed by the user, e.g. "b"
     * @return true if the answer is correct, false otherwise
     */
    public boolean checkAnswer(String userAnswer) {return (userAnswer.toUpperCase().trim().equals(correctAnswer));
    }
}
