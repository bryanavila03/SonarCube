
package edu.byu.cs.sonar;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Objects;
import java.util.Scanner;

/** Reads words from a text file and builds a sentence from matching words. */
class CustomFileReader {

    private final String path;
    private String newSentence;
    private int count;

    /**
     * Creates a reader for the supplied file.
     * The assignment's text files are stored in the project's textFiles folder,
     * so that folder is checked when the supplied path is not found directly.
     *
     * @param fileName the file to read
     */
    CustomFileReader(final String fileName) {
        path = resolvePath(fileName);
        newSentence = "";
        count = 0;
    }

    private static String resolvePath(final String fileName) {
        final Path suppliedPath = Paths.get(fileName);
        if (Files.isRegularFile(suppliedPath)) {
            return suppliedPath.toString();
        }

        final Path textFilesPath = Paths.get("textFiles").resolve(fileName);
        if (Files.isRegularFile(textFilesPath)) {
            return textFilesPath.toString();
        }

        return suppliedPath.toString();
    }

    /**
     * Creates a new scanner each time a file-reading method is called.
     *
     * @return a scanner for the configured file
     * @throws FileNotFoundException if the file cannot be opened
     */
    private Scanner getScanner() throws FileNotFoundException {
        return new Scanner(
                new InputStreamReader(
                        new FileInputStream(path),
                        StandardCharsets.UTF_8
                )
        );
    }

    /**
     * Counts the words in the configured file.
     *
     * @return the number of words in the file
     * @throws FileNotFoundException if the file cannot be opened
     */
    int howManyWordsInFile() throws FileNotFoundException {
        try (Scanner scanner = getScanner()) {
            while (scanner.hasNext()) {
                scanner.next();
                count++;
            }
        }

        return count;
    }

    /**
     * Returns the word at the requested one-based index.
     *
     * @param index the position of the word, starting with 1
     * @return the word at that position, or an empty string if the index is invalid
     * @throws FileNotFoundException if the file cannot be opened
     */
    String returnThatWord(final int index) throws FileNotFoundException {
        if (index < 1) {
            return "";
        }

        try (Scanner scanner = getScanner()) {
            for (int currentIndex = 1; scanner.hasNext(); currentIndex++) {
                final String word = scanner.next();
                if (currentIndex == index) {
                    return word;
                }
            }
        }

        return "";
    }

    /**
     * Finds the first word containing the requested characters and appends it
     * to the sentence.
     *
     * @param letter the character or sequence to search for
     * @throws FileNotFoundException if the file cannot be opened
     */
    void findNewWord(final CharSequence letter) throws FileNotFoundException {
        if (letter == null) {
            return;
        }

        final StringBuilder sentenceBuilder = new StringBuilder(newSentence);
        try (Scanner scanner = getScanner()) {
            while (scanner.hasNext()) {
                final String word = scanner.next();
                if (word.contains(letter)) {
                    sentenceBuilder.append(word).append(' ');
                    newSentence = sentenceBuilder.toString();
                    return;
                }
            }
        }
    }

    /** @return the sentence constructed by this reader */
    String getNewSentence() {
        return newSentence;
    }

    /** @param betterSentence the replacement sentence */
    void setNewSentence(final String betterSentence) {
        newSentence = betterSentence;
    }

    private int getCount() {
        return count;
    }

    @Override
    public int hashCode() {
        return Objects.hash(path, newSentence, count);
    }

    @Override
    public String toString() {
        return newSentence + " " + count;
    }

    @Override
    public boolean equals(final Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || object.getClass() != this.getClass()) {
            return false;
        }

        final CustomFileReader comparedReader = (CustomFileReader) object;
        return path.equals(comparedReader.path)
                && Objects.equals(newSentence, comparedReader.getNewSentence())
                && count == comparedReader.getCount();
    }
}
