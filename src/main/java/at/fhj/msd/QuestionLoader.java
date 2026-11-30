package at.fhj.msd;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;


public class QuestionLoader {

    /**
     * Loads all quiz questions from the file questions.csv.
     * The header line and invalid lines are skipped.
     *
     * @return a list of all valid questions
     * @throws IOException if questions.csv is not found
     */
    public List<Question> loadQuestions() throws IOException {
        List<Question> questions = new ArrayList<>();

        InputStream stream = getClass().getClassLoader().getResourceAsStream("questions.csv");

        if (stream == null) {
            throw new IOException("CSV file not found");
        }

        InputStreamReader reader = new InputStreamReader(stream);
        BufferedReader bufferedReader = new BufferedReader(reader);

        bufferedReader.readLine(); // skip the first line, which is just the header!

        String line = bufferedReader.readLine();

        while (line != null) {

            String[] teile = line.split(",");

            if (teile.length == 6) {

                Question question = new Question(teile[0], teile[1], teile[2], teile[3], teile[4], teile[5]);

                questions.add(question);
            }

            line = bufferedReader.readLine();

        }

        return questions;
    }
}
