# Quiz App for CM

A small console app to test your knowledge about **Configuration Management**.

## Purpose

Students can use this app to prepare for the Configuration Management exam.
Questions are loaded from a CSV file and answered directly in the console.

## Installation

You need to install:

+ [Java](https://www.java.com/en/download/manual.jsp) (version 17 or higher)
+ [Maven](https://maven.apache.org/install.html)

## Usage

Build and start the app:

```
mvn package
java -jar target/quizapp-1.0-SNAPSHOT.jar
```

+ You see a *question* with *4 answers* (A, B, C, D).
+ Type your answer, e.g. `A`.
+ Press enter.

## Testing

Run all unit tests:

```
mvn test
```

Expected output: all tests pass, e.g.

```
Tests run: 8, Failures: 0, Errors: 0, Skipped: 0
```

## Project Structure

+ `pom.xml`: Maven configuration
+ `src/main/java/at/fhj/msd/`: source code
+ `src/main/resources/questions.csv`: quiz questions
+ `src/test/java/at/fhj/msd/`: unit tests
+ `docs/`: further documentation

## Documentation

- [How to add new questions](docs/usage.md)
- [Architecture and design decisions](docs/architecture.md)

## Authors

Moataz