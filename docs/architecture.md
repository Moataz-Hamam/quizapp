# Architecture

## Classes

| Class            | Responsibility                                  |
|------------------|-------------------------------------------------|
| `App`            | Entry point: loads questions and starts the quiz |
| `QuestionLoader` | Reads `questions.csv` and creates `Question` objects |
| `Question`       | Stores one question and checks an answer        |
| `Quiz`           | Shows questions, reads answers, counts the score |

Flow:

App → QuestionLoader → List of Questions → Quiz → Score

## Design decisions

### Why are the questions stored in a CSV file?
Questions are data, not logic. Keeping them in a separate file means
questions can be changed without touching the Java code
(separation of concerns).

### Why does Quiz not know the QuestionLoader?
`Quiz` only gets a list of questions. This makes it independent:
it could also get questions from another source, for example in tests.

### Why is the file loaded via the ClassLoader?
The CSV is packed into the JAR. Inside a JAR it is not a normal file,
so it is read as a stream from the classpath.

## Known limitations

- Commas inside questions or answers are not supported.
- Every question must have exactly 4 answers.
- Invalid lines in the CSV are skipped without a warning.
- The quiz runs only in the console.