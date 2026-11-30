# How to add new questions?

1. Open the file `src/main/resources/questions.csv`.
2. Add a new line at the end in this format:

   ```
   question,optionA,optionB,optionC,optionD,correctAnswer
   ```

   Example:

   ```
   Which command shows the commit history?,git status,git log,git add,git push,B
   ```

3. Check these rules:
    - Do **not** use commas inside the question or the answers.
    - The correct answer must be `A`, `B`, `C` or `D`.
    - Every line needs exactly 6 values.
4. Build the app again:

   ```
   mvn clean package
   ```

5. Start the app and check if your question appears:

   ```
   java -jar target/quizapp-1.0-SNAPSHOT.jar
   ```